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
public final class pqc implements VoIPService.StateListener, zr7 {
    public static pqc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ur5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public gsc G;
    public boolean G0;
    public oqc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public b51 L;
    public int M;
    public crc M0;
    public shc N;
    public zsc N0;
    public kub O;
    public zsc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public gp0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public cy0 U;
    public boolean U0;
    public u54 V;
    public float V0;
    public float W0;
    public float X0;
    public lqc Y;
    public float Y0;
    public wpc Z;
    public float Z0;
    public final int a;
    public wpc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public ysb c0;
    public float c1;
    public final TLRPC.User d;
    public jsc d0;
    public int d1;
    public gtc e;
    public jsc e0;
    public int e1;
    public gtc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public gtc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public mpc j0;
    public boolean j1;
    public jsc k1;
    public boolean l1;
    public boolean m0;
    public mqc n;
    public boolean n0;
    public jqc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public kqc s;
    public boolean s0;
    public float t0;
    public iqc u0;
    public int v0;
    public ysc w;
    public AccessibilityManager w0;
    public vsc x;
    public atc y;
    public boolean z0;
    public final lpc r = new lpc();
    public final af0[] W = new af0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final bo L0 = new bo((int[]) null);
    public final s2c Q0 = new s2c(this, (byte) 12);
    public final zpc S0 = new zpc(this, (byte) 12);
    public final zpc T0 = new zpc(this, (byte) 13);
    public float f1 = 1.0f;

    public pqc(int i) {
        this.a = i;
        this.c = yg7.s1(i).X1(Long.valueOf(xgc.h(i).e()));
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
        ds7.e().b(this, ds7.R4);
        ds7.f(i).b(this, ds7.P4);
        ds7.e().b(this, ds7.l4);
        ds7.e().b(this, ds7.D2);
        ds7.e().b(this, ds7.J5);
    }

