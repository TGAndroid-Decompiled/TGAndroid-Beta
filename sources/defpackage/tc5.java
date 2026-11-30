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
public final class tc5 implements hq7 {
    public static tc5 f0 = null;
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
    public final zc5 W;
    public final s59 X;
    public boolean Y;
    public boolean Z;
    public final rc5 a;
    public boolean a0;
    public final zc b;
    public AnimatorSet b0;
    public final b81 c;
    public final FrameLayout d;
    public final a81 e;
    public ValueAnimator e0;
    public final xc5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final jc0 w;
    public final p59 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final pc5 U = new pc5(this, (byte) 0);
    public final pc5 V = new pc5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public tc5(final Context context, int i) {
        this.h = i;
        rc5 rc5Var = new rc5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = rc5Var;
        rc5Var.setAlpha(0.7f);
        zc5 zc5Var = new zc5(context, i);
        this.W = zc5Var;
        rc5Var.addView(zc5Var, rwe.e(-1, -1, 17));
        jc0 jc0Var = new jc0(context, true);
        this.w = jc0Var;
        jc0Var.setStyle(5);
        jc0Var.setCentered(true);
        jc0Var.setVisibility(8);
        jc0Var.setDelegate(new ub5(this, (byte) 2));
        h(false);
        rc5Var.addView(jc0Var, rwe.e(108, 36, 49));
        zc zcVar = new zc((byte) 24, context, this);
        this.b = zcVar;
        b81 b81Var = new b81(this, context);
        this.c = b81Var;
        zcVar.addView(b81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        p59 p59Var = new p59(2131624043, hl.M(40.0f), hl.M(40.0f), true, null);
        this.x = p59Var;
        p59Var.h = true;
        imageView.setAnimation(p59Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, rwe.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        a81 a81Var = new a81(this, context, (byte) 2);
        this.e = a81Var;
        a81Var.setOnClickListener(new yh3(this, (byte) 29));
        a81Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        de0 de0Var = new de0(context);
        linearLayout.e = de0Var;
        de0Var.setRoundRadius(hl.M(22.0f));
        frameLayout2.addView(de0Var, rwe.c(44.0f, 44));
        int M = hl.M(6.0f);
        int o = fn2.o(-1, 76);
        frameLayout2.setBackground(xrb.i0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new uc5(linearLayout, (byte) 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hl.o());
        TextView m = tn8.m(linearLayout2, textView, rwe.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(fn2.o(-1, 153));
        linearLayout2.addView(m, rwe.o(-1, -2));
        frameLayout2.addView(linearLayout2, rwe.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, rwe.t(-1, -2, 0, 10, 10, 10, 10));
        nqc nqcVar = new nqc(context, 44.0f);
        linearLayout.c = nqcVar;
        nqcVar.setTextSize(12);
        nqcVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                xc5 xc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = xc5Var.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        lb5.m1(xc5Var.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nqcVar.setCheckable(true);
        nqcVar.a(fn2.o(-1, 38), fn2.o(-1, 76));
        nqc nqcVar2 = new nqc(context, 44.0f);
        linearLayout.d = nqcVar2;
        nqcVar2.setTextSize(12);
        nqcVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                xc5 xc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = xc5Var.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        lb5.m1(xc5Var.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nqc nqcVar3 = new nqc(context, 44.0f);
        nqcVar3.setTextSize(12);
        nqcVar3.c(2131230921, -1, -3257782, 0.3f, false, xd6.M0(2131743008, null), false, false);
        nqcVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                xc5 xc5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(xc5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = xc5Var.d.h;
                                hl.A3(textViewArr[0]);
                                hl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        lb5.m1(xc5Var.getContext(), new zf1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        knc kncVar = new knc(context);
        kncVar.setChildSize(68);
        kncVar.setUseStartPadding(false);
        kncVar.addView(nqcVar, rwe.c(63.0f, 68));
        kncVar.addView(nqcVar2, rwe.c(63.0f, 68));
        kncVar.addView(nqcVar3, rwe.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(kncVar, rwe.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        a81Var.addView((View) linearLayout, rwe.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = hl.M(105.0f);
        layoutParams.width = hl.M(105.0f);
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
        tc5 tc5Var = f0;
        if (tc5Var != null) {
            tc5Var.f(false);
            tc5 tc5Var2 = f0;
            WindowManager windowManager = tc5Var2.n;
            rc5 rc5Var = tc5Var2.a;
            rc5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new nc5(rc5Var, tc5Var2.b, tc5Var2.d, windowManager, tc5Var2.e)).start();
            f0.e();
            f0 = null;
            ed5.d();
            lq7.e().k(lq7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!av9.d() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !lb5.t5) {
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
        tc5 tc5Var;
        ed5 ed5Var;
        ed5.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = hl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = hl.X(context);
        if (!av9.d() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || lb5.t5 || hl.G1(X) || ((ed5Var = ed5.e) != null && ed5Var.b != null)) : !(!z || g0 || (!a.y && lb5.t5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (tc5Var = f0) != null && tc5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = hl.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    tc5 tc5Var2 = new tc5(context, account);
                    f0 = tc5Var2;
                    tc5Var2.r = canDrawOverlays2;
                    if (canDrawOverlays2) {
                        windowManager = (WindowManager) a.b.getSystemService("window");
                    } else {
                        windowManager = X2.getWindowManager();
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
                    b2.width = hl.M(100.0f);
                    b2.height = hl.M(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    tc5 tc5Var3 = f0;
                    tc5Var3.s = b3;
                    windowManager.addView(tc5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = hl.M(100.0f);
                    b4.height = hl.M(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    lq7.f(f0.h).a(f0, lq7.v2);
                    lq7.e().a(f0, lq7.R4);
                    lq7.e().a(f0, lq7.C2);
                    ed5.d();
                }
            }
            tc5 tc5Var4 = f0;
            if (tc5Var4 != null) {
                jc0 jc0Var = tc5Var4.w;
                if (jc0Var.getTag() == null) {
                    jc0Var.animate().setListener(null).cancel();
                    if (jc0Var.getVisibility() != 0) {
                        jc0Var.setVisibility(0);
                        jc0Var.setAlpha(0.0f);
                        jc0Var.setScaleX(0.5f);
                        jc0Var.setScaleY(0.5f);
                    }
                    jc0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    jc0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        tc5 tc5Var5 = f0;
        if (tc5Var5 != null && !tc5Var5.r) {
            tc5Var5.a.setVisibility(8);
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
            rc5 rc5Var = this.a;
            if (z) {
                rc5Var.animate().alpha(1.0f).start();
            } else {
                rc5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != lq7.v2 && i != lq7.R4) {
            if (i == lq7.C2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        lq7.f(this.h).n(this, lq7.v2);
        lq7.e().n(this, lq7.R4);
        lq7.e().n(this, lq7.E2);
        lq7.e().n(this, lq7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            a81 a81Var = this.e;
            a81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            xc5 xc5Var = this.f;
            if (z2) {
                if (a81Var.getVisibility() != 0) {
                    a81Var.setVisibility(0);
                    a81Var.setAlpha(0.0f);
                    xc5Var.setScaleX(0.7f);
                    xc5Var.setScaleY(0.7f);
                }
                a81Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                a81Var.animate().alpha(1.0f).setDuration(150L).start();
                xc5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                xc5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                a81Var.animate().alpha(0.0f).setDuration(150L).setListener(new oc5(this, (byte) 1)).start();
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
            b81 b81Var = this.c;
            if (z) {
                zc zcVar = this.b;
                if (zcVar.getVisibility() != 0) {
                    zcVar.setVisibility(0);
                    b81Var.setAlpha(0.0f);
                    b81Var.setScaleX(0.5f);
                    b81Var.setScaleY(0.5f);
                    this.x.H(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(b81Var, View.ALPHA, b81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(b81Var, View.SCALE_X, b81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(b81Var, View.SCALE_Y, b81Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(b81Var, View.ALPHA, b81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(b81Var, View.SCALE_X, b81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(b81Var, View.SCALE_Y, b81Var.getScaleY(), 0.5f));
            this.b0.addListener(new oc5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        ed2 ed2Var;
        jc0 jc0Var = this.w;
        ic0 ic0Var = jc0Var.a;
        if (ic0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                ed2Var = sharedInstance.groupCall;
            } else {
                ed2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (ed2Var != null) {
                ArrayList arrayList = ed2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (a77.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            jc0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        jc0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                jc0Var.b(2, i2, null);
                jc0Var.a(z);
                return;
            }
            while (i < 3) {
                jc0Var.b(i, i2, null);
                i++;
            }
            jc0Var.a(z);
            return;
        }
        ic0Var.g = true;
    }

    public final void i() {
        int i = hl.q.x;
        rc5 rc5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -hl.M(36.0f)), hl.M(36.0f) + (i - rc5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        jc0 jc0Var = this.w;
        if (i2 < 0) {
            jc0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - rc5Var.getMeasuredWidth()) {
            jc0Var.setTranslationX((-Math.abs(min - (i - rc5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            jc0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        zc zcVar = this.b;
        float measuredWidth = (zcVar.getMeasuredWidth() / 2.0f) + f;
        rc5 rc5Var = this.a;
        float measuredWidth2 = measuredWidth - (rc5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((zcVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (rc5Var.getMeasuredHeight() / 2.0f)) - hl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (rc5Var.getParent() != null) {
            this.n.updateViewLayout(rc5Var, this.s);
        }
    }
}
