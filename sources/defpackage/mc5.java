package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class mc5 implements kp7 {
    public static mc5 f0 = null;
    public static boolean g0 = true;
    public boolean E;
    public boolean F;
    public boolean H;
    public int K;
    public int L;
    public int O;
    public int P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public final rc5 W;
    public final t49 X;
    public boolean Y;
    public boolean Z;
    public final kc5 a;
    public boolean a0;
    public final zd b;
    public AnimatorSet b0;
    public final b91 c;
    public final FrameLayout d;
    public final a91 e;
    public ValueAnimator e0;
    public final pc5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final jd0 w;
    public final q49 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final ic5 U = new ic5(this, (byte) 0);
    public final ic5 V = new ic5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public mc5(final Context context, int i) {
        this.h = i;
        kc5 kc5Var = new kc5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = kc5Var;
        kc5Var.setAlpha(0.7f);
        rc5 rc5Var = new rc5(context, i);
        this.W = rc5Var;
        kc5Var.addView(rc5Var, dve.e(-1, -1, 17));
        jd0 jd0Var = new jd0(context, true);
        this.w = jd0Var;
        jd0Var.setStyle(5);
        jd0Var.setCentered(true);
        jd0Var.setVisibility(8);
        jd0Var.setDelegate(new na5(this, (byte) 5));
        h(false);
        kc5Var.addView(jd0Var, dve.e(108, 36, 49));
        zd zdVar = new zd((byte) 24, context, this);
        this.b = zdVar;
        b91 b91Var = new b91(this, context);
        this.c = b91Var;
        zdVar.addView(b91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        q49 q49Var = new q49(2131624043, hm.L(40.0f), hm.L(40.0f), true, null);
        this.x = q49Var;
        q49Var.h = true;
        imageView.setAnimation(q49Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, dve.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        a91 a91Var = new a91(this, context, (byte) 2);
        this.e = a91Var;
        a91Var.setOnClickListener(new fc5(this, (byte) 0));
        a91Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        df0 df0Var = new df0(context);
        linearLayout.e = df0Var;
        df0Var.setRoundRadius(hm.L(22.0f));
        frameLayout2.addView(df0Var, dve.c(44.0f, 44));
        int L = hm.L(6.0f);
        int p = co2.p(-1, 76);
        frameLayout2.setBackground(brb.i0(L, L, L, L, 0, p, p));
        frameLayout2.setOnClickListener(new fc5(linearLayout, (byte) 1));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hm.o());
        TextView m = um8.m(linearLayout2, textView, dve.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(co2.p(-1, 153));
        linearLayout2.addView(m, dve.o(-1, -2));
        frameLayout2.addView(linearLayout2, dve.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, dve.t(-1, -2, 0, 10, 10, 10, 10));
        npc npcVar = new npc(context, 44.0f);
        linearLayout.c = npcVar;
        npcVar.setTextSize(12);
        npcVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pc5 pc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pc5Var.d.h;
                                hm.z3(textViewArr[0]);
                                hm.z3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        db5.m1(pc5Var.getContext(), new xg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        npcVar.setCheckable(true);
        npcVar.a(co2.p(-1, 38), co2.p(-1, 76));
        npc npcVar2 = new npc(context, 44.0f);
        linearLayout.d = npcVar2;
        npcVar2.setTextSize(12);
        npcVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pc5 pc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pc5Var.d.h;
                                hm.z3(textViewArr[0]);
                                hm.z3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        db5.m1(pc5Var.getContext(), new xg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        npc npcVar3 = new npc(context, 44.0f);
        npcVar3.setTextSize(12);
        npcVar3.c(2131230919, -1, -3257782, 0.3f, false, nd6.M0(2131742984, null), false, false);
        npcVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pc5 pc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pc5Var.d.h;
                                hm.z3(textViewArr[0]);
                                hm.z3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        db5.m1(pc5Var.getContext(), new xg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nmc nmcVar = new nmc(context);
        nmcVar.setChildSize(68);
        nmcVar.setUseStartPadding(false);
        nmcVar.addView(npcVar, dve.c(63.0f, 68));
        nmcVar.addView(npcVar2, dve.c(63.0f, 68));
        nmcVar.addView(npcVar3, dve.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(nmcVar, dve.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        a91Var.addView((View) linearLayout, dve.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = hm.L(105.0f);
        layoutParams.width = hm.L(105.0f);
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (Settings.canDrawOverlays(context)) {
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2003;
            }
        } else {
            layoutParams.type = 99;
        }
        layoutParams.flags = 520;
        return layoutParams;
    }

    public static void c() {
        mc5 mc5Var = f0;
        if (mc5Var != null) {
            mc5Var.f(false);
            mc5 mc5Var2 = f0;
            WindowManager windowManager = mc5Var2.n;
            kc5 kc5Var = mc5Var2.a;
            kc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new gc5(kc5Var, mc5Var2.b, mc5Var2.d, windowManager, mc5Var2.e)).start();
            f0.e();
            f0 = null;
            wc5.d();
            op7.e().k(op7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!bu9.d() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !db5.t5) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static void k(Context context) {
        boolean z;
        boolean z2;
        WindowManager windowManager;
        mc5 mc5Var;
        wc5 wc5Var;
        wc5.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = hm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity W = hm.W(context);
        if (!bu9.d() && (!canDrawOverlays ? !(!z || g0 || W == null || a.y || db5.t5 || hm.F1(W) || ((wc5Var = wc5.e) != null && wc5Var.b != null)) : !(!z || g0 || (!a.y && db5.t5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (mc5Var = f0) != null && mc5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity W2 = hm.W(context);
                if (canDrawOverlays2 || W2 != null) {
                    mc5 mc5Var2 = new mc5(context, account);
                    f0 = mc5Var2;
                    mc5Var2.r = canDrawOverlays2;
                    if (canDrawOverlays2) {
                        windowManager = (WindowManager) a.b.getSystemService("window");
                    } else {
                        windowManager = W2.getWindowManager();
                    }
                    f0.n = windowManager;
                    WindowManager.LayoutParams b = b(context);
                    b.width = -1;
                    b.height = -1;
                    b.dimAmount = 0.25f;
                    b.flags = 522;
                    windowManager.addView(f0.e, b);
                    f0.e.setVisibility(8);
                    WindowManager.LayoutParams b2 = b(context);
                    b2.gravity = 81;
                    b2.width = hm.L(100.0f);
                    b2.height = hm.L(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    mc5 mc5Var3 = f0;
                    mc5Var3.s = b3;
                    windowManager.addView(mc5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = hm.L(100.0f);
                    b4.height = hm.L(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    op7.f(f0.h).a(f0, op7.v2);
                    op7.e().a(f0, op7.R4);
                    op7.e().a(f0, op7.C2);
                    wc5.d();
                }
            }
            mc5 mc5Var4 = f0;
            if (mc5Var4 != null) {
                jd0 jd0Var = mc5Var4.w;
                if (jd0Var.getTag() == null) {
                    jd0Var.animate().setListener(null).cancel();
                    if (jd0Var.getVisibility() != 0) {
                        jd0Var.setVisibility(0);
                        jd0Var.setAlpha(0.0f);
                        jd0Var.setScaleX(0.5f);
                        jd0Var.setScaleY(0.5f);
                    }
                    jd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    jd0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        mc5 mc5Var5 = f0;
        if (mc5Var5 != null && !mc5Var5.r) {
            mc5Var5.a.setVisibility(8);
        }
        c();
    }

    public final void a() {
        boolean z;
        if (!this.Z && !this.y) {
            z = false;
        } else {
            z = true;
        }
        if (this.a0 != z) {
            this.a0 = z;
            kc5 kc5Var = this.a;
            if (z) {
                kc5Var.animate().alpha(1.0f).start();
            } else {
                kc5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.v2 && i != op7.R4) {
            if (i == op7.C2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        op7.f(this.h).n(this, op7.v2);
        op7.e().n(this, op7.R4);
        op7.e().n(this, op7.E2);
        op7.e().n(this, op7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            a91 a91Var = this.e;
            a91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            pc5 pc5Var = this.f;
            if (z2) {
                if (a91Var.getVisibility() != 0) {
                    a91Var.setVisibility(0);
                    a91Var.setAlpha(0.0f);
                    pc5Var.setScaleX(0.7f);
                    pc5Var.setScaleY(0.7f);
                }
                a91Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                a91Var.animate().alpha(1.0f).setDuration(150L).start();
                pc5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                pc5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                a91Var.animate().alpha(0.0f).setDuration(150L).setListener(new hc5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.E != z) {
            this.E = z;
            AnimatorSet animatorSet = this.b0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.b0.cancel();
            }
            b91 b91Var = this.c;
            if (z) {
                zd zdVar = this.b;
                if (zdVar.getVisibility() != 0) {
                    zdVar.setVisibility(0);
                    b91Var.setAlpha(0.0f);
                    b91Var.setScaleX(0.5f);
                    b91Var.setScaleY(0.5f);
                    this.x.H(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(b91Var, View.ALPHA, b91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(b91Var, View.SCALE_X, b91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(b91Var, View.SCALE_Y, b91Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(b91Var, View.ALPHA, b91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(b91Var, View.SCALE_X, b91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(b91Var, View.SCALE_Y, b91Var.getScaleY(), 0.5f));
            this.b0.addListener(new hc5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        be2 be2Var;
        jd0 jd0Var = this.w;
        id0 id0Var = jd0Var.a;
        if (id0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                be2Var = sharedInstance.groupCall;
            } else {
                be2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (be2Var != null) {
                ArrayList arrayList = be2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (s67.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            jd0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        jd0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                jd0Var.b(2, i2, null);
                jd0Var.a(z);
                return;
            }
            while (i < 3) {
                jd0Var.b(i, i2, null);
                i++;
            }
            jd0Var.a(z);
            return;
        }
        id0Var.g = true;
    }

    public final void i() {
        int i = hm.q.x;
        kc5 kc5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -hm.L(36.0f)), hm.L(36.0f) + (i - kc5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        jd0 jd0Var = this.w;
        if (i2 < 0) {
            jd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - kc5Var.getMeasuredWidth()) {
            jd0Var.setTranslationX((-Math.abs(min - (i - kc5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            jd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        zd zdVar = this.b;
        float measuredWidth = (zdVar.getMeasuredWidth() / 2.0f) + f;
        kc5 kc5Var = this.a;
        float measuredWidth2 = measuredWidth - (kc5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((zdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (kc5Var.getMeasuredHeight() / 2.0f)) - hm.L(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (kc5Var.getParent() != null) {
            this.n.updateViewLayout(kc5Var, this.s);
        }
    }
}
