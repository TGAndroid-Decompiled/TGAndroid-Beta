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
public final class hyc implements VoIPService.StateListener, tw7 {
    public static hyc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public xu5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public zzc G;
    public boolean G0;
    public gyc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public j51 L;
    public int M;
    public uyc M0;
    public toc N;
    public t0d N0;
    public d1c O;
    public t0d O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public w8 Q;
    public qp0 R;
    public boolean R0;
    public h7 S;
    public TextView T;
    public jy0 U;
    public boolean U0;
    public q64 V;
    public float V0;
    public float W0;
    public float X0;
    public dyc Y;
    public float Y0;
    public oxc Z;
    public float Z0;
    public final int a;
    public oxc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public qzb c0;
    public float c1;
    public final TLRPC.User d;
    public c0d d0;
    public int d1;
    public a1d e;
    public c0d e0;
    public int e1;
    public a1d f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public a1d h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public exc j0;
    public boolean j1;
    public c0d k1;
    public boolean l1;
    public boolean m0;
    public eyc n;
    public boolean n0;
    public byc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public cyc s;
    public boolean s0;
    public float t0;
    public ayc u0;
    public int v0;
    public s0d w;
    public AccessibilityManager w0;
    public p0d x;
    public u0d y;
    public boolean z0;
    public final dxc r = new dxc();
    public final mf0[] W = new mf0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final qo L0 = new qo((int[]) null);
    public final wlb Q0 = new wlb(this, (byte) 21);
    public final rxc S0 = new rxc(this, (byte) 12);
    public final rxc T0 = new rxc(this, (byte) 13);
    public float f1 = 1.0f;

    public hyc(int i) {
        this.a = i;
        this.c = pk7.u1(i).Z1(Long.valueOf(znc.h(i).e()));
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
        xw7.e().b(this, xw7.W4);
        xw7.f(i).b(this, xw7.U4);
        xw7.e().b(this, xw7.q4);
        xw7.e().b(this, xw7.F2);
        xw7.e().b(this, xw7.O5);
    }

