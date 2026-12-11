package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.PowerManager;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoIPServiceState;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.webrtc.EglBase;
import org.webrtc.RendererCommon;
public final class vsc implements VoIPService.StateListener, nu7 {
    public static vsc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public nt5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public muc G;
    public boolean G0;
    public usc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public itc M0;
    public yjc N;
    public fvc N0;
    public xwb O;
    public fvc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public b64 V;
    public float V0;
    public float W0;
    public float X0;
    public rsc Y;
    public float Y0;
    public dsc Z;
    public float Z0;
    public final int a;
    public dsc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public lvb c0;
    public float c1;
    public final TLRPC.User d;
    public puc d0;
    public int d1;
    public nvc e;
    public puc e0;
    public int e1;
    public nvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public nvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public src j0;
    public boolean j1;
    public puc k1;
    public boolean l1;
    public boolean m0;
    public ssc n;
    public boolean n0;
    public psc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public qsc s;
    public boolean s0;
    public float t0;
    public osc u0;
    public int v0;
    public evc w;
    public AccessibilityManager w0;
    public bvc x;
    public gvc y;
    public boolean z0;
    public final rrc r = new rrc();
    public final lf0[] W = new lf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final po L0 = new po((int[]) null);
    public final pmb Q0 = new pmb(this, (byte) 19);
    public final gsc S0 = new gsc(this, (byte) 12);
    public final gsc T0 = new gsc(this, (byte) 13);
    public float f1 = 1.0f;

