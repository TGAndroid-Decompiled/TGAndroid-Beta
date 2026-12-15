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
public final class rvc implements VoIPService.StateListener, qv7 {
    public static boolean T = false;
    public static rvc U;
    public static rvc V;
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
    public final q4b a;
    public final qvc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final vwc r;
    public final vwc s;
    public float w;
    public ValueAnimator x;
    public final yjb y = new yjb(this, (byte) 22);
    public final float[] E = new float[2];
    public final pw O = new pw((byte) 13);
    public final ovc Q = new ovc(this, (byte) 0);
    public final ovc R = new ovc(this, (byte) 1);
    public final pvc S = new Object();

    public rvc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        q4b q4bVar = new q4b(this, context, context.getDrawable(2131230926));
        this.a = q4bVar;
        q4bVar.setWillNotDraw(false);
        q4bVar.setPadding(i4, i3, i4, i3);
        qvc qvcVar = new qvc(this, context);
        this.b = qvcVar;
        vwc vwcVar = new vwc(context, false, true);
        this.s = vwcVar;
        vwcVar.b0 = (byte) 3;
        vwc vwcVar2 = new vwc(context, false, true);
        this.r = vwcVar2;
        vwcVar2.d.setMirror(true);
        qvcVar.addView(vwcVar);
        qvcVar.addView(vwcVar2);
        qvcVar.setBackgroundColor(-7829368);
        q4bVar.addView(qvcVar);
        q4bVar.setClipChildren(false);
        q4bVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{hp2.o(-16777216, 76), 0}));
            qvcVar.addView(view, -1, bm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232568);
            imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView.setContentDescription(ki6.M0(2131752000, null));
            qvcVar.addView(imageView, l3f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232569);
            imageView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView2.setContentDescription(ki6.M0(2131747459, null));
            qvcVar.addView(imageView2, l3f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new f20((byte) 17));
            imageView2.setOnClickListener(new msb(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        rvc rvcVar = U;
        if (rvcVar != null && V == null && !T && rvcVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != rvcVar.e) {
            int i = rvcVar.N;
            int i2 = rvcVar.f;
            int i3 = rvcVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        rvc rvcVar = V;
        if (rvcVar != null) {
            rvcVar.c();
        }
        rvc rvcVar2 = U;
        if (rvcVar2 != null) {
            rvcVar2.c();
        }
        V = null;
        U = null;
        svc.b();
    }

    public static rvc d() {
        rvc rvcVar = V;
        if (rvcVar != null) {
            return rvcVar;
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
            rvc rvcVar = new rvc(activity, i2, i3, false);
            U = rvcVar;
            rvcVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            rvc rvcVar2 = U;
            rvcVar2.N = i;
            rvcVar2.c = windowManager;
            rvcVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            rvc rvcVar3 = U;
            rvcVar3.getClass();
            Point point = bm.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = bm.M(16.0f);
            float M2 = bm.M(16.0f);
            float M3 = bm.M(60.0f);
            float M4 = bm.M(16.0f);
            float f9 = rvcVar3.f * 0.25f;
            float f10 = rvcVar3.h * 0.25f;
            qvc qvcVar = rvcVar3.b;
            if (qvcVar.getMeasuredWidth() != 0) {
                f9 = qvcVar.getMeasuredWidth();
            }
            if (qvcVar.getMeasuredWidth() != 0) {
                f10 = qvcVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = rvcVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (rvcVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (rvcVar3.G - M3));
            bm.Q3(rvcVar3.c, rvcVar3.a, layoutParams2);
            uv7.e().a(U, uv7.E2);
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
                    rvc rvcVar4 = U;
                    sharedInstance.setSinks(rvcVar4.r.d, rvcVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    rvc rvcVar5 = U;
                    sharedInstance2.setBackgroundSinks(rvcVar5.r.d, rvcVar5.s.d);
                }
            }
            svc.b();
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
            qvc qvcVar = this.b;
            float[] fArr = this.E;
            int i = qvc.h;
            qvcVar.getClass();
            Point point = bm.q;
            rvc rvcVar = qvcVar.f;
            int i2 = rvcVar.d.x;
            qvc qvcVar2 = rvcVar.b;
            float left = qvcVar2.getLeft() + i2;
            float f = qvcVar.b;
            fArr[0] = (left - f) / (((point.x - f) - qvcVar.c) - qvcVar2.getMeasuredWidth());
            float top = qvcVar2.getTop() + rvcVar.d.y;
            float f2 = qvcVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - qvcVar.e) - qvcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                cg4.g(th, true);
            }
        }
        uv7.e().n(this, uv7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !h7f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
            vwc vwcVar = this.r;
            vwcVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            vwcVar.setIsScreencast(sharedInstance.isScreencast());
            vwcVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(f73.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        svc.b();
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
            bm.g3(new jxa((byte) 13), 200L);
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
