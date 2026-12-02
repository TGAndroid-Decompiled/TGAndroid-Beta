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
public final class qqc implements VoIPService.StateListener, as7 {
    public static qqc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public vr5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hsc G;
    public boolean G0;
    public pqc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public b51 L;
    public int M;
    public drc M0;
    public thc N;
    public atc N0;
    public lub O;
    public atc O0;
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
    public mqc Y;
    public float Y0;
    public xpc Z;
    public float Z0;
    public final int a;
    public xpc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public zsb c0;
    public float c1;
    public final TLRPC.User d;
    public ksc d0;
    public int d1;
    public htc e;
    public ksc e0;
    public int e1;
    public htc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public htc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public npc j0;
    public boolean j1;
    public ksc k1;
    public boolean l1;
    public boolean m0;
    public nqc n;
    public boolean n0;
    public kqc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public lqc s;
    public boolean s0;
    public float t0;
    public jqc u0;
    public int v0;
    public zsc w;
    public AccessibilityManager w0;
    public wsc x;
    public btc y;
    public boolean z0;
    public final mpc r = new mpc();
    public final af0[] W = new af0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final bo L0 = new bo((int[]) null);
    public final t2c Q0 = new t2c(this, (byte) 12);
    public final aqc S0 = new aqc(this, (byte) 12);
    public final aqc T0 = new aqc(this, (byte) 13);
    public float f1 = 1.0f;

    public qqc(int i) {
        this.a = i;
        this.c = zg7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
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
        es7.e().b(this, es7.R4);
        es7.f(i).b(this, es7.P4);
        es7.e().b(this, es7.l4);
        es7.e().b(this, es7.D2);
        es7.e().b(this, es7.J5);
    }

