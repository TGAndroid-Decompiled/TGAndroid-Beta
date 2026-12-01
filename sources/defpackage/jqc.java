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
public final class jqc implements VoIPService.StateListener, jr7 {
    public static boolean T = false;
    public static jqc U;
    public static jqc V;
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
    public final vub a;
    public final iqc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final nrc r;
    public final nrc s;
    public float w;
    public ValueAnimator x;
    public final y1c y = new y1c(this, (byte) 13);
    public final float[] E = new float[2];
    public final rv O = new rv((byte) 13);
    public final gqc Q = new gqc(this, (byte) 0);
    public final gqc R = new gqc(this, (byte) 1);
    public final hqc S = new Object();

    public jqc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        vub vubVar = new vub(this, context, context.getDrawable(2131230926));
        this.a = vubVar;
        vubVar.setWillNotDraw(false);
        vubVar.setPadding(i4, i3, i4, i3);
        iqc iqcVar = new iqc(this, context);
        this.b = iqcVar;
        nrc nrcVar = new nrc(context, false, true);
        this.s = nrcVar;
        nrcVar.b0 = (byte) 3;
        nrc nrcVar2 = new nrc(context, false, true);
        this.r = nrcVar2;
        nrcVar2.d.setMirror(true);
        iqcVar.addView(nrcVar);
        iqcVar.addView(nrcVar2);
        iqcVar.setBackgroundColor(-7829368);
        vubVar.addView(iqcVar);
        vubVar.setClipChildren(false);
        vubVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yn2.o(-16777216, 76), 0}));
            iqcVar.addView(view, -1, gl.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232561);
            imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView.setContentDescription(ve6.M0(2131751998, null));
            iqcVar.addView(imageView, uxe.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232562);
            imageView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            imageView2.setContentDescription(ve6.M0(2131747536, null));
            iqcVar.addView(imageView2, uxe.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new i10((byte) 17));
            imageView2.setOnClickListener(new gnb(this, context, (byte) 17));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        jqc jqcVar = U;
        if (jqcVar != null && V == null && !T && jqcVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != jqcVar.e) {
            int i = jqcVar.N;
            int i2 = jqcVar.f;
            int i3 = jqcVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        jqc jqcVar = V;
        if (jqcVar != null) {
            jqcVar.c();
        }
        jqc jqcVar2 = U;
        if (jqcVar2 != null) {
            jqcVar2.c();
        }
        V = null;
        U = null;
        kqc.c();
    }

    public static jqc d() {
        jqc jqcVar = V;
        if (jqcVar != null) {
            return jqcVar;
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
            jqc jqcVar = new jqc(activity, i2, i3, false);
            U = jqcVar;
            jqcVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            jqc jqcVar2 = U;
            jqcVar2.N = i;
            jqcVar2.c = windowManager;
            jqcVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            jqc jqcVar3 = U;
            jqcVar3.getClass();
            Point point = gl.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = gl.M(16.0f);
            float M2 = gl.M(16.0f);
            float M3 = gl.M(60.0f);
            float M4 = gl.M(16.0f);
            float f9 = jqcVar3.f * 0.25f;
            float f10 = jqcVar3.h * 0.25f;
            iqc iqcVar = jqcVar3.b;
            if (iqcVar.getMeasuredWidth() != 0) {
                f9 = iqcVar.getMeasuredWidth();
            }
            if (iqcVar.getMeasuredWidth() != 0) {
                f10 = iqcVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = jqcVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (jqcVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (jqcVar3.G - M3));
            gl.O3(jqcVar3.c, jqcVar3.a, layoutParams2);
            nr7.e().a(U, nr7.C2);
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
                    jqc jqcVar4 = U;
                    sharedInstance.setSinks(jqcVar4.r.d, jqcVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    jqc jqcVar5 = U;
                    sharedInstance2.setBackgroundSinks(jqcVar5.r.d, jqcVar5.s.d);
                }
            }
            kqc.c();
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
            iqc iqcVar = this.b;
            float[] fArr = this.E;
            int i = iqc.h;
            iqcVar.getClass();
            Point point = gl.q;
            jqc jqcVar = iqcVar.f;
            int i2 = jqcVar.d.x;
            iqc iqcVar2 = jqcVar.b;
            float left = iqcVar2.getLeft() + i2;
            float f = iqcVar.b;
            fArr[0] = (left - f) / (((point.x - f) - iqcVar.c) - iqcVar2.getMeasuredWidth());
            float top = iqcVar2.getTop() + jqcVar.d.y;
            float f2 = iqcVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - iqcVar.e) - iqcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                ae4.g(th, true);
            }
        }
        nr7.e().n(this, nr7.C2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.C2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !o1f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
            nrc nrcVar = this.r;
            nrcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            nrcVar.setIsScreencast(sharedInstance.isScreencast());
            nrcVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(q53.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        kqc.c();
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
            gl.e3(new nxa((byte) 11), 200L);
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
