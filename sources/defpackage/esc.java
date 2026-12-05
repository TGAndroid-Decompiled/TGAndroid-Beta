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
public final class esc implements VoIPService.StateListener, nt7 {
    public static esc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ds5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public wtc G;
    public boolean G0;
    public dsc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public c51 L;
    public int M;
    public rsc M0;
    public ijc N;
    public puc N0;
    public zvb O;
    public puc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public u8 Q;
    public hp0 R;
    public boolean R0;
    public g7 S;
    public TextView T;
    public dy0 U;
    public boolean U0;
    public v54 V;
    public float V0;
    public float W0;
    public float X0;
    public asc Y;
    public float Y0;
    public mrc Z;
    public float Z0;
    public final int a;
    public mrc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public mub c0;
    public float c1;
    public final TLRPC.User d;
    public ztc d0;
    public int d1;
    public wuc e;
    public ztc e0;
    public int e1;
    public wuc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public wuc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public crc j0;
    public boolean j1;
    public ztc k1;
    public boolean l1;
    public boolean m0;
    public bsc n;
    public boolean n0;
    public yrc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public zrc s;
    public boolean s0;
    public float t0;
    public xrc u0;
    public int v0;
    public ouc w;
    public AccessibilityManager w0;
    public luc x;
    public quc y;
    public boolean z0;
    public final brc r = new brc();
    public final bf0[] W = new bf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final co L0 = new co((int[]) null);
    public final wwb Q0 = new wwb(this, (byte) 16);
    public final prc S0 = new prc(this, (byte) 12);
    public final prc T0 = new prc(this, (byte) 13);
    public float f1 = 1.0f;

    public esc(int i) {
        this.a = i;
        this.c = kh7.s1(i).X1(Long.valueOf(nic.h(i).e()));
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
        rt7.e().b(this, rt7.T4);
        rt7.f(i).b(this, rt7.R4);
        rt7.e().b(this, rt7.n4);
        rt7.e().b(this, rt7.F2);
        rt7.e().b(this, rt7.L5);
    }

