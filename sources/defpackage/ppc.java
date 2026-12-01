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
public final class ppc implements VoIPService.StateListener, gr7 {
    public static ppc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ar5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public hrc G;
    public boolean G0;
    public opc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public p41 L;
    public int M;
    public cqc M0;
    public sgc N;
    public asc N0;
    public ntb O;
    public asc O0;
    public FrameLayout P;
    public ValueAnimator P0;
    public t8 Q;
    public uo0 R;
    public boolean R0;
    public f7 S;
    public TextView T;
    public qx0 U;
    public boolean U0;
    public z44 V;
    public float V0;
    public float W0;
    public float X0;
    public lpc Y;
    public float Y0;
    public woc Z;
    public float Z0;
    public final int a;
    public woc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public bsb c0;
    public float c1;
    public final TLRPC.User d;
    public krc d0;
    public int d1;
    public hsc e;
    public krc e0;
    public int e1;
    public hsc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public hsc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public loc j0;
    public boolean j1;
    public krc k1;
    public boolean l1;
    public boolean m0;
    public mpc n;
    public boolean n0;
    public jpc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public kpc s;
    public boolean s0;
    public float t0;
    public ipc u0;
    public int v0;
    public zrc w;
    public AccessibilityManager w0;
    public wrc x;
    public bsc y;
    public boolean z0;
    public final koc r = new koc();
    public final ne0[] W = new ne0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final on L0 = new on((int[]) null);
    public final v1c Q0 = new v1c(this, (byte) 12);
    public final zoc S0 = new zoc(this, (byte) 12);
    public final zoc T0 = new zoc(this, (byte) 13);
    public float f1 = 1.0f;

    public ppc(int i) {
        this.a = i;
        this.c = fg7.s1(i).X1(Long.valueOf(yfc.h(i).e()));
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
        kr7.e().b(this, kr7.R4);
        kr7.f(i).b(this, kr7.P4);
        kr7.e().b(this, kr7.l4);
        kr7.e().b(this, kr7.D2);
        kr7.e().b(this, kr7.J5);
    }

