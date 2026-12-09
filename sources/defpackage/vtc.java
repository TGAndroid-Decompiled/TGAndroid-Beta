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
public final class vtc implements VoIPService.StateListener, zu7 {
    public static boolean T = false;
    public static vtc U;
    public static vtc V;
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
    public final gyb a;
    public final utc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final yuc r;
    public final yuc s;
    public float w;
    public ValueAnimator x;
    public final whb y = new whb(this, (byte) 21);
    public final float[] E = new float[2];
    public final pw O = new pw((byte) 13);
    public final stc Q = new stc(this, (byte) 0);
    public final stc R = new stc(this, (byte) 1);
    public final ttc S = new Object();

    public vtc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        gyb gybVar = new gyb(this, context, context.getDrawable(2131230926));
        this.a = gybVar;
        gybVar.setWillNotDraw(false);
        gybVar.setPadding(i4, i3, i4, i3);
        utc utcVar = new utc(this, context);
        this.b = utcVar;
        yuc yucVar = new yuc(context, false, true);
        this.s = yucVar;
        yucVar.b0 = (byte) 3;
        yuc yucVar2 = new yuc(context, false, true);
        this.r = yucVar2;
        yucVar2.d.setMirror(true);
        utcVar.addView(yucVar);
        utcVar.addView(yucVar2);
        utcVar.setBackgroundColor(-7829368);
        gybVar.addView(utcVar);
        gybVar.setClipChildren(false);
        gybVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(-16777216, 76), 0}));
            utcVar.addView(view, -1, bm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232568);
            imageView.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView.setContentDescription(kh6.M0(2131751999, null));
            utcVar.addView(imageView, k1f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232569);
            imageView2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            imageView2.setContentDescription(kh6.M0(2131747483, null));
            utcVar.addView(imageView2, k1f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new g20((byte) 17));
            imageView2.setOnClickListener(new ahb(this, context, (byte) 20));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        vtc vtcVar = U;
        if (vtcVar != null && V == null && !T && vtcVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != vtcVar.e) {
            int i = vtcVar.N;
            int i2 = vtcVar.f;
            int i3 = vtcVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        vtc vtcVar = V;
        if (vtcVar != null) {
            vtcVar.c();
        }
        vtc vtcVar2 = U;
        if (vtcVar2 != null) {
            vtcVar2.c();
        }
        V = null;
        U = null;
        wtc.c();
    }

    public static vtc d() {
        vtc vtcVar = V;
        if (vtcVar != null) {
            return vtcVar;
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
            vtc vtcVar = new vtc(activity, i2, i3, false);
            U = vtcVar;
            vtcVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            vtc vtcVar2 = U;
            vtcVar2.N = i;
            vtcVar2.c = windowManager;
            vtcVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            vtc vtcVar3 = U;
            vtcVar3.getClass();
            Point point = bm.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = bm.M(16.0f);
            float M2 = bm.M(16.0f);
            float M3 = bm.M(60.0f);
            float M4 = bm.M(16.0f);
            float f9 = vtcVar3.f * 0.25f;
            float f10 = vtcVar3.h * 0.25f;
            utc utcVar = vtcVar3.b;
            if (utcVar.getMeasuredWidth() != 0) {
                f9 = utcVar.getMeasuredWidth();
            }
            if (utcVar.getMeasuredWidth() != 0) {
                f10 = utcVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = vtcVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (vtcVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (vtcVar3.G - M3));
            bm.Q3(vtcVar3.c, vtcVar3.a, layoutParams2);
            dv7.e().a(U, dv7.E2);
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
                    vtc vtcVar4 = U;
                    sharedInstance.setSinks(vtcVar4.r.d, vtcVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    vtc vtcVar5 = U;
                    sharedInstance2.setBackgroundSinks(vtcVar5.r.d, vtcVar5.s.d);
                }
            }
            wtc.c();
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
            utc utcVar = this.b;
            float[] fArr = this.E;
            int i = utc.h;
            utcVar.getClass();
            Point point = bm.q;
            vtc vtcVar = utcVar.f;
            int i2 = vtcVar.d.x;
            utc utcVar2 = vtcVar.b;
            float left = utcVar2.getLeft() + i2;
            float f = utcVar.b;
            fArr[0] = (left - f) / (((point.x - f) - utcVar.c) - utcVar2.getMeasuredWidth());
            float top = utcVar2.getTop() + vtcVar.d.y;
            float f2 = utcVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - utcVar.e) - utcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                mf4.g(th, true);
            }
        }
        dv7.e().n(this, dv7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !g5f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
            yuc yucVar = this.r;
            yucVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            yucVar.setIsScreencast(sharedInstance.isScreencast());
            yucVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(t63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        wtc.c();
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
            bm.g3(new mta((byte) 14), 200L);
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
