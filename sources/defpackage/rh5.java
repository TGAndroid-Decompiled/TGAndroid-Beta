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
public final class rh5 implements uv7 {
    public static rh5 i0 = null;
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
    public final vh5 Z;
    public final ph5 a;
    public final sa9 a0;
    public final ie b;
    public boolean b0;
    public final t91 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final s91 e;
    public AnimatorSet e0;
    public final th5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final ie0 w;
    public final pa9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public final oh5 X = new oh5(this, (byte) 0);
    public final oh5 Y = new oh5(this, (byte) 1);
    public boolean f0 = false;
    public float g0 = 0.0f;

    public rh5(final Context context, int i) {
        this.h = i;
        ph5 ph5Var = new ph5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = ph5Var;
        ph5Var.setAlpha(0.7f);
        vh5 vh5Var = new vh5(context, i);
        this.Z = vh5Var;
        ph5Var.addView(vh5Var, nqh.e(-1, -1, 17));
        ie0 ie0Var = new ie0(context, true);
        this.w = ie0Var;
        ie0Var.setStyle(5);
        ie0Var.setCentered(true);
        ie0Var.setVisibility(8);
        ie0Var.setDelegate(new r45(this, (byte) 16));
        h(false);
        ph5Var.addView(ie0Var, nqh.e(108, 36, 49));
        ie ieVar = new ie((byte) 26, context, this);
        this.b = ieVar;
        t91 t91Var = new t91(this, context);
        this.c = t91Var;
        ieVar.addView(t91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.a0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        pa9 pa9Var = new pa9(2131624059, nm.M(40.0f), nm.M(40.0f), true, null);
        this.x = pa9Var;
        pa9Var.h = true;
        imageView.setAnimation(pa9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, nqh.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        s91 s91Var = new s91(this, context, (byte) 2);
        this.e = s91Var;
        s91Var.setOnClickListener(new s35(this, (byte) 4));
        s91Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        a6 a6Var = new a6(context, (byte) 20);
        a6Var.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        cg0 cg0Var = new cg0(context);
        linearLayout.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(22.0f));
        a6Var.addView(cg0Var, nqh.c(44.0f, 44));
        int M = nm.M(6.0f);
        int p = ro2.p(-1, 76);
        a6Var.setBackground(aje.h0(M, M, M, M, 0, p, p));
        a6Var.setOnClickListener(new s35(linearLayout, (byte) 5));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(nm.o());
        TextView l = g59.l(linearLayout2, textView, nqh.o(-1, -2), context);
        linearLayout.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(ro2.p(-1, 153));
        linearLayout2.addView(l, nqh.o(-1, -2));
        a6Var.addView(linearLayout2, nqh.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(a6Var, nqh.t(-1, -2, 0, 10, 10, 10, 10));
        mjf mjfVar = new mjf(context, 44.0f);
        linearLayout.c = mjfVar;
        mjfVar.setTextSize(12);
        mjfVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                th5 th5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = th5Var.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        mg5.h1(th5Var.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        mjfVar.setCheckable(true);
        mjfVar.a(ro2.p(-1, 38), ro2.p(-1, 76));
        mjf mjfVar2 = new mjf(context, 44.0f);
        linearLayout.d = mjfVar2;
        mjfVar2.setTextSize(12);
        mjfVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                th5 th5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = th5Var.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        mg5.h1(th5Var.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        mjf mjfVar3 = new mjf(context, 44.0f);
        mjfVar3.setTextSize(12);
        mjfVar3.c(2131230922, -1, -3257782, 0.3f, false, ki6.M0(2131742809, null), false, false);
        mjfVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                th5 th5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(th5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = th5Var.d.h;
                                nm.E3(textViewArr[0]);
                                nm.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        mg5.h1(th5Var.getContext(), new qh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        kgf kgfVar = new kgf(context);
        kgfVar.setChildSize(68);
        kgfVar.setUseStartPadding(false);
        kgfVar.addView(mjfVar, nqh.c(63.0f, 68));
        kgfVar.addView(mjfVar2, nqh.c(63.0f, 68));
        kgfVar.addView(mjfVar3, nqh.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(kgfVar, nqh.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        s91Var.addView((View) linearLayout, nqh.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = nm.M(105.0f);
        layoutParams.width = nm.M(105.0f);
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
        rh5 rh5Var = i0;
        if (rh5Var != null) {
            rh5Var.f(false);
            rh5 rh5Var2 = i0;
            WindowManager windowManager = rh5Var2.n;
            ph5 ph5Var = rh5Var2.a;
            ph5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new mh5(ph5Var, rh5Var2.b, rh5Var2.d, windowManager, rh5Var2.e)).start();
            i0.e();
            i0 = null;
            ix0.f();
            yv7.e().k(yv7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!oz9.e() && i0 == null) {
            if (a.J && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !j0) {
                if (a.y || !mg5.s5) {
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
        rh5 rh5Var;
        ix0 ix0Var;
        ix0.h();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = nm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = nm.X(context);
        if (!oz9.e() && (!canDrawOverlays ? !(!z || j0 || X == null || a.y || mg5.s5 || nm.J1(X) || ((ix0Var = ix0.e) != null && ((xh5) ix0Var.c) != null)) : !(!z || j0 || (!a.y && mg5.s5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (rh5Var = i0) != null && rh5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (i0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = nm.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    rh5 rh5Var2 = new rh5(context, account);
                    i0 = rh5Var2;
                    rh5Var2.r = canDrawOverlays2;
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
                    b2.width = nm.M(100.0f);
                    b2.height = nm.M(150.0f);
                    windowManager.addView(i0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    rh5 rh5Var3 = i0;
                    rh5Var3.s = b3;
                    windowManager.addView(rh5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = nm.M(100.0f);
                    b4.height = nm.M(150.0f);
                    windowManager.addView(i0.d, b4);
                    i0.b.setVisibility(8);
                    i0.a.setScaleX(0.5f);
                    i0.a.setScaleY(0.5f);
                    i0.a.setAlpha(0.0f);
                    i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    yv7.f(i0.h).a(i0, yv7.x2);
                    yv7.e().a(i0, yv7.X4);
                    yv7.e().a(i0, yv7.E2);
                    ix0.f();
                }
            }
            rh5 rh5Var4 = i0;
            if (rh5Var4 != null) {
                ie0 ie0Var = rh5Var4.w;
                if (ie0Var.getTag() == null) {
                    ie0Var.animate().setListener(null).cancel();
                    if (ie0Var.getVisibility() != 0) {
                        ie0Var.setVisibility(0);
                        ie0Var.setAlpha(0.0f);
                        ie0Var.setScaleX(0.5f);
                        ie0Var.setScaleY(0.5f);
                    }
                    ie0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    ie0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        rh5 rh5Var5 = i0;
        if (rh5Var5 != null && !rh5Var5.r) {
            rh5Var5.a.setVisibility(8);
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
            ph5 ph5Var = this.a;
            if (z) {
                ph5Var.animate().alpha(1.0f).start();
            } else {
                ph5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.x2 && i != yv7.X4) {
            if (i == yv7.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        yv7.f(this.h).n(this, yv7.x2);
        yv7.e().n(this, yv7.X4);
        yv7.e().n(this, yv7.G2);
        yv7.e().n(this, yv7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            s91 s91Var = this.e;
            s91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            th5 th5Var = this.f;
            if (z2) {
                if (s91Var.getVisibility() != 0) {
                    s91Var.setVisibility(0);
                    s91Var.setAlpha(0.0f);
                    th5Var.setScaleX(0.7f);
                    th5Var.setScaleY(0.7f);
                }
                s91Var.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 4));
                s91Var.animate().alpha(1.0f).setDuration(150L).start();
                th5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                th5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                s91Var.animate().alpha(0.0f).setDuration(150L).setListener(new nh5(this, (byte) 1)).start();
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
            t91 t91Var = this.c;
            if (z) {
                ie ieVar = this.b;
                if (ieVar.getVisibility() != 0) {
                    ieVar.setVisibility(0);
                    t91Var.setAlpha(0.0f);
                    t91Var.setScaleX(0.5f);
                    t91Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(t91Var, View.ALPHA, t91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(t91Var, View.SCALE_X, t91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(t91Var, View.SCALE_Y, t91Var.getScaleY(), 1.0f));
                this.e0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(t91Var, View.ALPHA, t91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(t91Var, View.SCALE_X, t91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(t91Var, View.SCALE_Y, t91Var.getScaleY(), 0.5f));
            this.e0.addListener(new nh5(this, (byte) 0));
            this.e0.setDuration(150L);
            this.e0.start();
        }
    }

    public final void h(boolean z) {
        ne2 ne2Var;
        ie0 ie0Var = this.w;
        he0 he0Var = ie0Var.a;
        if (he0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                ne2Var = sharedInstance.groupCall;
            } else {
                ne2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (ne2Var != null) {
                ArrayList arrayList = ne2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        d1c d1cVar = (d1c) arrayList.get(i3);
                        if (xa7.G1(d1cVar.peer) != selfId && SystemClock.uptimeMillis() - d1cVar.lastSpeakTime <= 500) {
                            ie0Var.b(i, i2, d1cVar);
                        }
                        i3++;
                    } else {
                        ie0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                ie0Var.b(2, i2, null);
                ie0Var.a(z);
                return;
            }
            while (i < 3) {
                ie0Var.b(i, i2, null);
                i++;
            }
            ie0Var.a(z);
            return;
        }
        he0Var.g = true;
    }

    public final void i() {
        int i = nm.q.x;
        ph5 ph5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -nm.M(36.0f)), nm.M(36.0f) + (i - ph5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        ie0 ie0Var = this.w;
        if (i2 < 0) {
            ie0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - ph5Var.getMeasuredWidth()) {
            ie0Var.setTranslationX((-Math.abs(min - (i - ph5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            ie0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        ie ieVar = this.b;
        float measuredWidth = (ieVar.getMeasuredWidth() / 2.0f) + f;
        ph5 ph5Var = this.a;
        float measuredWidth2 = measuredWidth - (ph5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((ieVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (ph5Var.getMeasuredHeight() / 2.0f)) - nm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (ph5Var.getParent() != null) {
            this.n.updateViewLayout(ph5Var, this.s);
        }
    }
}