    public static void h(int[] iArr, int i) {
        hyc hycVar = m1;
        if (hycVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    hycVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    hycVar.i(new g4b((byte) 11));
                } else if (!hycVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    syc.h(hycVar.b, new rxc(hycVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    hycVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    hycVar.t();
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
        hyc hycVar = m1;
        if (hycVar != null && hycVar.u0.getParent() == null) {
            hyc hycVar2 = m1;
            if (hycVar2 != null) {
                hycVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                ayc aycVar = m1.u0;
                if (aycVar != null) {
                    aycVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (yyc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                hyc hycVar3 = new hyc(i);
                hycVar3.b = activity;
                m1 = hycVar3;
                ayc aycVar2 = new ayc(activity, !z, hycVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                aycVar2.setLockOnScreen(m1.J0);
                hycVar3.u0 = aycVar2;
                qxc qxcVar = new qxc(hycVar3, (byte) 3);
                WeakHashMap weakHashMap = cvc.a;
                uuc.i(aycVar2, qxcVar);
                ((WindowManager) activity.getSystemService("window")).addView(aycVar2, m0d.a());
                hycVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                hycVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                cyc cycVar = new cyc(hycVar3, activity);
                cycVar.setClipToPadding(false);
                cycVar.setClipChildren(false);
                cycVar.setBackgroundColor(-16777216);
                hycVar3.x();
                hycVar3.s = cycVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                dxc dxcVar = hycVar3.r;
                hycVar3.w = new s0d(activity, z2, dxcVar);
                c0d c0dVar = new c0d(activity, false, true, false, false);
                hycVar3.d0 = c0dVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                c0dVar.d.setScalingType(scalingType);
                hycVar3.d0.d.setEnableHardwareScaler(true);
                hycVar3.d0.d.setRotateTextureWithScreen(true);
                hycVar3.d0.b0 = (byte) 1;
                cycVar.addView(hycVar3.w, o6f.c(-1.0f, -1));
                TLRPC.User user = hycVar3.d;
                p0d p0dVar = new p0d(activity, user, dxcVar);
                hycVar3.x = p0dVar;
                cycVar.addView(p0dVar, o6f.c(-1.0f, -1));
                ?? view = new View(activity);
                if (nf6.e(512)) {
                    int i3 = p0c.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new nza(0);
                    }
                }
                hycVar3.y = view;
                cycVar.addView((View) view, o6f.c(220.0f, -1));
                cycVar.addView(hycVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new hf0(orientation, new int[]{-14994098, -14328963}).f(mnd.S0(1), new t2c(hycVar3, (byte) 1), 0L);
                oxc oxcVar = new oxc(activity);
                hycVar3.Z = oxcVar;
                oxcVar.setDelegate(new qxc(hycVar3, (byte) 2));
                hycVar3.Z.d(1.0f, 1.0f);
                hycVar3.b0 = true;
                c0d c0dVar2 = new c0d(activity, true, false);
                hycVar3.e0 = c0dVar2;
                c0dVar2.d.setIsCamera(true);
                hycVar3.e0.d.setUseCameraRotation(true);
                hycVar3.Z.setOnTapListener(new sxc(hycVar3, (byte) 1));
                hycVar3.e0.d.setMirror(true);
                hycVar3.Z.addView(hycVar3.e0);
                oxc oxcVar2 = new oxc(activity);
                hycVar3.a0 = oxcVar2;
                oxcVar2.T = true;
                oxcVar2.c(true, false);
                qzb qzbVar = new qzb(activity);
                hycVar3.c0 = qzbVar;
                qzbVar.setEnableHardwareScaler(true);
                hycVar3.c0.setIsCamera(false);
                hycVar3.c0.setFpsReduction(30.0f);
                hycVar3.c0.setScalingType(scalingType);
                hycVar3.a0.addView(hycVar3.c0, o6f.e(-1, -2, 17));
                hycVar3.a0.setOnTapListener(new sxc(hycVar3, (byte) 2));
                hycVar3.a0.setVisibility(8);
                cycVar.addView(hycVar3.Z, o6f.c(-2.0f, -2));
                cycVar.addView(hycVar3.a0);
                View view2 = new View(activity);
                hycVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, fp2.p(-16777216, 127)}));
                cycVar.addView(hycVar3.h0, o6f.e(-1, 160, 80));
                View view3 = new View(activity);
                hycVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{fp2.p(-16777216, 102), 0}));
                cycVar.addView(hycVar3.i0, o6f.e(-1, 160, 48));
                d1c d1cVar = new d1c((byte) 21, activity, hycVar3);
                hycVar3.O = d1cVar;
                d1cVar.setOrientation(0);
                hycVar3.O.setPadding(0, 0, 0, bm.M(30.0f));
                hycVar3.O.setClipToPadding(false);
                hycVar3.O.setContentDescription(wi6.M0(2131742775, null));
                hycVar3.O.setOnClickListener(new sxc(hycVar3, (byte) 3));
                hycVar3.Q = new w8(activity, dxcVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                hycVar3.P = frameLayout;
                frameLayout.addView(hycVar3.Q, o6f.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                hycVar3.P.setVisibility(8);
                hycVar3.P.setOnClickListener(new sxc(hycVar3, (byte) 4));
                h7 h7Var = new h7(activity, dxcVar);
                hycVar3.S = h7Var;
                h7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                hycVar3.T = textView;
                textView.setText(wi6.M0(2131742964, null));
                hycVar3.T.setTextSize(1, 15.0f);
                hycVar3.T.setTypeface(bm.o());
                hycVar3.T.setTextColor(-1);
                hycVar3.T.setGravity(17);
                jy0 jy0Var = new jy0((byte) 9, activity, hycVar3);
                hycVar3.U = jy0Var;
                jy0Var.setTextSize(1, 15.0f);
                hycVar3.U.setTextColor(-1);
                hycVar3.U.setGravity(17);
                hycVar3.U.setText(wi6.a0("CallEmojiKeyTooltip", null, 2131752602, TextUtils.ellipsize(moc.k(user, true), hycVar3.U.getPaint(), bm.M(300.0f), TextUtils.TruncateAt.END)));
                hycVar3.S.setVisibility(8);
                hycVar3.S.addView(hycVar3.T);
                hycVar3.S.addView(hycVar3.U, o6f.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                hycVar3.S.setPadding(bm.M(18.0f), bm.M(80.0f), bm.M(18.0f), bm.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    mf0 mf0Var = new mf0(activity);
                    mf0[] mf0VarArr = hycVar3.W;
                    mf0VarArr[i6] = mf0Var;
                    mf0VarArr[i6].getImageReceiver().S0 = true;
                    d1c d1cVar2 = hycVar3.O;
                    mf0 mf0Var2 = mf0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    d1cVar2.addView(mf0Var2, o6f.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                dyc dycVar = new dyc(hycVar3, activity);
                hycVar3.Y = dycVar;
                dycVar.setOrientation(1);
                hycVar3.Y.setFocusable(true);
                hycVar3.Y.setFocusableInTouchMode(true);
                hycVar3.E = new xu5(activity);
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.q(user);
                xu5 xu5Var = hycVar3.E;
                int i7 = hycVar3.a;
                xu5Var.b.n(gu5.m(i7, 0, user), null, ad0Var, user);
                hycVar3.E.setRoundRadius(bm.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                hycVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                hycVar3.F.setText(sy3.m(yx2.m(0, user.first_name, user.last_name), hycVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                hycVar3.F.setMaxLines(2);
                hycVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                hycVar3.F.setTextColor(-1);
                hycVar3.F.setGravity(1);
                hycVar3.F.setImportantForAccessibility(2);
                hycVar3.Y.addView(hycVar3.F, o6f.t(-2, -2, 1, 8, 0, 8, 6));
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
                qy8 qy8Var = new qy8(frameLayout2, activity, dxcVar);
                qy8Var.setTextSize(1, 15.0f);
                qy8Var.setTextColor(-1);
                qy8Var.setGravity(1);
                qy8Var.setPadding(bm.M(12.0f), bm.M(2.0f), bm.M(12.0f), bm.M(2.0f));
                qy8Var.setText(wi6.M0(2131742690, null));
                frameLayout3.addView(qy8Var, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, o6f.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, o6f.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131742726, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new lxc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                d0d d0dVar = new d0d(activity);
                frameLayout2.d = d0dVar;
                frameLayout2.addView(d0dVar, o6f.c(-2.0f, -1));
                hycVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = cvc.a;
                frameLayout2.setImportantForAccessibility(4);
                hycVar3.Y.addView(hycVar3.G, o6f.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    gyc gycVar = new gyc(activity);
                    hycVar3.H = gycVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            gycVar.setVisibility(8);
                            hycVar3.Y.addView(hycVar3.H, o6f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    rd0 rd0Var = gycVar.b;
                    rd0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        rd0Var.j(i11, i7, pk7.u1(i7).d2(qi3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    rd0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && qi3.n(groupParticipants.get(0).peer) == j2))) {
                        gycVar.setVisibility(8);
                    } else {
                        gycVar.c = new dxb(wi6.H(',', "Participants", max), 14.0f, bm.o());
                        gycVar.setVisibility(0);
                        gycVar.invalidate();
                    }
                    hycVar3.Y.addView(hycVar3.H, o6f.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                hycVar3.Y.setClipChildren(false);
                hycVar3.Y.setClipToPadding(false);
                hycVar3.Y.setPadding(0, 0, 0, bm.M(15.0f));
                hycVar3.V = new q64(activity);
                hycVar3.R = new qp0(activity, dxcVar);
                hycVar3.V.setAlpha(0.0f);
                hycVar3.R.setVisibility(8);
                cycVar.addView(hycVar3.E, o6f.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.Y, o6f.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.P, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.S, o6f.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.O, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.V, o6f.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                cycVar.addView(hycVar3.R, o6f.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                hycVar3.j0 = new exc(activity);
                hycVar3.e = new a1d(activity, dxcVar);
                hycVar3.f = new a1d(activity, dxcVar);
                hycVar3.h = new a1d(activity, dxcVar);
                hycVar3.n = new f0d(activity, 52.0f);
                hycVar3.e.setTranslationY(bm.M(100.0f));
                hycVar3.e.setScaleX(0.0f);
                hycVar3.e.setScaleY(0.0f);
                hycVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                hycVar3.f.setTranslationY(bm.M(100.0f));
                hycVar3.f.setScaleX(0.0f);
                hycVar3.f.setScaleY(0.0f);
                hycVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                hycVar3.h.setTranslationY(bm.M(100.0f));
                hycVar3.h.setScaleX(0.0f);
                hycVar3.h.setScaleY(0.0f);
                hycVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                hycVar3.n.setTranslationY(bm.M(100.0f));
                hycVar3.n.setScaleX(0.0f);
                hycVar3.n.setScaleY(0.0f);
                hycVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                hycVar3.j0.addView(hycVar3.e);
                hycVar3.j0.addView(hycVar3.f);
                hycVar3.j0.addView(hycVar3.h);
                hycVar3.j0.addView(hycVar3.n);
                o4 o4Var = new o4(activity);
                hycVar3.f0 = o4Var;
                o4Var.setListener(new fyc(hycVar3));
                hycVar3.f0.setScaleX(1.15f);
                hycVar3.f0.setScaleY(1.15f);
                cycVar.addView(hycVar3.j0, o6f.e(-1, -2, 80));
                if (bm.S1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                cycVar.addView(hycVar3.f0, o6f.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                hycVar3.J = imageView;
                imageView.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
                hycVar3.J.setImageResource(2131232059);
                hycVar3.J.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                cycVar.addView(hycVar3.J, o6f.e(56, 56, 53));
                cdf.a(hycVar3.J);
                ImageView imageView2 = new ImageView(activity);
                hycVar3.I = imageView2;
                imageView2.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
                hycVar3.I.setImageResource(2131232094);
                hycVar3.I.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                hycVar3.I.setContentDescription(wi6.M0(2131753742, null));
                cycVar.addView(hycVar3.I, o6f.e(56, 56, 51));
                cdf.a(hycVar3.I);
                j51 j51Var = new j51(activity, (byte) 5);
                hycVar3.L = j51Var;
                j51Var.setContentDescription(wi6.M0(2131742712, null));
                hycVar3.L.setBackground(p0c.d0(fp2.p(-1, 76), 1, -1));
                hycVar3.L.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
                cycVar.addView(hycVar3.L, o6f.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                hycVar3.L.setAlpha(0.0f);
                hycVar3.L.setOnClickListener(new sxc(hycVar3, (byte) 5));
                hycVar3.I.setOnClickListener(new sxc(hycVar3, (byte) 6));
                hycVar3.J.setOnClickListener(new sub(hycVar3, activity, (byte) 16));
                if (hycVar3.u0.b) {
                    hycVar3.I.setVisibility(8);
                    hycVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = dxcVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new j7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(bm.M(14.0f));
                hycVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                hycVar3.M0.setOnViewsUpdated(new rxc(hycVar3, (byte) 5));
                cycVar.addView(hycVar3.M0, o6f.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                t0d t0dVar = new t0d(activity, 3, dxcVar, true);
                t0dVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                t0dVar.L = alignment;
                t0dVar.d = -1L;
                t0dVar.r0 = new rxc(hycVar3, (byte) 6);
                t0dVar.U = true;
                t0dVar.h = bm.M(320.0f);
                t0dVar.e = true;
                t0dVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                t0dVar.r(8.0f);
                hycVar3.N0 = t0dVar;
                t0dVar.u(wi6.M0(2131743731, null));
                cycVar.addView(hycVar3.N0, o6f.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                t0d t0dVar2 = new t0d(activity, 1, dxcVar, false);
                t0dVar2.q(true);
                t0dVar2.L = alignment;
                t0dVar2.d = 4000L;
                t0dVar2.U = true;
                t0dVar2.h = bm.M(320.0f);
                t0dVar2.e = true;
                t0dVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                t0dVar2.r(8.0f);
                hycVar3.O0 = t0dVar2;
                t0dVar2.u(wi6.M0(2131742775, null));
                cycVar.addView(hycVar3.O0, o6f.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                hycVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!hycVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        hycVar3.U0 = z3;
                    }
                    hycVar3.f();
                }
                aycVar2.addView(cycVar);
                if (z) {
                    hycVar3.F0 = 0.0f;
                    hycVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        hycVar3.d0.setStub(yyc.d().s);
                        hycVar3.e0.setStub(yyc.d().r);
                    }
                    hycVar3.u0.setAlpha(0.0f);
                    hycVar3.y();
                    hycVar3.E0 = true;
                    yyc.T = true;
                    if (yyc.V == null) {
                        hycVar3.L0.d();
                        bm.h3(new rxc(hycVar3, (byte) 11), 32L);
                    } else {
                        yyc.U.getClass();
                        throw null;
                    }
                } else {
                    hycVar3.F0 = 1.0f;
                    hycVar3.x();
                }
                zyc.b();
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
        float f9 = yyc.d().d.x + yyc.d().F;
        float f10 = yyc.d().d.y + yyc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        yyc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        oxc oxcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = oxcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = xr1.i(yyc.d().f, 0.25f, 0.4f, (yyc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - bm.M(4.0f);
                f8 = xr1.i(yyc.d().h, 0.25f, 0.4f, (yyc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - bm.M(4.0f);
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
            measuredWidth = f9 - ((oxcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            yyc.U.getClass();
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
                hyc hycVar = hyc.this;
                hycVar.F0 = f15;
                hycVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    hycVar.Z.setScaleX(f16);
                    hycVar.Z.setScaleY(f16);
                    hycVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    hycVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    hycVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    hycVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                hycVar.d0.setScaleX(f17);
                hycVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                hycVar.d0.setTranslationX(f19);
                hycVar.d0.setTranslationY(f20);
                hycVar.d0.setRoundCorners(((bm.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!hycVar.Z.Q) {
                    hycVar.e0.d(false, floatValue);
                }
                hycVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        xw7.e().n(this, xw7.W4);
        xw7.f(this.a).n(this, xw7.U4);
        xw7.e().n(this, xw7.q4);
        xw7.e().n(this, xw7.F2);
        xw7.e().n(this, xw7.O5);
        toc tocVar = this.N;
        if (tocVar != null) {
            tocVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            p0d p0dVar = this.x;
            if (p0dVar.L && z != p0dVar.F) {
                p0dVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                p0dVar.c = ofFloat;
                ofFloat.addUpdateListener(new o0d(p0dVar, (byte) 1));
                p0dVar.c.setInterpolator(a73.f);
                p0dVar.c.setDuration(200L);
                p0dVar.c.start();
            }
            if (z) {
                int i = hqa.c1;
                if (i < 2) {
                    hqa.c1 = i + 2;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", hqa.c1);
                    edit.apply();
                }
                this.O0.f(true);
                bm.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(bm.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(a73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(a73.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(bm.M(140.0f));
                a73 a73Var = a73.f;
                vu8.u(translationY, a73Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-bm.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new xxc(this, (byte) 3)).setInterpolator(a73Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(a73.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                a73 a73Var2 = a73.f;
                duration.setInterpolator(a73Var2).setListener(new xk4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(a73Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-bm.M(120.0f)).setListener(new xxc(this, (byte) 4)).setDuration(250L).setInterpolator(a73Var2).start();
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
        if (i == xw7.U4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == xw7.q4) {
            v(true);
        } else if (i == xw7.F2) {
            this.u0.b();
        } else if (i == xw7.W4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == xw7.O5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        hyc hycVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            hycVar = this;
            ofFloat.addUpdateListener(new hx4(hycVar, this.f1, this.Y0, this.Z0, (byte) 2));
            hycVar.i1.addListener(new xxc(hycVar, (byte) 0));
            hycVar.i1.setDuration(350L);
            hycVar.i1.setInterpolator(a73.f);
            hycVar.i1.start();
        } else {
            hycVar = this;
        }
        hycVar.h1 = false;
        hycVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new yxc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new zxc(this), EglBase.CONFIG_PLAIN, new iyc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            byc bycVar = this.o0;
            if (bycVar != null) {
                bycVar.a(false, false);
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
                            hyc hycVar = m1;
                            yyc.f(hycVar.b, hycVar.a, hycVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                yyc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (yyc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            a73 a73Var = a73.f;
                            duration.setInterpolator(a73Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(a73Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).start();
                            yyc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new xxc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(a73Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, wi6.M0(2131742884, null), false, false);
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
                hyc hycVar = hyc.this;
                hycVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                hycVar.f0.requestLayout();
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
        animatorSet.addListener(new sa8(this, runnable, (byte) 24));
        animatorSet.start();
        bm.h3(new rxc(this, (byte) 7), 133L);
    }

    public final void j(a1d a1dVar, VoIPService voIPService) {
        if (!this.n0) {
            a1dVar.d(2, false, false);
            a1dVar.setOnBtnClickedListener(null);
            a1dVar.setEnabled(false);
            return;
        }
        a1dVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            a1dVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            a1dVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        a1dVar.setOnBtnClickedListener(new ve8(this, voIPService, a1dVar, (byte) 19));
    }

    public final void k(a1d a1dVar, VoIPService voIPService, boolean z) {
        a1dVar.d(1, voIPService.isMicMute(), false);
        oxc oxcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = oxcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            oxcVar.L = f;
            oxcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = oxcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            oxcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(oxcVar.h0);
            oxcVar.g0.setDuration(150L);
            oxcVar.g0.start();
        }
        a1dVar.setOnBtnClickedListener(new qxc(this, (byte) 4));
    }

    public final void l(final a1d a1dVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            a1dVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            a1dVar.d(5, true, false);
        } else {
            a1dVar.d(5, false, false);
            i = 1;
        }
        a1dVar.setEnabled(true);
        a1dVar.setOnBtnClickedListener(new y0d() {
            @Override
            public final void c(z0d z0dVar) {
                if (VoIPService.getSharedInstance() != null) {
                    hyc hycVar = hyc.this;
                    bm.r(hycVar.S0);
                    hycVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(hycVar.b, false, Integer.valueOf(i));
                    hycVar.l(a1dVar, voIPService);
                }
            }
        });
    }

    public final void m(a1d a1dVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    a1dVar.d(3, false, z);
                } else {
                    a1dVar.d(3, false, z);
                }
            } else {
                a1dVar.d(3, true, z);
            }
            a1dVar.setOnBtnClickedListener(new qxc(this, (byte) 5));
            a1dVar.setEnabled(true);
            return;
        }
        a1dVar.d(3, true, false);
        a1dVar.setOnClickListener(null);
        a1dVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        xu5 xu5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (xu5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        xu5 xu5Var2 = this.E;
                        if (z2) {
                            xu5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                        } else {
                            xu5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-bm.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(a73.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(bm.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (xu5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(a73.f).setListener(new xxc(this, (byte) 8)).start();
            }
        } else {
            xu5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            xu5 xu5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            xu5Var3.setVisibility(i);
        }
        xu5 xu5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        xu5Var4.setTag(num);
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
        zyc.b();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        s0d s0dVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (s0dVar = this.w) != null) {
            int i2 = s0dVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                bm.h3(new tpc(this, i, (byte) 2), 400L);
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
        deVar.S = wi6.M0(2131742881, null);
        deVar.U = charSequence;
        deVar.m0 = wi6.M0(2131747424, null);
        deVar.n0 = null;
        deVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) deVar.d(-(i + 1))) != null) {
                r1c.X(textView, p0c.k7, deVar.j1);
            }
        }
        deVar.setCanceledOnTouchOutside(true);
        deVar.setOnDismissListener(new qk8(this, (byte) 16));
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
        oxc oxcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (oxcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    oxc oxcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(oxcVar2, View.ALPHA, oxcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        oxc oxcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(oxcVar3, View.SCALE_X, oxcVar3.getScaleX(), 0.7f);
                        oxc oxcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(oxcVar4, View.SCALE_Y, oxcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new xxc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(a73.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                oxcVar.setVisibility(8);
            }
        } else {
            if (oxcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            oxc oxcVar5 = this.Z;
            if (z) {
                if (oxcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                oxcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                oxc oxcVar6 = this.Z;
                if (oxcVar6.E < 0.0f) {
                    oxcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            oxc oxcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            oxcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            rxc rxcVar = this.S0;
            bm.r(rxcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                bm.h3(rxcVar, 3000L);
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
                    M0 = wi6.M0(2131754727, null);
                } else {
                    M0 = wi6.M0(2131754728, null);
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
                    byc bycVar = new byc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = bycVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        bycVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                a73 a73Var = a73.f;
                transitionSet.addTransition(duration.setInterpolator(a73Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(a73Var));
                transitionSet.excludeChildren(f0d.class, true);
                transitionSet.excludeChildren(a1d.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, wi6.M0(2131742884, null), false, z);
                this.n.setOnClickListener(new sxc(this, (byte) 0));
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

    public final void v(boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyc.v(boolean):void");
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
        j51 j51Var = this.L;
        if (i2 != i) {
            bm.P3(j51Var, i);
        } else {
            j51Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(fp2.p(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(fp2.p(-16777216, (int) (127.5f * this.F0)));
        cyc cycVar = this.s;
        if (cycVar != null) {
            cycVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hyc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
