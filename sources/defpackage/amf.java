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
public final class amf implements VoIPService.StateListener, ax7 {
    public static boolean W = false;
    public static amf X;
    public static amf Y;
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
    public final daa a;
    public final zlf b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final enf r;
    public final enf s;
    public float w;
    public ValueAnimator x;
    public final jib y = new jib(this, (byte) 25);
    public final float[] H = new float[2];
    public final bx R = new bx((byte) 13);
    public final xlf T = new xlf(this, (byte) 0);
    public final xlf U = new xlf(this, (byte) 1);
    public final ylf V = new Object();

    public amf(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        daa daaVar = new daa(this, context, context.getDrawable(2131230927));
        this.a = daaVar;
        daaVar.setWillNotDraw(false);
        daaVar.setPadding(i4, i3, i4, i3);
        zlf zlfVar = new zlf(this, context);
        this.b = zlfVar;
        enf enfVar = new enf(context, false, true);
        this.s = enfVar;
        enfVar.e0 = (byte) 3;
        enf enfVar2 = new enf(context, false, true);
        this.r = enfVar2;
        enfVar2.d.setMirror(true);
        zlfVar.addView(enfVar);
        zlfVar.addView(enfVar2);
        zlfVar.setBackgroundColor(-7829368);
        daaVar.addView(zlfVar);
        daaVar.setClipChildren(false);
        daaVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{so2.p(-16777216, 76), 0}));
            zlfVar.addView(view, -1, nm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232573);
            imageView.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            imageView.setContentDescription(fj6.M0(2131751964, null));
            zlfVar.addView(imageView, euh.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232574);
            imageView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            imageView2.setContentDescription(fj6.M0(2131747349, null));
            zlfVar.addView(imageView2, euh.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new z20((byte) 18));
            imageView2.setOnClickListener(new hge(this, context, (byte) 19));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        amf amfVar = X;
        if (amfVar != null && Y == null && !W && amfVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != amfVar.e) {
            int i = amfVar.Q;
            int i2 = amfVar.f;
            int i3 = amfVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (W) {
            return;
        }
        amf amfVar = Y;
        if (amfVar != null) {
            amfVar.c();
        }
        amf amfVar2 = X;
        if (amfVar2 != null) {
            amfVar2.c();
        }
        Y = null;
        X = null;
        bmf.c();
    }

    public static amf d() {
        amf amfVar = Y;
        if (amfVar != null) {
            return amfVar;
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
            amf amfVar = new amf(activity, i2, i3, false);
            X = amfVar;
            amfVar.e = Settings.canDrawOverlays(activity);
            if (X.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            amf amfVar2 = X;
            amfVar2.Q = i;
            amfVar2.c = windowManager;
            amfVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            amf amfVar3 = X;
            amfVar3.getClass();
            Point point = nm.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = nm.M(16.0f);
            float M2 = nm.M(16.0f);
            float M3 = nm.M(60.0f);
            float M4 = nm.M(16.0f);
            float f9 = amfVar3.f * 0.25f;
            float f10 = amfVar3.h * 0.25f;
            zlf zlfVar = amfVar3.b;
            if (zlfVar.getMeasuredWidth() != 0) {
                f9 = zlfVar.getMeasuredWidth();
            }
            if (zlfVar.getMeasuredWidth() != 0) {
                f10 = zlfVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = amfVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (amfVar3.I - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (amfVar3.J - M3));
            nm.S3(amfVar3.c, amfVar3.a, layoutParams2);
            ex7.e().a(X, ex7.E2);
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
                    amf amfVar4 = X;
                    sharedInstance.setSinks(amfVar4.r.d, amfVar4.s.d);
                }
            } else if (i4 == 1) {
                X.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    amf amfVar5 = X;
                    sharedInstance2.setBackgroundSinks(amfVar5.r.d, amfVar5.s.d);
                }
            }
            bmf.c();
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
            zlf zlfVar = this.b;
            float[] fArr = this.H;
            int i = zlf.h;
            zlfVar.getClass();
            Point point = nm.q;
            amf amfVar = zlfVar.f;
            int i2 = amfVar.d.x;
            zlf zlfVar2 = amfVar.b;
            float left = zlfVar2.getLeft() + i2;
            float f = zlfVar.b;
            fArr[0] = (left - f) / (((point.x - f) - zlfVar.c) - zlfVar2.getMeasuredWidth());
            float top = zlfVar2.getTop() + amfVar.d.y;
            float f2 = zlfVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - zlfVar.e) - zlfVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
        ex7.e().n(this, ex7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !jyh.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.K) {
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
            enf enfVar = this.r;
            enfVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            enfVar.setIsScreencast(sharedInstance.isScreencast());
            enfVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(i63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        bmf.c();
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
            nm.i3(new uua((byte) 15), 200L);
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
