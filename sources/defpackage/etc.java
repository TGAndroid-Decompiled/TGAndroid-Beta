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
public final class etc implements VoIPService.StateListener, zu7 {
    public static etc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ot5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public vuc G;
    public boolean G0;
    public dtc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public rtc M0;
    public ikc N;
    public pvc N0;
    public bxb O;
    public pvc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public v8 Q;
    public rp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public d64 V;
    public float V0;
    public float W0;
    public float X0;
    public atc Y;
    public float Y0;
    public msc Z;
    public float Z0;
    public final int a;
    public msc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public pvb c0;
    public float c1;
    public final TLRPC.User d;
    public yuc d0;
    public int d1;
    public wvc e;
    public yuc e0;
    public int e1;
    public wvc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public wvc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public csc j0;
    public boolean j1;
    public yuc k1;
    public boolean l1;
    public boolean m0;
    public btc n;
    public boolean n0;
    public ysc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zsc s;
    public boolean s0;
    public float t0;
    public xsc u0;
    public int v0;
    public ovc w;
    public AccessibilityManager w0;
    public kvc x;
    public qvc y;
    public boolean z0;
    public final bsc r = new bsc();
    public final lf0[] W = new lf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final po L0 = new po((int[]) null);
    public final whb Q0 = new whb(this, (byte) 20);
    public final psc S0 = new psc(this, (byte) 12);
    public final psc T0 = new psc(this, (byte) 13);
    public float f1 = 1.0f;

    public etc(int i) {
        this.a = i;
        this.c = xi7.s1(i).X1(Long.valueOf(njc.h(i).e()));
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
        dv7.e().b(this, dv7.T4);
        dv7.f(i).b(this, dv7.R4);
        dv7.e().b(this, dv7.n4);
        dv7.e().b(this, dv7.F2);
        dv7.e().b(this, dv7.L5);
    }

