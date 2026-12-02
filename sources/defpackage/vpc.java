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
public final class vpc implements VoIPService.StateListener, kr7 {
    public static vpc m1;
    public AnimatorSet A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public ar5 E;
    public boolean E0;
    public TextView F;
    public float F0;
    public mrc G;
    public boolean G0;
    public upc H;
    public boolean H0;
    public ImageView I;
    public boolean I0;
    public ImageView J;
    public boolean J0;
    public int K;
    public long K0;
    public p41 L;
    public int M;
    public iqc M0;
    public ygc N;
    public fsc N0;
    public stb O;
    public fsc O0;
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
    public rpc Y;
    public float Y0;
    public cpc Z;
    public float Z0;
    public final int a;
    public cpc a0;
    public boolean a1;
    public Activity b;
    public boolean b0;
    public float b1;
    public final TLRPC.User c;
    public gsb c0;
    public float c1;
    public final TLRPC.User d;
    public prc d0;
    public int d1;
    public msc e;
    public prc e0;
    public int e1;
    public msc f;
    public o4 f0;
    public boolean g0;
    public boolean g1;
    public msc h;
    public View h0;
    public boolean h1;
    public View i0;
    public ValueAnimator i1;
    public soc j0;
    public boolean j1;
    public prc k1;
    public boolean l1;
    public boolean m0;
    public spc n;
    public boolean n0;
    public ppc o0;
    public int p0;
    public int q0;
    public WindowInsets r0;
    public qpc s;
    public boolean s0;
    public float t0;
    public opc u0;
    public int v0;
    public esc w;
    public AccessibilityManager w0;
    public bsc x;
    public gsc y;
    public boolean z0;
    public final roc r = new roc();
    public final ne0[] W = new ne0[4];
    public final Drawable[] X = new Drawable[4];
    public final Paint k0 = new Paint();
    public final Paint l0 = new Paint();
    public boolean x0 = true;
    public float y0 = 1.0f;
    public final on L0 = new on((int[]) null);
    public final a2c Q0 = new a2c(this, (byte) 12);
    public final fpc S0 = new fpc(this, (byte) 12);
    public final fpc T0 = new fpc(this, (byte) 13);
    public float f1 = 1.0f;

    public vpc(int i) {
        this.a = i;
        this.c = fg7.s1(i).X1(Long.valueOf(dgc.h(i).e()));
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
        or7.e().b(this, or7.R4);
        or7.f(i).b(this, or7.P4);
        or7.e().b(this, or7.l4);
        or7.e().b(this, or7.D2);
        or7.e().b(this, or7.J5);
    }