    public static void h(int[] iArr, int i) {
        ppc ppcVar = m1;
        if (ppcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    ppcVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    ppcVar.i(new kxa((byte) 10));
                } else if (!ppcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    aqc.h(ppcVar.b, new zoc(ppcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    ppcVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    ppcVar.t();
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
        ppc ppcVar = m1;
        if (ppcVar != null && ppcVar.u0.getParent() == null) {
            ppc ppcVar2 = m1;
            if (ppcVar2 != null) {
                ppcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                ipc ipcVar = m1.u0;
                if (ipcVar != null) {
                    ipcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (gqc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                ppc ppcVar3 = new ppc(i);
                ppcVar3.b = activity;
                m1 = ppcVar3;
                ipc ipcVar2 = new ipc(activity, !z, ppcVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                ipcVar2.setLockOnScreen(m1.J0);
                ppcVar3.u0 = ipcVar2;
                yoc yocVar = new yoc(ppcVar3, (byte) 3);
                WeakHashMap weakHashMap = imc.a;
                amc.i(ipcVar2, yocVar);
                ((WindowManager) activity.getSystemService("window")).addView(ipcVar2, trc.a());
                ppcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                ppcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                kpc kpcVar = new kpc(ppcVar3, activity);
                kpcVar.setClipToPadding(false);
                kpcVar.setClipChildren(false);
                kpcVar.setBackgroundColor(-16777216);
                ppcVar3.x();
                ppcVar3.s = kpcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                koc kocVar = ppcVar3.r;
                ppcVar3.w = new zrc(activity, z2, kocVar);
                krc krcVar = new krc(activity, false, true, false, false);
                ppcVar3.d0 = krcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                krcVar.d.setScalingType(scalingType);
                ppcVar3.d0.d.setEnableHardwareScaler(true);
                ppcVar3.d0.d.setRotateTextureWithScreen(true);
                ppcVar3.d0.b0 = (byte) 1;
                kpcVar.addView(ppcVar3.w, rxe.c(-1.0f, -1));
                TLRPC.User user = ppcVar3.d;
                wrc wrcVar = new wrc(activity, user, kocVar);
                ppcVar3.x = wrcVar;
                kpcVar.addView(wrcVar, rxe.c(-1.0f, -1));
                ?? view = new View(activity);
                if (mb6.e(512)) {
                    int i3 = zsb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new ssa(0);
                    }
                }
                ppcVar3.y = view;
                kpcVar.addView((View) view, rxe.c(220.0f, -1));
                kpcVar.addView(ppcVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new ie0(orientation, new int[]{-14994098, -14328963}).f(xl6.J0(1), new yub(ppcVar3, (byte) 1), 0L);
                woc wocVar = new woc(activity);
                ppcVar3.Z = wocVar;
                wocVar.setDelegate(new yoc(ppcVar3, (byte) 2));
                ppcVar3.Z.d(1.0f, 1.0f);
                ppcVar3.b0 = true;
                krc krcVar2 = new krc(activity, true, false);
                ppcVar3.e0 = krcVar2;
                krcVar2.d.setIsCamera(true);
                ppcVar3.e0.d.setUseCameraRotation(true);
                ppcVar3.Z.setOnTapListener(new apc(ppcVar3, (byte) 1));
                ppcVar3.e0.d.setMirror(true);
                ppcVar3.Z.addView(ppcVar3.e0);
                woc wocVar2 = new woc(activity);
                ppcVar3.a0 = wocVar2;
                wocVar2.T = true;
                wocVar2.c(true, false);
                bsb bsbVar = new bsb(activity);
                ppcVar3.c0 = bsbVar;
                bsbVar.setEnableHardwareScaler(true);
                ppcVar3.c0.setIsCamera(false);
                ppcVar3.c0.setFpsReduction(30.0f);
                ppcVar3.c0.setScalingType(scalingType);
                ppcVar3.a0.addView(ppcVar3.c0, rxe.e(-1, -2, 17));
                ppcVar3.a0.setOnTapListener(new apc(ppcVar3, (byte) 2));
                ppcVar3.a0.setVisibility(8);
                kpcVar.addView(ppcVar3.Z, rxe.c(-2.0f, -2));
                kpcVar.addView(ppcVar3.a0);
                View view2 = new View(activity);
                ppcVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, yn2.o(-16777216, 127)}));
                kpcVar.addView(ppcVar3.h0, rxe.e(-1, 160, 80));
                View view3 = new View(activity);
                ppcVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{yn2.o(-16777216, 102), 0}));
                kpcVar.addView(ppcVar3.i0, rxe.e(-1, 160, 48));
                ntb ntbVar = new ntb((byte) 23, activity, ppcVar3);
                ppcVar3.O = ntbVar;
                ntbVar.setOrientation(0);
                ppcVar3.O.setPadding(0, 0, 0, gl.M(30.0f));
                ppcVar3.O.setClipToPadding(false);
                ppcVar3.O.setContentDescription(ue6.M0(2131742946, null));
                ppcVar3.O.setOnClickListener(new apc(ppcVar3, (byte) 3));
                ppcVar3.Q = new t8(activity, kocVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                ppcVar3.P = frameLayout;
                frameLayout.addView(ppcVar3.Q, rxe.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                ppcVar3.P.setVisibility(8);
                ppcVar3.P.setOnClickListener(new apc(ppcVar3, (byte) 4));
                f7 f7Var = new f7(activity, kocVar);
                ppcVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                ppcVar3.T = textView;
                textView.setText(ue6.M0(2131743135, null));
                ppcVar3.T.setTextSize(1, 15.0f);
                ppcVar3.T.setTypeface(gl.o());
                ppcVar3.T.setTextColor(-1);
                ppcVar3.T.setGravity(17);
                qx0 qx0Var = new qx0((byte) 9, activity, ppcVar3);
                ppcVar3.U = qx0Var;
                qx0Var.setTextSize(1, 15.0f);
                ppcVar3.U.setTextColor(-1);
                ppcVar3.U.setGravity(17);
                ppcVar3.U.setText(ue6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(lgc.k(user, true), ppcVar3.U.getPaint(), gl.M(300.0f), TextUtils.TruncateAt.END)));
                ppcVar3.S.setVisibility(8);
                ppcVar3.S.addView(ppcVar3.T);
                ppcVar3.S.addView(ppcVar3.U, rxe.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                ppcVar3.S.setPadding(gl.M(18.0f), gl.M(80.0f), gl.M(18.0f), gl.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    ne0 ne0Var = new ne0(activity);
                    ne0[] ne0VarArr = ppcVar3.W;
                    ne0VarArr[i6] = ne0Var;
                    ne0VarArr[i6].getImageReceiver().S0 = true;
                    ntb ntbVar2 = ppcVar3.O;
                    ne0 ne0Var2 = ne0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    ntbVar2.addView(ne0Var2, rxe.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                lpc lpcVar = new lpc(ppcVar3, activity);
                ppcVar3.Y = lpcVar;
                lpcVar.setOrientation(1);
                ppcVar3.Y.setFocusable(true);
                ppcVar3.Y.setFocusableInTouchMode(true);
                ppcVar3.E = new ar5(activity);
                bc0 bc0Var = new bc0((vsb) null);
                bc0Var.q(user);
                ar5 ar5Var = ppcVar3.E;
                int i7 = ppcVar3.a;
                ar5Var.b.n(iq5.m(i7, 0, user), null, bc0Var, user);
                ppcVar3.E.setRoundRadius(gl.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                ppcVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                ppcVar3.F.setText(yw3.m(pw2.m(0, user.first_name, user.last_name), ppcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                ppcVar3.F.setMaxLines(2);
                ppcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                ppcVar3.F.setTextColor(-1);
                ppcVar3.F.setGravity(1);
                ppcVar3.F.setImportantForAccessibility(2);
                ppcVar3.Y.addView(ppcVar3.F, rxe.t(-2, -2, 1, 8, 0, 8, 6));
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
                ss8 ss8Var = new ss8(frameLayout2, activity, kocVar);
                ss8Var.setTextSize(1, 15.0f);
                ss8Var.setTextColor(-1);
                ss8Var.setGravity(1);
                ss8Var.setPadding(gl.M(12.0f), gl.M(2.0f), gl.M(12.0f), gl.M(2.0f));
                ss8Var.setText(ue6.M0(2131742861, null));
                frameLayout3.addView(ss8Var, rxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, rxe.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, rxe.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131742897, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new toc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                lrc lrcVar = new lrc(activity);
                frameLayout2.d = lrcVar;
                frameLayout2.addView(lrcVar, rxe.c(-2.0f, -1));
                ppcVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = imc.a;
                frameLayout2.setImportantForAccessibility(4);
                ppcVar3.Y.addView(ppcVar3.G, rxe.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    opc opcVar = new opc(activity);
                    ppcVar3.H = opcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            opcVar.setVisibility(8);
                            ppcVar3.Y.addView(ppcVar3.H, rxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    sc0 sc0Var = opcVar.b;
                    sc0Var.i(min);
                    int i11 = 0;
                    while (i11 < min) {
                        sc0Var.j(i11, i7, fg7.s1(i7).b2(bh3.n(groupParticipants.get(i11).peer)));
                        i11++;
                        j = j;
                    }
                    long j2 = j;
                    sc0Var.a(false, true);
                    if (max == 1 && (groupParticipants == null || groupParticipants.size() == 0 || (groupParticipants.size() == 1 && bh3.n(groupParticipants.get(0).peer) == j2))) {
                        opcVar.setVisibility(8);
                    } else {
                        opcVar.c = new ppb(ue6.H(',', "Participants", max), 14.0f, gl.o());
                        opcVar.setVisibility(0);
                        opcVar.invalidate();
                    }
                    ppcVar3.Y.addView(ppcVar3.H, rxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                ppcVar3.Y.setClipChildren(false);
                ppcVar3.Y.setClipToPadding(false);
                ppcVar3.Y.setPadding(0, 0, 0, gl.M(15.0f));
                ppcVar3.V = new z44(activity);
                ppcVar3.R = new uo0(activity, kocVar);
                ppcVar3.V.setAlpha(0.0f);
                ppcVar3.R.setVisibility(8);
                kpcVar.addView(ppcVar3.E, rxe.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.Y, rxe.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.P, rxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.S, rxe.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.O, rxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.V, rxe.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                kpcVar.addView(ppcVar3.R, rxe.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                ppcVar3.j0 = new loc(activity);
                ppcVar3.e = new hsc(activity, kocVar);
                ppcVar3.f = new hsc(activity, kocVar);
                ppcVar3.h = new hsc(activity, kocVar);
                ppcVar3.n = new nrc(activity, 52.0f);
                ppcVar3.e.setTranslationY(gl.M(100.0f));
                ppcVar3.e.setScaleX(0.0f);
                ppcVar3.e.setScaleY(0.0f);
                ppcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                ppcVar3.f.setTranslationY(gl.M(100.0f));
                ppcVar3.f.setScaleX(0.0f);
                ppcVar3.f.setScaleY(0.0f);
                ppcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                ppcVar3.h.setTranslationY(gl.M(100.0f));
                ppcVar3.h.setScaleX(0.0f);
                ppcVar3.h.setScaleY(0.0f);
                ppcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                ppcVar3.n.setTranslationY(gl.M(100.0f));
                ppcVar3.n.setScaleX(0.0f);
                ppcVar3.n.setScaleY(0.0f);
                ppcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                ppcVar3.j0.addView(ppcVar3.e);
                ppcVar3.j0.addView(ppcVar3.f);
                ppcVar3.j0.addView(ppcVar3.h);
                ppcVar3.j0.addView(ppcVar3.n);
                o4 o4Var = new o4(activity);
                ppcVar3.f0 = o4Var;
                o4Var.setListener(new npc(ppcVar3));
                ppcVar3.f0.setScaleX(1.15f);
                ppcVar3.f0.setScaleY(1.15f);
                kpcVar.addView(ppcVar3.j0, rxe.e(-1, -2, 80));
                if (gl.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                kpcVar.addView(ppcVar3.f0, rxe.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                ppcVar3.J = imageView;
                imageView.setBackground(zsb.f0(yn2.o(-1, 76), 1, -1));
                ppcVar3.J.setImageResource(2131232053);
                ppcVar3.J.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                kpcVar.addView(ppcVar3.J, rxe.e(56, 56, 53));
                c4f.a(ppcVar3.J);
                ImageView imageView2 = new ImageView(activity);
                ppcVar3.I = imageView2;
                imageView2.setBackground(zsb.f0(yn2.o(-1, 76), 1, -1));
                ppcVar3.I.setImageResource(2131232088);
                ppcVar3.I.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                ppcVar3.I.setContentDescription(ue6.M0(2131753741, null));
                kpcVar.addView(ppcVar3.I, rxe.e(56, 56, 51));
                c4f.a(ppcVar3.I);
                p41 p41Var = new p41(activity, (byte) 5);
                ppcVar3.L = p41Var;
                p41Var.setContentDescription(ue6.M0(2131742883, null));
                ppcVar3.L.setBackground(zsb.f0(yn2.o(-1, 76), 1, -1));
                ppcVar3.L.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
                kpcVar.addView(ppcVar3.L, rxe.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                ppcVar3.L.setAlpha(0.0f);
                ppcVar3.L.setOnClickListener(new apc(ppcVar3, (byte) 5));
                ppcVar3.I.setOnClickListener(new apc(ppcVar3, (byte) 6));
                ppcVar3.J.setOnClickListener(new dnb(ppcVar3, activity, (byte) 15));
                if (ppcVar3.u0.b) {
                    ppcVar3.I.setVisibility(8);
                    ppcVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = kocVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(gl.M(14.0f));
                ppcVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                ppcVar3.M0.setOnViewsUpdated(new zoc(ppcVar3, (byte) 5));
                kpcVar.addView(ppcVar3.M0, rxe.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                asc ascVar = new asc(activity, 3, kocVar, true);
                ascVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                ascVar.L = alignment;
                ascVar.d = -1L;
                ascVar.r0 = new zoc(ppcVar3, (byte) 6);
                ascVar.U = true;
                ascVar.h = gl.M(320.0f);
                ascVar.e = true;
                ascVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                ascVar.r(8.0f);
                ppcVar3.N0 = ascVar;
                ascVar.u(ue6.M0(2131743899, null));
                kpcVar.addView(ppcVar3.N0, rxe.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                asc ascVar2 = new asc(activity, 1, kocVar, false);
                ascVar2.q(true);
                ascVar2.L = alignment;
                ascVar2.d = 4000L;
                ascVar2.U = true;
                ascVar2.h = gl.M(320.0f);
                ascVar2.e = true;
                ascVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                ascVar2.r(8.0f);
                ppcVar3.O0 = ascVar2;
                ascVar2.u(ue6.M0(2131742946, null));
                kpcVar.addView(ppcVar3.O0, rxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                ppcVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!ppcVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ppcVar3.U0 = z3;
                    }
                    ppcVar3.f();
                }
                ipcVar2.addView(kpcVar);
                if (z) {
                    ppcVar3.F0 = 0.0f;
                    ppcVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        ppcVar3.d0.setStub(gqc.d().s);
                        ppcVar3.e0.setStub(gqc.d().r);
                    }
                    ppcVar3.u0.setAlpha(0.0f);
                    ppcVar3.y();
                    ppcVar3.E0 = true;
                    gqc.T = true;
                    if (gqc.V == null) {
                        ppcVar3.L0.d();
                        gl.e3(new zoc(ppcVar3, (byte) 11), 32L);
                    } else {
                        gqc.U.getClass();
                        throw null;
                    }
                } else {
                    ppcVar3.F0 = 1.0f;
                    ppcVar3.x();
                }
                hqc.c();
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
        float f9 = gqc.d().d.x + gqc.d().F;
        float f10 = gqc.d().d.y + gqc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        gqc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        woc wocVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = wocVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = pp1.v(gqc.d().f, 0.25f, 0.4f, (gqc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - gl.M(4.0f);
                f8 = pp1.v(gqc.d().h, 0.25f, 0.4f, (gqc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - gl.M(4.0f);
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
            measuredWidth = f9 - ((wocVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
            measuredHeight = f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * 0.25f)) / 2.0f);
            f = 0.25f;
            z2 = true;
        }
        final float f13 = measuredWidth;
        if (this.m0) {
            f2 = gl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        final float M = (gl.M(4.0f) * 1.0f) / f;
        if (this.m0) {
            gqc.U.getClass();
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
            this.d0.setRoundCorners((gl.M(6.0f) * 1.0f) / 0.25f);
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
                ppc ppcVar = ppc.this;
                ppcVar.F0 = f15;
                ppcVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    ppcVar.Z.setScaleX(f16);
                    ppcVar.Z.setScaleY(f16);
                    ppcVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    ppcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    ppcVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    ppcVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                ppcVar.d0.setScaleX(f17);
                ppcVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                ppcVar.d0.setTranslationX(f19);
                ppcVar.d0.setTranslationY(f20);
                ppcVar.d0.setRoundCorners(((gl.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!ppcVar.Z.Q) {
                    ppcVar.e0.d(false, floatValue);
                }
                ppcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        kr7.e().n(this, kr7.R4);
        kr7.f(this.a).n(this, kr7.P4);
        kr7.e().n(this, kr7.l4);
        kr7.e().n(this, kr7.D2);
        kr7.e().n(this, kr7.J5);
        sgc sgcVar = this.N;
        if (sgcVar != null) {
            sgcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            wrc wrcVar = this.x;
            if (wrcVar.L && z != wrcVar.F) {
                wrcVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                wrcVar.c = ofFloat;
                ofFloat.addUpdateListener(new vrc(wrcVar, (byte) 1));
                wrcVar.c.setInterpolator(q53.f);
                wrcVar.c.setDuration(200L);
                wrcVar.c.start();
            }
            if (z) {
                int i = sja.b1;
                if (i < 2) {
                    sja.b1 = i + 2;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", sja.b1);
                    edit.apply();
                }
                this.O0.f(true);
                gl.r(this.S0);
                this.R0 = false;
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(0L).translationY(gl.M(48.0f)).scaleY(0.1f).scaleX(0.1f).alpha(0.0f).setDuration(200L).setInterpolator(q53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                this.P.setVisibility(0);
                this.P.setAlpha(0.0f);
                this.P.setScaleX(0.3f);
                this.P.setScaleY(0.3f);
                this.P.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(340L).setInterpolator(q53.g).start();
                ViewPropertyAnimator translationY = this.O.animate().scaleX(1.72f).scaleY(1.72f).translationY(gl.M(140.0f));
                q53 q53Var = q53.f;
                vo8.t(translationY, q53Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-gl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new epc(this, (byte) 3)).setInterpolator(q53Var).start();
            } else {
                if (this.E.getVisibility() == 0) {
                    this.E.animate().setStartDelay(50L).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(250L).setInterpolator(q53.f).start();
                }
                this.P.animate().setListener(null).cancel();
                ViewPropertyAnimator duration = this.P.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(230L);
                q53 q53Var2 = q53.f;
                duration.setInterpolator(q53Var2).setListener(new eh4(this.P)).start();
                this.O.animate().scaleX(1.0f).scaleY(1.0f).translationY(0.0f).setInterpolator(q53Var2).setDuration(280L).start();
                this.S.animate().setListener(null).cancel();
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new epc(this, (byte) 4)).setDuration(250L).setInterpolator(q53Var2).start();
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
        if (i == kr7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == kr7.l4) {
            v(true);
        } else if (i == kr7.D2) {
            this.u0.b();
        } else if (i == kr7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == kr7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        ppc ppcVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            ppcVar = this;
            ofFloat.addUpdateListener(new zu4(ppcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            ppcVar.i1.addListener(new epc(ppcVar, (byte) 0));
            ppcVar.i1.setDuration(350L);
            ppcVar.i1.setInterpolator(q53.f);
            ppcVar.i1.start();
        } else {
            ppcVar = this;
        }
        ppcVar.h1 = false;
        ppcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new fpc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new hpc(this), EglBase.CONFIG_PLAIN, new qpc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            jpc jpcVar = this.o0;
            if (jpcVar != null) {
                jpcVar.a(false, false);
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
                            ppc ppcVar = m1;
                            gqc.f(ppcVar.b, ppcVar.a, ppcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                gqc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (gqc.d() != null) {
                            ViewPropertyAnimator duration = this.L.animate().alpha(0.0f).setDuration(150L);
                            q53 q53Var = q53.f;
                            duration.setInterpolator(q53Var).start();
                            this.I.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                            this.J.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                            this.O.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                            this.Y.animate().alpha(0.0f).setDuration(150L).setInterpolator(q53Var).start();
                            this.j0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                            this.h0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                            this.i0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                            this.a0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                            this.M0.animate().alpha(0.0f).setDuration(350L).setInterpolator(q53Var).start();
                            gqc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new epc(this, (byte) 1));
                            a.setDuration(350L);
                            a.setInterpolator(q53Var);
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, ue6.M0(2131743055, null), false, false);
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
        final int M = gl.M(24.0f);
        final int M2 = gl.M(62.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                float floatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                ppc ppcVar = ppc.this;
                ppcVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                ppcVar.f0.requestLayout();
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
        animatorSet.addListener(new gi8(this, runnable, (byte) 22));
        animatorSet.start();
        gl.e3(new zoc(this, (byte) 7), 133L);
    }

    public final void j(hsc hscVar, VoIPService voIPService) {
        if (!this.n0) {
            hscVar.d(2, false, false);
            hscVar.setOnBtnClickedListener(null);
            hscVar.setEnabled(false);
            return;
        }
        hscVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            hscVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            hscVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        hscVar.setOnBtnClickedListener(new u88(this, voIPService, hscVar, (byte) 19));
    }

    public final void k(hsc hscVar, VoIPService voIPService, boolean z) {
        hscVar.d(1, voIPService.isMicMute(), false);
        woc wocVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = wocVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            wocVar.L = f;
            wocVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = wocVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            wocVar.g0 = ofFloat;
            ofFloat.addUpdateListener(wocVar.h0);
            wocVar.g0.setDuration(150L);
            wocVar.g0.start();
        }
        hscVar.setOnBtnClickedListener(new yoc(this, (byte) 4));
    }

    public final void l(final hsc hscVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            hscVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            hscVar.d(5, true, false);
        } else {
            hscVar.d(5, false, false);
            i = 1;
        }
        hscVar.setEnabled(true);
        hscVar.setOnBtnClickedListener(new fsc() {
            @Override
            public final void c(gsc gscVar) {
                if (VoIPService.getSharedInstance() != null) {
                    ppc ppcVar = ppc.this;
                    gl.r(ppcVar.S0);
                    ppcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(ppcVar.b, false, Integer.valueOf(i));
                    ppcVar.l(hscVar, voIPService);
                }
            }
        });
    }

    public final void m(hsc hscVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    hscVar.d(3, false, z);
                } else {
                    hscVar.d(3, false, z);
                }
            } else {
                hscVar.d(3, true, z);
            }
            hscVar.setOnBtnClickedListener(new yoc(this, (byte) 5));
            hscVar.setEnabled(true);
            return;
        }
        hscVar.d(3, true, false);
        hscVar.setOnClickListener(null);
        hscVar.setEnabled(false);
    }

    public final void o(boolean z, boolean z2) {
        boolean z3;
        int i = 0;
        if (!this.n0 && !this.m0) {
            z3 = true;
        } else {
            z3 = false;
        }
        ar5 ar5Var = this.E;
        Integer num = null;
        if (z) {
            if (z3) {
                if (ar5Var.getTag() == null) {
                    this.E.animate().setListener(null).cancel();
                    this.E.setVisibility(0);
                    if (!this.C0) {
                        ar5 ar5Var2 = this.E;
                        if (z2) {
                            ar5Var2.setAlpha(0.0f);
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                        } else {
                            ar5Var2.setAlpha(0.0f);
                            this.E.setTranslationY(-gl.M(135.0f));
                            this.E.animate().alpha(1.0f).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).setInterpolator(q53.f).start();
                        }
                    } else if (z2) {
                        this.E.setAlpha(0.0f);
                        this.E.setTranslationY(gl.M(48.0f));
                        this.E.setScaleX(0.1f);
                        this.E.setScaleY(0.1f);
                    }
                }
            } else if (ar5Var.getTag() != null) {
                this.E.animate().setListener(null).cancel();
                this.E.setTranslationY(0.0f);
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(q53.f).setListener(new epc(this, (byte) 8)).start();
            }
        } else {
            ar5Var.animate().setListener(null).cancel();
            this.E.setTranslationY(0.0f);
            this.E.setAlpha(1.0f);
            this.E.setScaleX(1.0f);
            this.E.setScaleY(1.0f);
            ar5 ar5Var3 = this.E;
            if (!z3) {
                i = 8;
            }
            ar5Var3.setVisibility(i);
        }
        ar5 ar5Var4 = this.E;
        if (z3) {
            num = 1;
        }
        ar5Var4.setTag(num);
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
        hqc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        zrc zrcVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (zrcVar = this.w) != null) {
            int i2 = zrcVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                gl.e3(new yh7(this, i, (byte) 26), 400L);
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
        hd hdVar = new hd(0, null, this.b);
        boolean[] zArr = new boolean[3];
        hdVar.S = ue6.M0(2131743052, null);
        hdVar.U = charSequence;
        hdVar.m0 = ue6.M0(2131747550, null);
        hdVar.n0 = null;
        hdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) hdVar.c(-(i + 1))) != null) {
                xtb.X(textView, zsb.q7, hdVar.j1);
            }
        }
        hdVar.setCanceledOnTouchOutside(true);
        hdVar.setOnDismissListener(new pe8(this, (byte) 15));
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
        woc wocVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (wocVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    woc wocVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(wocVar2, View.ALPHA, wocVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        woc wocVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(wocVar3, View.SCALE_X, wocVar3.getScaleX(), 0.7f);
                        woc wocVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(wocVar4, View.SCALE_Y, wocVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new epc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(q53.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                wocVar.setVisibility(8);
            }
        } else {
            if (wocVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            woc wocVar5 = this.Z;
            if (z) {
                if (wocVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                wocVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                woc wocVar6 = this.Z;
                if (wocVar6.E < 0.0f) {
                    wocVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            woc wocVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            wocVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            zoc zocVar = this.S0;
            gl.r(zocVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                gl.e3(zocVar, 3000L);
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
                    M0 = ue6.M0(2131754727, null);
                } else {
                    M0 = ue6.M0(2131754728, null);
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
                    jpc jpcVar = new jpc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = jpcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        jpcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                q53 q53Var = q53.f;
                transitionSet.addTransition(duration.setInterpolator(q53Var)).addTransition(new ChangeBounds().setDuration(250L).setInterpolator(q53Var));
                transitionSet.excludeChildren(nrc.class, true);
                transitionSet.excludeChildren(hsc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, ue6.M0(2131743055, null), false, z);
                this.n.setOnClickListener(new apc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppc.v(boolean):void");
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
        p41 p41Var = this.L;
        if (i2 != i) {
            gl.M3(p41Var, i);
        } else {
            p41Var.setImageResource(i);
        }
        this.K = i;
    }

    public final void x() {
        this.k0.setColor(yn2.o(-16777216, (int) (this.y0 * 102.0f * this.F0)));
        this.l0.setColor(yn2.o(-16777216, (int) (127.5f * this.F0)));
        kpc kpcVar = this.s;
        if (kpcVar != null) {
            kpcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ppc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
