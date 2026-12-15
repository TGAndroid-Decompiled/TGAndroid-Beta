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
public final class ah5 implements kv7 {
    public static ah5 f0 = null;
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
    public final fh5 W;
    public final db9 X;
    public boolean Y;
    public boolean Z;
    public final yg5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final n91 c;
    public final FrameLayout d;
    public final m91 e;
    public ValueAnimator e0;
    public final dh5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final ab9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final wg5 U = new wg5(this, (byte) 0);
    public final wg5 V = new wg5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public ah5(final Context context, int i) {
        this.h = i;
        yg5 yg5Var = new yg5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = yg5Var;
        yg5Var.setAlpha(0.7f);
        fh5 fh5Var = new fh5(context, i);
        this.W = fh5Var;
        yg5Var.addView(fh5Var, x2f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new ub5(this, (byte) 7));
        h(false);
        yg5Var.addView(sd0Var, x2f.e(108, 36, 49));
        kd kdVar = new kd((byte) 25, context, this);
        this.b = kdVar;
        n91 n91Var = new n91(this, context);
        this.c = n91Var;
        kdVar.addView(n91Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ab9 ab9Var = new ab9(2131624044, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = ab9Var;
        ab9Var.h = true;
        imageView.setAnimation(ab9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, x2f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        m91 m91Var = new m91(this, context, (byte) 2);
        this.e = m91Var;
        m91Var.setOnClickListener(new og5(this, (byte) 1));
        m91Var.setClipChildren(false);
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
        frameLayout2.addView(mf0Var, x2f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int o = hp2.o(-1, 76);
        frameLayout2.setBackground(vxb.g0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new og5(linearLayout, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView m = zs8.m(linearLayout2, textView, x2f.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(hp2.o(-1, 153));
        linearLayout2.addView(m, x2f.o(-1, -2));
        frameLayout2.addView(linearLayout2, x2f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, x2f.t(-1, -2, 0, 10, 10, 10, 10));
        lwc lwcVar = new lwc(context, 44.0f);
        linearLayout.c = lwcVar;
        lwcVar.setTextSize(12);
        lwcVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                dh5 dh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = dh5Var.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        lwcVar.setCheckable(true);
        lwcVar.a(hp2.o(-1, 38), hp2.o(-1, 76));
        lwc lwcVar2 = new lwc(context, 44.0f);
        linearLayout.d = lwcVar2;
        lwcVar2.setTextSize(12);
        lwcVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                dh5 dh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = dh5Var.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        lwc lwcVar3 = new lwc(context, 44.0f);
        lwcVar3.setTextSize(12);
        lwcVar3.c(2131230921, -1, -3257782, 0.3f, false, fi6.M0(2131742918, null), false, false);
        lwcVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                dh5 dh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(dh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = dh5Var.d.h;
                                bm.C3(textViewArr[0]);
                                bm.C3(textViewArr[1]);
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
                        sf5.g1(dh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        ltc ltcVar = new ltc(context);
        ltcVar.setChildSize(68);
        ltcVar.setUseStartPadding(false);
        ltcVar.addView(lwcVar, x2f.c(63.0f, 68));
        ltcVar.addView(lwcVar2, x2f.c(63.0f, 68));
        ltcVar.addView(lwcVar3, x2f.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(ltcVar, x2f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        m91Var.addView((View) linearLayout, x2f.c(-2.0f, -2));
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
        ah5 ah5Var = f0;
        if (ah5Var != null) {
            ah5Var.f(false);
            ah5 ah5Var2 = f0;
            WindowManager windowManager = ah5Var2.n;
            yg5 yg5Var = ah5Var2.a;
            yg5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ug5(yg5Var, ah5Var2.b, ah5Var2.d, windowManager, ah5Var2.e)).start();
            f0.e();
            f0 = null;
            kh5.c();
            ov7.e().k(ov7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!d0a.c() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !sf5.p5) {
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
        ah5 ah5Var;
        kh5 kh5Var;
        kh5.d();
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
        if (!d0a.c() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || sf5.p5 || bm.I1(X) || ((kh5Var = kh5.e) != null && kh5Var.b != null)) : !(!z || g0 || (!a.y && sf5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (ah5Var = f0) != null && ah5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = bm.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    ah5 ah5Var2 = new ah5(context, account);
                    f0 = ah5Var2;
                    ah5Var2.r = canDrawOverlays2;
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
                    ah5 ah5Var3 = f0;
                    ah5Var3.s = b3;
                    windowManager.addView(ah5Var3.a, b3);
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
                    ov7.f(f0.h).a(f0, ov7.x2);
                    ov7.e().a(f0, ov7.T4);
                    ov7.e().a(f0, ov7.E2);
                    kh5.c();
                }
            }
            ah5 ah5Var4 = f0;
            if (ah5Var4 != null) {
                sd0 sd0Var = ah5Var4.w;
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
        ah5 ah5Var5 = f0;
        if (ah5Var5 != null && !ah5Var5.r) {
            ah5Var5.a.setVisibility(8);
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
            yg5 yg5Var = this.a;
            if (z) {
                yg5Var.animate().alpha(1.0f).start();
            } else {
                yg5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ov7.x2 && i != ov7.T4) {
            if (i == ov7.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        ov7.f(this.h).n(this, ov7.x2);
        ov7.e().n(this, ov7.T4);
        ov7.e().n(this, ov7.G2);
        ov7.e().n(this, ov7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            m91 m91Var = this.e;
            m91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            dh5 dh5Var = this.f;
            if (z2) {
                if (m91Var.getVisibility() != 0) {
                    m91Var.setVisibility(0);
                    m91Var.setAlpha(0.0f);
                    dh5Var.setScaleX(0.7f);
                    dh5Var.setScaleY(0.7f);
                }
                m91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                m91Var.animate().alpha(1.0f).setDuration(150L).start();
                dh5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                dh5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                m91Var.animate().alpha(0.0f).setDuration(150L).setListener(new vg5(this, (byte) 1)).start();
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
            n91 n91Var = this.c;
            if (z) {
                kd kdVar = this.b;
                if (kdVar.getVisibility() != 0) {
                    kdVar.setVisibility(0);
                    n91Var.setAlpha(0.0f);
                    n91Var.setScaleX(0.5f);
                    n91Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(n91Var, View.ALPHA, n91Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(n91Var, View.SCALE_X, n91Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(n91Var, View.SCALE_Y, n91Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(n91Var, View.ALPHA, n91Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(n91Var, View.SCALE_X, n91Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(n91Var, View.SCALE_Y, n91Var.getScaleY(), 0.5f));
            this.b0.addListener(new vg5(this, (byte) 0));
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
                        if (xa7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        yg5 yg5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -bm.M(36.0f)), bm.M(36.0f) + (i - yg5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        sd0 sd0Var = this.w;
        if (i2 < 0) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - yg5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - yg5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        yg5 yg5Var = this.a;
        float measuredWidth2 = measuredWidth - (yg5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (yg5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (yg5Var.getParent() != null) {
            this.n.updateViewLayout(yg5Var, this.s);
        }
    }
}
