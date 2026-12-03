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
public final class le5 implements zr7 {
    public static le5 f0 = null;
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
    public final re5 W;
    public final n79 X;
    public boolean Y;
    public boolean Z;
    public final je5 a;
    public boolean a0;
    public final gd b;
    public AnimatorSet b0;
    public final y81 c;
    public final FrameLayout d;
    public final x81 e;
    public ValueAnimator e0;
    public final pe5 f;
    public final int h;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final gd0 w;
    public final k79 x;
    public boolean y;
    public float G = 0.0f;
    public final int[] I = new int[2];
    public final float[] J = new float[2];
    public float M = -1.0f;
    public float N = -1.0f;
    public final he5 U = new he5(this, (byte) 0);
    public final he5 V = new he5(this, (byte) 1);
    public boolean c0 = false;
    public float d0 = 0.0f;

    public le5(final Context context, int i) {
        this.h = i;
        je5 je5Var = new je5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = je5Var;
        je5Var.setAlpha(0.7f);
        re5 re5Var = new re5(context, i);
        this.W = re5Var;
        je5Var.addView(re5Var, sye.e(-1, -1, 17));
        gd0 gd0Var = new gd0(context, true);
        this.w = gd0Var;
        gd0Var.setStyle(5);
        gd0Var.setCentered(true);
        gd0Var.setVisibility(8);
        gd0Var.setDelegate(new qc5(this, (byte) 4));
        h(false);
        je5Var.addView(gd0Var, sye.e(108, 36, 49));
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
        k79 k79Var = new k79(2131624043, ol.M(40.0f), ol.M(40.0f), true, null);
        this.x = k79Var;
        k79Var.h = true;
        imageView.setAnimation(k79Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, sye.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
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
        frameLayout2.addView(af0Var, sye.c(44.0f, 44));
        int M = ol.M(6.0f);
        int o = lo2.o(-1, 76);
        frameLayout2.setBackground(wtb.i0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new me5(linearLayout, (byte) 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(ol.o());
        TextView m = np8.m(linearLayout2, textView, sye.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(lo2.o(-1, 153));
        linearLayout2.addView(m, sye.o(-1, -2));
        frameLayout2.addView(linearLayout2, sye.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, sye.t(-1, -2, 0, 10, 10, 10, 10));
        msc mscVar = new msc(context, 44.0f);
        linearLayout.c = mscVar;
        mscVar.setTextSize(12);
        mscVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pe5 pe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pe5Var.d.h;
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
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        dd5.g1(pe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        mscVar.setCheckable(true);
        mscVar.a(lo2.o(-1, 38), lo2.o(-1, 76));
        msc mscVar2 = new msc(context, 44.0f);
        linearLayout.d = mscVar2;
        mscVar2.setTextSize(12);
        mscVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pe5 pe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pe5Var.d.h;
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
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        dd5.g1(pe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        msc mscVar3 = new msc(context, 44.0f);
        mscVar3.setTextSize(12);
        mscVar3.c(2131230921, -1, -3257782, 0.3f, false, of6.M0(2131743002, null), false, false);
        mscVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                pe5 pe5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(pe5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = pe5Var.d.h;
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
                                    ue4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        dd5.g1(pe5Var.getContext(), new yg1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        mpc mpcVar = new mpc(context);
        mpcVar.setChildSize(68);
        mpcVar.setUseStartPadding(false);
        mpcVar.addView(mscVar, sye.c(63.0f, 68));
        mpcVar.addView(mscVar2, sye.c(63.0f, 68));
        mpcVar.addView(mscVar3, sye.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(mpcVar, sye.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        x81Var.addView((View) linearLayout, sye.c(-2.0f, -2));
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
        le5 le5Var = f0;
        if (le5Var != null) {
            le5Var.f(false);
            le5 le5Var2 = f0;
            WindowManager windowManager = le5Var2.n;
            je5 je5Var = le5Var2.a;
            je5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new fe5(je5Var, le5Var2.b, le5Var2.d, windowManager, le5Var2.e)).start();
            f0.e();
            f0 = null;
            we5.e();
            ds7.e().k(ds7.E2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!sw9.e() && f0 == null) {
            if (a.G && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !g0) {
                if (a.y || !dd5.p5) {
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
        le5 le5Var;
        we5 we5Var;
        we5.f();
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
        if (!sw9.e() && (!canDrawOverlays ? !(!z || g0 || X == null || a.y || dd5.p5 || ol.G1(X) || ((we5Var = we5.e) != null && we5Var.b != null)) : !(!z || g0 || (!a.y && dd5.p5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (le5Var = f0) != null && le5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (f0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = ol.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    le5 le5Var2 = new le5(context, account);
                    f0 = le5Var2;
                    le5Var2.r = canDrawOverlays2;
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
                    le5 le5Var3 = f0;
                    le5Var3.s = b3;
                    windowManager.addView(le5Var3.a, b3);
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
                    ds7.f(f0.h).a(f0, ds7.v2);
                    ds7.e().a(f0, ds7.R4);
                    ds7.e().a(f0, ds7.C2);
                    we5.e();
                }
            }
            le5 le5Var4 = f0;
            if (le5Var4 != null) {
                gd0 gd0Var = le5Var4.w;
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
        le5 le5Var5 = f0;
        if (le5Var5 != null && !le5Var5.r) {
            le5Var5.a.setVisibility(8);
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
            je5 je5Var = this.a;
            if (z) {
                je5Var.animate().alpha(1.0f).start();
            } else {
                je5Var.animate().alpha(0.7f).start();
            }
            this.W.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.v2 && i != ds7.R4) {
            if (i == ds7.C2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        ds7.f(this.h).n(this, ds7.v2);
        ds7.e().n(this, ds7.R4);
        ds7.e().n(this, ds7.E2);
        ds7.e().n(this, ds7.C2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            x81 x81Var = this.e;
            x81Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            pe5 pe5Var = this.f;
            if (z2) {
                if (x81Var.getVisibility() != 0) {
                    x81Var.setVisibility(0);
                    x81Var.setAlpha(0.0f);
                    pe5Var.setScaleX(0.7f);
                    pe5Var.setScaleY(0.7f);
                }
                x81Var.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 4));
                x81Var.animate().alpha(1.0f).setDuration(150L).start();
                pe5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                pe5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                x81Var.animate().alpha(0.0f).setDuration(150L).setListener(new ge5(this, (byte) 1)).start();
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
                    this.x.I(0);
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
            this.b0.addListener(new ge5(this, (byte) 0));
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
                        if (s87.B1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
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
        je5 je5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -ol.M(36.0f)), ol.M(36.0f) + (i - je5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        gd0 gd0Var = this.w;
        if (i2 < 0) {
            gd0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - je5Var.getMeasuredWidth()) {
            gd0Var.setTranslationX((-Math.abs(min - (i - je5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            gd0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.P - this.S;
        gd gdVar = this.b;
        float measuredWidth = (gdVar.getMeasuredWidth() / 2.0f) + f;
        je5 je5Var = this.a;
        float measuredWidth2 = measuredWidth - (je5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((gdVar.getMeasuredHeight() / 2.0f) + (this.O - this.T)) - (je5Var.getMeasuredHeight() / 2.0f)) - ol.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.Q;
        float f3 = this.d0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.R));
        i();
        if (je5Var.getParent() != null) {
            this.n.updateViewLayout(je5Var, this.s);
        }
    }
}
