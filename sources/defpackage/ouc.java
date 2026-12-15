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
public final class ouc implements VoIPService.StateListener, kv7 {
    public static ouc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public iu5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public fwc G;
    public boolean G0;
    public nuc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public m51 L;
    public int M;
    public bvc M0;
    public rlc N;
    public zwc N0;
    public jyb O;
    public zwc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public sp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public ny0 U;
    public boolean U0;
    public p64 V;
    public float V0;
    public float W0;
    public float X0;
    public kuc Y;
    public float Y0;
    public wtc Z;
    public float Z0;
    public final int a;
    public wtc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public ywb c0;
    public float c1;
    public final TLRPC.User d;
    public iwc d0;
    public int d1;
    public gxc e;
    public iwc e0;
    public int e1;
    public gxc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public gxc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public ltc j0;
    public boolean j1;
    public iwc k1;
    public boolean l1;
    public boolean m0;
    public luc n;
    public boolean n0;
    public iuc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public juc s;
    public boolean s0;
    public float t0;
    public huc u0;
    public int v0;
    public ywc w;
    public AccessibilityManager w0;
    public vwc x;
    public axc y;
    public boolean z0;
    public final ktc r = new ktc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final mjb Q0 = new mjb(this, (byte) 21);
    public final ztc S0 = new ztc(this, (byte) 12);
    public final ztc T0 = new ztc(this, (byte) 13);
    public float f1 = 1.0f;

    public ouc(int i) {
        this.a = i;
        this.c = ij7.s1(i).X1(Long.valueOf(wkc.h(i).e()));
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
        ov7.e().b(this, ov7.T4);
        ov7.f(i).b(this, ov7.R4);
        ov7.e().b(this, ov7.n4);
        ov7.e().b(this, ov7.F2);
        ov7.e().b(this, ov7.L5);
    }