    public static void h(int[] iArr, int i) {
        pqc pqcVar = m1;
        if (pqcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    pqcVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    pqcVar.i(new gya((byte) 10));
                } else if (!pqcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    arc.h(pqcVar.b, new zpc(pqcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    pqcVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    pqcVar.t();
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
        pqc pqcVar = m1;
        if (pqcVar != null && pqcVar.u0.getParent() == null) {
            pqc pqcVar2 = m1;
            if (pqcVar2 != null) {
                pqcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                iqc iqcVar = m1.u0;
                if (iqcVar != null) {
                    iqcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (grc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                pqc pqcVar3 = new pqc(i);
                pqcVar3.b = activity;
                m1 = pqcVar3;
                iqc iqcVar2 = new iqc(activity, !z, pqcVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                iqcVar2.setLockOnScreen(m1.J0);
                pqcVar3.u0 = iqcVar2;
                ypc ypcVar = new ypc(pqcVar3, (byte) 3);
                WeakHashMap weakHashMap = jnc.a;
                bnc.i(iqcVar2, ypcVar);
                ((WindowManager) activity.getSystemService("window")).addView(iqcVar2, ssc.a());
                pqcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                pqcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                kqc kqcVar = new kqc(pqcVar3, activity);
                kqcVar.setClipToPadding(false);
                kqcVar.setClipChildren(false);
                kqcVar.setBackgroundColor(-16777216);
                pqcVar3.x();
                pqcVar3.s = kqcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                lpc lpcVar = pqcVar3.r;
                pqcVar3.w = new ysc(activity, z2, lpcVar);
                jsc jscVar = new jsc(activity, false, true, false, false);
                pqcVar3.d0 = jscVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                jscVar.d.setScalingType(scalingType);
                pqcVar3.d0.d.setEnableHardwareScaler(true);
                pqcVar3.d0.d.setRotateTextureWithScreen(true);
                pqcVar3.d0.b0 = (byte) 1;
                kqcVar.addView(pqcVar3.w, sye.c(-1.0f, -1));
                TLRPC.User user = pqcVar3.d;
                vsc vscVar = new vsc(activity, user, lpcVar);
                pqcVar3.x = vscVar;
                kqcVar.addView(vscVar, sye.c(-1.0f, -1));
                ?? view = new View(activity);
                if (fc6.e(512)) {
                    int i3 = wtb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new ota(0);
                    }
                }
                pqcVar3.y = view;
                kqcVar.addView((View) view, sye.c(220.0f, -1));
                kqcVar.addView(pqcVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new ve0(orientation, new int[]{-14994098, -14328963}).f(hf9.J0(1), new vvb(pqcVar3, (byte) 1), 0L);
                wpc wpcVar = new wpc(activity);
                pqcVar3.Z = wpcVar;
                wpcVar.setDelegate(new ypc(pqcVar3, (byte) 2));
                pqcVar3.Z.d(1.0f, 1.0f);
                pqcVar3.b0 = true;
                jsc jscVar2 = new jsc(activity, true, false);
                pqcVar3.e0 = jscVar2;
                jscVar2.d.setIsCamera(true);
                pqcVar3.e0.d.setUseCameraRotation(true);
                pqcVar3.Z.setOnTapListener(new aqc(pqcVar3, (byte) 1));
                pqcVar3.e0.d.setMirror(true);
                pqcVar3.Z.addView(pqcVar3.e0);
                wpc wpcVar2 = new wpc(activity);
                pqcVar3.a0 = wpcVar2;
                wpcVar2.T = true;
                wpcVar2.c(true, false);
                ysb ysbVar = new ysb(activity);
                pqcVar3.c0 = ysbVar;
                ysbVar.setEnableHardwareScaler(true);
                pqcVar3.c0.setIsCamera(false);
                pqcVar3.c0.setFpsReduction(30.0f);
                pqcVar3.c0.setScalingType(scalingType);
                pqcVar3.a0.addView(pqcVar3.c0, sye.e(-1, -2, 17));
                pqcVar3.a0.setOnTapListener(new aqc(pqcVar3, (byte) 2));
                pqcVar3.a0.setVisibility(8);
                kqcVar.addView(pqcVar3.Z, sye.c(-2.0f, -2));
                kqcVar.addView(pqcVar3.a0);
                View view2 = new View(activity);
                pqcVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, lo2.o(-16777216, 127)}));
                kqcVar.addView(pqcVar3.h0, sye.e(-1, 160, 80));
                View view3 = new View(activity);
                pqcVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{lo2.o(-16777216, 102), 0}));
                kqcVar.addView(pqcVar3.i0, sye.e(-1, 160, 48));
                kub kubVar = new kub((byte) 23, activity, pqcVar3);
                pqcVar3.O = kubVar;
                kubVar.setOrientation(0);
                pqcVar3.O.setPadding(0, 0, 0, ol.M(30.0f));
                pqcVar3.O.setClipToPadding(false);
                pqcVar3.O.setContentDescription(of6.M0(2131742940, null));
                pqcVar3.O.setOnClickListener(new aqc(pqcVar3, (byte) 3));
                pqcVar3.Q = new t8(activity, lpcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                pqcVar3.P = frameLayout;
                frameLayout.addView(pqcVar3.Q, sye.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                pqcVar3.P.setVisibility(8);
                pqcVar3.P.setOnClickListener(new aqc(pqcVar3, (byte) 4));
                f7 f7Var = new f7(activity, lpcVar);
                pqcVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                pqcVar3.T = textView;
                textView.setText(of6.M0(2131743129, null));
                pqcVar3.T.setTextSize(1, 15.0f);
                pqcVar3.T.setTypeface(ol.o());
                pqcVar3.T.setTextColor(-1);
                pqcVar3.T.setGravity(17);
                cy0 cy0Var = new cy0((byte) 9, activity, pqcVar3);
                pqcVar3.U = cy0Var;
                cy0Var.setTextSize(1, 15.0f);
                pqcVar3.U.setTextColor(-1);
                pqcVar3.U.setGravity(17);
                pqcVar3.U.setText(of6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(lhc.k(user, true), pqcVar3.U.getPaint(), ol.M(300.0f), TextUtils.TruncateAt.END)));
                pqcVar3.S.setVisibility(8);
                pqcVar3.S.addView(pqcVar3.T);
                pqcVar3.S.addView(pqcVar3.U, sye.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                pqcVar3.S.setPadding(ol.M(18.0f), ol.M(80.0f), ol.M(18.0f), ol.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    af0 af0Var = new af0(activity);
                    af0[] af0VarArr = pqcVar3.W;
                    af0VarArr[i6] = af0Var;
                    af0VarArr[i6].getImageReceiver().S0 = true;
                    kub kubVar2 = pqcVar3.O;
                    af0 af0Var2 = af0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    kubVar2.addView(af0Var2, sye.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                lqc lqcVar = new lqc(pqcVar3, activity);
                pqcVar3.Y = lqcVar;
                lqcVar.setOrientation(1);
                pqcVar3.Y.setFocusable(true);
                pqcVar3.Y.setFocusableInTouchMode(true);
                pqcVar3.E = new ur5(activity);
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(user);
                ur5 ur5Var = pqcVar3.E;
                int i7 = pqcVar3.a;
                ur5Var.b.n(cr5.m(i7, 0, user), null, oc0Var, user);
                pqcVar3.E.setRoundRadius(ol.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                pqcVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                pqcVar3.F.setText(sx3.m(ix2.m(0, user.first_name, user.last_name), pqcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                pqcVar3.F.setMaxLines(2);
                pqcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                pqcVar3.F.setTextColor(-1);
                pqcVar3.F.setGravity(1);
                pqcVar3.F.setImportantForAccessibility(2);
                pqcVar3.Y.addView(pqcVar3.F, sye.t(-2, -2, 1, 8, 0, 8, 6));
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
                kt8 kt8Var = new kt8(frameLayout2, activity, lpcVar);
                kt8Var.setTextSize(1, 15.0f);
                kt8Var.setTextColor(-1);
                kt8Var.setGravity(1);
                kt8Var.setPadding(ol.M(12.0f), ol.M(2.0f), ol.M(12.0f), ol.M(2.0f));
                kt8Var.setText(of6.M0(2131742855, null));
                frameLayout3.addView(kt8Var, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, sye.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, sye.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131742891, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new tpc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                ksc kscVar = new ksc(activity);
                frameLayout2.d = kscVar;
                frameLayout2.addView(kscVar, sye.c(-2.0f, -1));
                pqcVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = jnc.a;
                frameLayout2.setImportantForAccessibility(4);
                pqcVar3.Y.addView(pqcVar3.G, sye.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    oqc oqcVar = new oqc(activity);
                    pqcVar3.H = oqcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            oqcVar.setVisibility(8);
                            pqcVar3.Y.addView(pqcVar3.H, sye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    fd0 fd0Var = oqcVar.b;
                    fd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        fd0Var.j(i11, i7, yg7.s1(i7).b2(uh3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    fd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                        oqcVar.setVisibility(8);
                    } else {
                        oqcVar.c = new mqb(of6.H(',', "Participants", max), 14.0f, ol.o());
                        oqcVar.setVisibility(0);
                        oqcVar.invalidate();
                    }
                    pqcVar3.Y.addView(pqcVar3.H, sye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                pqcVar3.Y.setClipChildren(false);
                pqcVar3.Y.setClipToPadding(false);
                pqcVar3.Y.setPadding(0, 0, 0, ol.M(15.0f));
                pqcVar3.V = new u54(activity);
                pqcVar3.R = new gp0(activity, lpcVar);
                pqcVar3.V.setAlpha(0.0f);
                pqcVar3.R.setVisibility(8);
                kqcVar.addView(pqcVar3.E, sye.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.Y, sye.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.P, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.S, sye.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.O, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.V, sye.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                kqcVar.addView(pqcVar3.R, sye.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                pqcVar3.j0 = new mpc(activity);
                pqcVar3.e = new gtc(activity, lpcVar);
                pqcVar3.f = new gtc(activity, lpcVar);
                pqcVar3.h = new gtc(activity, lpcVar);
                pqcVar3.n = new msc(activity, 52.0f);
                pqcVar3.e.setTranslationY(ol.M(100.0f));
                pqcVar3.e.setScaleX(0.0f);
                pqcVar3.e.setScaleY(0.0f);
                pqcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pqcVar3.f.setTranslationY(ol.M(100.0f));
                pqcVar3.f.setScaleX(0.0f);
                pqcVar3.f.setScaleY(0.0f);
                pqcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pqcVar3.h.setTranslationY(ol.M(100.0f));
                pqcVar3.h.setScaleX(0.0f);
                pqcVar3.h.setScaleY(0.0f);
                pqcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pqcVar3.n.setTranslationY(ol.M(100.0f));
                pqcVar3.n.setScaleX(0.0f);
                pqcVar3.n.setScaleY(0.0f);
                pqcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                pqcVar3.j0.addView(pqcVar3.e);
                pqcVar3.j0.addView(pqcVar3.f);
                pqcVar3.j0.addView(pqcVar3.h);
                pqcVar3.j0.addView(pqcVar3.n);
                o4 o4Var = new o4(activity);
                pqcVar3.f0 = o4Var;
                o4Var.setListener(new nqc(pqcVar3));
                pqcVar3.f0.setScaleX(1.15f);
                pqcVar3.f0.setScaleY(1.15f);
                kqcVar.addView(pqcVar3.j0, sye.e(-1, -2, 80));
                if (ol.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                kqcVar.addView(pqcVar3.f0, sye.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                pqcVar3.J = imageView;
                imageView.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
                pqcVar3.J.setImageResource(2131232053);
                pqcVar3.J.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                kqcVar.addView(pqcVar3.J, sye.e(56, 56, 53));
                d5f.a(pqcVar3.J);
                ImageView imageView2 = new ImageView(activity);
                pqcVar3.I = imageView2;
                imageView2.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
                pqcVar3.I.setImageResource(2131232088);
                pqcVar3.I.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                pqcVar3.I.setContentDescription(of6.M0(2131753741, null));
                kqcVar.addView(pqcVar3.I, sye.e(56, 56, 51));
                d5f.a(pqcVar3.I);
                b51 b51Var = new b51(activity, (byte) 5);
                pqcVar3.L = b51Var;
                b51Var.setContentDescription(of6.M0(2131742877, null));
                pqcVar3.L.setBackground(wtb.f0(lo2.o(-1, 76), 1, -1));
                pqcVar3.L.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
                kqcVar.addView(pqcVar3.L, sye.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                pqcVar3.L.setAlpha(0.0f);
                pqcVar3.L.setOnClickListener(new aqc(pqcVar3, (byte) 5));
                pqcVar3.I.setOnClickListener(new aqc(pqcVar3, (byte) 6));
                pqcVar3.J.setOnClickListener(new znb(pqcVar3, activity, (byte) 15));
                if (pqcVar3.u0.b) {
                    pqcVar3.I.setVisibility(8);
                    pqcVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = lpcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(ol.M(14.0f));
                pqcVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                pqcVar3.M0.setOnViewsUpdated(new zpc(pqcVar3, (byte) 5));
                kqcVar.addView(pqcVar3.M0, sye.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                zsc zscVar = new zsc(activity, 3, lpcVar, true);
                zscVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                zscVar.L = alignment;
                zscVar.d = -1L;
                zscVar.r0 = new zpc(pqcVar3, (byte) 6);
                zscVar.U = true;
                zscVar.h = ol.M(320.0f);
                zscVar.e = true;
                zscVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                zscVar.r(8.0f);
                pqcVar3.N0 = zscVar;
                zscVar.u(of6.M0(2131743893, null));
                kqcVar.addView(pqcVar3.N0, sye.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                zsc zscVar2 = new zsc(activity, 1, lpcVar, false);
                zscVar2.q(true);
                zscVar2.L = alignment;
                zscVar2.d = 4000L;
                zscVar2.U = true;
                zscVar2.h = ol.M(320.0f);
                zscVar2.e = true;
                zscVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                zscVar2.r(8.0f);
                pqcVar3.O0 = zscVar2;
                zscVar2.u(of6.M0(2131742940, null));
                kqcVar.addView(pqcVar3.O0, sye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                pqcVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!pqcVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        pqcVar3.U0 = z3;
                    }
                    pqcVar3.f();
                }
                iqcVar2.addView(kqcVar);
                if (z) {
                    pqcVar3.F0 = 0.0f;
                    pqcVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        pqcVar3.d0.setStub(grc.d().s);
                        pqcVar3.e0.setStub(grc.d().r);
                    }
                    pqcVar3.u0.setAlpha(0.0f);
                    pqcVar3.y();
                    pqcVar3.E0 = true;
                    grc.T = true;
                    if (grc.V == null) {
                        pqcVar3.L0.d();
                        ol.e3(new zpc(pqcVar3, (byte) 11), 32L);
                    } else {
                        grc.U.getClass();
                        throw null;
                    }
                } else {
                    pqcVar3.F0 = 1.0f;
                    pqcVar3.x();
                }
                hrc.c();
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
        float f9 = grc.d().d.x + grc.d().F;
        float f10 = grc.d().d.y + grc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        grc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        wpc wpcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = wpcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.v(grc.d().f, 0.25f, 0.4f, (grc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - ol.M(4.0f);
                f8 = cq1.v(grc.d().h, 0.25f, 0.4f, (grc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - ol.M(4.0f);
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
            measuredWidth = f9 - ((wpcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = ol.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (ol.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            grc.U.getClass();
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
            this.d0.setRoundCorners((ol.M(6.0f) * 1.0f) / 0.25f);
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
                pqc pqcVar = pqc.this;
                pqcVar.F0 = f15;
                pqcVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    pqcVar.Z.setScaleX(f16);
                    pqcVar.Z.setScaleY(f16);
                    pqcVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    pqcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    pqcVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    pqcVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                pqcVar.d0.setScaleX(f17);
                pqcVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                pqcVar.d0.setTranslationX(f19);
                pqcVar.d0.setTranslationY(f20);
                pqcVar.d0.setRoundCorners(((ol.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!pqcVar.Z.Q) {
                    pqcVar.e0.d(false, floatValue);
                }
                pqcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ds7.e().n(this, ds7.R4);
        ds7.f(this.a).n(this, ds7.P4);
        ds7.e().n(this, ds7.l4);
        ds7.e().n(this, ds7.D2);
        ds7.e().n(this, ds7.J5);
        shc shcVar = this.N;
        if (shcVar != null) {
            shcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            vsc vscVar = this.x;
            if (vscVar.L && z != vscVar.F) {
                vscVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                vscVar.c = ofFloat;
                ofFloat.addUpdateListener(new usc(vscVar, (byte) 1));
                vscVar.c.setInterpolator(j63.f);
                vscVar.c.setDuration(200L);
                vscVar.c.start();
            }
            if (z) {
                int i = lka.a1;
                if (i < 2) {
                    lka.a1 = i + 2;
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", lka.a1);
                    edit.apply();
                }
                this.O0.f(true);
                ol.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(ol.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(j63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(ol.M(140.0f));
                j63 j63Var = j63.f;
                np8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ol.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new eqc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new zh4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new eqc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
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
        if (i == ds7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ds7.l4) {
            v(true);
        } else if (i == ds7.D2) {
            this.u0.b();
        } else if (i == ds7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ds7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        pqc pqcVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            pqcVar = this;
            ofFloat.addUpdateListener(new sv4(pqcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            pqcVar.i1.addListener(new eqc(pqcVar, (byte) 0));
            pqcVar.i1.setDuration(350L);
            pqcVar.i1.setInterpolator(j63.f);
            pqcVar.i1.start();
        } else {
            pqcVar = this;
        }
        pqcVar.h1 = false;
        pqcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fqc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gqc(this), EglBase.CONFIG_PLAIN, new qqc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            jqc jqcVar = this.o0;
            if (jqcVar != null) {
                jqcVar.a(false, false);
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
                            pqc pqcVar = m1;
                            grc.f(pqcVar.b, pqcVar.a, pqcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                grc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (grc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            j63 j63Var = j63.f;
                            duration.setInterpolator(j63Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(j63Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(j63Var).start();
                            grc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new eqc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(j63Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, of6.M0(2131743049, null), false, false);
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
        final int M = ol.M(24.0f);
        final int M2 = ol.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                pqc pqcVar = pqc.this;
                pqcVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                pqcVar.f0.requestLayout();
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
        animatorSet.addListener(new zi8(this, runnable, (byte) 22));
        animatorSet.start();
        ol.e3(new zpc(this, (byte) 7), 133L);
    }

    public final void j(gtc gtcVar, VoIPService voIPService) {
        if (!this.n0) {
            gtcVar.d(2, false, false);
            gtcVar.setOnBtnClickedListener(null);
            gtcVar.setEnabled(false);
            return;
        }
        gtcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            gtcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            gtcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        gtcVar.setOnBtnClickedListener(new n98(this, voIPService, gtcVar, (byte) 19));
    }

    public final void k(gtc gtcVar, VoIPService voIPService, boolean z) {
        gtcVar.d(1, voIPService.isMicMute(), false);
        wpc wpcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wpcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            wpcVar.L = f;
            wpcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = wpcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            wpcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wpcVar.h0);
            wpcVar.g0.setDuration(150L);
            wpcVar.g0.start();
        }
        gtcVar.setOnBtnClickedListener(new ypc(this, (byte) 4));
    }

    public final void l(final gtc gtcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            gtcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            gtcVar.d(5, true, false);
        } else {
            gtcVar.d(5, false, false);
            i = 1;
        }
        gtcVar.setEnabled(true);
        gtcVar.setOnBtnClickedListener(new etc() {
            @Override
            public final void c(ftc ftcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    pqc pqcVar = pqc.this;
                    ol.r(pqcVar.S0);
                    pqcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pqcVar.b, false, Integer.valueOf(i));
                    pqcVar.l(gtcVar, voIPService);
                }
            }
        });
    }

    public final void m(gtc gtcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    gtcVar.d(3, false, z);
                } else {
                    gtcVar.d(3, false, z);
                }
            } else {
                gtcVar.d(3, true, z);
            }
            gtcVar.setOnBtnClickedListener(new ypc(this, (byte) 5));
            gtcVar.setEnabled(true);
            return;
        }
        gtcVar.d(3, true, false);
        gtcVar.setOnClickListener(null);
        gtcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ur5 ur5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ur5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ur5 ur5Var2 = this.E;
                        if (z2) {
                            ur5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        } else {
                            ur5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-ol.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(ol.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ur5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new eqc(this, (byte) 8)).start();
            }
        } else {
            ur5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ur5 ur5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ur5Var3.setVisibility(i);
        }
        ur5 ur5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ur5Var4.setTag(num);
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
        hrc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        ysc yscVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (yscVar = this.w) != null) {
            int i2 = yscVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                ol.e3(new mi7(this, i, (byte) 28), 400L);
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
        pd pdVar = new pd(0, null, this.b);
        boolean[] zArr = new boolean[3];
        pdVar.S = of6.M0(2131743046, null);
        pdVar.U = charSequence;
        pdVar.m0 = of6.M0(2131747545, null);
        pdVar.n0 = null;
        pdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) pdVar.c(-(i + 1))) != null) {
                uub.X(textView, wtb.q7, pdVar.j1);
            }
        }
        pdVar.setCanceledOnTouchOutside(true);
        pdVar.setOnDismissListener(new if8(this, (byte) 15));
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
        wpc wpcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (wpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wpc wpcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wpcVar2, View.ALPHA, wpcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        wpc wpcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wpcVar3, View.SCALE_X, wpcVar3.getScaleX(), 0.7f);
                        wpc wpcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(wpcVar4, View.SCALE_Y, wpcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new eqc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(j63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                wpcVar.setVisibility(8);
            }
        } else {
            if (wpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            wpc wpcVar5 = this.Z;
            if (z) {
                if (wpcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                wpcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                wpc wpcVar6 = this.Z;
                if (wpcVar6.E < 0.0f) {
                    wpcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            wpc wpcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wpcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            zpc zpcVar = this.S0;
            ol.r(zpcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ol.e3(zpcVar, 3000L);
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
                    M0 = of6.M0(2131754727, null);
                } else {
                    M0 = of6.M0(2131754728, null);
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
                    jqc jqcVar = new jqc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = jqcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        jqcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new h7((byte) 4).setDuration(250L);
                j63 j63Var = j63.f;
                transitionSet.addTransition(duration.setInterpolator(j63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(j63Var));
                transitionSet.excludeChildren(msc.class, true);
                transitionSet.excludeChildren(gtc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, of6.M0(2131743049, null), false, z);
                this.n.setOnClickListener(new aqc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqc.v(boolean):void");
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
        b51 b51Var = this.L;
        if (i2 != i) {
            ol.M3(b51Var, i);
        } else {
            b51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(lo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(lo2.o(-16777216, (int) (127.5f * this.F0)));
        kqc kqcVar = this.s;
        if (kqcVar != null) {
            kqcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pqc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
