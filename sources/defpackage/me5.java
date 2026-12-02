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
public final class me5 implements as7 {
    public static me5 f0 = null;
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
    public final se5 W;
    public final o79 X;
    public boolean Y;
    public boolean Z;
    public final ke5 a;
    public boolean a0;
    public final gd b;
    public AnimatorSet b0;
    public final y81 c;
    public final FrameLayout d;
    public final x81 e;
    public ValueAnimator e0;
    public final qe5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final gd0 w;
    public final l79 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final ie5 U = new ie5(this, (byte) 0);
    public final ie5 V = new ie5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public me5(final Context context, int i) {
        this.h = i;
        ke5 ke5Var = new ke5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = ke5Var;
        ke5Var.setAlpha(0.7f);
        se5 se5Var = new se5(context, i);
        this.W = se5Var;
        ke5Var.addView(se5Var, tye.e(-1, -1, 17));
        gd0 gd0Var = new gd0(context, true);
        this.w = gd0Var;
        gd0Var.setStyle(5);
        gd0Var.setCentered(true);
        gd0Var.setVisibility(8);
        gd0Var.setDelegate(new rc5(this, (byte) 4));
        h(false);
        ke5Var.addView(gd0Var, tye.e(108, 36, 49));
        gd gdVar = new gd((byte) 24, context, this);
        this.b = gdVar;
        y81 y81Var = new y81(this, context);
        this.c = y81Var;
        gdVar.addView(y81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        l79 l79Var = new l79(2131624043, ol.M(40.0f), ol.M(40.0f), true, null);
        this.x = l79Var;
        l79Var.h = true;
        imageView.setAnimation(l79Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, tye.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        x81 x81Var = new x81(this, context, (byte) 2);
        this.e = x81Var;
        x81Var.setOnClickListener(new kj3(this, (byte) 29));
        x81Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        af0 af0Var = new af0(context);
        linearLayout.e = af0Var;
        af0Var.setRoundRadius(ol.M(22.0f));
        frameLayout2.addView(af0Var, tye.c(44.0f, 44));
        int M = ol.M(6.0f);
        int o = lo2.o(-1, 76);
        frameLayout2.setBackground(xtb.i0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new ne5(linearLayout, (byte) 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ol.o());
        TextView m = op8.m(linearLayout2, textView, tye.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(lo2.o(-1, 153));
        linearLayout2.addView(m, tye.o(-1, -2));
        frameLayout2.addView(linearLayout2, tye.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, tye.t(-1, -2, 0, 10, 10, 10, 10));
        nsc nscVar = new nsc(context, 44.0f);
        linearLayout.c = nscVar;
        nscVar.setTextSize(12);
        nscVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                qe5 qe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(qe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = qe5Var.d.h;
                                ol.A3(textViewArr[0]);
                                ol.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        ed5.g1(qe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nscVar.setCheckable(true);
        nscVar.a(lo2.o(-1, 38), lo2.o(-1, 76));
        nsc nscVar2 = new nsc(context, 44.0f);
        linearLayout.d = nscVar2;
        nscVar2.setTextSize(12);
        nscVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                qe5 qe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(qe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = qe5Var.d.h;
                                ol.A3(textViewArr[0]);
                                ol.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        ed5.g1(qe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nsc nscVar3 = new nsc(context, 44.0f);
        nscVar3.setTextSize(12);
        nscVar3.c(2131230921, -1, -3257782, 0.3f, false, pf6.M0(2131743002, null), false, false);
        nscVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                qe5 qe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(qe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = qe5Var.d.h;
                                ol.A3(textViewArr[0]);
                                ol.A3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        ed5.g1(qe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        npc npcVar = new npc(context);
        npcVar.setChildSize(68);
        npcVar.setUseStartPadding(false);
        npcVar.addView(nscVar, tye.c(63.0f, 68));
        npcVar.addView(nscVar2, tye.c(63.0f, 68));
        npcVar.addView(nscVar3, tye.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(npcVar, tye.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        x81Var.addView((View) linearLayout, tye.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = ol.M(105.0f);
        layoutParams.width = ol.M(105.0f);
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
        me5 me5Var = f0;
        if (me5Var != null) {
            me5Var.f(false);
            me5 me5Var2 = f0;
            WindowManager windowManager = me5Var2.n;
            ke5 ke5Var = me5Var2.a;
            ke5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new ge5(ke5Var, me5Var2.b, me5Var2.d, windowManager, me5Var2.e)).start();
            f0.e();
            f0 = null;
            xe5.e();
            es7.e().k(es7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!tw9.e() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !ed5.p5) {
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
        me5 me5Var;
        xe5 xe5Var;
        xe5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = ol.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = ol.X(context);
        if (!tw9.e() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || ed5.p5 || ol.G1(X) || ((xe5Var = xe5.e) != null && xe5Var.b != null)) : !(!z || g0 || (!a.y && ed5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (me5Var = f0) != null && me5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = ol.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    me5 me5Var2 = new me5(context, account);
                    f0 = me5Var2;
                    me5Var2.r = canDrawOverlays2;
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
                    b2.width = ol.M(100.0f);
                    b2.height = ol.M(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    me5 me5Var3 = f0;
                    me5Var3.s = b3;
                    windowManager.addView(me5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = ol.M(100.0f);
                    b4.height = ol.M(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    es7.f(f0.h).a(f0, es7.v2);
                    es7.e().a(f0, es7.R4);
                    es7.e().a(f0, es7.C2);
                    xe5.e();
                }
            }
            me5 me5Var4 = f0;
            if (me5Var4 != null) {
                gd0 gd0Var = me5Var4.w;
                if (gd0Var.getTag() == null) {
                    gd0Var.animate().setListener(null).cancel();
                    if (gd0Var.getVisibility() != 0) {
                        gd0Var.setVisibility(0);
                        gd0Var.setAlpha(0.0f);
                        gd0Var.setScaleX(0.5f);
                        gd0Var.setScaleY(0.5f);
                    }
                    gd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    gd0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        me5 me5Var5 = f0;
        if (me5Var5 != null && !me5Var5.r) {
            me5Var5.a.setVisibility(8);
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
            ke5 ke5Var = this.a;
            if (z) {
                ke5Var.animate().alpha(1.0f).start();
            } else {
                ke5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.v2 && i != es7.R4) {
            if (i == es7.C2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        es7.f(this.h).n(this, es7.v2);
        es7.e().n(this, es7.R4);
        es7.e().n(this, es7.E2);
        es7.e().n(this, es7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            x81 x81Var = this.e;
            x81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            qe5 qe5Var = this.f;
            if (z2) {
                if (x81Var.getVisibility() != 0) {
                    x81Var.setVisibility(0);
                    x81Var.setAlpha(0.0f);
                    qe5Var.setScaleX(0.7f);
                    qe5Var.setScaleY(0.7f);
                }
                x81Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                x81Var.animate().alpha(1.0f).setDuration(150L).start();
                qe5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                qe5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                x81Var.animate().alpha(0.0f).setDuration(150L).setListener(new he5(this, (byte) 1)).start();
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
            y81 y81Var = this.c;
            if (z) {
                gd gdVar = this.b;
                if (gdVar.getVisibility() != 0) {
                    gdVar.setVisibility(0);
                    y81Var.setAlpha(0.0f);
                    y81Var.setScaleX(0.5f);
                    y81Var.setScaleY(0.5f);
                    this.x.H(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(y81Var, View.ALPHA, y81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(y81Var, View.SCALE_X, y81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(y81Var, View.SCALE_Y, y81Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(y81Var, View.ALPHA, y81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(y81Var, View.SCALE_X, y81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(y81Var, View.SCALE_Y, y81Var.getScaleY(), 0.5f));
            this.b0.addListener(new he5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        le2 le2Var;
        gd0 gd0Var = this.w;
        fd0 fd0Var = gd0Var.a;
        if (fd0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                le2Var = sharedInstance.groupCall;
            } else {
                le2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (le2Var != null) {
                ArrayList arrayList = le2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (t87.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            gd0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        gd0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                gd0Var.b(2, i2, null);
                gd0Var.a(z);
                return;
            }
            while (i < 3) {
                gd0Var.b(i, i2, null);
                i++;
            }
            gd0Var.a(z);
            return;
        }
        fd0Var.g = true;
    }

    public final void i() {
        int i = ol.q.x;
        ke5 ke5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -ol.M(36.0f)), ol.M(36.0f) + (i - ke5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        gd0 gd0Var = this.w;
        if (i2 < 0) {
            gd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - ke5Var.getMeasuredWidth()) {
            gd0Var.setTranslationX((-Math.abs(min - (i - ke5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            gd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        gd gdVar = this.b;
        float measuredWidth = (gdVar.getMeasuredWidth() / 2.0f) + f;
        ke5 ke5Var = this.a;
        float measuredWidth2 = measuredWidth - (ke5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((gdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (ke5Var.getMeasuredHeight() / 2.0f)) - ol.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (ke5Var.getParent() != null) {
            this.n.updateViewLayout(ke5Var, this.s);
        }
    }
}