    public vsc(int i) {
        this.a = i;
        this.c = li7.s1(i).X1(Long.valueOf(djc.h(i).e()));
        VoIPServiceState sharedState = VoIPService.getSharedState();
        if (sharedState == null) {
            return;
        }
        this.d = sharedState.getUser();
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().registerStateListener(this);
        }
        sharedState.isOutgoing();
        this.q0 = -1;
        this.p0 = sharedState.getCallState();
        ru7.e().b(this, ru7.T4);
        ru7.f(i).b(this, ru7.R4);
        ru7.e().b(this, ru7.n4);
        ru7.e().b(this, ru7.F2);
        ru7.e().b(this, ru7.L5);
    }

    public static void h(int[] iArr, int i) {
        vsc vscVar = m1;
        if (vscVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    vscVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    vscVar.i(new fta((byte) 13));
                } else if (!vscVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    gtc.h(vscVar.b, new gsc(vscVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    vscVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    vscVar.t();
                }
            }
        }
    }

    public static void n(Activity activity, int i) {
        boolean z;
        boolean z2;
        int i2;
        boolean z3;
        int size;
        int size2;
        float f;
        vsc vscVar = m1;
        if (vscVar != null && vscVar.u0.getParent() == null) {
            vsc vscVar2 = m1;
            if (vscVar2 != null) {
                vscVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                osc oscVar = m1.u0;
                if (oscVar != null) {
                    oscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (mtc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                vsc vscVar3 = new vsc(i);
                vscVar3.b = activity;
                m1 = vscVar3;
                osc oscVar2 = new osc(activity, !z, vscVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                oscVar2.setLockOnScreen(m1.J0);
                vscVar3.u0 = oscVar2;
                fsc fscVar = new fsc(vscVar3, (byte) 3);
                WeakHashMap weakHashMap = qpc.a;
                ipc.i(oscVar2, fscVar);
                ((WindowManager) activity.getSystemService("window")).addView(oscVar2, yuc.a());
                vscVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                vscVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                qsc qscVar = new qsc(vscVar3, activity);
                qscVar.setClipToPadding(false);
                qscVar.setClipChildren(false);
                qscVar.setBackgroundColor(-16777216);
                vscVar3.x();
                vscVar3.s = qscVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rrc rrcVar = vscVar3.r;
                vscVar3.w = new evc(activity, z2, rrcVar);
                puc pucVar = new puc(activity, false, true, false, false);
                vscVar3.d0 = pucVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                pucVar.d.setScalingType(scalingType);
                vscVar3.d0.d.setEnableHardwareScaler(true);
                vscVar3.d0.d.setRotateTextureWithScreen(true);
                vscVar3.d0.b0 = (byte) 1;
                qscVar.addView(vscVar3.w, b1f.c(-1.0f, -1));
                TLRPC.User user = vscVar3.d;
                bvc bvcVar = new bvc(activity, user, rrcVar);
                vscVar3.x = bvcVar;
                qscVar.addView(bvcVar, b1f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (ae6.e(512)) {
                    int i3 = jwb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new awa(0);
                    }
                }
                vscVar3.y = view;
                qscVar.addView((View) view, b1f.c(220.0f, -1));
                qscVar.addView(vscVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new gf0(orientation, new int[]{-14994098, -14328963}).f(xhd.M0(1), new iyb(vscVar3, (byte) 1), 0L);
                dsc dscVar = new dsc(activity);
                vscVar3.Z = dscVar;
                dscVar.setDelegate(new fsc(vscVar3, (byte) 2));
                vscVar3.Z.d(1.0f, 1.0f);
                vscVar3.b0 = true;
                puc pucVar2 = new puc(activity, true, false);
                vscVar3.e0 = pucVar2;
                pucVar2.d.setIsCamera(true);
                vscVar3.e0.d.setUseCameraRotation(true);
                vscVar3.Z.setOnTapListener(new hsc(vscVar3, (byte) 1));
                vscVar3.e0.d.setMirror(true);
                vscVar3.Z.addView(vscVar3.e0);
                dsc dscVar2 = new dsc(activity);
                vscVar3.a0 = dscVar2;
                dscVar2.T = true;
                dscVar2.c(true, false);
                lvb lvbVar = new lvb(activity);
                vscVar3.c0 = lvbVar;
                lvbVar.setEnableHardwareScaler(true);
                vscVar3.c0.setIsCamera(false);
                vscVar3.c0.setFpsReduction(30.0f);
                vscVar3.c0.setScalingType(scalingType);
                vscVar3.a0.addView(vscVar3.c0, b1f.e(-1, -2, 17));
                vscVar3.a0.setOnTapListener(new hsc(vscVar3, (byte) 2));
                vscVar3.a0.setVisibility(8);
                qscVar.addView(vscVar3.Z, b1f.c(-2.0f, -2));
                qscVar.addView(vscVar3.a0);
                View view2 = new View(activity);
                vscVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, vo2.o(-16777216, 127)}));
                qscVar.addView(vscVar3.h0, b1f.e(-1, 160, 80));
                View view3 = new View(activity);
                vscVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{vo2.o(-16777216, 102), 0}));
                qscVar.addView(vscVar3.i0, b1f.e(-1, 160, 48));
                xwb xwbVar = new xwb((byte) 21, activity, vscVar3);
                vscVar3.O = xwbVar;
                xwbVar.setOrientation(0);
                vscVar3.O.setPadding(0, 0, 0, am.M(30.0f));
                vscVar3.O.setClipToPadding(false);
                vscVar3.O.setContentDescription(jh6.M0(2131742873, null));
                vscVar3.O.setOnClickListener(new hsc(vscVar3, (byte) 3));
                vscVar3.Q = new v8(activity, rrcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                vscVar3.P = frameLayout;
                frameLayout.addView(vscVar3.Q, b1f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                vscVar3.P.setVisibility(8);
                vscVar3.P.setOnClickListener(new hsc(vscVar3, (byte) 4));
                h7 h7Var = new h7(activity, rrcVar);
                vscVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                vscVar3.T = textView;
                textView.setText(jh6.M0(2131743062, null));
                vscVar3.T.setTextSize(1, 15.0f);
                vscVar3.T.setTypeface(am.o());
                vscVar3.T.setTextColor(-1);
                vscVar3.T.setGravity(17);
                ny0 ny0Var = new ny0((byte) 9, activity, vscVar3);
                vscVar3.U = ny0Var;
                ny0Var.setTextSize(1, 15.0f);
                vscVar3.U.setTextColor(-1);
                vscVar3.U.setGravity(17);
                vscVar3.U.setText(jh6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(rjc.k(user, true), vscVar3.U.getPaint(), am.M(300.0f), TextUtils.TruncateAt.END)));
                vscVar3.S.setVisibility(8);
                vscVar3.S.addView(vscVar3.T);
                vscVar3.S.addView(vscVar3.U, b1f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                vscVar3.S.setPadding(am.M(18.0f), am.M(80.0f), am.M(18.0f), am.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    lf0 lf0Var = new lf0(activity);
                    lf0[] lf0VarArr = vscVar3.W;
                    lf0VarArr[i6] = lf0Var;
                    lf0VarArr[i6].getImageReceiver().S0 = true;
                    xwb xwbVar2 = vscVar3.O;
                    lf0 lf0Var2 = lf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    xwbVar2.addView(lf0Var2, b1f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                rsc rscVar = new rsc(vscVar3, activity);
                vscVar3.Y = rscVar;
                rscVar.setOrientation(1);
                vscVar3.Y.setFocusable(true);
                vscVar3.Y.setFocusableInTouchMode(true);
                vscVar3.E = new nt5(activity);
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(user);
                nt5 nt5Var = vscVar3.E;
                int i7 = vscVar3.a;
                nt5Var.b.n(vs5.m(i7, 0, user), null, zc0Var, user);
                vscVar3.E.setRoundRadius(am.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                vscVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                vscVar3.F.setText(ay3.m(px2.m(0, user.first_name, user.last_name), vscVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                vscVar3.F.setMaxLines(2);
                vscVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                vscVar3.F.setTextColor(-1);
                vscVar3.F.setGravity(1);
                vscVar3.F.setImportantForAccessibility(2);
                vscVar3.Y.addView(vscVar3.F, b1f.t(-2, -2, 1, 8, 0, 8, 6));
                ?? frameLayout2 = new FrameLayout(activity);
                frameLayout2.a = new TextView[2];
                int i8 = 0;
                for (int i9 = 2; i8 < i9; i9 = 2) {
                    frameLayout2.a[i8] = new TextView(activity);
                    frameLayout2.a[i8].setTextSize(1, 15.0f);
                    frameLayout2.a[i8].setTextColor(-1);
                    frameLayout2.a[i8].setGravity(1);
                    frameLayout2.addView(frameLayout2.a[i8]);
                    i8++;
                }
                FrameLayout frameLayout3 = new FrameLayout(activity);
                frameLayout2.c = frameLayout3;
                wv8 wv8Var = new wv8(frameLayout2, activity, rrcVar);
                wv8Var.setTextSize(1, 15.0f);
                wv8Var.setTextColor(-1);
                wv8Var.setGravity(1);
                wv8Var.setPadding(am.M(12.0f), am.M(2.0f), am.M(12.0f), am.M(2.0f));
                wv8Var.setText(jh6.M0(2131742788, null));
                frameLayout3.addView(wv8Var, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, b1f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, b1f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131742824, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new asc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                quc qucVar = new quc(activity);
                frameLayout2.d = qucVar;
                frameLayout2.addView(qucVar, b1f.c(-2.0f, -1));
                vscVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = qpc.a;
                frameLayout2.setImportantForAccessibility(4);
                vscVar3.Y.addView(vscVar3.G, b1f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    usc uscVar = new usc(activity);
                    vscVar3.H = uscVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            uscVar.setVisibility(8);
                            vscVar3.Y.addView(vscVar3.H, b1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                        } else {
                            size = 0;
                        }
                    } else {
                        size = groupParticipants.size();
                    }
                    int max = Math.max(i10, size);
                    if (groupParticipants == null) {
                        size2 = 0;
                    } else {
                        size2 = groupParticipants.size();
                    }
                    int min = Math.min(3, size2);
                    qd0 qd0Var = uscVar.b;
                    qd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        qd0Var.j(i11, i7, li7.s1(i7).b2(fi3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    qd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && fi3.n(groupParticipants.get(0).peer) == j2))) {
                        uscVar.setVisibility(8);
                    } else {
                        uscVar.c = new ysb(jh6.H(',', "Participants", max), 14.0f, am.o());
                        uscVar.setVisibility(0);
                        uscVar.invalidate();
                    }
                    vscVar3.Y.addView(vscVar3.H, b1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                vscVar3.Y.setClipChildren(false);
                vscVar3.Y.setClipToPadding(false);
                vscVar3.Y.setPadding(0, 0, 0, am.M(15.0f));
                vscVar3.V = new b64(activity);
                vscVar3.R = new sp0(activity, rrcVar);
                vscVar3.V.setAlpha(0.0f);
                vscVar3.R.setVisibility(8);
                qscVar.addView(vscVar3.E, b1f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.Y, b1f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.P, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.S, b1f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.O, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.V, b1f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                qscVar.addView(vscVar3.R, b1f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                vscVar3.j0 = new src(activity);
                vscVar3.e = new nvc(activity, rrcVar);
                vscVar3.f = new nvc(activity, rrcVar);
                vscVar3.h = new nvc(activity, rrcVar);
                vscVar3.n = new suc(activity, 52.0f);
                vscVar3.e.setTranslationY(am.M(100.0f));
                vscVar3.e.setScaleX(0.0f);
                vscVar3.e.setScaleY(0.0f);
                vscVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vscVar3.f.setTranslationY(am.M(100.0f));
                vscVar3.f.setScaleX(0.0f);
                vscVar3.f.setScaleY(0.0f);
                vscVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vscVar3.h.setTranslationY(am.M(100.0f));
                vscVar3.h.setScaleX(0.0f);
                vscVar3.h.setScaleY(0.0f);
                vscVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vscVar3.n.setTranslationY(am.M(100.0f));
                vscVar3.n.setScaleX(0.0f);
                vscVar3.n.setScaleY(0.0f);
                vscVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vscVar3.j0.addView(vscVar3.e);
                vscVar3.j0.addView(vscVar3.f);
                vscVar3.j0.addView(vscVar3.h);
                vscVar3.j0.addView(vscVar3.n);
                o4 o4Var = new o4(activity);
                vscVar3.f0 = o4Var;
                o4Var.setListener(new tsc(vscVar3));
                vscVar3.f0.setScaleX(1.15f);
                vscVar3.f0.setScaleY(1.15f);
                qscVar.addView(vscVar3.j0, b1f.e(-1, -2, 80));
                if (am.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                qscVar.addView(vscVar3.f0, b1f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                vscVar3.J = imageView;
                imageView.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
                vscVar3.J.setImageResource(2131232055);
                vscVar3.J.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                qscVar.addView(vscVar3.J, b1f.e(56, 56, 53));
                n7f.a(vscVar3.J);
                ImageView imageView2 = new ImageView(activity);
                vscVar3.I = imageView2;
                imageView2.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
                vscVar3.I.setImageResource(2131232090);
                vscVar3.I.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                vscVar3.I.setContentDescription(jh6.M0(2131753742, null));
                qscVar.addView(vscVar3.I, b1f.e(56, 56, 51));
                n7f.a(vscVar3.I);
                m51 m51Var = new m51(activity, (byte) 5);
                vscVar3.L = m51Var;
                m51Var.setContentDescription(jh6.M0(2131742810, null));
                vscVar3.L.setBackground(jwb.f0(vo2.o(-1, 76), 1, -1));
                vscVar3.L.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
                qscVar.addView(vscVar3.L, b1f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                vscVar3.L.setAlpha(0.0f);
                vscVar3.L.setOnClickListener(new hsc(vscVar3, (byte) 5));
                vscVar3.I.setOnClickListener(new hsc(vscVar3, (byte) 6));
                vscVar3.J.setOnClickListener(new tib(vscVar3, activity, (byte) 17));
                if (vscVar3.u0.b) {
                    vscVar3.I.setVisibility(8);
                    vscVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = rrcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(am.M(14.0f));
                vscVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                vscVar3.M0.setOnViewsUpdated(new gsc(vscVar3, (byte) 5));
                qscVar.addView(vscVar3.M0, b1f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                fvc fvcVar = new fvc(activity, 3, rrcVar, true);
                fvcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                fvcVar.L = alignment;
                fvcVar.d = -1L;
                fvcVar.r0 = new gsc(vscVar3, (byte) 6);
                fvcVar.U = true;
                fvcVar.h = am.M(320.0f);
                fvcVar.e = true;
                fvcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                fvcVar.r(8.0f);
                vscVar3.N0 = fvcVar;
                fvcVar.u(jh6.M0(2131743826, null));
                qscVar.addView(vscVar3.N0, b1f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                fvc fvcVar2 = new fvc(activity, 1, rrcVar, false);
                fvcVar2.q(true);
                fvcVar2.L = alignment;
                fvcVar2.d = 4000L;
                fvcVar2.U = true;
                fvcVar2.h = am.M(320.0f);
                fvcVar2.e = true;
                fvcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                fvcVar2.r(8.0f);
                vscVar3.O0 = fvcVar2;
                fvcVar2.u(jh6.M0(2131742873, null));
                qscVar.addView(vscVar3.O0, b1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                vscVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!vscVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vscVar3.U0 = z3;
                    }
                    vscVar3.f();
                }
                oscVar2.addView(qscVar);
                if (z) {
                    vscVar3.F0 = 0.0f;
                    vscVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        vscVar3.d0.setStub(mtc.d().s);
                        vscVar3.e0.setStub(mtc.d().r);
                    }
                    vscVar3.u0.setAlpha(0.0f);
                    vscVar3.y();
                    vscVar3.E0 = true;
                    mtc.T = true;
                    if (mtc.V == null) {
                        vscVar3.L0.d();
                        am.g3(new gsc(vscVar3, (byte) 11), 32L);
                    } else {
                        mtc.U.getClass();
                        throw null;
                    }
                } else {
                    vscVar3.F0 = 1.0f;
                    vscVar3.x();
                }
                ntc.c();
            }
        }
    }

    public final ValueAnimator a(boolean z) {
        char c;
        float measuredWidth;
        final float measuredHeight;
        final float f;
        final boolean z2;
        final float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        boolean z3;
        this.Z.animate().cancel();
        float f9 = mtc.d().d.x + mtc.d().F;
        float f10 = mtc.d().d.y + mtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        mtc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        dsc dscVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = dscVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = kq1.h(mtc.d().f, 0.25f, 0.4f, (mtc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - am.M(4.0f);
                f8 = kq1.h(mtc.d().h, 0.25f, 0.4f, (mtc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - am.M(4.0f);
                z3 = true;
            } else {
                c = 0;
                f7 = 0.0f;
                measuredWidth = 1.0f;
                f8 = 1.0f;
                z3 = false;
            }
            float f12 = f7;
            measuredHeight = f8;
            z2 = z3;
            f = f12;
        } else {
            c = 0;
            measuredWidth = f9 - ((dscVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = am.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (am.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            mtc.U.getClass();
        } else {
            f11 = 1.0f;
        }
        if (z) {
            if (z2) {
                this.Z.setScaleX(f);
                this.Z.setScaleY(f);
                this.Z.setTranslationX(f13);
                this.Z.setTranslationY(measuredHeight);
                this.Z.setCornerRadius(M);
                this.Z.setAlpha(f11);
            }
            this.d0.setScaleX(0.25f);
            this.d0.setScaleY(0.25f);
            this.d0.setTranslationX(measuredWidth2);
            this.d0.setTranslationY(measuredHeight2);
            f3 = 0.25f;
            this.d0.setRoundCorners((am.M(6.0f) * 1.0f) / 0.25f);
        } else {
            f3 = 0.25f;
        }
        if (z) {
            f5 = 1.0f;
            f4 = 0.0f;
        } else {
            f4 = 1.0f;
            f5 = 0.0f;
        }
        float[] fArr = new float[2];
        fArr[c] = f5;
        fArr[1] = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
        if (z) {
            f6 = 0.0f;
        } else {
            f6 = 1.0f;
        }
        this.F0 = f6;
        x();
        final float f14 = f3;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f15 = 1.0f - floatValue;
                vsc vscVar = vsc.this;
                vscVar.F0 = f15;
                vscVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    vscVar.Z.setScaleX(f16);
                    vscVar.Z.setScaleY(f16);
                    vscVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    vscVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    vscVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    vscVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                vscVar.d0.setScaleX(f17);
                vscVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                vscVar.d0.setTranslationX(f19);
                vscVar.d0.setTranslationY(f20);
                vscVar.d0.setRoundCorners(((am.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!vscVar.Z.Q) {
                    vscVar.e0.d(false, floatValue);
                }
                vscVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ru7.e().n(this, ru7.T4);
        ru7.f(this.a).n(this, ru7.R4);
        ru7.e().n(this, ru7.n4);
        ru7.e().n(this, ru7.F2);
        ru7.e().n(this, ru7.L5);
        yjc yjcVar = this.N;
        if (yjcVar != null) {
            yjcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            bvc bvcVar = this.x;
            if (bvcVar.L && z != bvcVar.F) {
                bvcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                bvcVar.c = ofFloat;
                ofFloat.addUpdateListener(new avc(bvcVar, (byte) 1));
                bvcVar.c.setInterpolator(r63.f);
                bvcVar.c.setDuration(200L);
                bvcVar.c.start();
            }
            if (z) {
                int i = uma.a1;
                if (i < 2) {
                    uma.a1 = i + 2;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", uma.a1);
                    edit.apply();
                }
                this.O0.f(true);
                am.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(am.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(r63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(r63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(am.M(140.0f));
                r63 r63Var = r63.f;
                zr8.t(translationY, r63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-am.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new lsc(this, (byte) 3)).setInterpolator(r63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(r63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                r63 r63Var2 = r63.f;
                duration.setInterpolator(r63Var2).setListener(new ri4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(r63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-am.M(120.0f)).setListener(new lsc(this, (byte) 4)).setDuration(250L).setInterpolator(r63Var2).start();
            }
            this.q0 = this.p0;
            y();
        }
    }

    public final void d() {
        this.u0.b();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ru7.n4) {
            v(true);
        } else if (i == ru7.F2) {
            this.u0.b();
        } else if (i == ru7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ru7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        vsc vscVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            vscVar = this;
            ofFloat.addUpdateListener(new kw4(vscVar, this.f1, this.Y0, this.Z0, (byte) 2));
            vscVar.i1.addListener(new lsc(vscVar, (byte) 0));
            vscVar.i1.setDuration(350L);
            vscVar.i1.setInterpolator(r63.f);
            vscVar.i1.start();
        } else {
            vscVar = this;
        }
        vscVar.h1 = false;
        vscVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new msc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new nsc(this), EglBase.CONFIG_PLAIN, new wsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            psc pscVar = this.o0;
            if (pscVar != null) {
                pscVar.a(false, false);
            } else if (this.m0 && this.n0 && this.H0) {
                this.H0 = false;
                this.Z.setRelativePosition(this.a0);
                this.b0 = false;
                this.q0 = this.p0;
                y();
            } else if (this.C0) {
                c(false);
            } else if (this.S.getVisibility() == 8) {
                if (this.D0 && VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isConverting()) {
                    if (!this.G0 && m1 != null) {
                        this.G0 = true;
                        if (VoIPService.getSharedInstance() != null) {
                            int measuredHeight = m1.u0.getMeasuredHeight();
                            vsc vscVar = m1;
                            mtc.f(vscVar.b, vscVar.a, vscVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                mtc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (mtc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            r63 r63Var = r63.f;
                            duration.setInterpolator(r63Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(r63Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(r63Var).start();
                            mtc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new lsc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(r63Var);
                            a.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.u0.b();
            }
        }
    }

    public final void i(Runnable runnable) {
        if (this.f.getVisibility() == 0) {
            this.f0.getLocationOnScreen(new int[2]);
            o4 o4Var = this.f0;
            ValueAnimator valueAnimator = o4Var.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                o4Var.c0 = null;
                o4Var.V.stop();
            }
            runnable.run();
            return;
        }
        this.n.animate().cancel();
        this.e.animate().cancel();
        this.h.animate().cancel();
        this.f.animate().cancel();
        this.f0.getLocationOnScreen(new int[2]);
        o4 o4Var2 = this.f0;
        ValueAnimator valueAnimator2 = o4Var2.c0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            o4Var2.c0 = null;
            o4Var2.V.stop();
        }
        this.n.c(2131230921, -1, -1041108, 1.0f, true, jh6.M0(2131742982, null), false, false);
        this.e.d(5, false, false);
        this.h.d(1, false, false);
        this.f.d(3, true, false);
        this.n.setVisibility(0);
        this.e.setVisibility(0);
        this.h.setVisibility(0);
        this.f.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.e.setAlpha(0.0f);
        this.h.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f0.getLayoutParams();
        final int marginEnd = marginLayoutParams.getMarginEnd();
        final int M = am.M(24.0f);
        final int M2 = am.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                vsc vscVar = vsc.this;
                vscVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                vscVar.f0.requestLayout();
            }
        });
        o4 o4Var3 = this.f0;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(o4Var3, View.SCALE_X, o4Var3.getScaleX(), 1.0f, 1.0f, 1.0f);
        o4 o4Var4 = this.f0;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(o4Var4, View.SCALE_Y, o4Var4.getScaleY(), 1.0f, 1.0f, 1.0f);
        o4 o4Var5 = this.f0;
        animatorSet.playTogether(ofFloat, ofFloat2, ofFloat3, ObjectAnimator.ofFloat(o4Var5, View.ALPHA, o4Var5.getAlpha(), this.f0.getAlpha(), 0.0f, 0.0f));
        animatorSet.setDuration(400L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new hj8(this, runnable, (byte) 23));
        animatorSet.start();
        am.g3(new gsc(this, (byte) 7), 133L);
    }

    public final void j(nvc nvcVar, VoIPService voIPService) {
        if (!this.n0) {
            nvcVar.d(2, false, false);
            nvcVar.setOnBtnClickedListener(null);
            nvcVar.setEnabled(false);
            return;
        }
        nvcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            nvcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            nvcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        nvcVar.setOnBtnClickedListener(new zb8(this, voIPService, nvcVar, (byte) 19));
    }

    public final void k(nvc nvcVar, VoIPService voIPService, boolean z) {
        nvcVar.d(1, voIPService.isMicMute(), false);
        dsc dscVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = dscVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            dscVar.L = f;
            dscVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = dscVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            dscVar.g0 = ofFloat;
            ofFloat.addUpdateListener(dscVar.h0);
            dscVar.g0.setDuration(150L);
            dscVar.g0.start();
        }
        nvcVar.setOnBtnClickedListener(new fsc(this, (byte) 4));
    }

    public final void l(final nvc nvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            nvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            nvcVar.d(5, true, false);
        } else {
            nvcVar.d(5, false, false);
            i = 1;
        }
        nvcVar.setEnabled(true);
        nvcVar.setOnBtnClickedListener(new lvc() {
            @Override
            public final void c(mvc mvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    vsc vscVar = vsc.this;
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vscVar.b, false, Integer.valueOf(i));
                    vscVar.l(nvcVar, voIPService);
                }
            }
        });
    }

    public final void m(nvc nvcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    nvcVar.d(3, false, z);
                } else {
                    nvcVar.d(3, false, z);
                }
            } else {
                nvcVar.d(3, true, z);
            }
            nvcVar.setOnBtnClickedListener(new fsc(this, (byte) 5));
            nvcVar.setEnabled(true);
            return;
        }
        nvcVar.d(3, true, false);
        nvcVar.setOnClickListener(null);
        nvcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        nt5 nt5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (nt5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        nt5 nt5Var2 = this.E;
                        if (z2) {
                            nt5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                        } else {
                            nt5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-am.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(r63.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(am.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (nt5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(r63.f).setListener(new lsc(this, (byte) 8)).start();
            }
        } else {
            nt5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            nt5 nt5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            nt5Var3.setVisibility(i);
        }
        nt5 nt5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        nt5Var4.setTag(num);
    }

    @Override
    public final void onAudioSettingsChanged() {
        u(true);
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        this.q0 = this.p0;
        y();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        this.q0 = this.p0;
        if (i2 == 2 && !this.U0) {
            this.U0 = true;
        }
        ntc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        evc evcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (evcVar = this.w) != null) {
            int i2 = evcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                am.g3(new okc(this, i, (byte) 2), 400L);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        int i2 = this.p0;
        if (i2 != i) {
            this.q0 = i2;
            this.p0 = i;
            if (this.u0 != null) {
                y();
            }
        }
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
        this.q0 = this.p0;
        if (z && !this.U0) {
            this.U0 = true;
        }
        y();
    }

    public final void p(CharSequence charSequence) {
        TextView textView;
        if (this.b.isFinishing()) {
            return;
        }
        ce ceVar = new ce(0, null, this.b);
        boolean[] zArr = new boolean[3];
        ceVar.S = jh6.M0(2131742979, null);
        ceVar.U = charSequence;
        ceVar.m0 = jh6.M0(2131747489, null);
        ceVar.n0 = null;
        ceVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) ceVar.d(-(i + 1))) != null) {
                hxb.X(textView, jwb.q7, ceVar.j1);
            }
        }
        ceVar.setCanceledOnTouchOutside(true);
        ceVar.setOnDismissListener(new uh8(this, (byte) 15));
    }

    public final void q(int i, boolean z) {
        boolean z2;
        boolean z3;
        AnimatorSet animatorSet;
        if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
            this.Z.setUiVisible(this.x0);
        }
        if (!z && (animatorSet = this.A0) != null) {
            animatorSet.removeAllListeners();
            this.A0.cancel();
        }
        dsc dscVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (dscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    dsc dscVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(dscVar2, View.ALPHA, dscVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        dsc dscVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(dscVar3, View.SCALE_X, dscVar3.getScaleX(), 0.7f);
                        dsc dscVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(dscVar4, View.SCALE_Y, dscVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new lsc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(r63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                dscVar.setVisibility(8);
            }
        } else {
            if (dscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            dsc dscVar5 = this.Z;
            if (z) {
                if (dscVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
                    if (this.Z.getVisibility() == 8) {
                        this.Z.setAlpha(0.0f);
                        this.Z.setScaleX(0.7f);
                        this.Z.setScaleY(0.7f);
                        this.Z.setVisibility(0);
                    }
                    AnimatorSet animatorSet4 = this.A0;
                    if (animatorSet4 != null) {
                        animatorSet4.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(this.Z, View.ALPHA, 0.0f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_X, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.Z, View.SCALE_Y, 0.7f, 1.0f));
                    this.A0 = animatorSet5;
                    animatorSet5.setDuration(150L).start();
                }
            } else {
                dscVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                dsc dscVar6 = this.Z;
                if (dscVar6.E < 0.0f) {
                    dscVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            dsc dscVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            dscVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            gsc gscVar = this.S0;
            am.r(gscVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                am.g3(gscVar, 3000L);
                this.R0 = true;
            }
        }
    }

    public final void t() {
        String M0;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (this.w0.isTouchExplorationEnabled()) {
                if (!this.n0) {
                    M0 = jh6.M0(2131754727, null);
                } else {
                    M0 = jh6.M0(2131754728, null);
                }
                this.s.announceForAccessibility(M0);
            }
            if (!this.n0) {
                if (this.o0 == null) {
                    sharedInstance.createCaptureDevice(false);
                    if (!sharedInstance.isFrontFaceCamera()) {
                        sharedInstance.switchCamera();
                    }
                    this.u0.setLockOnScreen(true);
                    int[] iArr = new int[2];
                    this.f.getLocationOnScreen(iArr);
                    psc pscVar = new psc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = pscVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        pscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
                    }
                    this.s.addView(this.o0);
                    return;
                }
                return;
            }
            this.e0.c();
            sharedInstance.setVideoState(false, 0);
            sharedInstance.clearCamera();
            this.q0 = this.p0;
            y();
        }
    }

    public final void u(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z) {
                TransitionSet transitionSet = new TransitionSet();
                Transition duration = new j7((byte) 4).setDuration(250L);
                r63 r63Var = r63.f;
                transitionSet.addTransition(duration.setInterpolator(r63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(r63Var));
                transitionSet.excludeChildren(suc.class, true);
                transitionSet.excludeChildren(nvc.class, true);
                TransitionManager.beginDelayedTransition(this.j0, transitionSet);
            }
            int i = this.p0;
            if (i == 11) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                this.h.setVisibility(8);
                this.n.setVisibility(8);
                return;
            }
            int i2 = 0;
            if (i != 15 && i != 17) {
                if (m1 == null) {
                    return;
                }
                if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                    j(this.e, sharedInstance);
                    if (this.x0) {
                        this.L.setTag(1);
                        this.L.animate().alpha(1.0f).start();
                    }
                } else {
                    l(this.e, sharedInstance);
                    this.L.setTag(null);
                    this.L.animate().alpha(0.0f).start();
                }
                m(this.f, sharedInstance, false);
                k(this.h, sharedInstance, z);
                this.n.c(2131230921, -1, -1041108, 1.0f, true, jh6.M0(2131742982, null), false, z);
                this.n.setOnClickListener(new hsc(this, (byte) 0));
            } else {
                TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                if (phoneCall != null && phoneCall.video && i == 15) {
                    if (!sharedInstance.isScreencast() && (this.n0 || this.m0)) {
                        j(this.e, sharedInstance);
                        if (this.x0) {
                            this.L.animate().alpha(1.0f).start();
                        }
                    } else {
                        l(this.e, sharedInstance);
                        this.L.animate().alpha(0.0f).start();
                    }
                    m(this.f, sharedInstance, false);
                    k(this.h, sharedInstance, z);
                } else {
                    this.e.setVisibility(8);
                    this.f.setVisibility(8);
                    this.h.setVisibility(8);
                }
                this.n.setVisibility(8);
            }
            if (this.e.getVisibility() == 0) {
                this.e.f = 0;
                i2 = 16;
            }
            if (this.f.getVisibility() == 0) {
                this.f.f = i2;
                i2 += 16;
            }
            if (this.h.getVisibility() == 0) {
                this.h.f = i2;
                i2 += 16;
            }
            if (this.n.getVisibility() == 0) {
                this.n.G = i2;
            }
            w();
        }
    }

    public final void v(boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsc.v(boolean):void");
    }

    public final void w() {
        int i;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return;
        }
        if (sharedInstance.isBluetoothOn()) {
            i = 2131230919;
        } else if (VoipAudioManager.get().isSpeakerphoneOn()) {
            i = 2131230927;
        } else if (sharedInstance.isHeadsetPlugged()) {
            i = 2131230923;
        } else {
            i = 2131230924;
        }
        int i2 = this.K;
        m51 m51Var = this.L;
        if (i2 != i) {
            am.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(vo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(vo2.o(-16777216, (int) (127.5f * this.F0)));
        qsc qscVar = this.s;
        if (qscVar != null) {
            qscVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vsc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