    public static void h(int[] iArr, int i) {
        qqc qqcVar = m1;
        if (qqcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    qqcVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    qqcVar.i(new hya((byte) 10));
                } else if (!qqcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    brc.h(qqcVar.b, new aqc(qqcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    qqcVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    qqcVar.t();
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
        qqc qqcVar = m1;
        if (qqcVar != null && qqcVar.u0.getParent() == null) {
            qqc qqcVar2 = m1;
            if (qqcVar2 != null) {
                qqcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                jqc jqcVar = m1.u0;
                if (jqcVar != null) {
                    jqcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (hrc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                qqc qqcVar3 = new qqc(i);
                qqcVar3.b = activity;
                m1 = qqcVar3;
                jqc jqcVar2 = new jqc(activity, !z, qqcVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                jqcVar2.setLockOnScreen(m1.J0);
                qqcVar3.u0 = jqcVar2;
                zpc zpcVar = new zpc(qqcVar3, (byte) 3);
                WeakHashMap weakHashMap = knc.a;
                cnc.i(jqcVar2, zpcVar);
                ((WindowManager) activity.getSystemService("window")).addView(jqcVar2, tsc.a());
                qqcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                qqcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                lqc lqcVar = new lqc(qqcVar3, activity);
                lqcVar.setClipToPadding(false);
                lqcVar.setClipChildren(false);
                lqcVar.setBackgroundColor(-16777216);
                qqcVar3.x();
                qqcVar3.s = lqcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mpc mpcVar = qqcVar3.r;
                qqcVar3.w = new zsc(activity, z2, mpcVar);
                ksc kscVar = new ksc(activity, false, true, false, false);
                qqcVar3.d0 = kscVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                kscVar.d.setScalingType(scalingType);
                qqcVar3.d0.d.setEnableHardwareScaler(true);
                qqcVar3.d0.d.setRotateTextureWithScreen(true);
                qqcVar3.d0.b0 = (byte) 1;
                lqcVar.addView(qqcVar3.w, tye.c(-1.0f, -1));
                TLRPC.User user = qqcVar3.d;
                wsc wscVar = new wsc(activity, user, mpcVar);
                qqcVar3.x = wscVar;
                lqcVar.addView(wscVar, tye.c(-1.0f, -1));
                ?? view = new View(activity);
                if (gc6.e(512)) {
                    int i3 = xtb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new pta(0);
                    }
                }
                qqcVar3.y = view;
                lqcVar.addView((View) view, tye.c(220.0f, -1));
                lqcVar.addView(qqcVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new ve0(orientation, new int[]{-14994098, -14328963}).f(if9.J0(1), new wvb(qqcVar3, (byte) 1), 0L);
                xpc xpcVar = new xpc(activity);
                qqcVar3.Z = xpcVar;
                xpcVar.setDelegate(new zpc(qqcVar3, (byte) 2));
                qqcVar3.Z.d(1.0f, 1.0f);
                qqcVar3.b0 = true;
                ksc kscVar2 = new ksc(activity, true, false);
                qqcVar3.e0 = kscVar2;
                kscVar2.d.setIsCamera(true);
                qqcVar3.e0.d.setUseCameraRotation(true);
                qqcVar3.Z.setOnTapListener(new bqc(qqcVar3, (byte) 1));
                qqcVar3.e0.d.setMirror(true);
                qqcVar3.Z.addView(qqcVar3.e0);
                xpc xpcVar2 = new xpc(activity);
                qqcVar3.a0 = xpcVar2;
                xpcVar2.T = true;
                xpcVar2.c(true, false);
                zsb zsbVar = new zsb(activity);
                qqcVar3.c0 = zsbVar;
                zsbVar.setEnableHardwareScaler(true);
                qqcVar3.c0.setIsCamera(false);
                qqcVar3.c0.setFpsReduction(30.0f);
                qqcVar3.c0.setScalingType(scalingType);
                qqcVar3.a0.addView(qqcVar3.c0, tye.e(-1, -2, 17));
                qqcVar3.a0.setOnTapListener(new bqc(qqcVar3, (byte) 2));
                qqcVar3.a0.setVisibility(8);
                lqcVar.addView(qqcVar3.Z, tye.c(-2.0f, -2));
                lqcVar.addView(qqcVar3.a0);
                View view2 = new View(activity);
                qqcVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, lo2.o(-16777216, 127)}));
                lqcVar.addView(qqcVar3.h0, tye.e(-1, 160, 80));
                View view3 = new View(activity);
                qqcVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{lo2.o(-16777216, 102), 0}));
                lqcVar.addView(qqcVar3.i0, tye.e(-1, 160, 48));
                lub lubVar = new lub((byte) 23, activity, qqcVar3);
                qqcVar3.O = lubVar;
                lubVar.setOrientation(0);
                qqcVar3.O.setPadding(0, 0, 0, ol.M(30.0f));
                qqcVar3.O.setClipToPadding(false);
                qqcVar3.O.setContentDescription(pf6.M0(2131742940, null));
                qqcVar3.O.setOnClickListener(new bqc(qqcVar3, (byte) 3));
                qqcVar3.Q = new t8(activity, mpcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                qqcVar3.P = frameLayout;
                frameLayout.addView(qqcVar3.Q, tye.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                qqcVar3.P.setVisibility(8);
                qqcVar3.P.setOnClickListener(new bqc(qqcVar3, (byte) 4));
                f7 f7Var = new f7(activity, mpcVar);
                qqcVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                qqcVar3.T = textView;
                textView.setText(pf6.M0(2131743129, null));
                qqcVar3.T.setTextSize(1, 15.0f);
                qqcVar3.T.setTypeface(ol.o());
                qqcVar3.T.setTextColor(-1);
                qqcVar3.T.setGravity(17);
                cy0 cy0Var = new cy0((byte) 9, activity, qqcVar3);
                qqcVar3.U = cy0Var;
                cy0Var.setTextSize(1, 15.0f);
                qqcVar3.U.setTextColor(-1);
                qqcVar3.U.setGravity(17);
                qqcVar3.U.setText(pf6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(mhc.k(user, true), qqcVar3.U.getPaint(), ol.M(300.0f), TextUtils.TruncateAt.END)));
                qqcVar3.S.setVisibility(8);
                qqcVar3.S.addView(qqcVar3.T);
                qqcVar3.S.addView(qqcVar3.U, tye.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                qqcVar3.S.setPadding(ol.M(18.0f), ol.M(80.0f), ol.M(18.0f), ol.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    af0 af0Var = new af0(activity);
                    af0[] af0VarArr = qqcVar3.W;
                    af0VarArr[i6] = af0Var;
                    af0VarArr[i6].getImageReceiver().S0 = true;
                    lub lubVar2 = qqcVar3.O;
                    af0 af0Var2 = af0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    lubVar2.addView(af0Var2, tye.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                mqc mqcVar = new mqc(qqcVar3, activity);
                qqcVar3.Y = mqcVar;
                mqcVar.setOrientation(1);
                qqcVar3.Y.setFocusable(true);
                qqcVar3.Y.setFocusableInTouchMode(true);
                qqcVar3.E = new vr5(activity);
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.q(user);
                vr5 vr5Var = qqcVar3.E;
                int i7 = qqcVar3.a;
                vr5Var.b.n(dr5.m(i7, 0, user), null, oc0Var, user);
                qqcVar3.E.setRoundRadius(ol.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                qqcVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                qqcVar3.F.setText(sx3.m(ix2.m(0, user.first_name, user.last_name), qqcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                qqcVar3.F.setMaxLines(2);
                qqcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                qqcVar3.F.setTextColor(-1);
                qqcVar3.F.setGravity(1);
                qqcVar3.F.setImportantForAccessibility(2);
                qqcVar3.Y.addView(qqcVar3.F, tye.t(-2, -2, 1, 8, 0, 8, 6));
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
                lt8 lt8Var = new lt8(frameLayout2, activity, mpcVar);
                lt8Var.setTextSize(1, 15.0f);
                lt8Var.setTextColor(-1);
                lt8Var.setGravity(1);
                lt8Var.setPadding(ol.M(12.0f), ol.M(2.0f), ol.M(12.0f), ol.M(2.0f));
                lt8Var.setText(pf6.M0(2131742855, null));
                frameLayout3.addView(lt8Var, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, tye.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, tye.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131742891, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new upc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                lsc lscVar = new lsc(activity);
                frameLayout2.d = lscVar;
                frameLayout2.addView(lscVar, tye.c(-2.0f, -1));
                qqcVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = knc.a;
                frameLayout2.setImportantForAccessibility(4);
                qqcVar3.Y.addView(qqcVar3.G, tye.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    pqc pqcVar = new pqc(activity);
                    qqcVar3.H = pqcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            pqcVar.setVisibility(8);
                            qqcVar3.Y.addView(qqcVar3.H, tye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    fd0 fd0Var = pqcVar.b;
                    fd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        fd0Var.j(i11, i7, zg7.s1(i7).b2(uh3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    fd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                        pqcVar.setVisibility(8);
                    } else {
                        pqcVar.c = new nqb(pf6.H(',', "Participants", max), 14.0f, ol.o());
                        pqcVar.setVisibility(0);
                        pqcVar.invalidate();
                    }
                    qqcVar3.Y.addView(qqcVar3.H, tye.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                qqcVar3.Y.setClipChildren(false);
                qqcVar3.Y.setClipToPadding(false);
                qqcVar3.Y.setPadding(0, 0, 0, ol.M(15.0f));
                qqcVar3.V = new u54(activity);
                qqcVar3.R = new gp0(activity, mpcVar);
                qqcVar3.V.setAlpha(0.0f);
                qqcVar3.R.setVisibility(8);
                lqcVar.addView(qqcVar3.E, tye.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.Y, tye.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.P, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.S, tye.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.O, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.V, tye.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                lqcVar.addView(qqcVar3.R, tye.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                qqcVar3.j0 = new npc(activity);
                qqcVar3.e = new htc(activity, mpcVar);
                qqcVar3.f = new htc(activity, mpcVar);
                qqcVar3.h = new htc(activity, mpcVar);
                qqcVar3.n = new nsc(activity, 52.0f);
                qqcVar3.e.setTranslationY(ol.M(100.0f));
                qqcVar3.e.setScaleX(0.0f);
                qqcVar3.e.setScaleY(0.0f);
                qqcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                qqcVar3.f.setTranslationY(ol.M(100.0f));
                qqcVar3.f.setScaleX(0.0f);
                qqcVar3.f.setScaleY(0.0f);
                qqcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                qqcVar3.h.setTranslationY(ol.M(100.0f));
                qqcVar3.h.setScaleX(0.0f);
                qqcVar3.h.setScaleY(0.0f);
                qqcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                qqcVar3.n.setTranslationY(ol.M(100.0f));
                qqcVar3.n.setScaleX(0.0f);
                qqcVar3.n.setScaleY(0.0f);
                qqcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                qqcVar3.j0.addView(qqcVar3.e);
                qqcVar3.j0.addView(qqcVar3.f);
                qqcVar3.j0.addView(qqcVar3.h);
                qqcVar3.j0.addView(qqcVar3.n);
                o4 o4Var = new o4(activity);
                qqcVar3.f0 = o4Var;
                o4Var.setListener(new oqc(qqcVar3));
                qqcVar3.f0.setScaleX(1.15f);
                qqcVar3.f0.setScaleY(1.15f);
                lqcVar.addView(qqcVar3.j0, tye.e(-1, -2, 80));
                if (ol.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                lqcVar.addView(qqcVar3.f0, tye.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                qqcVar3.J = imageView;
                imageView.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
                qqcVar3.J.setImageResource(2131232053);
                qqcVar3.J.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                lqcVar.addView(qqcVar3.J, tye.e(56, 56, 53));
                e5f.a(qqcVar3.J);
                ImageView imageView2 = new ImageView(activity);
                qqcVar3.I = imageView2;
                imageView2.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
                qqcVar3.I.setImageResource(2131232088);
                qqcVar3.I.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                qqcVar3.I.setContentDescription(pf6.M0(2131753741, null));
                lqcVar.addView(qqcVar3.I, tye.e(56, 56, 51));
                e5f.a(qqcVar3.I);
                b51 b51Var = new b51(activity, (byte) 5);
                qqcVar3.L = b51Var;
                b51Var.setContentDescription(pf6.M0(2131742877, null));
                qqcVar3.L.setBackground(xtb.f0(lo2.o(-1, 76), 1, -1));
                qqcVar3.L.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
                lqcVar.addView(qqcVar3.L, tye.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                qqcVar3.L.setAlpha(0.0f);
                qqcVar3.L.setOnClickListener(new bqc(qqcVar3, (byte) 5));
                qqcVar3.I.setOnClickListener(new bqc(qqcVar3, (byte) 6));
                qqcVar3.J.setOnClickListener(new aob(qqcVar3, activity, (byte) 15));
                if (qqcVar3.u0.b) {
                    qqcVar3.I.setVisibility(8);
                    qqcVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = mpcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(ol.M(14.0f));
                qqcVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                qqcVar3.M0.setOnViewsUpdated(new aqc(qqcVar3, (byte) 5));
                lqcVar.addView(qqcVar3.M0, tye.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                atc atcVar = new atc(activity, 3, mpcVar, true);
                atcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                atcVar.L = alignment;
                atcVar.d = -1L;
                atcVar.r0 = new aqc(qqcVar3, (byte) 6);
                atcVar.U = true;
                atcVar.h = ol.M(320.0f);
                atcVar.e = true;
                atcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                atcVar.r(8.0f);
                qqcVar3.N0 = atcVar;
                atcVar.u(pf6.M0(2131743893, null));
                lqcVar.addView(qqcVar3.N0, tye.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                atc atcVar2 = new atc(activity, 1, mpcVar, false);
                atcVar2.q(true);
                atcVar2.L = alignment;
                atcVar2.d = 4000L;
                atcVar2.U = true;
                atcVar2.h = ol.M(320.0f);
                atcVar2.e = true;
                atcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                atcVar2.r(8.0f);
                qqcVar3.O0 = atcVar2;
                atcVar2.u(pf6.M0(2131742940, null));
                lqcVar.addView(qqcVar3.O0, tye.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                qqcVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!qqcVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        qqcVar3.U0 = z3;
                    }
                    qqcVar3.f();
                }
                jqcVar2.addView(lqcVar);
                if (z) {
                    qqcVar3.F0 = 0.0f;
                    qqcVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        qqcVar3.d0.setStub(hrc.d().s);
                        qqcVar3.e0.setStub(hrc.d().r);
                    }
                    qqcVar3.u0.setAlpha(0.0f);
                    qqcVar3.y();
                    qqcVar3.E0 = true;
                    hrc.T = true;
                    if (hrc.V == null) {
                        qqcVar3.L0.d();
                        ol.e3(new aqc(qqcVar3, (byte) 11), 32L);
                    } else {
                        hrc.U.getClass();
                        throw null;
                    }
                } else {
                    qqcVar3.F0 = 1.0f;
                    qqcVar3.x();
                }
                irc.c();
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
        float f9 = hrc.d().d.x + hrc.d().F;
        float f10 = hrc.d().d.y + hrc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        hrc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        xpc xpcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = xpcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.v(hrc.d().f, 0.25f, 0.4f, (hrc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - ol.M(4.0f);
                f8 = cq1.v(hrc.d().h, 0.25f, 0.4f, (hrc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - ol.M(4.0f);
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
            measuredWidth = f9 - ((xpcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            hrc.U.getClass();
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
                qqc qqcVar = qqc.this;
                qqcVar.F0 = f15;
                qqcVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    qqcVar.Z.setScaleX(f16);
                    qqcVar.Z.setScaleY(f16);
                    qqcVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    qqcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    qqcVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    qqcVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                qqcVar.d0.setScaleX(f17);
                qqcVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                qqcVar.d0.setTranslationX(f19);
                qqcVar.d0.setTranslationY(f20);
                qqcVar.d0.setRoundCorners(((ol.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!qqcVar.Z.Q) {
                    qqcVar.e0.d(false, floatValue);
                }
                qqcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        es7.e().n(this, es7.R4);
        es7.f(this.a).n(this, es7.P4);
        es7.e().n(this, es7.l4);
        es7.e().n(this, es7.D2);
        es7.e().n(this, es7.J5);
        thc thcVar = this.N;
        if (thcVar != null) {
            thcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wsc wscVar = this.x;
            if (wscVar.L && z != wscVar.F) {
                wscVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wscVar.c = ofFloat;
                ofFloat.addUpdateListener(new vsc(wscVar, (byte) 1));
                wscVar.c.setInterpolator(j63.f);
                wscVar.c.setDuration(200L);
                wscVar.c.start();
            }
            if (z) {
                int i = mka.a1;
                if (i < 2) {
                    mka.a1 = i + 2;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", mka.a1);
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
                op8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-ol.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new fqc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new ai4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-ol.M(120.0f)).setListener(new fqc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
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
        if (i == es7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == es7.l4) {
            v(true);
        } else if (i == es7.D2) {
            this.u0.b();
        } else if (i == es7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == es7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        qqc qqcVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            qqcVar = this;
            ofFloat.addUpdateListener(new tv4(qqcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            qqcVar.i1.addListener(new fqc(qqcVar, (byte) 0));
            qqcVar.i1.setDuration(350L);
            qqcVar.i1.setInterpolator(j63.f);
            qqcVar.i1.start();
        } else {
            qqcVar = this;
        }
        qqcVar.h1 = false;
        qqcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new gqc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hqc(this), EglBase.CONFIG_PLAIN, new rqc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            kqc kqcVar = this.o0;
            if (kqcVar != null) {
                kqcVar.a(false, false);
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
                            qqc qqcVar = m1;
                            hrc.f(qqcVar.b, qqcVar.a, qqcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                hrc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (hrc.d() != null) {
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
                            hrc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new fqc(this, (byte) 1));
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, pf6.M0(2131743049, null), false, false);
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
                qqc qqcVar = qqc.this;
                qqcVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                qqcVar.f0.requestLayout();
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
        animatorSet.addListener(new aj8(this, runnable, (byte) 22));
        animatorSet.start();
        ol.e3(new aqc(this, (byte) 7), 133L);
    }

    public final void j(htc htcVar, VoIPService voIPService) {
        if (!this.n0) {
            htcVar.d(2, false, false);
            htcVar.setOnBtnClickedListener(null);
            htcVar.setEnabled(false);
            return;
        }
        htcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            htcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            htcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        htcVar.setOnBtnClickedListener(new o98(this, voIPService, htcVar, (byte) 19));
    }

    public final void k(htc htcVar, VoIPService voIPService, boolean z) {
        htcVar.d(1, voIPService.isMicMute(), false);
        xpc xpcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = xpcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            xpcVar.L = f;
            xpcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = xpcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            xpcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(xpcVar.h0);
            xpcVar.g0.setDuration(150L);
            xpcVar.g0.start();
        }
        htcVar.setOnBtnClickedListener(new zpc(this, (byte) 4));
    }

    public final void l(final htc htcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            htcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            htcVar.d(5, true, false);
        } else {
            htcVar.d(5, false, false);
            i = 1;
        }
        htcVar.setEnabled(true);
        htcVar.setOnBtnClickedListener(new ftc() {
            @Override
            public final void c(gtc gtcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    qqc qqcVar = qqc.this;
                    ol.r(qqcVar.S0);
                    qqcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(qqcVar.b, false, Integer.valueOf(i));
                    qqcVar.l(htcVar, voIPService);
                }
            }
        });
    }

    public final void m(htc htcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    htcVar.d(3, false, z);
                } else {
                    htcVar.d(3, false, z);
                }
            } else {
                htcVar.d(3, true, z);
            }
            htcVar.setOnBtnClickedListener(new zpc(this, (byte) 5));
            htcVar.setEnabled(true);
            return;
        }
        htcVar.d(3, true, false);
        htcVar.setOnClickListener(null);
        htcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        vr5 vr5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (vr5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        vr5 vr5Var2 = this.E;
                        if (z2) {
                            vr5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        } else {
                            vr5Var2.setAlpha(0.0f);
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
            } else if (vr5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new fqc(this, (byte) 8)).start();
            }
        } else {
            vr5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            vr5 vr5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            vr5Var3.setVisibility(i);
        }
        vr5 vr5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        vr5Var4.setTag(num);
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
        irc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        zsc zscVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (zscVar = this.w) != null) {
            int i2 = zscVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                ol.e3(new ni7(this, i, (byte) 28), 400L);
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
        pdVar.S = pf6.M0(2131743046, null);
        pdVar.U = charSequence;
        pdVar.m0 = pf6.M0(2131747545, null);
        pdVar.n0 = null;
        pdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) pdVar.c(-(i + 1))) != null) {
                vub.X(textView, xtb.q7, pdVar.j1);
            }
        }
        pdVar.setCanceledOnTouchOutside(true);
        pdVar.setOnDismissListener(new jf8(this, (byte) 15));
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
        xpc xpcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (xpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    xpc xpcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(xpcVar2, View.ALPHA, xpcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        xpc xpcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(xpcVar3, View.SCALE_X, xpcVar3.getScaleX(), 0.7f);
                        xpc xpcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(xpcVar4, View.SCALE_Y, xpcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new fqc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(j63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                xpcVar.setVisibility(8);
            }
        } else {
            if (xpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            xpc xpcVar5 = this.Z;
            if (z) {
                if (xpcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                xpcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                xpc xpcVar6 = this.Z;
                if (xpcVar6.E < 0.0f) {
                    xpcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            xpc xpcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            xpcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            aqc aqcVar = this.S0;
            ol.r(aqcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                ol.e3(aqcVar, 3000L);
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
                    M0 = pf6.M0(2131754727, null);
                } else {
                    M0 = pf6.M0(2131754728, null);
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
                    kqc kqcVar = new kqc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = kqcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        kqcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                transitionSet.excludeChildren(nsc.class, true);
                transitionSet.excludeChildren(htc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, pf6.M0(2131743049, null), false, z);
                this.n.setOnClickListener(new bqc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqc.v(boolean):void");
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
        lqc lqcVar = this.s;
        if (lqcVar != null) {
            lqcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