    public static void h(int[] iArr, int i) {
        etc etcVar = m1;
        if (etcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    etcVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    etcVar.i(new mta((byte) 13));
                } else if (!etcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    ptc.h(etcVar.b, new psc(etcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    etcVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    etcVar.t();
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
        etc etcVar = m1;
        if (etcVar != null && etcVar.u0.getParent() == null) {
            etc etcVar2 = m1;
            if (etcVar2 != null) {
                etcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xsc xscVar = m1.u0;
                if (xscVar != null) {
                    xscVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (vtc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                etc etcVar3 = new etc(i);
                etcVar3.b = activity;
                m1 = etcVar3;
                xsc xscVar2 = new xsc(activity, !z, etcVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                xscVar2.setLockOnScreen(m1.J0);
                etcVar3.u0 = xscVar2;
                osc oscVar = new osc(etcVar3, (byte) 3);
                WeakHashMap weakHashMap = aqc.a;
                spc.i(xscVar2, oscVar);
                ((WindowManager) activity.getSystemService("window")).addView(xscVar2, hvc.a());
                etcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                etcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                zsc zscVar = new zsc(etcVar3, activity);
                zscVar.setClipToPadding(false);
                zscVar.setClipChildren(false);
                zscVar.setBackgroundColor(-16777216);
                etcVar3.x();
                etcVar3.s = zscVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bsc bscVar = etcVar3.r;
                etcVar3.w = new ovc(activity, z2, bscVar);
                yuc yucVar = new yuc(activity, false, true, false, false);
                etcVar3.d0 = yucVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                yucVar.d.setScalingType(scalingType);
                etcVar3.d0.d.setEnableHardwareScaler(true);
                etcVar3.d0.d.setRotateTextureWithScreen(true);
                etcVar3.d0.b0 = (byte) 1;
                zscVar.addView(etcVar3.w, k1f.c(-1.0f, -1));
                TLRPC.User user = etcVar3.d;
                kvc kvcVar = new kvc(activity, user, bscVar);
                etcVar3.x = kvcVar;
                zscVar.addView(kvcVar, k1f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (be6.e(512)) {
                    int i3 = nwb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new gwa(0);
                    }
                }
                etcVar3.y = view;
                zscVar.addView((View) view, k1f.c(220.0f, -1));
                zscVar.addView(etcVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new gf0(orientation, new int[]{-14994098, -14328963}).f(oo6.E0(1), new myb(etcVar3, (byte) 1), 0L);
                msc mscVar = new msc(activity);
                etcVar3.Z = mscVar;
                mscVar.setDelegate(new osc(etcVar3, (byte) 2));
                etcVar3.Z.d(1.0f, 1.0f);
                etcVar3.b0 = true;
                yuc yucVar2 = new yuc(activity, true, false);
                etcVar3.e0 = yucVar2;
                yucVar2.d.setIsCamera(true);
                etcVar3.e0.d.setUseCameraRotation(true);
                etcVar3.Z.setOnTapListener(new qsc(etcVar3, (byte) 1));
                etcVar3.e0.d.setMirror(true);
                etcVar3.Z.addView(etcVar3.e0);
                msc mscVar2 = new msc(activity);
                etcVar3.a0 = mscVar2;
                mscVar2.T = true;
                mscVar2.c(true, false);
                pvb pvbVar = new pvb(activity);
                etcVar3.c0 = pvbVar;
                pvbVar.setEnableHardwareScaler(true);
                etcVar3.c0.setIsCamera(false);
                etcVar3.c0.setFpsReduction(30.0f);
                etcVar3.c0.setScalingType(scalingType);
                etcVar3.a0.addView(etcVar3.c0, k1f.e(-1, -2, 17));
                etcVar3.a0.setOnTapListener(new qsc(etcVar3, (byte) 2));
                etcVar3.a0.setVisibility(8);
                zscVar.addView(etcVar3.Z, k1f.c(-2.0f, -2));
                zscVar.addView(etcVar3.a0);
                View view2 = new View(activity);
                etcVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, vo2.o(-16777216, 127)}));
                zscVar.addView(etcVar3.h0, k1f.e(-1, 160, 80));
                View view3 = new View(activity);
                etcVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{vo2.o(-16777216, 102), 0}));
                zscVar.addView(etcVar3.i0, k1f.e(-1, 160, 48));
                bxb bxbVar = new bxb((byte) 23, activity, etcVar3);
                etcVar3.O = bxbVar;
                bxbVar.setOrientation(0);
                etcVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
                etcVar3.O.setClipToPadding(false);
                etcVar3.O.setContentDescription(kh6.M0(2131742887, null));
                etcVar3.O.setOnClickListener(new qsc(etcVar3, (byte) 3));
                etcVar3.Q = new v8(activity, bscVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                etcVar3.P = frameLayout;
                frameLayout.addView(etcVar3.Q, k1f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                etcVar3.P.setVisibility(8);
                etcVar3.P.setOnClickListener(new qsc(etcVar3, (byte) 4));
                h7 h7Var = new h7(activity, bscVar);
                etcVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                etcVar3.T = textView;
                textView.setText(kh6.M0(2131743076, null));
                etcVar3.T.setTextSize(1, 15.0f);
                etcVar3.T.setTypeface(bm.o());
                etcVar3.T.setTextColor(-1);
                etcVar3.T.setGravity(17);
                ny0 ny0Var = new ny0((byte) 9, activity, etcVar3);
                etcVar3.U = ny0Var;
                ny0Var.setTextSize(1, 15.0f);
                etcVar3.U.setTextColor(-1);
                etcVar3.U.setGravity(17);
                etcVar3.U.setText(kh6.a0("CallEmojiKeyTooltip", null, 2131752601, TextUtils.ellipsize(bkc.k(user, true), etcVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
                etcVar3.S.setVisibility(8);
                etcVar3.S.addView(etcVar3.T);
                etcVar3.S.addView(etcVar3.U, k1f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                etcVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    lf0 lf0Var = new lf0(activity);
                    lf0[] lf0VarArr = etcVar3.W;
                    lf0VarArr[i6] = lf0Var;
                    lf0VarArr[i6].getImageReceiver().S0 = true;
                    bxb bxbVar2 = etcVar3.O;
                    lf0 lf0Var2 = lf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    bxbVar2.addView(lf0Var2, k1f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                atc atcVar = new atc(etcVar3, activity);
                etcVar3.Y = atcVar;
                atcVar.setOrientation(1);
                etcVar3.Y.setFocusable(true);
                etcVar3.Y.setFocusableInTouchMode(true);
                etcVar3.E = new ot5(activity);
                zc0 zc0Var = new zc0((iwb) null);
                zc0Var.q(user);
                ot5 ot5Var = etcVar3.E;
                int i7 = etcVar3.a;
                ot5Var.b.n(ws5.m(i7, 0, user), null, zc0Var, user);
                etcVar3.E.setRoundRadius(bm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                etcVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                etcVar3.F.setText(dy3.m(sx2.m(0, user.first_name, user.last_name), etcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                etcVar3.F.setMaxLines(2);
                etcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                etcVar3.F.setTextColor(-1);
                etcVar3.F.setGravity(1);
                etcVar3.F.setImportantForAccessibility(2);
                etcVar3.Y.addView(etcVar3.F, k1f.t(-2, -2, 1, 8, 0, 8, 6));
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
                fw8 fw8Var = new fw8(frameLayout2, activity, bscVar);
                fw8Var.setTextSize(1, 15.0f);
                fw8Var.setTextColor(-1);
                fw8Var.setGravity(1);
                fw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
                fw8Var.setText(kh6.M0(2131742802, null));
                frameLayout3.addView(fw8Var, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, k1f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, k1f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131742838, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new jsc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                zuc zucVar = new zuc(activity);
                frameLayout2.d = zucVar;
                frameLayout2.addView(zucVar, k1f.c(-2.0f, -1));
                etcVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = aqc.a;
                frameLayout2.setImportantForAccessibility(4);
                etcVar3.Y.addView(etcVar3.G, k1f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    dtc dtcVar = new dtc(activity);
                    etcVar3.H = dtcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            dtcVar.setVisibility(8);
                            etcVar3.Y.addView(etcVar3.H, k1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    qd0 qd0Var = dtcVar.b;
                    qd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        qd0Var.j(i11, i7, xi7.s1(i7).b2(gi3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    qd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && gi3.n(groupParticipants.get(0).peer) == j2))) {
                        dtcVar.setVisibility(8);
                    } else {
                        dtcVar.c = new dtb(kh6.H(',', "Participants", max), 14.0f, bm.o());
                        dtcVar.setVisibility(0);
                        dtcVar.invalidate();
                    }
                    etcVar3.Y.addView(etcVar3.H, k1f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                etcVar3.Y.setClipChildren(false);
                etcVar3.Y.setClipToPadding(false);
                etcVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
                etcVar3.V = new d64(activity);
                etcVar3.R = new rp0(activity, bscVar);
                etcVar3.V.setAlpha(0.0f);
                etcVar3.R.setVisibility(8);
                zscVar.addView(etcVar3.E, k1f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.Y, k1f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.P, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.S, k1f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.O, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.V, k1f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                zscVar.addView(etcVar3.R, k1f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                etcVar3.j0 = new csc(activity);
                etcVar3.e = new wvc(activity, bscVar);
                etcVar3.f = new wvc(activity, bscVar);
                etcVar3.h = new wvc(activity, bscVar);
                etcVar3.n = new bvc(activity, 52.0f);
                etcVar3.e.setTranslationY(bm.M(100.0f));
                etcVar3.e.setScaleX(0.0f);
                etcVar3.e.setScaleY(0.0f);
                etcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                etcVar3.f.setTranslationY(bm.M(100.0f));
                etcVar3.f.setScaleX(0.0f);
                etcVar3.f.setScaleY(0.0f);
                etcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                etcVar3.h.setTranslationY(bm.M(100.0f));
                etcVar3.h.setScaleX(0.0f);
                etcVar3.h.setScaleY(0.0f);
                etcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                etcVar3.n.setTranslationY(bm.M(100.0f));
                etcVar3.n.setScaleX(0.0f);
                etcVar3.n.setScaleY(0.0f);
                etcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                etcVar3.j0.addView(etcVar3.e);
                etcVar3.j0.addView(etcVar3.f);
                etcVar3.j0.addView(etcVar3.h);
                etcVar3.j0.addView(etcVar3.n);
                o4 o4Var = new o4(activity);
                etcVar3.f0 = o4Var;
                o4Var.setListener(new ctc(etcVar3));
                etcVar3.f0.setScaleX(1.15f);
                etcVar3.f0.setScaleY(1.15f);
                zscVar.addView(etcVar3.j0, k1f.e(-1, -2, 80));
                if (bm.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                zscVar.addView(etcVar3.f0, k1f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                etcVar3.J = imageView;
                imageView.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
                etcVar3.J.setImageResource(2131232055);
                etcVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                zscVar.addView(etcVar3.J, k1f.e(56, 56, 53));
                w7f.a(etcVar3.J);
                ImageView imageView2 = new ImageView(activity);
                etcVar3.I = imageView2;
                imageView2.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
                etcVar3.I.setImageResource(2131232090);
                etcVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                etcVar3.I.setContentDescription(kh6.M0(2131753741, null));
                zscVar.addView(etcVar3.I, k1f.e(56, 56, 51));
                w7f.a(etcVar3.I);
                m51 m51Var = new m51(activity, (byte) 5);
                etcVar3.L = m51Var;
                m51Var.setContentDescription(kh6.M0(2131742824, null));
                etcVar3.L.setBackground(nwb.f0(vo2.o(-1, 76), 1, -1));
                etcVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
                zscVar.addView(etcVar3.L, k1f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                etcVar3.L.setAlpha(0.0f);
                etcVar3.L.setOnClickListener(new qsc(etcVar3, (byte) 5));
                etcVar3.I.setOnClickListener(new qsc(etcVar3, (byte) 6));
                etcVar3.J.setOnClickListener(new ahb(etcVar3, activity, (byte) 18));
                if (etcVar3.u0.b) {
                    etcVar3.I.setVisibility(8);
                    etcVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = bscVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(bm.M(14.0f));
                etcVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                etcVar3.M0.setOnViewsUpdated(new psc(etcVar3, (byte) 5));
                zscVar.addView(etcVar3.M0, k1f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                pvc pvcVar = new pvc(activity, 3, bscVar, true);
                pvcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                pvcVar.L = alignment;
                pvcVar.d = -1L;
                pvcVar.r0 = new psc(etcVar3, (byte) 6);
                pvcVar.U = true;
                pvcVar.h = bm.M(320.0f);
                pvcVar.e = true;
                pvcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                pvcVar.r(8.0f);
                etcVar3.N0 = pvcVar;
                pvcVar.u(kh6.M0(2131743840, null));
                zscVar.addView(etcVar3.N0, k1f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                pvc pvcVar2 = new pvc(activity, 1, bscVar, false);
                pvcVar2.q(true);
                pvcVar2.L = alignment;
                pvcVar2.d = 4000L;
                pvcVar2.U = true;
                pvcVar2.h = bm.M(320.0f);
                pvcVar2.e = true;
                pvcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                pvcVar2.r(8.0f);
                etcVar3.O0 = pvcVar2;
                pvcVar2.u(kh6.M0(2131742887, null));
                zscVar.addView(etcVar3.O0, k1f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                etcVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!etcVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        etcVar3.U0 = z3;
                    }
                    etcVar3.f();
                }
                xscVar2.addView(zscVar);
                if (z) {
                    etcVar3.F0 = 0.0f;
                    etcVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        etcVar3.d0.setStub(vtc.d().s);
                        etcVar3.e0.setStub(vtc.d().r);
                    }
                    etcVar3.u0.setAlpha(0.0f);
                    etcVar3.y();
                    etcVar3.E0 = true;
                    vtc.T = true;
                    if (vtc.V == null) {
                        etcVar3.L0.d();
                        bm.g3(new psc(etcVar3, (byte) 11), 32L);
                    } else {
                        vtc.U.getClass();
                        throw null;
                    }
                } else {
                    etcVar3.F0 = 1.0f;
                    etcVar3.x();
                }
                wtc.c();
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
        float f9 = vtc.d().d.x + vtc.d().F;
        float f10 = vtc.d().d.y + vtc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        vtc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        msc mscVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = mscVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = nq1.h(vtc.d().f, 0.25f, 0.4f, (vtc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - bm.M(4.0f);
                f8 = nq1.h(vtc.d().h, 0.25f, 0.4f, (vtc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - bm.M(4.0f);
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
            measuredWidth = f9 - ((mscVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = bm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (bm.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            vtc.U.getClass();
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
            this.d0.setRoundCorners((bm.M(6.0f) * 1.0f) / 0.25f);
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
                etc etcVar = etc.this;
                etcVar.F0 = f15;
                etcVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    etcVar.Z.setScaleX(f16);
                    etcVar.Z.setScaleY(f16);
                    etcVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    etcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    etcVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    etcVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                etcVar.d0.setScaleX(f17);
                etcVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                etcVar.d0.setTranslationX(f19);
                etcVar.d0.setTranslationY(f20);
                etcVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!etcVar.Z.Q) {
                    etcVar.e0.d(false, floatValue);
                }
                etcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        dv7.e().n(this, dv7.T4);
        dv7.f(this.a).n(this, dv7.R4);
        dv7.e().n(this, dv7.n4);
        dv7.e().n(this, dv7.F2);
        dv7.e().n(this, dv7.L5);
        ikc ikcVar = this.N;
        if (ikcVar != null) {
            ikcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            kvc kvcVar = this.x;
            if (kvcVar.L && z != kvcVar.F) {
                kvcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                kvcVar.c = ofFloat;
                ofFloat.addUpdateListener(new jvc(kvcVar, (byte) 1));
                kvcVar.c.setInterpolator(t63.f);
                kvcVar.c.setDuration(200L);
                kvcVar.c.start();
            }
            if (z) {
                int i = bna.a1;
                if (i < 2) {
                    bna.a1 = i + 2;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", bna.a1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(t63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(t63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                t63 t63Var = t63.f;
                js8.t(translationY, t63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new usc(this, (byte) 3)).setInterpolator(t63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(t63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                t63 t63Var2 = t63.f;
                duration.setInterpolator(t63Var2).setListener(new si4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(t63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new usc(this, (byte) 4)).setDuration(250L).setInterpolator(t63Var2).start();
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
        if (i == dv7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == dv7.n4) {
            v(true);
        } else if (i == dv7.F2) {
            this.u0.b();
        } else if (i == dv7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == dv7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        etc etcVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            etcVar = this;
            ofFloat.addUpdateListener(new mw4(etcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            etcVar.i1.addListener(new usc(etcVar, (byte) 0));
            etcVar.i1.setDuration(350L);
            etcVar.i1.setInterpolator(t63.f);
            etcVar.i1.start();
        } else {
            etcVar = this;
        }
        etcVar.h1 = false;
        etcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vsc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wsc(this), EglBase.CONFIG_PLAIN, new ftc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            ysc yscVar = this.o0;
            if (yscVar != null) {
                yscVar.a(false, false);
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
                            etc etcVar = m1;
                            vtc.f(etcVar.b, etcVar.a, etcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                vtc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (vtc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            t63 t63Var = t63.f;
                            duration.setInterpolator(t63Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(t63Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(t63Var).start();
                            vtc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new usc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(t63Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, kh6.M0(2131742996, null), false, false);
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
        final int M = bm.M(24.0f);
        final int M2 = bm.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                etc etcVar = etc.this;
                etcVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                etcVar.f0.requestLayout();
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
        animatorSet.addListener(new qj8(this, runnable, (byte) 23));
        animatorSet.start();
        bm.g3(new psc(this, (byte) 7), 133L);
    }

    public final void j(wvc wvcVar, VoIPService voIPService) {
        if (!this.n0) {
            wvcVar.d(2, false, false);
            wvcVar.setOnBtnClickedListener(null);
            wvcVar.setEnabled(false);
            return;
        }
        wvcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            wvcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            wvcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        wvcVar.setOnBtnClickedListener(new ic8(this, voIPService, wvcVar, (byte) 19));
    }

    public final void k(wvc wvcVar, VoIPService voIPService, boolean z) {
        wvcVar.d(1, voIPService.isMicMute(), false);
        msc mscVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mscVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            mscVar.L = f;
            mscVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = mscVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            mscVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mscVar.h0);
            mscVar.g0.setDuration(150L);
            mscVar.g0.start();
        }
        wvcVar.setOnBtnClickedListener(new osc(this, (byte) 4));
    }

    public final void l(final wvc wvcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            wvcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            wvcVar.d(5, true, false);
        } else {
            wvcVar.d(5, false, false);
            i = 1;
        }
        wvcVar.setEnabled(true);
        wvcVar.setOnBtnClickedListener(new uvc() {
            @Override
            public final void c(vvc vvcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    etc etcVar = etc.this;
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(etcVar.b, false, Integer.valueOf(i));
                    etcVar.l(wvcVar, voIPService);
                }
            }
        });
    }

    public final void m(wvc wvcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    wvcVar.d(3, false, z);
                } else {
                    wvcVar.d(3, false, z);
                }
            } else {
                wvcVar.d(3, true, z);
            }
            wvcVar.setOnBtnClickedListener(new osc(this, (byte) 5));
            wvcVar.setEnabled(true);
            return;
        }
        wvcVar.d(3, true, false);
        wvcVar.setOnClickListener(null);
        wvcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ot5 ot5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ot5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ot5 ot5Var2 = this.E;
                        if (z2) {
                            ot5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t63.f).start();
                        } else {
                            ot5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-bm.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(t63.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(bm.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ot5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(t63.f).setListener(new usc(this, (byte) 8)).start();
            }
        } else {
            ot5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ot5 ot5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ot5Var3.setVisibility(i);
        }
        ot5 ot5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ot5Var4.setTag(num);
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
        wtc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        ovc ovcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (ovcVar = this.w) != null) {
            int i2 = ovcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                bm.g3(new xkc(this, i, (byte) 2), 400L);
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
        de deVar = new de(0, null, this.b);
        boolean[] zArr = new boolean[3];
        deVar.S = kh6.M0(2131742993, null);
        deVar.U = charSequence;
        deVar.m0 = kh6.M0(2131747497, null);
        deVar.n0 = null;
        deVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                lxb.X(textView, nwb.q7, deVar.j1);
            }
        }
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnDismissListener(new di8(this, (byte) 15));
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
        msc mscVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (mscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    msc mscVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(mscVar2, View.ALPHA, mscVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        msc mscVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mscVar3, View.SCALE_X, mscVar3.getScaleX(), 0.7f);
                        msc mscVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(mscVar4, View.SCALE_Y, mscVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new usc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(t63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                mscVar.setVisibility(8);
            }
        } else {
            if (mscVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            msc mscVar5 = this.Z;
            if (z) {
                if (mscVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                mscVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                msc mscVar6 = this.Z;
                if (mscVar6.E < 0.0f) {
                    mscVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            msc mscVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            mscVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            psc pscVar = this.S0;
            bm.r(pscVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(pscVar, 3000L);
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
                    M0 = kh6.M0(2131754727, null);
                } else {
                    M0 = kh6.M0(2131754728, null);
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
                    ysc yscVar = new ysc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = yscVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        yscVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                t63 t63Var = t63.f;
                transitionSet.addTransition(duration.setInterpolator(t63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(t63Var));
                transitionSet.excludeChildren(bvc.class, true);
                transitionSet.excludeChildren(wvc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, kh6.M0(2131742996, null), false, z);
                this.n.setOnClickListener(new qsc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etc.v(boolean):void");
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
            bm.O3(m51Var, i);
        } else {
            m51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(vo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(vo2.o(-16777216, (int) (127.5f * this.F0)));
        zsc zscVar = this.s;
        if (zscVar != null) {
            zscVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.etc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
