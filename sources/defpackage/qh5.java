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
public final class qh5 implements tw7 {
    public static qh5 f0 = null;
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
    public final vh5 W;
    public final fd9 X;
    public boolean Y;
    public boolean Z;
    public final oh5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final k91 c;
    public final FrameLayout d;
    public final j91 e;
    public ValueAnimator e0;
    public final th5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final cd9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final mh5 U = new mh5(this, (byte) 0);
    public final mh5 V = new mh5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public qh5(final Context context, int i) {
        this.h = i;
        oh5 oh5Var = new oh5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = oh5Var;
        oh5Var.setAlpha(0.7f);
        vh5 vh5Var = new vh5(context, i);
        this.W = vh5Var;
        oh5Var.addView(vh5Var, o6f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new ya5(this, (byte) 8));
        h(false);
        oh5Var.addView(sd0Var, o6f.e(108, 36, 49));
        kd kdVar = new kd((byte) 25, context, this);
        this.b = kdVar;
        k91 k91Var = new k91(this, context);
        this.c = k91Var;
        kdVar.addView(k91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cd9 cd9Var = new cd9(2131624045, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = cd9Var;
        cd9Var.h = true;
        imageView.setAnimation(cd9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, o6f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        j91 j91Var = new j91(this, context, (byte) 2);
        this.e = j91Var;
        j91Var.setOnClickListener(new uf5(this, (byte) 2));
        j91Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        mf0 mf0Var = new mf0(context);
        linearLayout.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(22.0f));
        frameLayout2.addView(mf0Var, o6f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int p = fp2.p(-1, 76);
        frameLayout2.setBackground(p0c.h0(M, M, M, M, 0, p, p));
        frameLayout2.setOnClickListener(new uf5(linearLayout, (byte) 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView j = nu9.j(linearLayout2, textView, o6f.o(-1, -2), context);
        linearLayout.b = j;
        j.setTextSize(12.0f);
        j.setTextColor(fp2.p(-1, 153));
        linearLayout2.addView(j, o6f.o(-1, -2));
        frameLayout2.addView(linearLayout2, o6f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, o6f.t(-1, -2, 0, 10, 10, 10, 10));
        f0d f0dVar = new f0d(context, 44.0f);
        linearLayout.c = f0dVar;
        f0dVar.setTextSize(12);
        f0dVar.setOnClickListener(new View.OnClickListener() {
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jg5.h1(th5Var.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        f0dVar.setCheckable(true);
        f0dVar.a(fp2.p(-1, 38), fp2.p(-1, 76));
        f0d f0dVar2 = new f0d(context, 44.0f);
        linearLayout.d = f0dVar2;
        f0dVar2.setTextSize(12);
        f0dVar2.setOnClickListener(new View.OnClickListener() {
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jg5.h1(th5Var.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        f0d f0dVar3 = new f0d(context, 44.0f);
        f0dVar3.setTextSize(12);
        f0dVar3.c(2131230921, -1, -3257782, 0.3f, false, wi6.M0(2131742837, null), false, false);
        f0dVar3.setOnClickListener(new View.OnClickListener() {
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
                                bm.D3(textViewArr[0]);
                                bm.D3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jg5.h1(th5Var.getContext(), new gh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        exc excVar = new exc(context);
        excVar.setChildSize(68);
        excVar.setUseStartPadding(false);
        excVar.addView(f0dVar, o6f.c(63.0f, 68));
        excVar.addView(f0dVar2, o6f.c(63.0f, 68));
        excVar.addView(f0dVar3, o6f.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(excVar, o6f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        j91Var.addView((View) linearLayout, o6f.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = bm.M(105.0f);
        layoutParams.width = bm.M(105.0f);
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
        qh5 qh5Var = f0;
        if (qh5Var != null) {
            qh5Var.f(false);
            qh5 qh5Var2 = f0;
            WindowManager windowManager = qh5Var2.n;
            oh5 oh5Var = qh5Var2.a;
            oh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new kh5(oh5Var, qh5Var2.b, qh5Var2.d, windowManager, qh5Var2.e)).start();
            f0.e();
            f0 = null;
            ai5.e();
            xw7.e().k(xw7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!c2a.e() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !jg5.p5) {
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
        qh5 qh5Var;
        ai5 ai5Var;
        ai5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = bm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = bm.X(context);
        if (!c2a.e() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || jg5.p5 || bm.J1(X) || ((ai5Var = ai5.e) != null && ai5Var.b != null)) : !(!z || g0 || (!a.y && jg5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (qh5Var = f0) != null && qh5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = bm.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    qh5 qh5Var2 = new qh5(context, account);
                    f0 = qh5Var2;
                    qh5Var2.r = canDrawOverlays2;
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
                    b2.width = bm.M(100.0f);
                    b2.height = bm.M(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    qh5 qh5Var3 = f0;
                    qh5Var3.s = b3;
                    windowManager.addView(qh5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = bm.M(100.0f);
                    b4.height = bm.M(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    xw7.f(f0.h).a(f0, xw7.x2);
                    xw7.e().a(f0, xw7.W4);
                    xw7.e().a(f0, xw7.E2);
                    ai5.e();
                }
            }
            qh5 qh5Var4 = f0;
            if (qh5Var4 != null) {
                sd0 sd0Var = qh5Var4.w;
                if (sd0Var.getTag() == null) {
                    sd0Var.animate().setListener(null).cancel();
                    if (sd0Var.getVisibility() != 0) {
                        sd0Var.setVisibility(0);
                        sd0Var.setAlpha(0.0f);
                        sd0Var.setScaleX(0.5f);
                        sd0Var.setScaleY(0.5f);
                    }
                    sd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    sd0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        qh5 qh5Var5 = f0;
        if (qh5Var5 != null && !qh5Var5.r) {
            qh5Var5.a.setVisibility(8);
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
            oh5 oh5Var = this.a;
            if (z) {
                oh5Var.animate().alpha(1.0f).start();
            } else {
                oh5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != xw7.x2 && i != xw7.W4) {
            if (i == xw7.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        xw7.f(this.h).n(this, xw7.x2);
        xw7.e().n(this, xw7.W4);
        xw7.e().n(this, xw7.G2);
        xw7.e().n(this, xw7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            j91 j91Var = this.e;
            j91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            th5 th5Var = this.f;
            if (z2) {
                if (j91Var.getVisibility() != 0) {
                    j91Var.setVisibility(0);
                    j91Var.setAlpha(0.0f);
                    th5Var.setScaleX(0.7f);
                    th5Var.setScaleY(0.7f);
                }
                j91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                j91Var.animate().alpha(1.0f).setDuration(150L).start();
                th5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                th5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                j91Var.animate().alpha(0.0f).setDuration(150L).setListener(new lh5(this, (byte) 1)).start();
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
            k91 k91Var = this.c;
            if (z) {
                kd kdVar = this.b;
                if (kdVar.getVisibility() != 0) {
                    kdVar.setVisibility(0);
                    k91Var.setAlpha(0.0f);
                    k91Var.setScaleX(0.5f);
                    k91Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(k91Var, View.ALPHA, k91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(k91Var, View.SCALE_X, k91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(k91Var, View.SCALE_Y, k91Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(k91Var, View.ALPHA, k91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(k91Var, View.SCALE_X, k91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(k91Var, View.SCALE_Y, k91Var.getScaleY(), 0.5f));
            this.b0.addListener(new lh5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        ze2 ze2Var;
        sd0 sd0Var = this.w;
        rd0 rd0Var = sd0Var.a;
        if (rd0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                ze2Var = sharedInstance.groupCall;
            } else {
                ze2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (ze2Var != null) {
                ArrayList arrayList = ze2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (fc7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            sd0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        sd0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                sd0Var.b(2, i2, null);
                sd0Var.a(z);
                return;
            }
            while (i < 3) {
                sd0Var.b(i, i2, null);
                i++;
            }
            sd0Var.a(z);
            return;
        }
        rd0Var.g = true;
    }

    public final void i() {
        int i = bm.q.x;
        oh5 oh5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -bm.M(36.0f)), bm.M(36.0f) + (i - oh5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        sd0 sd0Var = this.w;
        if (i2 < 0) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - oh5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - oh5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        oh5 oh5Var = this.a;
        float measuredWidth2 = measuredWidth - (oh5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (oh5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (oh5Var.getParent() != null) {
            this.n.updateViewLayout(oh5Var, this.s);
        }
    }
}
