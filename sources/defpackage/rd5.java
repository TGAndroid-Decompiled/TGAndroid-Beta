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
public final class rd5 implements kr7 {
    public static rd5 f0 = null;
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
    public final xd5 W;
    public final w69 X;
    public boolean Y;
    public boolean Z;
    public final pd5 a;
    public boolean a0;
    public final yc b;
    public AnimatorSet b0;
    public final m81 c;
    public final FrameLayout d;
    public final l81 e;
    public ValueAnimator e0;
    public final vd5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final tc0 w;
    public final t69 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final nd5 U = new nd5(this, (byte) 0);
    public final nd5 V = new nd5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public rd5(final Context context, int i) {
        this.h = i;
        pd5 pd5Var = new pd5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = pd5Var;
        pd5Var.setAlpha(0.7f);
        xd5 xd5Var = new xd5(context, i);
        this.W = xd5Var;
        pd5Var.addView(xd5Var, vxe.e(-1, -1, 17));
        tc0 tc0Var = new tc0(context, true);
        this.w = tc0Var;
        tc0Var.setStyle(5);
        tc0Var.setCentered(true);
        tc0Var.setVisibility(8);
        tc0Var.setDelegate(new tb5(this, (byte) 5));
        h(false);
        pd5Var.addView(tc0Var, vxe.e(108, 36, 49));
        yc ycVar = new yc((byte) 24, context, this);
        this.b = ycVar;
        m81 m81Var = new m81(this, context);
        this.c = m81Var;
        ycVar.addView(m81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        t69 t69Var = new t69(2131624043, gl.M(40.0f), gl.M(40.0f), true, null);
        this.x = t69Var;
        t69Var.h = true;
        imageView.setAnimation(t69Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, vxe.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        l81 l81Var = new l81(this, context, (byte) 2);
        this.e = l81Var;
        l81Var.setOnClickListener(new ri3(this, (byte) 29));
        l81Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        ne0 ne0Var = new ne0(context);
        linearLayout.e = ne0Var;
        ne0Var.setRoundRadius(gl.M(22.0f));
        frameLayout2.addView(ne0Var, vxe.c(44.0f, 44));
        int M = gl.M(6.0f);
        int o = yn2.o(-1, 76);
        frameLayout2.setBackground(etb.i0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new sd5(linearLayout, (byte) 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(gl.o());
        TextView m = zo8.m(linearLayout2, textView, vxe.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(yn2.o(-1, 153));
        linearLayout2.addView(m, vxe.o(-1, -2));
        frameLayout2.addView(linearLayout2, vxe.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, vxe.t(-1, -2, 0, 10, 10, 10, 10));
        src srcVar = new src(context, 44.0f);
        linearLayout.c = srcVar;
        srcVar.setTextSize(12);
        srcVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                vd5 vd5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vd5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = vd5Var.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jc5.g1(vd5Var.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        srcVar.setCheckable(true);
        srcVar.a(yn2.o(-1, 38), yn2.o(-1, 76));
        src srcVar2 = new src(context, 44.0f);
        linearLayout.d = srcVar2;
        srcVar2.setTextSize(12);
        srcVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                vd5 vd5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vd5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = vd5Var.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jc5.g1(vd5Var.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        src srcVar3 = new src(context, 44.0f);
        srcVar3.setTextSize(12);
        srcVar3.c(2131230921, -1, -3257782, 0.3f, false, ue6.M0(2131743006, null), false, false);
        srcVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                vd5 vd5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(vd5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = vd5Var.d.h;
                                gl.A3(textViewArr[0]);
                                gl.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    zd4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        jc5.g1(vd5Var.getContext(), new lg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        soc socVar = new soc(context);
        socVar.setChildSize(68);
        socVar.setUseStartPadding(false);
        socVar.addView(srcVar, vxe.c(63.0f, 68));
        socVar.addView(srcVar2, vxe.c(63.0f, 68));
        socVar.addView(srcVar3, vxe.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(socVar, vxe.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        l81Var.addView((View) linearLayout, vxe.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = gl.M(105.0f);
        layoutParams.width = gl.M(105.0f);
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
        rd5 rd5Var = f0;
        if (rd5Var != null) {
            rd5Var.f(false);
            rd5 rd5Var2 = f0;
            WindowManager windowManager = rd5Var2.n;
            pd5 pd5Var = rd5Var2.a;
            pd5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ld5(pd5Var, rd5Var2.b, rd5Var2.d, windowManager, rd5Var2.e)).start();
            f0.e();
            f0 = null;
            ce5.e();
            or7.e().k(or7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!dw9.e() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !jc5.p5) {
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
        rd5 rd5Var;
        ce5 ce5Var;
        ce5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = gl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = gl.X(context);
        if (!dw9.e() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || jc5.p5 || gl.G1(X) || ((ce5Var = ce5.e) != null && ce5Var.b != null)) : !(!z || g0 || (!a.y && jc5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (rd5Var = f0) != null && rd5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = gl.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    rd5 rd5Var2 = new rd5(context, account);
                    f0 = rd5Var2;
                    rd5Var2.r = canDrawOverlays2;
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
                    b2.width = gl.M(100.0f);
                    b2.height = gl.M(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    rd5 rd5Var3 = f0;
                    rd5Var3.s = b3;
                    windowManager.addView(rd5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = gl.M(100.0f);
                    b4.height = gl.M(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    or7.f(f0.h).a(f0, or7.v2);
                    or7.e().a(f0, or7.R4);
                    or7.e().a(f0, or7.C2);
                    ce5.e();
                }
            }
            rd5 rd5Var4 = f0;
            if (rd5Var4 != null) {
                tc0 tc0Var = rd5Var4.w;
                if (tc0Var.getTag() == null) {
                    tc0Var.animate().setListener(null).cancel();
                    if (tc0Var.getVisibility() != 0) {
                        tc0Var.setVisibility(0);
                        tc0Var.setAlpha(0.0f);
                        tc0Var.setScaleX(0.5f);
                        tc0Var.setScaleY(0.5f);
                    }
                    tc0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    tc0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        rd5 rd5Var5 = f0;
        if (rd5Var5 != null && !rd5Var5.r) {
            rd5Var5.a.setVisibility(8);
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
            pd5 pd5Var = this.a;
            if (z) {
                pd5Var.animate().alpha(1.0f).start();
            } else {
                pd5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != or7.v2 && i != or7.R4) {
            if (i == or7.C2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        or7.f(this.h).n(this, or7.v2);
        or7.e().n(this, or7.R4);
        or7.e().n(this, or7.E2);
        or7.e().n(this, or7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            l81 l81Var = this.e;
            l81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            vd5 vd5Var = this.f;
            if (z2) {
                if (l81Var.getVisibility() != 0) {
                    l81Var.setVisibility(0);
                    l81Var.setAlpha(0.0f);
                    vd5Var.setScaleX(0.7f);
                    vd5Var.setScaleY(0.7f);
                }
                l81Var.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 4));
                l81Var.animate().alpha(1.0f).setDuration(150L).start();
                vd5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                vd5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                l81Var.animate().alpha(0.0f).setDuration(150L).setListener(new md5(this, (byte) 1)).start();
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
            m81 m81Var = this.c;
            if (z) {
                yc ycVar = this.b;
                if (ycVar.getVisibility() != 0) {
                    ycVar.setVisibility(0);
                    m81Var.setAlpha(0.0f);
                    m81Var.setScaleX(0.5f);
                    m81Var.setScaleY(0.5f);
                    this.x.H(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(m81Var, View.ALPHA, m81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(m81Var, View.SCALE_X, m81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(m81Var, View.SCALE_Y, m81Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(m81Var, View.ALPHA, m81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(m81Var, View.SCALE_X, m81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(m81Var, View.SCALE_Y, m81Var.getScaleY(), 0.5f));
            this.b0.addListener(new md5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        yd2 yd2Var;
        tc0 tc0Var = this.w;
        sc0 sc0Var = tc0Var.a;
        if (sc0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                yd2Var = sharedInstance.groupCall;
            } else {
                yd2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (yd2Var != null) {
                ArrayList arrayList = yd2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (z77.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            tc0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        tc0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                tc0Var.b(2, i2, null);
                tc0Var.a(z);
                return;
            }
            while (i < 3) {
                tc0Var.b(i, i2, null);
                i++;
            }
            tc0Var.a(z);
            return;
        }
        sc0Var.g = true;
    }

    public final void i() {
        int i = gl.q.x;
        pd5 pd5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -gl.M(36.0f)), gl.M(36.0f) + (i - pd5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        tc0 tc0Var = this.w;
        if (i2 < 0) {
            tc0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - pd5Var.getMeasuredWidth()) {
            tc0Var.setTranslationX((-Math.abs(min - (i - pd5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            tc0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        yc ycVar = this.b;
        float measuredWidth = (ycVar.getMeasuredWidth() / 2.0f) + f;
        pd5 pd5Var = this.a;
        float measuredWidth2 = measuredWidth - (pd5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((ycVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (pd5Var.getMeasuredHeight() / 2.0f)) - gl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (pd5Var.getParent() != null) {
            this.n.updateViewLayout(pd5Var, this.s);
        }
    }
}
