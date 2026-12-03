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
public final class ne5 implements as7 {
    public static ne5 f0 = null;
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
    public final te5 W;
    public final o79 X;
    public boolean Y;
    public boolean Z;
    public final le5 a;
    public boolean a0;
    public final hd b;
    public AnimatorSet b0;
    public final z81 c;
    public final FrameLayout d;
    public final y81 e;
    public ValueAnimator e0;
    public final re5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final hd0 w;
    public final l79 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final je5 U = new je5(this, (byte) 0);
    public final je5 V = new je5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public ne5(final Context context, int i) {
        this.h = i;
        le5 le5Var = new le5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = le5Var;
        le5Var.setAlpha(0.7f);
        te5 te5Var = new te5(context, i);
        this.W = te5Var;
        le5Var.addView(te5Var, sye.e(-1, -1, 17));
        hd0 hd0Var = new hd0(context, true);
        this.w = hd0Var;
        hd0Var.setStyle(5);
        hd0Var.setCentered(true);
        hd0Var.setVisibility(8);
        hd0Var.setDelegate(new sc5(this, (byte) 4));
        h(false);
        le5Var.addView(hd0Var, sye.e(108, 36, 49));
        hd hdVar = new hd((byte) 24, context, this);
        this.b = hdVar;
        z81 z81Var = new z81(this, context);
        this.c = z81Var;
        hdVar.addView(z81Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.X = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        l79 l79Var = new l79(2131624043, pl.M(40.0f), pl.M(40.0f), true, null);
        this.x = l79Var;
        l79Var.h = true;
        imageView.setAnimation(l79Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, sye.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        y81 y81Var = new y81(this, context, (byte) 2);
        this.e = y81Var;
        y81Var.setOnClickListener(new lj3(this, (byte) 29));
        y81Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        bf0 bf0Var = new bf0(context);
        linearLayout.e = bf0Var;
        bf0Var.setRoundRadius(pl.M(22.0f));
        frameLayout2.addView(bf0Var, sye.c(44.0f, 44));
        int M = pl.M(6.0f);
        int o = mo2.o(-1, 76);
        frameLayout2.setBackground(wtb.i0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new oe5(linearLayout, (byte) 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(pl.o());
        TextView m = op8.m(linearLayout2, textView, sye.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(mo2.o(-1, 153));
        linearLayout2.addView(m, sye.o(-1, -2));
        frameLayout2.addView(linearLayout2, sye.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, sye.t(-1, -2, 0, 10, 10, 10, 10));
        nsc nscVar = new nsc(context, 44.0f);
        linearLayout.c = nscVar;
        nscVar.setTextSize(12);
        nscVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                re5 re5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(re5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = re5Var.d.h;
                                pl.B3(textViewArr[0]);
                                pl.B3(textViewArr[1]);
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
                        fd5.g1(re5Var.getContext(), new zg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nscVar.setCheckable(true);
        nscVar.a(mo2.o(-1, 38), mo2.o(-1, 76));
        nsc nscVar2 = new nsc(context, 44.0f);
        linearLayout.d = nscVar2;
        nscVar2.setTextSize(12);
        nscVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                re5 re5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(re5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = re5Var.d.h;
                                pl.B3(textViewArr[0]);
                                pl.B3(textViewArr[1]);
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
                        fd5.g1(re5Var.getContext(), new zg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        nsc nscVar3 = new nsc(context, 44.0f);
        nscVar3.setTextSize(12);
        nscVar3.c(2131230921, -1, -3257782, 0.3f, false, qf6.M0(2131743000, null), false, false);
        nscVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                re5 re5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(re5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = re5Var.d.h;
                                pl.B3(textViewArr[0]);
                                pl.B3(textViewArr[1]);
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
                        fd5.g1(re5Var.getContext(), new zg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        npc npcVar = new npc(context);
        npcVar.setChildSize(68);
        npcVar.setUseStartPadding(false);
        npcVar.addView(nscVar, sye.c(63.0f, 68));
        npcVar.addView(nscVar2, sye.c(63.0f, 68));
        npcVar.addView(nscVar3, sye.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(npcVar, sye.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        y81Var.addView((View) linearLayout, sye.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = pl.M(105.0f);
        layoutParams.width = pl.M(105.0f);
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
        ne5 ne5Var = f0;
        if (ne5Var != null) {
            ne5Var.f(false);
            ne5 ne5Var2 = f0;
            WindowManager windowManager = ne5Var2.n;
            le5 le5Var = ne5Var2.a;
            le5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new he5(le5Var, ne5Var2.b, ne5Var2.d, windowManager, ne5Var2.e)).start();
            f0.e();
            f0 = null;
            ye5.e();
            es7.e().k(es7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!tw9.e() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !fd5.p5) {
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
        ne5 ne5Var;
        ye5 ye5Var;
        ye5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = pl.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = pl.X(context);
        if (!tw9.e() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || fd5.p5 || pl.H1(X) || ((ye5Var = ye5.e) != null && ye5Var.b != null)) : !(!z || g0 || (!a.y && fd5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (ne5Var = f0) != null && ne5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = pl.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    ne5 ne5Var2 = new ne5(context, account);
                    f0 = ne5Var2;
                    ne5Var2.r = canDrawOverlays2;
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
                    b2.width = pl.M(100.0f);
                    b2.height = pl.M(150.0f);
                    windowManager.addView(f0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    ne5 ne5Var3 = f0;
                    ne5Var3.s = b3;
                    windowManager.addView(ne5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = pl.M(100.0f);
                    b4.height = pl.M(150.0f);
                    windowManager.addView(f0.d, b4);
                    f0.b.setVisibility(8);
                    f0.a.setScaleX(0.5f);
                    f0.a.setScaleY(0.5f);
                    f0.a.setAlpha(0.0f);
                    f0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    es7.f(f0.h).a(f0, es7.v2);
                    es7.e().a(f0, es7.R4);
                    es7.e().a(f0, es7.C2);
                    ye5.e();
                }
            }
            ne5 ne5Var4 = f0;
            if (ne5Var4 != null) {
                hd0 hd0Var = ne5Var4.w;
                if (hd0Var.getTag() == null) {
                    hd0Var.animate().setListener(null).cancel();
                    if (hd0Var.getVisibility() != 0) {
                        hd0Var.setVisibility(0);
                        hd0Var.setAlpha(0.0f);
                        hd0Var.setScaleX(0.5f);
                        hd0Var.setScaleY(0.5f);
                    }
                    hd0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    hd0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        ne5 ne5Var5 = f0;
        if (ne5Var5 != null && !ne5Var5.r) {
            ne5Var5.a.setVisibility(8);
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
            le5 le5Var = this.a;
            if (z) {
                le5Var.animate().alpha(1.0f).start();
            } else {
                le5Var.animate().alpha(0.7f).start();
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
            y81 y81Var = this.e;
            y81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            re5 re5Var = this.f;
            if (z2) {
                if (y81Var.getVisibility() != 0) {
                    y81Var.setVisibility(0);
                    y81Var.setAlpha(0.0f);
                    re5Var.setScaleX(0.7f);
                    re5Var.setScaleY(0.7f);
                }
                y81Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                y81Var.animate().alpha(1.0f).setDuration(150L).start();
                re5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                re5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                y81Var.animate().alpha(0.0f).setDuration(150L).setListener(new ie5(this, (byte) 1)).start();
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
            z81 z81Var = this.c;
            if (z) {
                hd hdVar = this.b;
                if (hdVar.getVisibility() != 0) {
                    hdVar.setVisibility(0);
                    z81Var.setAlpha(0.0f);
                    z81Var.setScaleX(0.5f);
                    z81Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.b0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(z81Var, View.ALPHA, z81Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(z81Var, View.SCALE_X, z81Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(z81Var, View.SCALE_Y, z81Var.getScaleY(), 1.0f));
                this.b0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.b0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(z81Var, View.ALPHA, z81Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(z81Var, View.SCALE_X, z81Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(z81Var, View.SCALE_Y, z81Var.getScaleY(), 0.5f));
            this.b0.addListener(new ie5(this, (byte) 0));
            this.b0.setDuration(150L);
            this.b0.start();
        }
    }

    public final void h(boolean z) {
        me2 me2Var;
        hd0 hd0Var = this.w;
        gd0 gd0Var = hd0Var.a;
        if (gd0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                me2Var = sharedInstance.groupCall;
            } else {
                me2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (me2Var != null) {
                ArrayList arrayList = me2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (u87.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            hd0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        hd0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                hd0Var.b(2, i2, null);
                hd0Var.a(z);
                return;
            }
            while (i < 3) {
                hd0Var.b(i, i2, null);
                i++;
            }
            hd0Var.a(z);
            return;
        }
        gd0Var.g = true;
    }

    public final void i() {
        int i = pl.q.x;
        le5 le5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -pl.M(36.0f)), pl.M(36.0f) + (i - le5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        hd0 hd0Var = this.w;
        if (i2 < 0) {
            hd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - le5Var.getMeasuredWidth()) {
            hd0Var.setTranslationX((-Math.abs(min - (i - le5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            hd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        hd hdVar = this.b;
        float measuredWidth = (hdVar.getMeasuredWidth() / 2.0f) + f;
        le5 le5Var = this.a;
        float measuredWidth2 = measuredWidth - (le5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((hdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (le5Var.getMeasuredHeight() / 2.0f)) - pl.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (le5Var.getParent() != null) {
            this.n.updateViewLayout(le5Var, this.s);
        }
    }
}
