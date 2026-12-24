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
public final class fn5 implements f38 {
    public static fn5 i0 = null;
    public static boolean j0 = true;
    public boolean H;
    public boolean I;
    public boolean K;
    public int N;
    public int O;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final kn5 Z;
    public final dn5 a;
    public final yj9 a0;
    public final me b;
    public boolean b0;
    public final eb1 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final db1 e;
    public AnimatorSet e0;
    public final in5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final df0 w;
    public final vj9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public final bn5 X = new bn5(this, (byte) 0);
    public final bn5 Y = new bn5(this, (byte) 1);
    public boolean f0 = false;
    public float g0 = 0.0f;

    public fn5(final Context context, int i) {
        this.h = i;
        dn5 dn5Var = new dn5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = dn5Var;
        dn5Var.setAlpha(0.7f);
        kn5 kn5Var = new kn5(context, i);
        this.Z = kn5Var;
        dn5Var.addView(kn5Var, mgf.e(-1, -1, 17));
        df0 df0Var = new df0(context, true);
        this.w = df0Var;
        df0Var.setStyle(5);
        df0Var.setCentered(true);
        df0Var.setVisibility(8);
        df0Var.setDelegate(new rb5(this, (byte) 14));
        h(false);
        dn5Var.addView(df0Var, mgf.e(108, 36, 49));
        me meVar = new me((byte) 25, context, this);
        this.b = meVar;
        eb1 eb1Var = new eb1(this, context);
        this.c = eb1Var;
        meVar.addView(eb1Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.a0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vj9 vj9Var = new vj9(2131624059, cn.M(40.0f), cn.M(40.0f), true, null);
        this.x = vj9Var;
        vj9Var.h = true;
        imageView.setAnimation(vj9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, mgf.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        db1 db1Var = new db1(this, context, (byte) 2);
        this.e = db1Var;
        db1Var.setOnClickListener(new e95(this, (byte) 3));
        db1Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        yg0 yg0Var = new yg0(context);
        linearLayout.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(22.0f));
        frameLayout2.addView(yg0Var, mgf.c(44.0f, 44));
        int M = cn.M(6.0f);
        int p = or2.p(-1, 76);
        frameLayout2.setBackground(l8c.h0(M, M, M, M, 0, p, p));
        frameLayout2.setOnClickListener(new e95(linearLayout, (byte) 4));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cn.o());
        TextView l = dg9.l(linearLayout2, textView, mgf.o(-1, -2), context);
        linearLayout.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(or2.p(-1, 153));
        linearLayout2.addView(l, mgf.o(-1, -2));
        frameLayout2.addView(linearLayout2, mgf.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, mgf.t(-1, -2, 0, 10, 10, 10, 10));
        u9d u9dVar = new u9d(context, 44.0f);
        linearLayout.c = u9dVar;
        u9dVar.setTextSize(12);
        u9dVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                in5 in5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(in5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = in5Var.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        yl5.h1(in5Var.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        u9dVar.setCheckable(true);
        u9dVar.a(or2.p(-1, 38), or2.p(-1, 76));
        u9d u9dVar2 = new u9d(context, 44.0f);
        linearLayout.d = u9dVar2;
        u9dVar2.setTextSize(12);
        u9dVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                in5 in5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(in5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = in5Var.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        yl5.h1(in5Var.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        u9d u9dVar3 = new u9d(context, 44.0f);
        u9dVar3.setTextSize(12);
        u9dVar3.c(2131230922, -1, -3257782, 0.3f, false, xo6.M0(2131742806, null), false, false);
        u9dVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                in5 in5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(in5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = in5Var.d.h;
                                cn.D3(textViewArr[0]);
                                cn.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        yl5.h1(in5Var.getContext(), new bj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        p6d p6dVar = new p6d(context);
        p6dVar.setChildSize(68);
        p6dVar.setUseStartPadding(false);
        p6dVar.addView(u9dVar, mgf.c(63.0f, 68));
        p6dVar.addView(u9dVar2, mgf.c(63.0f, 68));
        p6dVar.addView(u9dVar3, mgf.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(p6dVar, mgf.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        db1Var.addView((View) linearLayout, mgf.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = cn.M(105.0f);
        layoutParams.width = cn.M(105.0f);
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
        fn5 fn5Var = i0;
        if (fn5Var != null) {
            fn5Var.f(false);
            fn5 fn5Var2 = i0;
            WindowManager windowManager = fn5Var2.n;
            dn5 dn5Var = fn5Var2.a;
            dn5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new zm5(dn5Var, fn5Var2.b, fn5Var2.d, windowManager, fn5Var2.e)).start();
            i0.e();
            i0 = null;
            pn5.e();
            j38.e().k(j38.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!j9a.e() && i0 == null) {
            if (a.J && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !j0) {
                if (a.y || !yl5.s5) {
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
        fn5 fn5Var;
        pn5 pn5Var;
        pn5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = cn.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = cn.X(context);
        if (!j9a.e() && (!canDrawOverlays ? !(!z || j0 || X == null || a.y || yl5.s5 || cn.J1(X) || ((pn5Var = pn5.e) != null && pn5Var.b != null)) : !(!z || j0 || (!a.y && yl5.s5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (fn5Var = i0) != null && fn5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (i0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = cn.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    fn5 fn5Var2 = new fn5(context, account);
                    i0 = fn5Var2;
                    fn5Var2.r = canDrawOverlays2;
                    if (canDrawOverlays2) {
                        windowManager = (WindowManager) a.b.getSystemService("window");
                    } else {
                        windowManager = X2.getWindowManager();
                    }
                    i0.n = windowManager;
                    WindowManager.LayoutParams b = b(context);
                    b.width = -1;
                    b.height = -1;
                    b.dimAmount = 0.25f;
                    b.flags = 522;
                    windowManager.addView(i0.e, b);
                    i0.e.setVisibility(8);
                    WindowManager.LayoutParams b2 = b(context);
                    b2.gravity = 81;
                    b2.width = cn.M(100.0f);
                    b2.height = cn.M(150.0f);
                    windowManager.addView(i0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    fn5 fn5Var3 = i0;
                    fn5Var3.s = b3;
                    windowManager.addView(fn5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = cn.M(100.0f);
                    b4.height = cn.M(150.0f);
                    windowManager.addView(i0.d, b4);
                    i0.b.setVisibility(8);
                    i0.a.setScaleX(0.5f);
                    i0.a.setScaleY(0.5f);
                    i0.a.setAlpha(0.0f);
                    i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    j38.f(i0.h).a(i0, j38.x2);
                    j38.e().a(i0, j38.X4);
                    j38.e().a(i0, j38.E2);
                    pn5.e();
                }
            }
            fn5 fn5Var4 = i0;
            if (fn5Var4 != null) {
                df0 df0Var = fn5Var4.w;
                if (df0Var.getTag() == null) {
                    df0Var.animate().setListener(null).cancel();
                    if (df0Var.getVisibility() != 0) {
                        df0Var.setVisibility(0);
                        df0Var.setAlpha(0.0f);
                        df0Var.setScaleX(0.5f);
                        df0Var.setScaleY(0.5f);
                    }
                    df0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    df0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        fn5 fn5Var5 = i0;
        if (fn5Var5 != null && !fn5Var5.r) {
            fn5Var5.a.setVisibility(8);
        }
        c();
    }

    public final void a() {
        boolean z;
        if (!this.c0 && !this.y) {
            z = false;
        } else {
            z = true;
        }
        if (this.d0 != z) {
            this.d0 = z;
            dn5 dn5Var = this.a;
            if (z) {
                dn5Var.animate().alpha(1.0f).start();
            } else {
                dn5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != j38.x2 && i != j38.X4) {
            if (i == j38.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        j38.f(this.h).n(this, j38.x2);
        j38.e().n(this, j38.X4);
        j38.e().n(this, j38.G2);
        j38.e().n(this, j38.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            db1 db1Var = this.e;
            db1Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            in5 in5Var = this.f;
            if (z2) {
                if (db1Var.getVisibility() != 0) {
                    db1Var.setVisibility(0);
                    db1Var.setAlpha(0.0f);
                    in5Var.setScaleX(0.7f);
                    in5Var.setScaleY(0.7f);
                }
                db1Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                db1Var.animate().alpha(1.0f).setDuration(150L).start();
                in5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                in5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                db1Var.animate().alpha(0.0f).setDuration(150L).setListener(new an5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.H != z) {
            this.H = z;
            AnimatorSet animatorSet = this.e0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.e0.cancel();
            }
            eb1 eb1Var = this.c;
            if (z) {
                me meVar = this.b;
                if (meVar.getVisibility() != 0) {
                    meVar.setVisibility(0);
                    eb1Var.setAlpha(0.0f);
                    eb1Var.setScaleX(0.5f);
                    eb1Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(eb1Var, View.ALPHA, eb1Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(eb1Var, View.SCALE_X, eb1Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(eb1Var, View.SCALE_Y, eb1Var.getScaleY(), 1.0f));
                this.e0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(eb1Var, View.ALPHA, eb1Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(eb1Var, View.SCALE_X, eb1Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(eb1Var, View.SCALE_Y, eb1Var.getScaleY(), 0.5f));
            this.e0.addListener(new an5(this, (byte) 0));
            this.e0.setDuration(150L);
            this.e0.start();
        }
    }

    public final void h(boolean z) {
        fh2 fh2Var;
        df0 df0Var = this.w;
        cf0 cf0Var = df0Var.a;
        if (cf0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                fh2Var = sharedInstance.groupCall;
            } else {
                fh2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (fh2Var != null) {
                ArrayList arrayList = fh2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (fi7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            df0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        df0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                df0Var.b(2, i2, null);
                df0Var.a(z);
                return;
            }
            while (i < 3) {
                df0Var.b(i, i2, null);
                i++;
            }
            df0Var.a(z);
            return;
        }
        cf0Var.g = true;
    }

    public final void i() {
        int i = cn.q.x;
        dn5 dn5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -cn.M(36.0f)), cn.M(36.0f) + (i - dn5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        df0 df0Var = this.w;
        if (i2 < 0) {
            df0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - dn5Var.getMeasuredWidth()) {
            df0Var.setTranslationX((-Math.abs(min - (i - dn5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            df0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        me meVar = this.b;
        float measuredWidth = (meVar.getMeasuredWidth() / 2.0f) + f;
        dn5 dn5Var = this.a;
        float measuredWidth2 = measuredWidth - (dn5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((meVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (dn5Var.getMeasuredHeight() / 2.0f)) - cn.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (dn5Var.getParent() != null) {
            this.n.updateViewLayout(dn5Var, this.s);
        }
    }
}