    public static void h(int[] iArr, int i) {
        vpc vpcVar = m1;
        if (vpcVar != null) {
            if (i == 101) {
                if (VoIPService.getSharedState() == null) {
                    vpcVar.u0.b();
                    return;
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    vpcVar.i(new oxa((byte) 10));
                } else if (!vpcVar.b.shouldShowRequestPermissionRationale("android.permission.RECORD_AUDIO")) {
                    if (VoIPService.getSharedState() != null) {
                        VoIPService.getSharedState().declineIncomingCall();
                    }
                    gqc.h(vpcVar.b, new fpc(vpcVar, (byte) 4), i);
                    return;
                }
            }
            if (i == 102) {
                if (VoIPService.getSharedState() == null) {
                    vpcVar.u0.b();
                } else if (iArr.length > 0 && iArr[0] == 0) {
                    vpcVar.t();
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
        vpc vpcVar = m1;
        if (vpcVar != null && vpcVar.u0.getParent() == null) {
            vpc vpcVar2 = m1;
            if (vpcVar2 != null) {
                vpcVar2.d0.d.e();
                m1.e0.d.e();
                m1.c0.e();
                opc opcVar = m1.u0;
                if (opcVar != null) {
                    opcVar.d();
                }
                m1.b();
            }
            m1 = null;
        }
        if (m1 == null && !activity.isFinishing()) {
            if (mqc.d() != null) {
                z = true;
            } else {
                z = false;
            }
            if (VoIPService.getSharedState() != null && VoIPService.getSharedState().getUser() != null) {
                vpc vpcVar3 = new vpc(i);
                vpcVar3.b = activity;
                m1 = vpcVar3;
                opc opcVar2 = new opc(activity, !z, vpcVar3);
                m1.J0 = ((KeyguardManager) activity.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
                ((PowerManager) activity.getSystemService("power")).isInteractive();
                m1.getClass();
                opcVar2.setLockOnScreen(m1.J0);
                vpcVar3.u0 = opcVar2;
                epc epcVar = new epc(vpcVar3, (byte) 3);
                WeakHashMap weakHashMap = pmc.a;
                hmc.i(opcVar2, epcVar);
                ((WindowManager) activity.getSystemService("window")).addView(opcVar2, yrc.a());
                vpcVar3.t0 = ViewConfiguration.get(activity).getScaledTouchSlop();
                vpcVar3.w0 = (AccessibilityManager) activity.getSystemService(AccessibilityManager.class);
                qpc qpcVar = new qpc(vpcVar3, activity);
                qpcVar.setClipToPadding(false);
                qpcVar.setClipChildren(false);
                qpcVar.setBackgroundColor(-16777216);
                vpcVar3.x();
                vpcVar3.s = qpcVar;
                VoIPServiceState sharedState = VoIPService.getSharedState();
                if (sharedState != null && sharedState.isConference()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                roc rocVar = vpcVar3.r;
                vpcVar3.w = new esc(activity, z2, rocVar);
                prc prcVar = new prc(activity, false, true, false, false);
                vpcVar3.d0 = prcVar;
                RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FIT;
                prcVar.d.setScalingType(scalingType);
                vpcVar3.d0.d.setEnableHardwareScaler(true);
                vpcVar3.d0.d.setRotateTextureWithScreen(true);
                vpcVar3.d0.b0 = (byte) 1;
                qpcVar.addView(vpcVar3.w, vxe.c(-1.0f, -1));
                TLRPC.User user = vpcVar3.d;
                bsc bscVar = new bsc(activity, user, rocVar);
                vpcVar3.x = bscVar;
                qpcVar.addView(bscVar, vxe.c(-1.0f, -1));
                ?? view = new View(activity);
                if (mb6.e(512)) {
                    int i3 = etb.a;
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    int i4 = calendar.get(2);
                    int i5 = calendar.get(5);
                    calendar.get(12);
                    calendar.get(11);
                    if ((i4 == 11 && i5 >= 24 && i5 <= 31) || (i4 == 0 && i5 == 1)) {
                        view.a = new wsa(0);
                    }
                }
                vpcVar3.y = view;
                qpcVar.addView((View) view, vxe.c(220.0f, -1));
                qpcVar.addView(vpcVar3.d0);
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                new ie0(orientation, new int[]{-14994098, -14328963}).f(xl6.J0(1), new dvb(vpcVar3, (byte) 1), 0L);
                cpc cpcVar = new cpc(activity);
                vpcVar3.Z = cpcVar;
                cpcVar.setDelegate(new epc(vpcVar3, (byte) 2));
                vpcVar3.Z.d(1.0f, 1.0f);
                vpcVar3.b0 = true;
                prc prcVar2 = new prc(activity, true, false);
                vpcVar3.e0 = prcVar2;
                prcVar2.d.setIsCamera(true);
                vpcVar3.e0.d.setUseCameraRotation(true);
                vpcVar3.Z.setOnTapListener(new gpc(vpcVar3, (byte) 1));
                vpcVar3.e0.d.setMirror(true);
                vpcVar3.Z.addView(vpcVar3.e0);
                cpc cpcVar2 = new cpc(activity);
                vpcVar3.a0 = cpcVar2;
                cpcVar2.T = true;
                cpcVar2.c(true, false);
                gsb gsbVar = new gsb(activity);
                vpcVar3.c0 = gsbVar;
                gsbVar.setEnableHardwareScaler(true);
                vpcVar3.c0.setIsCamera(false);
                vpcVar3.c0.setFpsReduction(30.0f);
                vpcVar3.c0.setScalingType(scalingType);
                vpcVar3.a0.addView(vpcVar3.c0, vxe.e(-1, -2, 17));
                vpcVar3.a0.setOnTapListener(new gpc(vpcVar3, (byte) 2));
                vpcVar3.a0.setVisibility(8);
                qpcVar.addView(vpcVar3.Z, vxe.c(-2.0f, -2));
                qpcVar.addView(vpcVar3.a0);
                View view2 = new View(activity);
                vpcVar3.h0 = view2;
                view2.setBackground(new GradientDrawable(orientation, new int[]{0, yn2.o(-16777216, 127)}));
                qpcVar.addView(vpcVar3.h0, vxe.e(-1, 160, 80));
                View view3 = new View(activity);
                vpcVar3.i0 = view3;
                view3.setBackground(new GradientDrawable(orientation, new int[]{yn2.o(-16777216, 102), 0}));
                qpcVar.addView(vpcVar3.i0, vxe.e(-1, 160, 48));
                stb stbVar = new stb((byte) 23, activity, vpcVar3);
                vpcVar3.O = stbVar;
                stbVar.setOrientation(0);
                vpcVar3.O.setPadding(0, 0, 0, gl.M(30.0f));
                vpcVar3.O.setClipToPadding(false);
                vpcVar3.O.setContentDescription(ue6.M0(2131742941, null));
                vpcVar3.O.setOnClickListener(new gpc(vpcVar3, (byte) 3));
                vpcVar3.Q = new t8(activity, rocVar);
                FrameLayout frameLayout = new FrameLayout(activity);
                vpcVar3.P = frameLayout;
                frameLayout.addView(vpcVar3.Q, vxe.d(-2, -2.0f, 3, 0.0f, 16.0f, 0.0f, 0.0f));
                vpcVar3.P.setVisibility(8);
                vpcVar3.P.setOnClickListener(new gpc(vpcVar3, (byte) 4));
                f7 f7Var = new f7(activity, rocVar);
                vpcVar3.S = f7Var;
                f7Var.setOrientation(1);
                TextView textView = new TextView(activity);
                vpcVar3.T = textView;
                textView.setText(ue6.M0(2131743130, null));
                vpcVar3.T.setTextSize(1, 15.0f);
                vpcVar3.T.setTypeface(gl.o());
                vpcVar3.T.setTextColor(-1);
                vpcVar3.T.setGravity(17);
                qx0 qx0Var = new qx0((byte) 9, activity, vpcVar3);
                vpcVar3.U = qx0Var;
                qx0Var.setTextSize(1, 15.0f);
                vpcVar3.U.setTextColor(-1);
                vpcVar3.U.setGravity(17);
                vpcVar3.U.setText(ue6.a0("CallEmojiKeyTooltip", null, 2131752600, TextUtils.ellipsize(rgc.k(user, true), vpcVar3.U.getPaint(), gl.M(300.0f), TextUtils.TruncateAt.END)));
                vpcVar3.S.setVisibility(8);
                vpcVar3.S.addView(vpcVar3.T);
                vpcVar3.S.addView(vpcVar3.U, vxe.k(0.0f, 8.0f, 0.0f, 0.0f, -2, -2));
                vpcVar3.S.setPadding(gl.M(18.0f), gl.M(80.0f), gl.M(18.0f), gl.M(18.0f));
                for (int i6 = 0; i6 < 4; i6++) {
                    ne0 ne0Var = new ne0(activity);
                    ne0[] ne0VarArr = vpcVar3.W;
                    ne0VarArr[i6] = ne0Var;
                    ne0VarArr[i6].getImageReceiver().S0 = true;
                    stb stbVar2 = vpcVar3.O;
                    ne0 ne0Var2 = ne0VarArr[i6];
                    if (i6 == 0) {
                        f = 0.0f;
                    } else {
                        f = 6.0f;
                    }
                    stbVar2.addView(ne0Var2, vxe.k(f, 0.0f, 0.0f, 0.0f, 25, 25));
                }
                rpc rpcVar = new rpc(vpcVar3, activity);
                vpcVar3.Y = rpcVar;
                rpcVar.setOrientation(1);
                vpcVar3.Y.setFocusable(true);
                vpcVar3.Y.setFocusableInTouchMode(true);
                vpcVar3.E = new ar5(activity);
                bc0 bc0Var = new bc0((atb) null);
                bc0Var.q(user);
                ar5 ar5Var = vpcVar3.E;
                int i7 = vpcVar3.a;
                ar5Var.b.n(iq5.m(i7, 0, user), null, bc0Var, user);
                vpcVar3.E.setRoundRadius(gl.M(135.0f) / 2);
                TextView textView2 = new TextView(activity);
                vpcVar3.F = textView2;
                textView2.setTextSize(1, 28.0f);
                vpcVar3.F.setText(yw3.m(pw2.m(0, user.first_name, user.last_name), vpcVar3.F.getPaint().getFontMetricsInt(), false, null, 0));
                vpcVar3.F.setMaxLines(2);
                vpcVar3.F.setEllipsize(TextUtils.TruncateAt.END);
                vpcVar3.F.setTextColor(-1);
                vpcVar3.F.setGravity(1);
                vpcVar3.F.setImportantForAccessibility(2);
                vpcVar3.Y.addView(vpcVar3.F, vxe.t(-2, -2, 1, 8, 0, 8, 6));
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
                ws8 ws8Var = new ws8(frameLayout2, activity, rocVar);
                ws8Var.setTextSize(1, 15.0f);
                ws8Var.setTextColor(-1);
                ws8Var.setGravity(1);
                ws8Var.setPadding(gl.M(12.0f), gl.M(2.0f), gl.M(12.0f), gl.M(2.0f));
                ws8Var.setText(ue6.M0(2131742856, null));
                frameLayout3.addView(ws8Var, vxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                frameLayout3.setVisibility(8);
                frameLayout2.addView(frameLayout3, vxe.d(-1, -2.0f, 0, 0.0f, 44.0f, 0.0f, 0.0f));
                TextView textView3 = new TextView(activity);
                frameLayout2.b = textView3;
                textView3.setTextSize(1, 15.0f);
                textView3.setTextColor(-1);
                textView3.setGravity(1);
                frameLayout2.addView(textView3, vxe.d(-1, -2.0f, 0, 0.0f, 22.0f, 0.0f, 0.0f));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131742892, null));
                SpannableString spannableString = new SpannableString(".");
                spannableString.setSpan(new zoc(new View[]{textView3}), 0, 1, 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                textView3.setText(spannableStringBuilder);
                textView3.setVisibility(8);
                qrc qrcVar = new qrc(activity);
                frameLayout2.d = qrcVar;
                frameLayout2.addView(qrcVar, vxe.c(-2.0f, -1));
                vpcVar3.G = frameLayout2;
                WeakHashMap weakHashMap2 = pmc.a;
                frameLayout2.setImportantForAccessibility(4);
                vpcVar3.Y.addView(vpcVar3.G, vxe.t(-2, -2, 1, 0, 0, 0, 6));
                if (sharedState != null && sharedState.getUser() != null && sharedState.isConference() && sharedState.getGroupCall() != null) {
                    upc upcVar = new upc(activity);
                    vpcVar3.H = upcVar;
                    long j = sharedState.getUser().id;
                    ArrayList<TLRPC.GroupCallParticipant> groupParticipants = sharedState.getGroupParticipants();
                    int i10 = sharedState.getGroupCall().participants_count;
                    if (groupParticipants == null) {
                        if (i10 <= 0) {
                            upcVar.setVisibility(8);
                            vpcVar3.Y.addView(vpcVar3.H, vxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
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
                    sc0 sc0Var = upcVar.b;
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
                        upcVar.setVisibility(8);
                    } else {
                        upcVar.c = new upb(ue6.H(',', "Participants", max), 14.0f, gl.o());
                        upcVar.setVisibility(0);
                        upcVar.invalidate();
                    }
                    vpcVar3.Y.addView(vpcVar3.H, vxe.k(0.0f, 22.0f, 0.0f, 0.0f, -1, 30));
                }
                vpcVar3.Y.setClipChildren(false);
                vpcVar3.Y.setClipToPadding(false);
                vpcVar3.Y.setPadding(0, 0, 0, gl.M(15.0f));
                vpcVar3.V = new z44(activity);
                vpcVar3.R = new uo0(activity, rocVar);
                vpcVar3.V.setAlpha(0.0f);
                vpcVar3.R.setVisibility(8);
                qpcVar.addView(vpcVar3.E, vxe.d(204, 204.0f, 1, 0.0f, 93.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.Y, vxe.d(-1, -2.0f, 0, 0.0f, 135.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.P, vxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.S, vxe.d(304, -2.0f, 49, 0.0f, 118.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.O, vxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.V, vxe.d(-1, 52.0f, 5, 0.0f, 0.0f, 0.0f, 0.0f));
                qpcVar.addView(vpcVar3.R, vxe.d(-1, -2.0f, 3, 0.0f, 380.0f, 0.0f, 0.0f));
                vpcVar3.j0 = new soc(activity);
                vpcVar3.e = new msc(activity, rocVar);
                vpcVar3.f = new msc(activity, rocVar);
                vpcVar3.h = new msc(activity, rocVar);
                vpcVar3.n = new src(activity, 52.0f);
                vpcVar3.e.setTranslationY(gl.M(100.0f));
                vpcVar3.e.setScaleX(0.0f);
                vpcVar3.e.setScaleY(0.0f);
                vpcVar3.e.animate().setStartDelay(150L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vpcVar3.f.setTranslationY(gl.M(100.0f));
                vpcVar3.f.setScaleX(0.0f);
                vpcVar3.f.setScaleY(0.0f);
                vpcVar3.f.animate().setStartDelay(166L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vpcVar3.h.setTranslationY(gl.M(100.0f));
                vpcVar3.h.setScaleX(0.0f);
                vpcVar3.h.setScaleY(0.0f);
                vpcVar3.h.animate().setStartDelay(182L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vpcVar3.n.setTranslationY(gl.M(100.0f));
                vpcVar3.n.setScaleX(0.0f);
                vpcVar3.n.setScaleY(0.0f);
                vpcVar3.n.animate().setStartDelay(198L).translationY(0.0f).scaleY(1.0f).scaleX(1.0f).setDuration(250L).start();
                vpcVar3.j0.addView(vpcVar3.e);
                vpcVar3.j0.addView(vpcVar3.f);
                vpcVar3.j0.addView(vpcVar3.h);
                vpcVar3.j0.addView(vpcVar3.n);
                o4 o4Var = new o4(activity);
                vpcVar3.f0 = o4Var;
                o4Var.setListener(new tpc(vpcVar3));
                vpcVar3.f0.setScaleX(1.15f);
                vpcVar3.f0.setScaleY(1.15f);
                qpcVar.addView(vpcVar3.j0, vxe.e(-1, -2, 80));
                if (gl.P1()) {
                    i2 = 100;
                } else {
                    i2 = 27;
                }
                float f2 = i2;
                qpcVar.addView(vpcVar3.f0, vxe.d(-1, 186.0f, 80, f2, 0.0f, f2, 0.0f));
                ImageView imageView = new ImageView(activity);
                vpcVar3.J = imageView;
                imageView.setBackground(etb.f0(yn2.o(-1, 76), 1, -1));
                vpcVar3.J.setImageResource(2131232053);
                vpcVar3.J.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                qpcVar.addView(vpcVar3.J, vxe.e(56, 56, 53));
                g4f.a(vpcVar3.J);
                ImageView imageView2 = new ImageView(activity);
                vpcVar3.I = imageView2;
                imageView2.setBackground(etb.f0(yn2.o(-1, 76), 1, -1));
                vpcVar3.I.setImageResource(2131232088);
                vpcVar3.I.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                vpcVar3.I.setContentDescription(ue6.M0(2131753741, null));
                qpcVar.addView(vpcVar3.I, vxe.e(56, 56, 51));
                g4f.a(vpcVar3.I);
                p41 p41Var = new p41(activity, (byte) 5);
                vpcVar3.L = p41Var;
                p41Var.setContentDescription(ue6.M0(2131742878, null));
                vpcVar3.L.setBackground(etb.f0(yn2.o(-1, 76), 1, -1));
                vpcVar3.L.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
                qpcVar.addView(vpcVar3.L, vxe.d(56, 56.0f, 53, 0.0f, 56.0f, 0.0f, 0.0f));
                vpcVar3.L.setAlpha(0.0f);
                vpcVar3.L.setOnClickListener(new gpc(vpcVar3, (byte) 5));
                vpcVar3.I.setOnClickListener(new gpc(vpcVar3, (byte) 6));
                vpcVar3.J.setOnClickListener(new hnb(vpcVar3, activity, (byte) 15));
                if (vpcVar3.u0.b) {
                    vpcVar3.I.setVisibility(8);
                    vpcVar3.J.setVisibility(8);
                }
                ?? linearLayout = new LinearLayout(activity);
                linearLayout.a = new HashMap();
                linearLayout.b = new ArrayList();
                linearLayout.c = new ArrayList();
                TextPaint textPaint = new TextPaint();
                linearLayout.r = textPaint;
                linearLayout.setOrientation(1);
                linearLayout.n = rocVar;
                TransitionSet transitionSet = new TransitionSet();
                linearLayout.d = transitionSet;
                transitionSet.addTransition(new Fade(2).setDuration(150L)).addTransition(new ChangeBounds().setDuration(200L)).addTransition(new h7((byte) 5).setDuration(200L));
                transitionSet.setOrdering(0);
                textPaint.setTextSize(gl.M(14.0f));
                vpcVar3.M0 = linearLayout;
                linearLayout.setGravity(80);
                vpcVar3.M0.setOnViewsUpdated(new fpc(vpcVar3, (byte) 5));
                qpcVar.addView(vpcVar3.M0, vxe.d(-1, 200.0f, 80, 16.0f, 0.0f, 16.0f, 0.0f));
                fsc fscVar = new fsc(activity, 3, rocVar, true);
                fscVar.q(true);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                fscVar.L = alignment;
                fscVar.d = -1L;
                fscVar.r0 = new fpc(vpcVar3, (byte) 6);
                fscVar.U = true;
                fscVar.h = gl.M(320.0f);
                fscVar.e = true;
                fscVar.n(10.0f, 6.0f, 10.0f, 6.0f);
                fscVar.r(8.0f);
                vpcVar3.N0 = fscVar;
                fscVar.u(ue6.M0(2131743894, null));
                qpcVar.addView(vpcVar3.N0, vxe.d(-2, -2.0f, 80, 19.0f, 0.0f, 19.0f, 0.0f));
                fsc fscVar2 = new fsc(activity, 1, rocVar, false);
                fscVar2.q(true);
                fscVar2.L = alignment;
                fscVar2.d = 4000L;
                fscVar2.U = true;
                fscVar2.h = gl.M(320.0f);
                fscVar2.e = true;
                fscVar2.n(10.0f, 6.0f, 10.0f, 6.0f);
                fscVar2.r(8.0f);
                vpcVar3.O0 = fscVar2;
                fscVar2.u(ue6.M0(2131742941, null));
                qpcVar.addView(vpcVar3.O0, vxe.d(-2, -2.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                vpcVar3.y();
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    if (!vpcVar3.U0) {
                        TL_phone.PhoneCall phoneCall = sharedInstance.privateCall;
                        if (phoneCall != null && phoneCall.video) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        vpcVar3.U0 = z3;
                    }
                    vpcVar3.f();
                }
                opcVar2.addView(qpcVar);
                if (z) {
                    vpcVar3.F0 = 0.0f;
                    vpcVar3.I0 = true;
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    if (sharedInstance2 != null && sharedInstance2.getVideoState(false) == 2) {
                        vpcVar3.d0.setStub(mqc.d().s);
                        vpcVar3.e0.setStub(mqc.d().r);
                    }
                    vpcVar3.u0.setAlpha(0.0f);
                    vpcVar3.y();
                    vpcVar3.E0 = true;
                    mqc.T = true;
                    if (mqc.V == null) {
                        vpcVar3.L0.d();
                        gl.e3(new fpc(vpcVar3, (byte) 11), 32L);
                    } else {
                        mqc.U.getClass();
                        throw null;
                    }
                } else {
                    vpcVar3.F0 = 1.0f;
                    vpcVar3.x();
                }
                nqc.c();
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
        float f9 = mqc.d().d.x + mqc.d().F;
        float f10 = mqc.d().d.y + mqc.d().G;
        final float x = this.Z.getX();
        final float y = this.Z.getY();
        final float scaleX = this.Z.getScaleX();
        mqc.U.getClass();
        final float measuredWidth2 = f9 - ((this.d0.getMeasuredWidth() - (this.d0.getMeasuredWidth() * 0.25f)) / 2.0f);
        final float measuredHeight2 = f10 - ((this.d0.getMeasuredHeight() - (this.d0.getMeasuredHeight() * 0.25f)) / 2.0f);
        boolean z4 = this.m0;
        cpc cpcVar = this.Z;
        final float f11 = 0.0f;
        if (z4) {
            int measuredWidth3 = cpcVar.getMeasuredWidth();
            if (this.n0 && measuredWidth3 != 0) {
                f7 = (this.u0.getMeasuredWidth() / measuredWidth3) * 0.25f * 0.4f;
                c = 0;
                measuredWidth = pp1.v(mqc.d().f, 0.25f, 0.4f, (mqc.d().f * 0.25f) + (f9 - ((this.Z.getMeasuredWidth() - (this.Z.getMeasuredWidth() * f7)) / 2.0f))) - gl.M(4.0f);
                f8 = pp1.v(mqc.d().h, 0.25f, 0.4f, (mqc.d().h * 0.25f) + (f10 - ((this.Z.getMeasuredHeight() - (this.Z.getMeasuredHeight() * f7)) / 2.0f))) - gl.M(4.0f);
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
            measuredWidth = f9 - ((cpcVar.getMeasuredWidth() - (this.Z.getMeasuredWidth() * 0.25f)) / 2.0f);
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
            mqc.U.getClass();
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
                vpc vpcVar = vpc.this;
                vpcVar.F0 = f15;
                vpcVar.x();
                if (z2) {
                    float f16 = (f * floatValue) + (scaleX * f15);
                    vpcVar.Z.setScaleX(f16);
                    vpcVar.Z.setScaleY(f16);
                    vpcVar.Z.setTranslationX((f13 * floatValue) + (x * f15));
                    vpcVar.Z.setTranslationY((measuredHeight * floatValue) + (y * f15));
                    vpcVar.Z.setCornerRadius((M * floatValue) + (f2 * f15));
                    vpcVar.Z.setAlpha((f11 * floatValue) + (1.0f * f15));
                }
                float f17 = (f14 * floatValue) + (1.0f * f15);
                vpcVar.d0.setScaleX(f17);
                vpcVar.d0.setScaleY(f17);
                float f18 = 0.0f * f15;
                float f19 = (measuredWidth2 * floatValue) + f18;
                float f20 = (measuredHeight2 * floatValue) + f18;
                vpcVar.d0.setTranslationX(f19);
                vpcVar.d0.setTranslationY(f20);
                vpcVar.d0.setRoundCorners(((gl.M(4.0f) * floatValue) * 1.0f) / f17);
                if (!vpcVar.Z.Q) {
                    vpcVar.e0.d(false, floatValue);
                }
                vpcVar.u0.invalidate();
            }
        });
        return ofFloat;
    }

    public final void b() {
        if (VoIPService.getSharedInstance() != null) {
            VoIPService.getSharedInstance().unregisterStateListener(this);
        }
        or7.e().n(this, or7.R4);
        or7.f(this.a).n(this, or7.P4);
        or7.e().n(this, or7.l4);
        or7.e().n(this, or7.D2);
        or7.e().n(this, or7.J5);
        ygc ygcVar = this.N;
        if (ygcVar != null) {
            ygcVar.dismiss();
            this.N = null;
        }
    }

    public final void c(boolean z) {
        ValueAnimator ofFloat;
        if (this.B0 && this.C0 != z && this.x0) {
            this.C0 = z;
            bsc bscVar = this.x;
            if (bscVar.L && z != bscVar.F) {
                bscVar.F = z;
                float[] fArr = {1.0f, 0.0f};
                if (z) {
                    
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ofFloat = ValueAnimator.ofFloat(fArr);
                } else {
                    ofFloat = ValueAnimator.ofFloat(fArr);
                }
                bscVar.c = ofFloat;
                ofFloat.addUpdateListener(new asc(bscVar, (byte) 1));
                bscVar.c.setInterpolator(q53.f);
                bscVar.c.setDuration(200L);
                bscVar.c.start();
            }
            if (z) {
                int i = wja.b1;
                if (i < 2) {
                    wja.b1 = i + 2;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putInt("callEncryptionHintDisplayedCount", wja.b1);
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
                zo8.t(translationY, q53Var, 400L);
                this.S.animate().setListener(null).cancel();
                this.S.setVisibility(0);
                this.S.setTranslationY(-gl.M(120.0f));
                this.S.setScaleX(0.7f);
                this.S.setScaleY(0.7f);
                this.S.setAlpha(0.0f);
                this.S.animate().alpha(1.0f).translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setListener(new kpc(this, (byte) 3)).setInterpolator(q53Var).start();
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
                this.S.animate().alpha(0.0f).scaleY(0.7f).scaleX(0.7f).translationY(-gl.M(120.0f)).setListener(new kpc(this, (byte) 4)).setDuration(250L).setInterpolator(q53Var2).start();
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
        if (i == or7.P4) {
            if (this.p0 == 17 && VoIPService.getSharedInstance() != null) {
                this.e0.d.e();
                this.d0.d.e();
                this.c0.e();
                f();
                VoIPService.getSharedInstance().registerStateListener(this);
            }
        } else if (i == or7.l4) {
            v(true);
        } else if (i == or7.D2) {
            this.u0.b();
        } else if (i == or7.R4) {
            this.E.setAmplitude(((Float) objArr[0]).floatValue() * 15.0f);
        } else if (i == or7.J5) {
            boolean booleanValue = ((Boolean) objArr[0]).booleanValue();
            this.g0 = booleanValue;
            if (booleanValue) {
                this.E.b(true, true);
            }
        }
    }

    public final void e() {
        vpc vpcVar;
        if (this.g1) {
            this.g1 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.i1 = ofFloat;
            vpcVar = this;
            ofFloat.addUpdateListener(new zu4(vpcVar, this.f1, this.Y0, this.Z0, (byte) 2));
            vpcVar.i1.addListener(new kpc(vpcVar, (byte) 0));
            vpcVar.i1.setDuration(350L);
            vpcVar.i1.setInterpolator(q53.f);
            vpcVar.i1.start();
        } else {
            vpcVar = this;
        }
        vpcVar.h1 = false;
        vpcVar.a1 = false;
    }

    public final void f() {
        this.e0.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new mpc(this));
        this.d0.d.c(VideoCapturerDevice.getEglBase().getEglBaseContext(), new npc(this), EglBase.CONFIG_PLAIN, new wpc());
        this.c0.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), null);
    }

    public final void g() {
        if (!this.G0 && !this.E0) {
            ppc ppcVar = this.o0;
            if (ppcVar != null) {
                ppcVar.a(false, false);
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
                            vpc vpcVar = m1;
                            mqc.f(vpcVar.b, vpcVar.a, vpcVar.u0.getMeasuredWidth(), measuredHeight, 1);
                            WindowInsets windowInsets = m1.r0;
                            if (windowInsets != null) {
                                mqc.W = windowInsets.getSystemWindowInsetTop();
                                m1.r0.getSystemWindowInsetBottom();
                            }
                        }
                        if (mqc.d() != null) {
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
                            mqc.T = true;
                            this.E0 = true;
                            ValueAnimator a = a(false);
                            this.L0.d();
                            a.addListener(new kpc(this, (byte) 1));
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
        this.n.c(2131230921, -1, -1041108, 1.0f, true, ue6.M0(2131743050, null), false, false);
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
                vpc vpcVar = vpc.this;
                vpcVar.f0.setTranslationY(M2 * floatValue);
                int i = marginEnd;
                int i2 = (int) (i - ((i + M) * floatValue));
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = i2;
                marginLayoutParams2.rightMargin = i2;
                vpcVar.f0.requestLayout();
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
        animatorSet.addListener(new ki8(this, runnable, (byte) 22));
        animatorSet.start();
        gl.e3(new fpc(this, (byte) 7), 133L);
    }

    public final void j(msc mscVar, VoIPService voIPService) {
        if (!this.n0) {
            mscVar.d(2, false, false);
            mscVar.setOnBtnClickedListener(null);
            mscVar.setEnabled(false);
            return;
        }
        mscVar.setEnabled(true);
        if (voIPService.isFrontFaceCamera()) {
            mscVar.d(2, !voIPService.isSwitchingCamera(), false);
        } else {
            mscVar.d(2, voIPService.isSwitchingCamera(), false);
        }
        mscVar.setOnBtnClickedListener(new y88(this, voIPService, mscVar, (byte) 19));
    }

    public final void k(msc mscVar, VoIPService voIPService, boolean z) {
        mscVar.d(1, voIPService.isMicMute(), false);
        cpc cpcVar = this.Z;
        boolean isMicMute = voIPService.isMicMute();
        ValueAnimator valueAnimator = cpcVar.g0;
        float f = 0.0f;
        if (!z) {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (isMicMute) {
                f = 1.0f;
            }
            cpcVar.L = f;
            cpcVar.invalidate();
        } else {
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = cpcVar.L;
            if (isMicMute) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            cpcVar.g0 = ofFloat;
            ofFloat.addUpdateListener(cpcVar.h0);
            cpcVar.g0.setDuration(150L);
            cpcVar.g0.start();
        }
        mscVar.setOnBtnClickedListener(new epc(this, (byte) 4));
    }

    public final void l(final msc mscVar, final VoIPService voIPService) {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        final int i = 0;
        if (voIPService.isBluetoothOn()) {
            mscVar.d(4, false, false);
            i = 2;
        } else if (voipAudioManager.isSpeakerphoneOn()) {
            mscVar.d(5, true, false);
        } else {
            mscVar.d(5, false, false);
            i = 1;
        }
        mscVar.setEnabled(true);
        mscVar.setOnBtnClickedListener(new ksc() {
            @Override
            public final void c(lsc lscVar) {
                if (VoIPService.getSharedInstance() != null) {
                    vpc vpcVar = vpc.this;
                    gl.r(vpcVar.S0);
                    vpcVar.R0 = false;
                    VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vpcVar.b, false, Integer.valueOf(i));
                    vpcVar.l(mscVar, voIPService);
                }
            }
        });
    }

    public final void m(msc mscVar, VoIPService voIPService, boolean z) {
        boolean z2;
        if (!this.n0 && !this.m0) {
            z2 = voIPService.isVideoAvailable();
        } else {
            z2 = true;
        }
        if (z2) {
            if (this.n0) {
                if (voIPService.isScreencast()) {
                    mscVar.d(3, false, z);
                } else {
                    mscVar.d(3, false, z);
                }
            } else {
                mscVar.d(3, true, z);
            }
            mscVar.setOnBtnClickedListener(new epc(this, (byte) 5));
            mscVar.setEnabled(true);
            return;
        }
        mscVar.d(3, true, false);
        mscVar.setOnClickListener(null);
        mscVar.setEnabled(false);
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
                this.E.animate().alpha(0.0f).setDuration(150L).scaleX(0.1f).scaleY(0.1f).setInterpolator(q53.f).setListener(new kpc(this, (byte) 8)).start();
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
        nqc.c();
        y();
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
        esc escVar;
        if (i > 0) {
            this.j1 = true;
        }
        if (this.G != null && (escVar = this.w) != null) {
            int i2 = escVar.W;
            if ((i2 == 2 || i2 == 3) && this.j1) {
                gl.e3(new xh7(this, i, (byte) 26), 400L);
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
        hdVar.S = ue6.M0(2131743047, null);
        hdVar.U = charSequence;
        hdVar.m0 = ue6.M0(2131747545, null);
        hdVar.n0 = null;
        hdVar.show();
        for (int i = 0; i < 3; i++) {
            if (zArr[i] && (textView = (TextView) hdVar.c(-(i + 1))) != null) {
                cub.X(textView, etb.q7, hdVar.j1);
            }
        }
        hdVar.setCanceledOnTouchOutside(true);
        hdVar.setOnDismissListener(new te8(this, (byte) 15));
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
        cpc cpcVar = this.Z;
        boolean z4 = true;
        if (i == 0) {
            if (z) {
                if (cpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                    AnimatorSet animatorSet2 = this.A0;
                    if (animatorSet2 != null) {
                        animatorSet2.removeAllListeners();
                        this.A0.cancel();
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    cpc cpcVar2 = this.Z;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(cpcVar2, View.ALPHA, cpcVar2.getAlpha(), 0.0f));
                    if (this.Z.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 2) {
                        cpc cpcVar3 = this.Z;
                        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(cpcVar3, View.SCALE_X, cpcVar3.getScaleX(), 0.7f);
                        cpc cpcVar4 = this.Z;
                        animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(cpcVar4, View.SCALE_Y, cpcVar4.getScaleX(), 0.7f));
                    }
                    this.A0 = animatorSet3;
                    animatorSet3.addListener(new kpc(this, (byte) 7));
                    this.A0.setDuration(250L).setInterpolator(q53.f);
                    this.A0.setStartDelay(50L);
                    this.A0.start();
                }
            } else {
                cpcVar.setVisibility(8);
            }
        } else {
            if (cpcVar.getTag() != null && ((Integer) this.Z.getTag()).intValue() != 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            cpc cpcVar5 = this.Z;
            if (z) {
                if (cpcVar5.getTag() != null && ((Integer) this.Z.getTag()).intValue() == 0) {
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
                cpcVar5.setVisibility(0);
            }
            if (this.Z.getTag() == null || ((Integer) this.Z.getTag()).intValue() != 2) {
                cpc cpcVar6 = this.Z;
                if (cpcVar6.E < 0.0f) {
                    cpcVar6.d(1.0f, 1.0f);
                    this.b0 = true;
                }
            }
            cpc cpcVar7 = this.Z;
            if (i == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            cpcVar7.c(z3, z2);
            if (i == 2) {
                z4 = false;
            }
            this.b0 = z4;
        }
        this.Z.setTag(Integer.valueOf(i));
    }

    public final void r(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vpc.r(boolean):void");
    }

    public final void s() {
        if (VoIPService.getSharedInstance() != null) {
            fpc fpcVar = this.S0;
            gl.r(fpcVar);
            this.R0 = false;
            if (this.z0 && this.x0) {
                gl.e3(fpcVar, 3000L);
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
                    ppc ppcVar = new ppc(this, this.s.getContext(), iArr[0], iArr[1]);
                    this.o0 = ppcVar;
                    WindowInsets windowInsets = this.r0;
                    if (windowInsets != null) {
                        ppcVar.setBottomPadding(windowInsets.getSystemWindowInsetBottom());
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
                transitionSet.excludeChildren(src.class, true);
                transitionSet.excludeChildren(msc.class, true);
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
                this.n.c(2131230921, -1, -1041108, 1.0f, true, ue6.M0(2131743050, null), false, z);
                this.n.setOnClickListener(new gpc(this, (byte) 0));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vpc.v(boolean):void");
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
        qpc qpcVar = this.s;
        if (qpcVar != null) {
            qpcVar.invalidate();
        }
    }

    public final void y() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vpc.y():void");
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }
}