    public static void h(int[] iArr, int i) {
        esc escVar = m1;
        if (escVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    escVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    escVar.i(new wua((byte) 12));
                } else if (!escVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    psc.h(escVar.b, new prc(escVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    escVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    escVar.t();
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
        esc escVar = m1;
        if (escVar != null && escVar.u0.getParent() == null) {
            esc escVar2 = m1;
            if (escVar2 != null) {
                escVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                xrc xrcVar = m1.u0;
                if (xrcVar != null) {
                    xrcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (vsc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                esc escVar3 = new esc(i);
                escVar3.b = activity;
                m1 = escVar3;
                xrc xrcVar2 = new xrc(activity, !z, escVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                xrcVar2.setLockOnScreen(m1.J0);
                escVar3.u0 = xrcVar2;
                orc orcVar = new orc(escVar3, (byte) 3);
                WeakHashMap weakHashMap = zoc.a;
                roc.i(xrcVar2, orcVar);
                ((WindowManager) activity.getSystemService("window")).addView(xrcVar2, iuc.a());
                escVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                escVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                zrc zrcVar = new zrc(escVar3, activity);
                zrcVar.setClipToPadding(false);
                zrcVar.setClipChildren(false);
                zrcVar.setBackgroundColor(-16777216);
                escVar3.x();
                escVar3.s = zrcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                brc brcVar = escVar3.r;
                escVar3.w = new ouc(activity, z2, brcVar);
                ztc ztcVar = new ztc(activity, false, true, false, false);
                escVar3.d0 = ztcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                ztcVar.d.setScalingType(scalingType);
                escVar3.d0.d.setEnableHardwareScaler(true);
                escVar3.d0.d.setRotateTextureWithScreen(true);
                escVar3.d0.b0 = (byte) 1;
                zrcVar.addView(escVar3.w, j0f.c(-1.0f, -1));
                TLRPC.User user = escVar3.d;
                luc lucVar = new luc(activity, user, brcVar);
                escVar3.x = lucVar;
                zrcVar.addView(lucVar, j0f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (rc6.e(512)) {
                    int i3 = lvb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new cva(0);
                    }
                }
                escVar3.y = view;
                zrcVar.addView((View) view, j0f.c(220.0f, -1));
                zrcVar.addView(escVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new we0(orientation, new int[]{-14994098, -14328963}).f(ng9.I0(1), new lxb(escVar3, (byte) 1), 0L);
                mrc mrcVar = new mrc(activity);
                escVar3.Z = mrcVar;
                mrcVar.setDelegate(new orc(escVar3, (byte) 2));
                escVar3.Z.d(1.0f, 1.0f);
                escVar3.b0 = true;
                ztc ztcVar2 = new ztc(activity, true, false);
                escVar3.e0 = ztcVar2;
                ztcVar2.d.setIsCamera(true);
                escVar3.e0.d.setUseCameraRotation(true);
                escVar3.Z.setOnTapListener(new qrc(escVar3, (byte) 1));
                escVar3.e0.d.setMirror(true);
                escVar3.Z.addView(escVar3.e0);
                mrc mrcVar2 = new mrc(activity);
                escVar3.a0 = mrcVar2;
                mrcVar2.T = true;
                mrcVar2.c(true, false);
                mub mubVar = new mub(activity);
                escVar3.c0 = mubVar;
                mubVar.setEnableHardwareScaler(true);
                escVar3.c0.setIsCamera(false);
                escVar3.c0.setFpsReduction(30.0f);
                escVar3.c0.setScalingType(scalingType);
                escVar3.a0.addView(escVar3.c0, j0f.e(-1, -2, 17));
                escVar3.a0.setOnTapListener(new qrc(escVar3, (byte) 2));
                escVar3.a0.setVisibility(8);
                zrcVar.addView(escVar3.Z, j0f.c(-2.0f, -2));
                zrcVar.addView(escVar3.a0);
                View view2 = new View(activity);
                escVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, mo2.o(-16777216, 127)}));
                zrcVar.addView(escVar3.h0, j0f.e(-1, 160, 80));
                View view3 = new View(activity);
                escVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{mo2.o(-16777216, 102), 0}));
                zrcVar.addView(escVar3.i0, j0f.e(-1, 160, 48));
                zvb zvbVar = new zvb((byte) 23, activity, escVar3);
                escVar3.O = zvbVar;
                zvbVar.setOrientation(0);
                escVar3.O.setPadding(0, 0, 0, pl.M(30.0f));
                escVar3.O.setClipToPadding(false);
                escVar3.O.setContentDescription(ag6.M0(2131742895, null));
                escVar3.O.setOnClickListener(new qrc(escVar3, (byte) 3));
                escVar3.Q = new u8(activity, brcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                escVar3.P = frameLayout;
                frameLayout.addView(escVar3.Q, j0f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                escVar3.P.setVisibility(8);
                escVar3.P.setOnClickListener(new qrc(escVar3, (byte) 4));
                g7 g7Var = new g7(activity, brcVar);
                escVar3.S = g7Var;
                g7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                escVar3.T = textView;
                textView.setText(ag6.M0(2131743084, null));
                escVar3.T.setTextSize(1, 15.0f);
                escVar3.T.setTypeface(pl.o());
                escVar3.T.setTextColor(-1);
                escVar3.T.setGravity(17);
                dy0 dy0Var = new dy0((byte) 9, activity, escVar3);
                escVar3.U = dy0Var;
                dy0Var.setTextSize(1, 15.0f);
                escVar3.U.setTextColor(-1);
                escVar3.U.setGravity(17);
                escVar3.U.setText(ag6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(bjc.k(user, true), escVar3.U.getPaint(), pl.M(300.0f), TextUtils.TruncateAt.END)));
                escVar3.S.setVisibility(8);
                escVar3.S.addView(escVar3.T);
                escVar3.S.addView(escVar3.U, j0f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                escVar3.S.setPadding(pl.M(18.0f), pl.M(80.0f), pl.M(18.0f), pl.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    bf0 bf0Var = new bf0(activity);
                    bf0[] bf0VarArr = escVar3.W;
                    bf0VarArr[i6] = bf0Var;
                    bf0VarArr[i6].getImageReceiver().S0 = true;
                    zvb zvbVar2 = escVar3.O;
                    bf0 bf0Var2 = bf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    zvbVar2.addView(bf0Var2, j0f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                asc ascVar = new asc(escVar3, activity);
                escVar3.Y = ascVar;
                ascVar.setOrientation(1);
                escVar3.Y.setFocusable(true);
                escVar3.Y.setFocusableInTouchMode(true);
                escVar3.E = new ds5(activity);
                pc0 pc0Var = new pc0((hvb) null);
                pc0Var.q(user);
                ds5 ds5Var = escVar3.E;
                int i7 = escVar3.a;
                ds5Var.b.n(lr5.m(i7, 0, user), null, pc0Var, user);
                escVar3.E.setRoundRadius(pl.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                escVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                escVar3.F.setText(ux3.m(ix2.m(0, user.first_name, user.last_name), escVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                escVar3.F.setMaxLines(2);
                escVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                escVar3.F.setTextColor(-1);
                escVar3.F.setGravity(1);
                escVar3.F.setImportantForAccessibility(2);
                escVar3.Y.addView(escVar3.F, j0f.t(-2, -2, 1, 8, 0, 8, 6));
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
                uu8 uu8Var = new uu8(frameLayout2, activity, brcVar);
                uu8Var.setTextSize(1, 15.0f);
                uu8Var.setTextColor(-1);
                uu8Var.setGravity(1);
                uu8Var.setPadding(pl.M(12.0f), pl.M(2.0f), pl.M(12.0f), pl.M(2.0f));
                uu8Var.setText(ag6.M0(2131742810, null));
                frameLayout3.addView(uu8Var, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, j0f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, j0f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ag6.M0(2131742846, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new jrc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                auc aucVar = new auc(activity);
                frameLayout2.d = aucVar;
                frameLayout2.addView(aucVar, j0f.c(-2.0f, -1));
                escVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = zoc.a;
                frameLayout2.setImportantForAccessibility(4);
                escVar3.Y.addView(escVar3.G, j0f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    dsc dscVar = new dsc(activity);
                    escVar3.H = dscVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            dscVar.setVisibility(8);
                            escVar3.Y.addView(escVar3.H, j0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    gd0 gd0Var = dscVar.b;
                    gd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        gd0Var.j(i11, i7, kh7.s1(i7).b2(uh3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    gd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && uh3.n(groupParticipants.get(0).peer) == j2))) {
                        dscVar.setVisibility(8);
                    } else {
                        dscVar.c = new asb(ag6.H(',', "Participants", max), 14.0f, pl.o());
                        dscVar.setVisibility(0);
                        dscVar.invalidate();
                    }
                    escVar3.Y.addView(escVar3.H, j0f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                escVar3.Y.setClipChildren(false);
                escVar3.Y.setClipToPadding(false);
                escVar3.Y.setPadding(0, 0, 0, pl.M(15.0f));
                escVar3.V = new v54(activity);
                escVar3.R = new hp0(activity, brcVar);
                escVar3.V.setAlpha(0.0f);
                escVar3.R.setVisibility(8);
                zrcVar.addView(escVar3.E, j0f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.Y, j0f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.P, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.S, j0f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.O, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.V, j0f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                zrcVar.addView(escVar3.R, j0f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                escVar3.j0 = new crc(activity);
                escVar3.e = new wuc(activity, brcVar);
                escVar3.f = new wuc(activity, brcVar);
                escVar3.h = new wuc(activity, brcVar);
                escVar3.n = new cuc(activity, 52.0f);
                escVar3.e.setTranslationY(pl.M(100.0f));
                escVar3.e.setScaleX(0.0f);
                escVar3.e.setScaleY(0.0f);
                escVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                escVar3.f.setTranslationY(pl.M(100.0f));
                escVar3.f.setScaleX(0.0f);
                escVar3.f.setScaleY(0.0f);
                escVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                escVar3.h.setTranslationY(pl.M(100.0f));
                escVar3.h.setScaleX(0.0f);
                escVar3.h.setScaleY(0.0f);
                escVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                escVar3.n.setTranslationY(pl.M(100.0f));
                escVar3.n.setScaleX(0.0f);
                escVar3.n.setScaleY(0.0f);
                escVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                escVar3.j0.addView(escVar3.e);
                escVar3.j0.addView(escVar3.f);
                escVar3.j0.addView(escVar3.h);
                escVar3.j0.addView(escVar3.n);
                o4 o4Var = new o4(activity);
                escVar3.f0 = o4Var;
                o4Var.setListener(new csc(escVar3));
                escVar3.f0.setScaleX(1.15f);
                escVar3.f0.setScaleY(1.15f);
                zrcVar.addView(escVar3.j0, j0f.e(-1, -2, 80));
                if (pl.Q1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                zrcVar.addView(escVar3.f0, j0f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                escVar3.J = imageView;
                imageView.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
                escVar3.J.setImageResource(2131232053);
                escVar3.J.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                zrcVar.addView(escVar3.J, j0f.e(56, 56, 53));
                x6f.a(escVar3.J);
                ImageView imageView2 = new ImageView(activity);
                escVar3.I = imageView2;
                imageView2.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
                escVar3.I.setImageResource(2131232088);
                escVar3.I.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                escVar3.I.setContentDescription(ag6.M0(2131753741, null));
                zrcVar.addView(escVar3.I, j0f.e(56, 56, 51));
                x6f.a(escVar3.I);
                c51 c51Var = new c51(activity, (byte) 5);
                escVar3.L = c51Var;
                c51Var.setContentDescription(ag6.M0(2131742832, null));
                escVar3.L.setBackground(lvb.f0(mo2.o(-1, 76), 1, -1));
                escVar3.L.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
                zrcVar.addView(escVar3.L, j0f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                escVar3.L.setAlpha(0.0f);
                escVar3.L.setOnClickListener(new qrc(escVar3, (byte) 5));
                escVar3.I.setOnClickListener(new qrc(escVar3, (byte) 6));
                escVar3.J.setOnClickListener(new npb(escVar3, activity, (byte) 16));
                if (escVar3.u0.b) {
                    escVar3.I.setVisibility(8);
                    escVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = brcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new i7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(pl.M(14.0f));
                escVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                escVar3.M0.setOnViewsUpdated(new prc(escVar3, (byte) 5));
                zrcVar.addView(escVar3.M0, j0f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                puc pucVar = new puc(activity, 3, brcVar, true);
                pucVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                pucVar.L = alignment;
                pucVar.d = -1L;
                pucVar.r0 = new prc(escVar3, (byte) 6);
                pucVar.U = true;
                pucVar.h = pl.M(320.0f);
                pucVar.e = true;
                pucVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                pucVar.r(8.0f);
                escVar3.N0 = pucVar;
                pucVar.u(ag6.M0(2131743848, null));
                zrcVar.addView(escVar3.N0, j0f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                puc pucVar2 = new puc(activity, 1, brcVar, false);
                pucVar2.q(true);
                pucVar2.L = alignment;
                pucVar2.d = 4000L;
                pucVar2.U = true;
                pucVar2.h = pl.M(320.0f);
                pucVar2.e = true;
                pucVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                pucVar2.r(8.0f);
                escVar3.O0 = pucVar2;
                pucVar2.u(ag6.M0(2131742895, null));
                zrcVar.addView(escVar3.O0, j0f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                escVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!escVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        escVar3.U0 = z3;
                    }
                    escVar3.f();
                }
                xrcVar2.addView(zrcVar);
                if (z) {
                    escVar3.F0 = 0.0f;
                    escVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        escVar3.d0.setStub(vsc.d().s);
                        escVar3.e0.setStub(vsc.d().r);
                    }
                    escVar3.u0.setAlpha(0.0f);
                    escVar3.y();
                    escVar3.E0 = true;
                    vsc.T = true;
                    if (vsc.V == null) {
                        escVar3.L0.d();
                        pl.f3(new prc(escVar3, (byte) 11), 32L);
                    } else {
                        vsc.U.getClass();
                        throw null;
                    }
                } else {
                    escVar3.F0 = 1.0f;
                    escVar3.x();
                }
                wsc.c();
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
        float f9 = vsc.d().d.x + vsc.d().F;
        float f10 = vsc.d().d.y + vsc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        vsc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        mrc mrcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = mrcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = cq1.g(vsc.d().f, 0.25f, 0.4f, (vsc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - pl.M(4.0f);
                f8 = cq1.g(vsc.d().h, 0.25f, 0.4f, (vsc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - pl.M(4.0f);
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
            measuredWidth = f9 - ((mrcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = pl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (pl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            vsc.U.getClass();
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
            this.d0.setRoundCorners((pl.M(6.0f) * 1.0f) / 0.25f);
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
                esc escVar = esc.this;
                escVar.F0 = f15;
                escVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    escVar.Z.setScaleX(f16);
                    escVar.Z.setScaleY(f16);
                    escVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    escVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    escVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    escVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                escVar.d0.setScaleX(f17);
                escVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                escVar.d0.setTranslationX(f19);
                escVar.d0.setTranslationY(f20);
                escVar.d0.setRoundCorners(((pl.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!escVar.Z.Q) {
                    escVar.e0.d(false, floatValue);
                }
                escVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        rt7.e().n(this, rt7.T4);
        rt7.f(this.a).n(this, rt7.R4);
        rt7.e().n(this, rt7.n4);
        rt7.e().n(this, rt7.F2);
        rt7.e().n(this, rt7.L5);
        ijc ijcVar = this.N;
        if (ijcVar != null) {
            ijcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            luc lucVar = this.x;
            if (lucVar.L && z != lucVar.F) {
                lucVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                lucVar.c = ofFloat;
                ofFloat.addUpdateListener(new kuc(lucVar, (byte) 1));
                lucVar.c.setInterpolator(j63.f);
                lucVar.c.setDuration(200L);
                lucVar.c.start();
            }
            if (z) {
                int i = tla.a1;
                if (i < 2) {
                    tla.a1 = i + 2;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", tla.a1);
                    edit.apply();
                }
                this.O0.f(true);
                pl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(pl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(j63.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(pl.M(140.0f));
                j63 j63Var = j63.f;
                xq8.t(translationY, j63Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-pl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new urc(this, (byte) 3)).setInterpolator(j63Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(j63.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                j63 j63Var2 = j63.f;
                duration.setInterpolator(j63Var2).setListener(new ki4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(j63Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-pl.M(120.0f)).setListener(new urc(this, (byte) 4)).setDuration(250L).setInterpolator(j63Var2).start();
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
        if (i == rt7.R4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == rt7.n4) {
            v(true);
        } else if (i == rt7.F2) {
            this.u0.b();
        } else if (i == rt7.T4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == rt7.L5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        esc escVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            escVar = this;
            ofFloat.addUpdateListener(new cw4(escVar, this.f1, this.Y0, this.Z0, (byte) 2));
            escVar.i1.addListener(new urc(escVar, (byte) 0));
            escVar.i1.setDuration(350L);
            escVar.i1.setInterpolator(j63.f);
            escVar.i1.start();
        } else {
            escVar = this;
        }
        escVar.h1 = false;
        escVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new vrc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new wrc(this), EglBase.CONFIG_PLAIN, new fsc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            yrc yrcVar = this.o0;
            if (yrcVar != null) {
                yrcVar.a(false, false);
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
                            esc escVar = m1;
                            vsc.f(escVar.b, escVar.a, escVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                vsc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (vsc.d() != null) {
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
                            vsc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new urc(this, (byte) 1));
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, ag6.M0(2131743004, null), false, false);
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
        final int M = pl.M(24.0f);
        final int M2 = pl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                esc escVar = esc.this;
                escVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                escVar.f0.requestLayout();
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
        animatorSet.addListener(new ik8(this, runnable, (byte) 22));
        animatorSet.start();
        pl.f3(new prc(this, (byte) 7), 133L);
    }

    public final void j(wuc wucVar, VoIPService voIPService) {
        if (!this.n0) {
            wucVar.d(2, false, false);
            wucVar.setOnBtnClickedListener(null);
            wucVar.setEnabled(false);
            return;
        }
        wucVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            wucVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            wucVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        wucVar.setOnBtnClickedListener(new wa8(this, voIPService, wucVar, (byte) 19));
    }

    public final void k(wuc wucVar, VoIPService voIPService, boolean z) {
        wucVar.d(1, voIPService.isMicMute(), false);
        mrc mrcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = mrcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            mrcVar.L = f;
            mrcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = mrcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            mrcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(mrcVar.h0);
            mrcVar.g0.setDuration(150L);
            mrcVar.g0.start();
        }
        wucVar.setOnBtnClickedListener(new orc(this, (byte) 4));
    }

    public final void l(final wuc wucVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            wucVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            wucVar.d(5, true, false);
        } else {
            wucVar.d(5, false, false);
            i = 1;
        }
        wucVar.setEnabled(true);
        wucVar.setOnBtnClickedListener(new uuc() {
            @Override
            public final void c(vuc vucVar) {
                if (VoIPService.getSharedInstance() != null) {
                    esc escVar = esc.this;
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(escVar.b, false, Integer.valueOf(i));
                    escVar.l(wucVar, voIPService);
                }
            }
        });
    }

    public final void m(wuc wucVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    wucVar.d(3, false, z);
                } else {
                    wucVar.d(3, false, z);
                }
            } else {
                wucVar.d(3, true, z);
            }
            wucVar.setOnBtnClickedListener(new orc(this, (byte) 5));
            wucVar.setEnabled(true);
            return;
        }
        wucVar.d(3, true, false);
        wucVar.setOnClickListener(null);
        wucVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ds5 ds5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ds5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ds5 ds5Var2 = this.E;
                        if (z2) {
                            ds5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        } else {
                            ds5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-pl.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(j63.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(pl.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ds5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(j63.f).setListener(new urc(this, (byte) 8)).start();
            }
        } else {
            ds5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ds5 ds5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ds5Var3.setVisibility(i);
        }
        ds5 ds5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ds5Var4.setTag(num);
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
        wsc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        ouc oucVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (oucVar = this.w) != null) {
            int i2 = oucVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                pl.f3(new eqc(this, i, (byte) 1), 400L);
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
        qd qdVar = new qd(0, null, this.b);
        boolean[] zArr = new boolean[3];
        qdVar.S = ag6.M0(2131743001, null);
        qdVar.U = charSequence;
        qdVar.m0 = ag6.M0(2131747505, null);
        qdVar.n0 = null;
        qdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) qdVar.c(-(i + 1))) != null) {
                jwb.X(textView, lvb.q7, qdVar.j1);
            }
        }
        qdVar.setCanceledOnTouchOutside(true);
        qdVar.setOnDismissListener(new rg8(this, (byte) 15));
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
        mrc mrcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (mrcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    mrc mrcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(mrcVar2, View.ALPHA, mrcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        mrc mrcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(mrcVar3, View.SCALE_X, mrcVar3.getScaleX(), 0.7f);
                        mrc mrcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(mrcVar4, View.SCALE_Y, mrcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new urc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(j63.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                mrcVar.setVisibility(8);
            }
        } else {
            if (mrcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            mrc mrcVar5 = this.Z;
            if (z) {
                if (mrcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                mrcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                mrc mrcVar6 = this.Z;
                if (mrcVar6.E < 0.0f) {
                    mrcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            mrc mrcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            mrcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            prc prcVar = this.S0;
            pl.r(prcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                pl.f3(prcVar, 3000L);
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
                    M0 = ag6.M0(2131754727, null);
                } else {
                    M0 = ag6.M0(2131754728, null);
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
                    yrc yrcVar = new yrc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = yrcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        yrcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                Transition duration = new i7((byte) 4).setDuration(250L);
                j63 j63Var = j63.f;
                transitionSet.addTransition(duration.setInterpolator(j63Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(j63Var));
                transitionSet.excludeChildren(cuc.class, true);
                transitionSet.excludeChildren(wuc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, ag6.M0(2131743004, null), false, z);
                this.n.setOnClickListener(new qrc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esc.v(boolean):void");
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
        c51 c51Var = this.L;
        if (i2 != i) {
            pl.N3(c51Var, i);
        } else {
            c51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(mo2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(mo2.o(-16777216, (int) (127.5f * this.F0)));
        zrc zrcVar = this.s;
        if (zrcVar != null) {
            zrcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
