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
public final class mtc implements VoIPService.StateListener, nu7 {
    public static boolean T = false;
    public static mtc U;
    public static mtc V;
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
    public final y2b a;
    public final ltc b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final puc r;
    public final puc s;
    public float w;
    public ValueAnimator x;
    public final pmb y = new pmb(this, (byte) 20);
    public final float[] E = new float[2];
    public final ow O = new ow((byte) 13);
    public final jtc Q = new jtc(this, (byte) 0);
    public final jtc R = new jtc(this, (byte) 1);
    public final ktc S = new Object();

    public mtc(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.G = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.F = i4;
        y2b y2bVar = new y2b(this, context, context.getDrawable(2131230926));
        this.a = y2bVar;
        y2bVar.setWillNotDraw(false);
        y2bVar.setPadding(i4, i3, i4, i3);
        ltc ltcVar = new ltc(this, context);
        this.b = ltcVar;
        puc pucVar = new puc(context, false, true);
        this.s = pucVar;
        pucVar.b0 = (byte) 3;
        puc pucVar2 = new puc(context, false, true);
        this.r = pucVar2;
        pucVar2.d.setMirror(true);
        ltcVar.addView(pucVar);
        ltcVar.addView(pucVar2);
        ltcVar.setBackgroundColor(-7829368);
        y2bVar.addView(ltcVar);
        y2bVar.setClipChildren(false);
        y2bVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vo2.o(-16777216, 76), 0}));
            ltcVar.addView(view, -1, am.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232568);
            imageView.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            imageView.setContentDescription(jh6.M0(2131752000, null));
            ltcVar.addView(imageView, b1f.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232569);
            imageView2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            imageView2.setContentDescription(jh6.M0(2131747475, null));
            ltcVar.addView(imageView2, b1f.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new f20((byte) 17));
            imageView2.setOnClickListener(new tib(this, context, (byte) 19));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        mtc mtcVar = U;
        if (mtcVar != null && V == null && !T && mtcVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != mtcVar.e) {
            int i = mtcVar.N;
            int i2 = mtcVar.f;
            int i3 = mtcVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (T) {
            return;
        }
        mtc mtcVar = V;
        if (mtcVar != null) {
            mtcVar.c();
        }
        mtc mtcVar2 = U;
        if (mtcVar2 != null) {
            mtcVar2.c();
        }
        V = null;
        U = null;
        ntc.c();
    }

    public static mtc d() {
        mtc mtcVar = V;
        if (mtcVar != null) {
            return mtcVar;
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
            mtc mtcVar = new mtc(activity, i2, i3, false);
            U = mtcVar;
            mtcVar.e = Settings.canDrawOverlays(activity);
            if (U.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            mtc mtcVar2 = U;
            mtcVar2.N = i;
            mtcVar2.c = windowManager;
            mtcVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            mtc mtcVar3 = U;
            mtcVar3.getClass();
            Point point = am.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = am.M(16.0f);
            float M2 = am.M(16.0f);
            float M3 = am.M(60.0f);
            float M4 = am.M(16.0f);
            float f9 = mtcVar3.f * 0.25f;
            float f10 = mtcVar3.h * 0.25f;
            ltc ltcVar = mtcVar3.b;
            if (ltcVar.getMeasuredWidth() != 0) {
                f9 = ltcVar.getMeasuredWidth();
            }
            if (ltcVar.getMeasuredWidth() != 0) {
                f10 = ltcVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = mtcVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (mtcVar3.F - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (mtcVar3.G - M3));
            am.Q3(mtcVar3.c, mtcVar3.a, layoutParams2);
            ru7.e().a(U, ru7.E2);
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
                    mtc mtcVar4 = U;
                    sharedInstance.setSinks(mtcVar4.r.d, mtcVar4.s.d);
                }
            } else if (i4 == 1) {
                U.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    mtc mtcVar5 = U;
                    sharedInstance2.setBackgroundSinks(mtcVar5.r.d, mtcVar5.s.d);
                }
            }
            ntc.c();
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
            ltc ltcVar = this.b;
            float[] fArr = this.E;
            int i = ltc.h;
            ltcVar.getClass();
            Point point = am.q;
            mtc mtcVar = ltcVar.f;
            int i2 = mtcVar.d.x;
            ltc ltcVar2 = mtcVar.b;
            float left = ltcVar2.getLeft() + i2;
            float f = ltcVar.b;
            fArr[0] = (left - f) / (((point.x - f) - ltcVar.c) - ltcVar2.getMeasuredWidth());
            float top = ltcVar2.getTop() + mtcVar.d.y;
            float f2 = ltcVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - ltcVar.e) - ltcVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.E[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.E[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                lf4.g(th, true);
            }
        }
        ru7.e().n(this, ru7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !x4f.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.H) {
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
            puc pucVar = this.r;
            pucVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            pucVar.setIsScreencast(sharedInstance.isScreencast());
            pucVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(r63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        ntc.c();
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
            am.g3(new fta((byte) 14), 200L);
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
