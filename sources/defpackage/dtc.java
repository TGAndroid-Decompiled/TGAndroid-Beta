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
public final class dtc implements VoIPService.StateListener, ut7 {
    public static boolean T = false;
    public static dtc U;
    public static dtc V;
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
    public final mxb a;
    public final ctc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final guc r;
    public final guc s;
    public float w;
    public ValueAnimator x;
    public final dxb y = new dxb(this, (byte) 17);
    public final float[] E = new float[2];
    public final kw O = new kw((byte) 13);
    public final atc Q = new atc(this, (byte) 0);
    public final atc R = new atc(this, (byte) 1);
    public final btc S = new Object();

    public dtc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        mxb mxbVar = new mxb(this, context, context.getDrawable(2131230926));
        this.a = mxbVar;
        mxbVar.setWillNotDraw(false);
        mxbVar.setPadding(i4, i3, i4, i3);
        ctc ctcVar = new ctc(this, context);
        this.b = ctcVar;
        guc gucVar = new guc(context, false, true);
        this.s = gucVar;
        gucVar.b0 = (byte) 3;
        guc gucVar2 = new guc(context, false, true);
        this.r = gucVar2;
        gucVar2.d.setMirror(true);
        ctcVar.addView(gucVar);
        ctcVar.addView(gucVar2);
        ctcVar.setBackgroundColor(-7829368);
        mxbVar.addView(ctcVar);
        mxbVar.setClipChildren(false);
        mxbVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{qo2.o(-16777216, 76), 0}));
            ctcVar.addView(view, -1, ul.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232566);
            imageView.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            imageView.setContentDescription(fg6.M0(2131751999, null));
            ctcVar.addView(imageView, n0f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232567);
            imageView2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            imageView2.setContentDescription(fg6.M0(2131747492, null));
            ctcVar.addView(imageView2, n0f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new b20((byte) 17));
            imageView2.setOnClickListener(new vpb(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        dtc dtcVar = U;
        if (dtcVar != null && V == null && !T && dtcVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != dtcVar.e) {
            int i = dtcVar.N;
            int i2 = dtcVar.f;
            int i3 = dtcVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        dtc dtcVar = V;
        if (dtcVar != null) {
            dtcVar.c();
        }
        dtc dtcVar2 = U;
        if (dtcVar2 != null) {
            dtcVar2.c();
        }
        V = null;
        U = null;
        etc.c();
    }

    public static dtc d() {
        dtc dtcVar = V;
        if (dtcVar != null) {
            return dtcVar;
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
            dtc dtcVar = new dtc(activity, i2, i3, false);
            U = dtcVar;
            dtcVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            dtc dtcVar2 = U;
            dtcVar2.N = i;
            dtcVar2.c = windowManager;
            dtcVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            dtc dtcVar3 = U;
            dtcVar3.getClass();
            Point point = ul.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = ul.M(16.0f);
            float M2 = ul.M(16.0f);
            float M3 = ul.M(60.0f);
            float M4 = ul.M(16.0f);
            float f9 = dtcVar3.f * 0.25f;
            float f10 = dtcVar3.h * 0.25f;
            ctc ctcVar = dtcVar3.b;
            if (ctcVar.getMeasuredWidth() != 0) {
                f9 = ctcVar.getMeasuredWidth();
            }
            if (ctcVar.getMeasuredWidth() != 0) {
                f10 = ctcVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = dtcVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (dtcVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (dtcVar3.G - M3));
            ul.P3(dtcVar3.c, dtcVar3.a, layoutParams2);
            yt7.e().a(U, yt7.E2);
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
                    dtc dtcVar4 = U;
                    sharedInstance.setSinks(dtcVar4.r.d, dtcVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    dtc dtcVar5 = U;
                    sharedInstance2.setBackgroundSinks(dtcVar5.r.d, dtcVar5.s.d);
                }
            }
            etc.c();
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
            ctc ctcVar = this.b;
            float[] fArr = this.E;
            int i = ctc.h;
            ctcVar.getClass();
            Point point = ul.q;
            dtc dtcVar = ctcVar.f;
            int i2 = dtcVar.d.x;
            ctc ctcVar2 = dtcVar.b;
            float left = ctcVar2.getLeft() + i2;
            float f = ctcVar.b;
            fArr[0] = (left - f) / (((point.x - f) - ctcVar.c) - ctcVar2.getMeasuredWidth());
            float top = ctcVar2.getTop() + dtcVar.d.y;
            float f2 = ctcVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - ctcVar.e) - ctcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        yt7.e().n(this, yt7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !j4f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
            guc gucVar = this.r;
            gucVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            gucVar.setIsScreencast(sharedInstance.isScreencast());
            gucVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(n63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        etc.c();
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
            ul.f3(new eva((byte) 13), 200L);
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
