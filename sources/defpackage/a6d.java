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
public final class a6d implements VoIPService.StateListener, r18 {
    public static boolean W = false;
    public static a6d X;
    public static a6d Y;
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
    public final i8c a;
    public final z5d b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final e7d r;
    public final e7d s;
    public float w;
    public ValueAnimator x;
    public final grb y = new grb(this, (byte) 23);
    public final float[] H = new float[2];
    public final rw R = new rw((byte) 13);
    public final x5d T = new x5d(this, (byte) 0);
    public final x5d U = new x5d(this, (byte) 1);
    public final y5d V = new Object();

    public a6d(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        i8c i8cVar = new i8c(this, context, context.getDrawable(2131230926));
        this.a = i8cVar;
        i8cVar.setWillNotDraw(false);
        i8cVar.setPadding(i4, i3, i4, i3);
        z5d z5dVar = new z5d(this, context);
        this.b = z5dVar;
        e7d e7dVar = new e7d(context, false, true);
        this.s = e7dVar;
        e7dVar.e0 = (byte) 3;
        e7d e7dVar2 = new e7d(context, false, true);
        this.r = e7dVar2;
        e7dVar2.d.setMirror(true);
        z5dVar.addView(e7dVar);
        z5dVar.addView(e7dVar2);
        z5dVar.setBackgroundColor(-7829368);
        i8cVar.addView(z5dVar);
        i8cVar.setClipChildren(false);
        i8cVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lq2.o(-16777216, 76), 0}));
            z5dVar.addView(view, -1, cm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232572);
            imageView.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            imageView.setContentDescription(on6.M0(2131752000, null));
            z5dVar.addView(imageView, zdf.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232573);
            imageView2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            imageView2.setContentDescription(on6.M0(2131747423, null));
            z5dVar.addView(imageView2, zdf.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new p20((byte) 18));
            imageView2.setOnClickListener(new n0c(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        a6d a6dVar = X;
        if (a6dVar != null && Y == null && !W && a6dVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != a6dVar.e) {
            int i = a6dVar.Q;
            int i2 = a6dVar.f;
            int i3 = a6dVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (W) {
            return;
        }
        a6d a6dVar = Y;
        if (a6dVar != null) {
            a6dVar.c();
        }
        a6d a6dVar2 = X;
        if (a6dVar2 != null) {
            a6dVar2.c();
        }
        Y = null;
        X = null;
        b6d.d();
    }

    public static a6d d() {
        a6d a6dVar = Y;
        if (a6dVar != null) {
            return a6dVar;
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
            a6d a6dVar = new a6d(activity, i2, i3, false);
            X = a6dVar;
            a6dVar.e = Settings.canDrawOverlays(activity);
            if (X.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            a6d a6dVar2 = X;
            a6dVar2.Q = i;
            a6dVar2.c = windowManager;
            a6dVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            a6d a6dVar3 = X;
            a6dVar3.getClass();
            Point point = cm.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = cm.M(16.0f);
            float M2 = cm.M(16.0f);
            float M3 = cm.M(60.0f);
            float M4 = cm.M(16.0f);
            float f9 = a6dVar3.f * 0.25f;
            float f10 = a6dVar3.h * 0.25f;
            z5d z5dVar = a6dVar3.b;
            if (z5dVar.getMeasuredWidth() != 0) {
                f9 = z5dVar.getMeasuredWidth();
            }
            if (z5dVar.getMeasuredWidth() != 0) {
                f10 = z5dVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = a6dVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (a6dVar3.I - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (a6dVar3.J - M3));
            cm.Q3(a6dVar3.c, a6dVar3.a, layoutParams2);
            v18.e().a(X, v18.E2);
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
                    a6d a6dVar4 = X;
                    sharedInstance.setSinks(a6dVar4.r.d, a6dVar4.s.d);
                }
            } else if (i4 == 1) {
                X.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    a6d a6dVar5 = X;
                    sharedInstance2.setBackgroundSinks(a6dVar5.r.d, a6dVar5.s.d);
                }
            }
            b6d.d();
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
            z5d z5dVar = this.b;
            float[] fArr = this.H;
            int i = z5d.h;
            z5dVar.getClass();
            Point point = cm.q;
            a6d a6dVar = z5dVar.f;
            int i2 = a6dVar.d.x;
            z5d z5dVar2 = a6dVar.b;
            float left = z5dVar2.getLeft() + i2;
            float f = z5dVar.b;
            fArr[0] = (left - f) / (((point.x - f) - z5dVar.c) - z5dVar2.getMeasuredWidth());
            float top = z5dVar2.getTop() + a6dVar.d.y;
            float f2 = z5dVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - z5dVar.e) - z5dVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                pj4.g(th, true);
            }
        }
        v18.e().n(this, v18.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !whf.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.K) {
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
            e7d e7dVar = this.r;
            e7dVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            e7dVar.setIsScreencast(sharedInstance.isScreencast());
            e7dVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(i83.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        b6d.d();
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
            cm.g3(new f5b((byte) 13), 200L);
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
