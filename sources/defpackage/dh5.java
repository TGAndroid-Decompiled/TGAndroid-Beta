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
public final class dh5 implements ov7 {
    public static dh5 f0 = null;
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
    public final ih5 W;
    public final hb9 X;
    public boolean Y;
    public boolean Z;
    public final bh5 a;
    public boolean a0;
    public final kd b;
    public AnimatorSet b0;
    public final n91 c;
    public final FrameLayout d;
    public final m91 e;
    public ValueAnimator e0;
    public final gh5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final sd0 w;
    public final eb9 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final zg5 U = new zg5(this, (byte) 0);
    public final zg5 V = new zg5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public dh5(final Context context, int i) {
        this.h = i;
        bh5 bh5Var = new bh5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = bh5Var;
        bh5Var.setAlpha(0.7f);
        ih5 ih5Var = new ih5(context, i);
        this.W = ih5Var;
        bh5Var.addView(ih5Var, j3f.e(-1, -1, 17));
        sd0 sd0Var = new sd0(context, true);
        this.w = sd0Var;
        sd0Var.setStyle(5);
        sd0Var.setCentered(true);
        sd0Var.setVisibility(8);
        sd0Var.setDelegate(new xb5(this, (byte) 7));
        h(false);
        bh5Var.addView(sd0Var, j3f.e(108, 36, 49));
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
        eb9 eb9Var = new eb9(2131624044, bm.M(40.0f), bm.M(40.0f), true, null);
        this.x = eb9Var;
        eb9Var.h = true;
        imageView.setAnimation(eb9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, j3f.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        m91 m91Var = new m91(this, context, (byte) 2);
        this.e = m91Var;
        m91Var.setOnClickListener(new rg5(this, (byte) 1));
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
        frameLayout2.addView(mf0Var, j3f.c(44.0f, 44));
        int M = bm.M(6.0f);
        int o = hp2.o(-1, 76);
        frameLayout2.setBackground(eyb.g0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new rg5(linearLayout, (byte) 2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(bm.o());
        TextView m = dt8.m(linearLayout2, textView, j3f.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(hp2.o(-1, 153));
        linearLayout2.addView(m, j3f.o(-1, -2));
        frameLayout2.addView(linearLayout2, j3f.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, j3f.t(-1, -2, 0, 10, 10, 10, 10));
        wwc wwcVar = new wwc(context, 44.0f);
        linearLayout.c = wwcVar;
        wwcVar.setTextSize(12);
        wwcVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                gh5 gh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(gh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = gh5Var.d.h;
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
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        vf5.g1(gh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        wwcVar.setCheckable(true);
        wwcVar.a(hp2.o(-1, 38), hp2.o(-1, 76));
        wwc wwcVar2 = new wwc(context, 44.0f);
        linearLayout.d = wwcVar2;
        wwcVar2.setTextSize(12);
        wwcVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                gh5 gh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(gh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = gh5Var.d.h;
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
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        vf5.g1(gh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        wwc wwcVar3 = new wwc(context, 44.0f);
        wwcVar3.setTextSize(12);
        wwcVar3.c(2131230921, -1, -3257782, 0.3f, false, ii6.M0(2131742918, null), false, false);
        wwcVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                gh5 gh5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(gh5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = gh5Var.d.h;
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
                                    cg4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        vf5.g1(gh5Var.getContext(), new jh1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        vtc vtcVar = new vtc(context);
        vtcVar.setChildSize(68);
        vtcVar.setUseStartPadding(false);
        vtcVar.addView(wwcVar, j3f.c(63.0f, 68));
        vtcVar.addView(wwcVar2, j3f.c(63.0f, 68));
        vtcVar.addView(wwcVar3, j3f.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(vtcVar, j3f.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        m91Var.addView((View) linearLayout, j3f.c(-2.0f, -2));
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
        dh5 dh5Var = f0;
        if (dh5Var != null) {
            dh5Var.f(false);
            dh5 dh5Var2 = f0;
            WindowManager windowManager = dh5Var2.n;
            bh5 bh5Var = dh5Var2.a;
            bh5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new xg5(bh5Var, dh5Var2.b, dh5Var2.d, windowManager, dh5Var2.e)).start();
            f0.e();
            f0 = null;
            nh5.c();
            sv7.e().k(sv7.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!h0a.c() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !vf5.p5) {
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
        dh5 dh5Var;
        nh5 nh5Var;
        nh5.d();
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
        if (!h0a.c() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || vf5.p5 || bm.I1(X) || ((nh5Var = nh5.e) != null && nh5Var.b != null)) : !(!z || g0 || (!a.y && vf5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (dh5Var = f0) != null && dh5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = bm.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    dh5 dh5Var2 = new dh5(context, account);
                    f0 = dh5Var2;
                    dh5Var2.r = canDrawOverlays2;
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
                    dh5 dh5Var3 = f0;
                    dh5Var3.s = b3;
                    windowManager.addView(dh5Var3.a, b3);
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
                    sv7.f(f0.h).a(f0, sv7.x2);
                    sv7.e().a(f0, sv7.T4);
                    sv7.e().a(f0, sv7.E2);
                    nh5.c();
                }
            }
            dh5 dh5Var4 = f0;
            if (dh5Var4 != null) {
                sd0 sd0Var = dh5Var4.w;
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
        dh5 dh5Var5 = f0;
        if (dh5Var5 != null && !dh5Var5.r) {
            dh5Var5.a.setVisibility(8);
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
            bh5 bh5Var = this.a;
            if (z) {
                bh5Var.animate().alpha(1.0f).start();
            } else {
                bh5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != sv7.x2 && i != sv7.T4) {
            if (i == sv7.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        sv7.f(this.h).n(this, sv7.x2);
        sv7.e().n(this, sv7.T4);
        sv7.e().n(this, sv7.G2);
        sv7.e().n(this, sv7.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            m91 m91Var = this.e;
            m91Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            gh5 gh5Var = this.f;
            if (z2) {
                if (m91Var.getVisibility() != 0) {
                    m91Var.setVisibility(0);
                    m91Var.setAlpha(0.0f);
                    gh5Var.setScaleX(0.7f);
                    gh5Var.setScaleY(0.7f);
                }
                m91Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                m91Var.animate().alpha(1.0f).setDuration(150L).start();
                gh5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                gh5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                m91Var.animate().alpha(0.0f).setDuration(150L).setListener(new yg5(this, (byte) 1)).start();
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
            this.b0.addListener(new yg5(this, (byte) 0));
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
                        if (bb7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        bh5 bh5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -bm.M(36.0f)), bm.M(36.0f) + (i - bh5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        sd0 sd0Var = this.w;
        if (i2 < 0) {
            sd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - bh5Var.getMeasuredWidth()) {
            sd0Var.setTranslationX((-Math.abs(min - (i - bh5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            sd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        kd kdVar = this.b;
        float measuredWidth = (kdVar.getMeasuredWidth() / 2.0f) + f;
        bh5 bh5Var = this.a;
        float measuredWidth2 = measuredWidth - (bh5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((kdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (bh5Var.getMeasuredHeight() / 2.0f)) - bm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (bh5Var.getParent() != null) {
            this.n.updateViewLayout(bh5Var, this.s);
        }
    }
}
