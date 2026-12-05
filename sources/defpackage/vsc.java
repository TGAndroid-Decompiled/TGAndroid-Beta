package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class vsc implements VoIPService.StateListener, nt7 {
    public static boolean T = false;
    public static vsc U;
    public static vsc V;
    public static int W;
    public final int F;
    public final int G;
    public boolean H;
    public boolean I;
    public float J;
    public float K;
    public boolean L;
    public long M;
    public int N;
    public AnimatorSet P;
    public final fxb a;
    public final usc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final ztc r;
    public final ztc s;
    public float w;
    public ValueAnimator x;
    public final wwb y = new wwb(this, (byte) 17);
    public final float[] E = new float[2];
    public final fw O = new fw((byte) 13);
    public final ssc Q = new ssc(this, (byte) 0);
    public final ssc R = new ssc(this, (byte) 1);
    public final tsc S = new Object();

    public vsc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        fxb fxbVar = new fxb(this, context, context.getDrawable(2131230926));
        this.a = fxbVar;
        fxbVar.setWillNotDraw(false);
        fxbVar.setPadding(i4, i3, i4, i3);
        usc uscVar = new usc(this, context);
        this.b = uscVar;
        ztc ztcVar = new ztc(context, false, true);
        this.s = ztcVar;
        ztcVar.b0 = (byte) 3;
        ztc ztcVar2 = new ztc(context, false, true);
        this.r = ztcVar2;
        ztcVar2.d.setMirror(true);
        uscVar.addView(ztcVar);
        uscVar.addView(ztcVar2);
        uscVar.setBackgroundColor(-7829368);
        fxbVar.addView(uscVar);
        fxbVar.setClipChildren(false);
        fxbVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mo2.o(-16777216, 76), 0}));
            uscVar.addView(view, -1, pl.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232566);
            imageView.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            imageView.setContentDescription(ag6.M0(2131751998, null));
            uscVar.addView(imageView, j0f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232567);
            imageView2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            imageView2.setContentDescription(ag6.M0(2131747491, null));
            uscVar.addView(imageView2, j0f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new w10((byte) 17));
            imageView2.setOnClickListener(new npb(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        vsc vscVar = U;
        if (vscVar != null && V == null && !T && vscVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != vscVar.e) {
            int i = vscVar.N;
            int i2 = vscVar.f;
            int i3 = vscVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        vsc vscVar = V;
        if (vscVar != null) {
            vscVar.c();
        }
        vsc vscVar2 = U;
        if (vscVar2 != null) {
            vscVar2.c();
        }
        V = null;
        U = null;
        wsc.c();
    }

    public static vsc d() {
        vsc vscVar = V;
        if (vscVar != null) {
            return vscVar;
        }
        return U;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        WindowManager windowManager;
        if (U == null && VideoCapturerDevice.eglBase != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            float f = i3;
            float f2 = f * 0.4f;
            float f3 = i2;
            float f4 = 0.4f * f3;
            layoutParams.height = (int) ((f * 0.25f) + ((((int) ((f2 * 1.05f) - f2)) / 2) << 1));
            layoutParams.width = (int) ((f3 * 0.25f) + ((((int) ((1.05f * f4) - f4)) / 2) << 1));
            layoutParams.gravity = 51;
            layoutParams.format = -3;
            if (Settings.canDrawOverlays(activity)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    layoutParams.type = 2038;
                } else {
                    layoutParams.type = 2003;
                }
            } else {
                layoutParams.type = 2;
            }
            layoutParams.flags = 16778120;
            vsc vscVar = new vsc(activity, i2, i3, false);
            U = vscVar;
            vscVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            vsc vscVar2 = U;
            vscVar2.N = i;
            vscVar2.c = windowManager;
            vscVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            vsc vscVar3 = U;
            vscVar3.getClass();
            Point point = pl.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = pl.M(16.0f);
            float M2 = pl.M(16.0f);
            float M3 = pl.M(60.0f);
            float M4 = pl.M(16.0f);
            float f9 = vscVar3.f * 0.25f;
            float f10 = vscVar3.h * 0.25f;
            usc uscVar = vscVar3.b;
            if (uscVar.getMeasuredWidth() != 0) {
                f9 = uscVar.getMeasuredWidth();
            }
            if (uscVar.getMeasuredWidth() != 0) {
                f10 = uscVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = vscVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (vscVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (vscVar3.G - M3));
            pl.P3(vscVar3.c, vscVar3.a, layoutParams2);
            rt7.e().a(U, rt7.E2);
            windowManager.addView(U.a, layoutParams);
            U.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
            U.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), U.S);
            if (i4 == 0) {
                U.a.setScaleX(0.5f);
                U.a.setScaleY(0.5f);
                U.a.setAlpha(0.0f);
                U.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    vsc vscVar4 = U;
                    sharedInstance.setSinks(vscVar4.r.d, vscVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    vsc vscVar5 = U;
                    sharedInstance2.setBackgroundSinks(vscVar5.r.d, vscVar5.s.d);
                }
            }
            wsc.c();
        }
    }

    public final void c() {
        this.r.d.e();
        this.s.d.e();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        this.a.setVisibility(8);
        if (this.a.getParent() != null) {
            usc uscVar = this.b;
            float[] fArr = this.E;
            int i = usc.h;
            uscVar.getClass();
            Point point = pl.q;
            vsc vscVar = uscVar.f;
            int i2 = vscVar.d.x;
            usc uscVar2 = vscVar.b;
            float left = uscVar2.getLeft() + i2;
            float f = uscVar.b;
            fArr[0] = (left - f) / (((point.x - f) - uscVar.c) - uscVar2.getMeasuredWidth());
            float top = uscVar2.getTop() + vscVar.d.y;
            float f2 = uscVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - uscVar.e) - uscVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                ef4.g(th, true);
            }
        }
        rt7.e().n(this, rt7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !f4f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
            sharedInstance.setVideoState(false, 1);
        }
    }

    public final void g() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.b.getMeasuredWidth() != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.I;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        float f = 1.0f;
        if (sharedInstance != null) {
            if (sharedInstance.getRemoteVideoState() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.I = z2;
            if (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(false) != 1) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.H = z3;
            ztc ztcVar = this.r;
            ztcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            ztcVar.setIsScreencast(sharedInstance.isScreencast());
            ztcVar.d(false, 1.0f);
        }
        boolean z5 = this.I;
        if (!z) {
            if (!z5) {
                f = 0.0f;
            }
            this.w = f;
        } else if (z4 != z5) {
            ValueAnimator valueAnimator = this.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.w;
            if (!this.I) {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(j63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        wsc.c();
        g();
    }

    @Override
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!z) {
                if (this.H) {
                    sharedInstance.setVideoState(false, 1);
                }
            } else if (sharedInstance.getVideoState(false) == 1) {
                sharedInstance.setVideoState(false, 2);
            }
        }
    }

    @Override
    public final void onStateChanged(int i) {
        if (i == 11 || i == 17 || i == 4 || i == 10) {
            pl.f3(new wua((byte) 13), 200L);
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            b();
        } else if (i == 3 && !sharedInstance.isVideoAvailable()) {
            b();
        } else {
            g();
        }
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }
}
