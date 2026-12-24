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
public final class k8d implements VoIPService.StateListener, f38 {
    public static boolean W = false;
    public static k8d X;
    public static k8d Y;
    public static int Z;
    public final int I;
    public final int J;
    public boolean K;
    public boolean L;
    public float M;
    public float N;
    public boolean O;
    public long P;
    public int Q;
    public AnimatorSet S;
    public final kac a;
    public final j8d b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final r9d r;
    public final r9d s;
    public float w;
    public ValueAnimator x;
    public final usb y = new usb(this, (byte) 24);
    public final float[] H = new float[2];
    public final rx R = new rx((byte) 13);
    public final h8d T = new h8d(this, (byte) 0);
    public final h8d U = new h8d(this, (byte) 1);
    public final i8d V = new Object();

    public k8d(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        kac kacVar = new kac(this, context, context.getDrawable(2131230927));
        this.a = kacVar;
        kacVar.setWillNotDraw(false);
        kacVar.setPadding(i4, i3, i4, i3);
        j8d j8dVar = new j8d(this, context);
        this.b = j8dVar;
        r9d r9dVar = new r9d(context, false, true);
        this.s = r9dVar;
        r9dVar.e0 = (byte) 3;
        r9d r9dVar2 = new r9d(context, false, true);
        this.r = r9dVar2;
        r9dVar2.d.setMirror(true);
        j8dVar.addView(r9dVar);
        j8dVar.addView(r9dVar2);
        j8dVar.setBackgroundColor(-7829368);
        kacVar.addView(j8dVar);
        kacVar.setClipChildren(false);
        kacVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{or2.p(-16777216, 76), 0}));
            j8dVar.addView(view, -1, cn.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232573);
            imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            imageView.setContentDescription(xo6.M0(2131751964, null));
            j8dVar.addView(imageView, mgf.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232574);
            imageView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            imageView2.setContentDescription(xo6.M0(2131747379, null));
            j8dVar.addView(imageView2, mgf.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new q30((byte) 18));
            imageView2.setOnClickListener(new o2c(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        k8d k8dVar = X;
        if (k8dVar != null && Y == null && !W && k8dVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != k8dVar.e) {
            int i = k8dVar.Q;
            int i2 = k8dVar.f;
            int i3 = k8dVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (W) {
            return;
        }
        k8d k8dVar = Y;
        if (k8dVar != null) {
            k8dVar.c();
        }
        k8d k8dVar2 = X;
        if (k8dVar2 != null) {
            k8dVar2.c();
        }
        Y = null;
        X = null;
        l8d.d();
    }

    public static k8d d() {
        k8d k8dVar = Y;
        if (k8dVar != null) {
            return k8dVar;
        }
        return X;
    }

    public static void f(Activity activity, int i, int i2, int i3, int i4) {
        WindowManager windowManager;
        if (X == null && VideoCapturerDevice.eglBase != null) {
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
            k8d k8dVar = new k8d(activity, i2, i3, false);
            X = k8dVar;
            k8dVar.e = Settings.canDrawOverlays(activity);
            if (X.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            k8d k8dVar2 = X;
            k8dVar2.Q = i;
            k8dVar2.c = windowManager;
            k8dVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            k8d k8dVar3 = X;
            k8dVar3.getClass();
            Point point = cn.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = cn.M(16.0f);
            float M2 = cn.M(16.0f);
            float M3 = cn.M(60.0f);
            float M4 = cn.M(16.0f);
            float f9 = k8dVar3.f * 0.25f;
            float f10 = k8dVar3.h * 0.25f;
            j8d j8dVar = k8dVar3.b;
            if (j8dVar.getMeasuredWidth() != 0) {
                f9 = j8dVar.getMeasuredWidth();
            }
            if (j8dVar.getMeasuredWidth() != 0) {
                f10 = j8dVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = k8dVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (k8dVar3.I - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (k8dVar3.J - M3));
            cn.R3(k8dVar3.c, k8dVar3.a, layoutParams2);
            j38.e().a(X, j38.E2);
            windowManager.addView(X.a, layoutParams);
            X.r.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), null);
            X.s.d.b(VideoCapturerDevice.eglBase.getEglBaseContext(), X.V);
            if (i4 == 0) {
                X.a.setScaleX(0.5f);
                X.a.setScaleY(0.5f);
                X.a.setAlpha(0.0f);
                X.a.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).start();
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance = VoIPService.getSharedInstance();
                    k8d k8dVar4 = X;
                    sharedInstance.setSinks(k8dVar4.r.d, k8dVar4.s.d);
                }
            } else if (i4 == 1) {
                X.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    k8d k8dVar5 = X;
                    sharedInstance2.setBackgroundSinks(k8dVar5.r.d, k8dVar5.s.d);
                }
            }
            l8d.d();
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
            j8d j8dVar = this.b;
            float[] fArr = this.H;
            int i = j8d.h;
            j8dVar.getClass();
            Point point = cn.q;
            k8d k8dVar = j8dVar.f;
            int i2 = k8dVar.d.x;
            j8d j8dVar2 = k8dVar.b;
            float left = j8dVar2.getLeft() + i2;
            float f = j8dVar.b;
            fArr[0] = (left - f) / (((point.x - f) - j8dVar.c) - j8dVar2.getMeasuredWidth());
            float top = j8dVar2.getTop() + k8dVar.d.y;
            float f2 = j8dVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - j8dVar.e) - j8dVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                tk4.g(th, true);
            }
        }
        j38.e().n(this, j38.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !jkf.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.K) {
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
        boolean z4 = this.L;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        float f = 1.0f;
        if (sharedInstance != null) {
            if (sharedInstance.getRemoteVideoState() == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.L = z2;
            if (sharedInstance.getVideoState(false) != 2 && sharedInstance.getVideoState(false) != 1) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.K = z3;
            r9d r9dVar = this.r;
            r9dVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            r9dVar.setIsScreencast(sharedInstance.isScreencast());
            r9dVar.d(false, 1.0f);
        }
        boolean z5 = this.L;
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
            if (!this.L) {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.x = ofFloat;
            ofFloat.addUpdateListener(this.y);
            this.x.setDuration(300L).setInterpolator(m93.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        l8d.d();
        g();
    }

    @Override
    public final void onScreenOnChange(boolean z) {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (!z) {
                if (this.K) {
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
            cn.h3(new ccb((byte) 12), 200L);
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