    public static void h(int[] iArr, int i) {
        ouc oucVar = m1;
        if (oucVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    oucVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    oucVar.i(new dxa((byte) 12));
                } else if (!oucVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    zuc.h(oucVar.b, new ztc(oucVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    oucVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    oucVar.t();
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
        ouc oucVar = m1;
        if (oucVar != null && oucVar.u0.getParent() == null) {
            ouc oucVar2 = m1;
            if (oucVar2 != null) {
                oucVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                huc hucVar = m1.u0;
                if (hucVar != null) {
                    hucVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (fvc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                ouc oucVar3 = new ouc(i);
                oucVar3.b = activity;
                m1 = oucVar3;
                huc hucVar2 = new huc(activity, !z, oucVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                hucVar2.setLockOnScreen(m1.J0);
                oucVar3.u0 = hucVar2;
                ytc ytcVar = new ytc(oucVar3, (byte) 3);
                WeakHashMap weakHashMap = jrc.a;
                brc.i(hucVar2, ytcVar);
                ((WindowManager) activity.getSystemService("window")).addView(hucVar2, swc.a());
                oucVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                oucVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                juc jucVar = new juc(oucVar3, activity);
                jucVar.setClipToPadding(false);
                jucVar.setClipChildren(false);
                jucVar.setBackgroundColor(-16777216);
                oucVar3.x();
                oucVar3.s = jucVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ktc ktcVar = oucVar3.r;
                oucVar3.w = new ywc(activity, z2, ktcVar);
                iwc iwcVar = new iwc(activity, false, true, false, false);
                oucVar3.d0 = iwcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                iwcVar.d.setScalingType(scalingType);
                oucVar3.d0.d.setEnableHardwareScaler(true);
                oucVar3.d0.d.setRotateTextureWithScreen(true);
                oucVar3.d0.b0 = (byte) 1;
                jucVar.addView(oucVar3.w, x2f.c(-1.0f, -1));
                TLRPC.User user = oucVar3.d;
                vwc vwcVar = new vwc(activity, user, ktcVar);
                oucVar3.x = vwcVar;
                jucVar.addView(vwcVar, x2f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (we6.e(512)) {
                    int i3 = vxb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new jxa(0);
                    }
                }
                oucVar3.y = view;
                jucVar.addView((View) view, x2f.c(220.0f, -1));
                jucVar.addView(oucVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new hf0(orientation, new int[]{-14994098, -14328963}).f(rjd.J2(1), new yzb(oucVar3, (byte) 1), 0L);
                wtc wtcVar = new wtc(activity);
                oucVar3.Z = wtcVar;
                wtcVar.setDelegate(new ytc(oucVar3, (byte) 2));
                oucVar3.Z.d(1.0f, 1.0f);
                oucVar3.b0 = true;
                iwc iwcVar2 = new iwc(activity, true, false);
                oucVar3.e0 = iwcVar2;
                iwcVar2.d.setIsCamera(true);
                oucVar3.e0.d.setUseCameraRotation(true);
                oucVar3.Z.setOnTapListener(new auc(oucVar3, (byte) 1));
                oucVar3.e0.d.setMirror(true);
                oucVar3.Z.addView(oucVar3.e0);
                wtc wtcVar2 = new wtc(activity);
                oucVar3.a0 = wtcVar2;
                wtcVar2.T = true;
                wtcVar2.c(true, false);
                ywb ywbVar = new ywb(activity);
                oucVar3.c0 = ywbVar;
                ywbVar.setEnableHardwareScaler(true);
                oucVar3.c0.setIsCamera(false);
                oucVar3.c0.setFpsReduction(30.0f);
                oucVar3.c0.setScalingType(scalingType);
                oucVar3.a0.addView(oucVar3.c0, x2f.e(-1, -2, 17));
                oucVar3.a0.setOnTapListener(new auc(oucVar3, (byte) 2));
                oucVar3.a0.setVisibility(8);
                jucVar.addView(oucVar3.Z, x2f.c(-2.0f, -2));
                jucVar.addView(oucVar3.a0);
                View view2 = new View(activity);
                oucVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, hp2.o(-16777216, 127)}));
                jucVar.addView(oucVar3.h0, x2f.e(-1, 160, 80));
                View view3 = new View(activity);
                oucVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{hp2.o(-16777216, 102), 0}));
                jucVar.addView(oucVar3.i0, x2f.e(-1, 160, 48));
                jyb jybVar = new jyb((byte) 21, activity, oucVar3);
                oucVar3.O = jybVar;
                jybVar.setOrientation(0);
                oucVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
                oucVar3.O.setClipToPadding(false);
                oucVar3.O.setContentDescription(fi6.M0(2131742856, null));
                oucVar3.O.setOnClickListener(new auc(oucVar3, (byte) 3));
                oucVar3.Q = new w8(activity, ktcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                oucVar3.P = frameLayout;
                frameLayout.addView(oucVar3.Q, x2f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                oucVar3.P.setVisibility(8);
                oucVar3.P.setOnClickListener(new auc(oucVar3, (byte) 4));
                h7 h7Var = new h7(activity, ktcVar);
                oucVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                oucVar3.T = textView;
                textView.setText(fi6.M0(2131743045, null));
                oucVar3.T.setTextSize(1, 15.0f);
                oucVar3.T.setTypeface(bm.o());
                oucVar3.T.setTextColor(-1);
                oucVar3.T.setGravity(17);
                ny0 ny0Var = new ny0((byte) 9, activity, oucVar3);
                oucVar3.U = ny0Var;
                ny0Var.setTextSize(1, 15.0f);
                oucVar3.U.setTextColor(-1);
                oucVar3.U.setGravity(17);
                oucVar3.U.setText(fi6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(klc.k(user, true), oucVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
                oucVar3.S.setVisibility(8);
                oucVar3.S.addView(oucVar3.T);
                oucVar3.S.addView(oucVar3.U, x2f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                oucVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    mf0 mf0Var = new mf0(activity);
                    mf0[] mf0VarArr = oucVar3.W;
                    mf0VarArr[i6] = mf0Var;
                    mf0VarArr[i6].getImageReceiver().S0 = true;
                    jyb jybVar2 = oucVar3.O;
                    mf0 mf0Var2 = mf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    jybVar2.addView(mf0Var2, x2f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                kuc kucVar = new kuc(oucVar3, activity);
                oucVar3.Y = kucVar;
                kucVar.setOrientation(1);
                oucVar3.Y.setFocusable(true);
                oucVar3.Y.setFocusableInTouchMode(true);
                oucVar3.E = new iu5(activity);
                ad0 ad0Var = new ad0((rxb) null);
                ad0Var.q(user);
                iu5 iu5Var = oucVar3.E;
                int i7 = oucVar3.a;
                iu5Var.b.n(qt5.m(i7, 0, user), null, ad0Var, user);
                oucVar3.E.setRoundRadius(bm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                oucVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                oucVar3.F.setText(oy3.m(by2.m(0, user.first_name, user.last_name), oucVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                oucVar3.F.setMaxLines(2);
                oucVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                oucVar3.F.setTextColor(-1);
                oucVar3.F.setGravity(1);
                oucVar3.F.setImportantForAccessibility(2);
                oucVar3.Y.addView(oucVar3.F, x2f.t(-2, -2, 1, 8, 0, 8, 6));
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
                vw8 vw8Var = new vw8(frameLayout2, activity, ktcVar);
                vw8Var.setTextSize(1, 15.0f);
                vw8Var.setTextColor(-1);
                vw8Var.setGravity(1);
                vw8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
                vw8Var.setText(fi6.M0(2131742771, null));
                frameLayout3.addView(vw8Var, x2f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, x2f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, x2f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi6.M0(2131742807, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new ttc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                jwc jwcVar = new jwc(activity);
                frameLayout2.d = jwcVar;
                frameLayout2.addView(jwcVar, x2f.c(-2.0f, -1));
                oucVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = jrc.a;
                frameLayout2.setImportantForAccessibility(4);
                oucVar3.Y.addView(oucVar3.G, x2f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    nuc nucVar = new nuc(activity);
                    oucVar3.H = nucVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            nucVar.setVisibility(8);
                            oucVar3.Y.addView(oucVar3.H, x2f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    rd0 rd0Var = nucVar.b;
                    rd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        rd0Var.j(i11, i7, ij7.s1(i7).b2(ri3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    rd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && ri3.n(groupParticipants.get(0).peer) == j2))) {
                        nucVar.setVisibility(8);
                    } else {
                        nucVar.c = new mub(fi6.H(',', "Participants", max), 14.0f, bm.o());
                        nucVar.setVisibility(0);
                        nucVar.invalidate();
                    }
                    oucVar3.Y.addView(oucVar3.H, x2f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                oucVar3.Y.setClipChildren(false);
                oucVar3.Y.setClipToPadding(false);
                oucVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
                oucVar3.V = new p64(activity);
                oucVar3.R = new sp0(activity, ktcVar);
                oucVar3.V.setAlpha(0.0f);
                oucVar3.R.setVisibility(8);
                jucVar.addView(oucVar3.E, x2f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.Y, x2f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.P, x2f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.S, x2f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.O, x2f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.V, x2f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                jucVar.addView(oucVar3.R, x2f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                oucVar3.j0 = new ltc(activity);
                oucVar3.e = new gxc(activity, ktcVar);
                oucVar3.f = new gxc(activity, ktcVar);
                oucVar3.h = new gxc(activity, ktcVar);
                oucVar3.n = new lwc(activity, 52.0f);
                oucVar3.e.setTranslationY(bm.M(100.0f));
                oucVar3.e.setScaleX(0.0f);
                oucVar3.e.setScaleY(0.0f);
                oucVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                oucVar3.f.setTranslationY(bm.M(100.0f));
                oucVar3.f.setScaleX(0.0f);
                oucVar3.f.setScaleY(0.0f);
                oucVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                oucVar3.h.setTranslationY(bm.M(100.0f));
                oucVar3.h.setScaleX(0.0f);
                oucVar3.h.setScaleY(0.0f);
                oucVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                oucVar3.n.setTranslationY(bm.M(100.0f));
                oucVar3.n.setScaleX(0.0f);
                oucVar3.n.setScaleY(0.0f);
                oucVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                oucVar3.j0.addView(oucVar3.e);
                oucVar3.j0.addView(oucVar3.f);
                oucVar3.j0.addView(oucVar3.h);
                oucVar3.j0.addView(oucVar3.n);
                o4 o4Var = new o4(activity);
                oucVar3.f0 = o4Var;
                o4Var.setListener(new muc(oucVar3));
                oucVar3.f0.setScaleX(1.15f);
                oucVar3.f0.setScaleY(1.15f);
                jucVar.addView(oucVar3.j0, x2f.e(-1, -2, 80));
                if (bm.R1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                jucVar.addView(oucVar3.f0, x2f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                oucVar3.J = imageView;
                imageView.setBackground(vxb.c0(hp2.o(-1, 76), 1, -1));
                oucVar3.J.setImageResource(2131232055);
                oucVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                jucVar.addView(oucVar3.J, x2f.e(56, 56, 53));
                h9f.a(oucVar3.J);
                ImageView imageView2 = new ImageView(activity);
                oucVar3.I = imageView2;
                imageView2.setBackground(vxb.c0(hp2.o(-1, 76), 1, -1));
                oucVar3.I.setImageResource(2131232090);
                oucVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                oucVar3.I.setContentDescription(fi6.M0(2131753742, null));
                jucVar.addView(oucVar3.I, x2f.e(56, 56, 51));
                h9f.a(oucVar3.I);
                m51 m51Var = new m51(activity, (byte) 5);
                oucVar3.L = m51Var;
                m51Var.setContentDescription(fi6.M0(2131742793, null));
                oucVar3.L.setBackground(vxb.c0(hp2.o(-1, 76), 1, -1));
                oucVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
                jucVar.addView(oucVar3.L, x2f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                oucVar3.L.setAlpha(0.0f);
                oucVar3.L.setOnClickListener(new auc(oucVar3, (byte) 5));
                oucVar3.I.setOnClickListener(new auc(oucVar3, (byte) 6));
                oucVar3.J.setOnClickListener(new yrb(oucVar3, activity, (byte) 16));
                if (oucVar3.u0.b) {
                    oucVar3.I.setVisibility(8);
                    oucVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = ktcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(bm.M(14.0f));
                oucVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                oucVar3.M0.setOnViewsUpdated(new ztc(oucVar3, (byte) 5));
                jucVar.addView(oucVar3.M0, x2f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                zwc zwcVar = new zwc(activity, 3, ktcVar, true);
                zwcVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                zwcVar.L = alignment;
                zwcVar.d = -1L;
                zwcVar.r0 = new ztc(oucVar3, (byte) 6);
                zwcVar.U = true;
                zwcVar.h = bm.M(320.0f);
                zwcVar.e = true;
                zwcVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                zwcVar.r(8.0f);
                oucVar3.N0 = zwcVar;
                zwcVar.u(fi6.M0(2131743810, null));
                jucVar.addView(oucVar3.N0, x2f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                zwc zwcVar2 = new zwc(activity, 1, ktcVar, false);
                zwcVar2.q(true);
                zwcVar2.L = alignment;
                zwcVar2.d = 4000L;
                zwcVar2.U = true;
                zwcVar2.h = bm.M(320.0f);
                zwcVar2.e = true;
                zwcVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                zwcVar2.r(8.0f);
                oucVar3.O0 = zwcVar2;
                zwcVar2.u(fi6.M0(2131742856, null));
                jucVar.addView(oucVar3.O0, x2f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                oucVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!oucVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        oucVar3.U0 = z3;
                    }
                    oucVar3.f();
                }
                hucVar2.addView(jucVar);
                if (z) {
                    oucVar3.F0 = 0.0f;
                    oucVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        oucVar3.d0.setStub(fvc.d().s);
                        oucVar3.e0.setStub(fvc.d().r);
                    }
                    oucVar3.u0.setAlpha(0.0f);
                    oucVar3.y();
                    oucVar3.E0 = true;
                    fvc.T = true;
                    if (fvc.V == null) {
                        oucVar3.L0.d();
                        bm.g3(new ztc(oucVar3, (byte) 11), 32L);
                    } else {
                        fvc.U.getClass();
                        throw null;
                    }
                } else {
                    oucVar3.F0 = 1.0f;
                    oucVar3.x();
                }
                gvc.b();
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
        float f9 = fvc.d().d.x + fvc.d().F;
        float f10 = fvc.d().d.y + fvc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        fvc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        wtc wtcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = wtcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = ds1.i(fvc.d().f, 0.25f, 0.4f, (fvc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - bm.M(4.0f);
                f8 = ds1.i(fvc.d().h, 0.25f, 0.4f, (fvc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - bm.M(4.0f);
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
            measuredWidth = f9 - ((wtcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            fvc.U.getClass();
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
                ouc oucVar = ouc.this;
                oucVar.F0 = f15;
                oucVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    oucVar.Z.setScaleX(f16);
                    oucVar.Z.setScaleY(f16);
                    oucVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    oucVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    oucVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    oucVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                oucVar.d0.setScaleX(f17);
                oucVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                oucVar.d0.setTranslationX(f19);
                oucVar.d0.setTranslationY(f20);
                oucVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!oucVar.Z.Q) {
                    oucVar.e0.d(false, floatValue);
                }
                oucVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        ov7.e().n(this, ov7.T4);
        ov7.f(this.a).n(this, ov7.R4);
        ov7.e().n(this, ov7.n4);
        ov7.e().n(this, ov7.F2);
        ov7.e().n(this, ov7.L5);
        rlc rlcVar = this.N;
        if (rlcVar != null) {
            rlcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            vwc vwcVar = this.x;
            if (vwcVar.L && z != vwcVar.F) {
                vwcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                vwcVar.c = ofFloat;
                ofFloat.addUpdateListener(new uwc(vwcVar, (byte) 1));
                vwcVar.c.setInterpolator(f73.f);
                vwcVar.c.setDuration(200L);
                vwcVar.c.start();
            }
            if (z) {
                int i = doa.b1;
                if (i < 2) {
                    doa.b1 = i + 2;
                    SharedPreferences.Editor edit = ij7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", doa.b1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(f73.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                f73 f73Var = f73.f;
                zs8.u(translationY, f73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new euc(this, (byte) 3)).setInterpolator(f73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(f73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                f73 f73Var2 = f73.f;
                duration.setInterpolator(f73Var2).setListener(new dj4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(f73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new euc(this, (byte) 4)).setDuration(250L).setInterpolator(f73Var2).start();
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
        if (i == ov7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == ov7.n4) {
            v(true);
        } else if (i == ov7.F2) {
            this.u0.b();
        } else if (i == ov7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == ov7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        ouc oucVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            oucVar = this;
            ofFloat.addUpdateListener(new xw4(oucVar, this.f1, this.Y0, this.Z0, (byte) 2));
            oucVar.i1.addListener(new euc(oucVar, (byte) 0));
            oucVar.i1.setDuration(350L);
            oucVar.i1.setInterpolator(f73.f);
            oucVar.i1.start();
        } else {
            oucVar = this;
        }
        oucVar.h1 = false;
        oucVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fuc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new guc(this), EglBase.CONFIG_PLAIN, new puc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            iuc iucVar = this.o0;
            if (iucVar != null) {
                iucVar.a(false, false);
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
                            ouc oucVar = m1;
                            fvc.f(oucVar.b, oucVar.a, oucVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                fvc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (fvc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            f73 f73Var = f73.f;
                            duration.setInterpolator(f73Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(f73Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(f73Var).start();
                            fvc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new euc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(f73Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, fi6.M0(2131742965, null), false, false);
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
                ouc oucVar = ouc.this;
                oucVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                oucVar.f0.requestLayout();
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
        animatorSet.addListener(new w88(this, runnable, (byte) 24));
        animatorSet.start();
        bm.g3(new ztc(this, (byte) 7), 133L);
    }

    public final void j(gxc gxcVar, VoIPService voIPService) {
        if (!this.n0) {
            gxcVar.d(2, false, false);
            gxcVar.setOnBtnClickedListener(null);
            gxcVar.setEnabled(false);
            return;
        }
        gxcVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            gxcVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            gxcVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        gxcVar.setOnBtnClickedListener(new bd8(this, voIPService, gxcVar, (byte) 19));
    }

    public final void k(gxc gxcVar, VoIPService voIPService, boolean z) {
        gxcVar.d(1, voIPService.isMicMute(), false);
        wtc wtcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wtcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            wtcVar.L = f;
            wtcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = wtcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            wtcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wtcVar.h0);
            wtcVar.g0.setDuration(150L);
            wtcVar.g0.start();
        }
        gxcVar.setOnBtnClickedListener(new ytc(this, (byte) 4));
    }

    public final void l(final gxc gxcVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            gxcVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            gxcVar.d(5, true, false);
        } else {
            gxcVar.d(5, false, false);
            i = 1;
        }
        gxcVar.setEnabled(true);
        gxcVar.setOnBtnClickedListener(new exc() {
            @Override
            public final void c(fxc fxcVar) {
                if (VoIPService.getSharedInstance() != null) {
                    ouc oucVar = ouc.this;
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(oucVar.b, false, Integer.valueOf(i));
                    oucVar.l(gxcVar, voIPService);
                }
            }
        });
    }

    public final void m(gxc gxcVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    gxcVar.d(3, false, z);
                } else {
                    gxcVar.d(3, false, z);
                }
            } else {
                gxcVar.d(3, true, z);
            }
            gxcVar.setOnBtnClickedListener(new ytc(this, (byte) 5));
            gxcVar.setEnabled(true);
            return;
        }
        gxcVar.d(3, true, false);
        gxcVar.setOnClickListener(null);
        gxcVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        iu5 iu5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (iu5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        iu5 iu5Var2 = this.E;
                        if (z2) {
                            iu5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                        } else {
                            iu5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-bm.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(f73.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(bm.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (iu5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(f73.f).setListener(new euc(this, (byte) 8)).start();
            }
        } else {
            iu5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            iu5 iu5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            iu5Var3.setVisibility(i);
        }
        iu5 iu5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        iu5Var4.setTag(num);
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
        gvc.b();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        ywc ywcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (ywcVar = this.w) != null) {
            int i2 = ywcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                bm.g3(new hmc(this, i, (byte) 2), 400L);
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
        deVar.S = fi6.M0(2131742962, null);
        deVar.U = charSequence;
        deVar.m0 = fi6.M0(2131747473, null);
        deVar.n0 = null;
        deVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                xyb.X(textView, vxb.k7, deVar.j1);
            }
        }
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnDismissListener(new vi8(this, (byte) 15));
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
        wtc wtcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (wtcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    wtc wtcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wtcVar2, View.ALPHA, wtcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        wtc wtcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wtcVar3, View.SCALE_X, wtcVar3.getScaleX(), 0.7f);
                        wtc wtcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(wtcVar4, View.SCALE_Y, wtcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new euc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(f73.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                wtcVar.setVisibility(8);
            }
        } else {
            if (wtcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            wtc wtcVar5 = this.Z;
            if (z) {
                if (wtcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                wtcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                wtc wtcVar6 = this.Z;
                if (wtcVar6.E < 0.0f) {
                    wtcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            wtc wtcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wtcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ouc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            ztc ztcVar = this.S0;
            bm.r(ztcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.g3(ztcVar, 3000L);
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
                    M0 = fi6.M0(2131754727, null);
                } else {
                    M0 = fi6.M0(2131754728, null);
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
                    iuc iucVar = new iuc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = iucVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        iucVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                f73 f73Var = f73.f;
                transitionSet.addTransition(duration.setInterpolator(f73Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(f73Var));
                transitionSet.excludeChildren(lwc.class, true);
                transitionSet.excludeChildren(gxc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, fi6.M0(2131742965, null), false, z);
                this.n.setOnClickListener(new auc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ouc.v(boolean):void");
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
        this.k0.setColor(hp2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(hp2.o(-16777216, (int) (127.5f * this.F0)));
        juc jucVar = this.s;
        if (jucVar != null) {
            jucVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ouc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
