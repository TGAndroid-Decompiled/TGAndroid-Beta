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
public final class eif implements VoIPService.StateListener, uv7 {
    public static boolean W = false;
    public static eif X;
    public static eif Y;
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
    public final i8a a;
    public final dif b;
    public WindowManager c;
    public WindowManager.LayoutParams d;
    public boolean e;
    public final int f;
    public final int h;
    public final View n;
    public final jjf r;
    public final jjf s;
    public float w;
    public ValueAnimator x;
    public final ogb y = new ogb(this, (byte) 25);
    public final float[] H = new float[2];
    public final bx R = new bx((byte) 13);
    public final bif T = new bif(this, (byte) 0);
    public final bif U = new bif(this, (byte) 1);
    public final cif V = new Object();

    public eif(Context context, int i, int i2, boolean z) {
        this.f = i;
        this.h = i2;
        float f = i2 * 0.4f;
        int i3 = ((int) ((f * 1.05f) - f)) / 2;
        this.J = i3;
        float f2 = i * 0.4f;
        int i4 = ((int) ((1.05f * f2) - f2)) / 2;
        this.I = i4;
        i8a i8aVar = new i8a(this, context, context.getDrawable(2131230927));
        this.a = i8aVar;
        i8aVar.setWillNotDraw(false);
        i8aVar.setPadding(i4, i3, i4, i3);
        dif difVar = new dif(this, context);
        this.b = difVar;
        jjf jjfVar = new jjf(context, false, true);
        this.s = jjfVar;
        jjfVar.e0 = (byte) 3;
        jjf jjfVar2 = new jjf(context, false, true);
        this.r = jjfVar2;
        jjfVar2.d.setMirror(true);
        difVar.addView(jjfVar);
        difVar.addView(jjfVar2);
        difVar.setBackgroundColor(-7829368);
        i8aVar.addView(difVar);
        i8aVar.setClipChildren(false);
        i8aVar.setClipToPadding(false);
        if (z) {
            View view = new View(context);
            this.n = view;
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ro2.p(-16777216, 76), 0}));
            difVar.addView(view, -1, nm.M(60.0f));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232573);
            imageView.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            imageView.setContentDescription(ki6.M0(2131751964, null));
            difVar.addView(imageView, nqh.d(40, 40.0f, 53, 4.0f, 4.0f, 4.0f, 0.0f));
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageResource(2131232574);
            imageView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            imageView2.setContentDescription(ki6.M0(2131747382, null));
            difVar.addView(imageView2, nqh.d(40, 40.0f, 51, 4.0f, 4.0f, 4.0f, 0.0f));
            imageView.setOnClickListener(new z20((byte) 17));
            imageView2.setOnClickListener(new lde(this, context, (byte) 18));
        }
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
        g();
    }

    public static void a(LaunchActivity launchActivity) {
        eif eifVar = X;
        if (eifVar != null && Y == null && !W && eifVar.a.getParent() != null && Settings.canDrawOverlays(launchActivity) != eifVar.e) {
            int i = eifVar.Q;
            int i2 = eifVar.f;
            int i3 = eifVar.h;
            b();
            f(launchActivity, i, i2, i3, 0);
        }
    }

    public static void b() {
        if (W) {
            return;
        }
        eif eifVar = Y;
        if (eifVar != null) {
            eifVar.c();
        }
        eif eifVar2 = X;
        if (eifVar2 != null) {
            eifVar2.c();
        }
        Y = null;
        X = null;
        fif.c();
    }

    public static eif d() {
        eif eifVar = Y;
        if (eifVar != null) {
            return eifVar;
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
            eif eifVar = new eif(activity, i2, i3, false);
            X = eifVar;
            eifVar.e = Settings.canDrawOverlays(activity);
            if (X.e) {
                windowManager = (WindowManager) a.b.getSystemService("window");
            } else {
                windowManager = (WindowManager) activity.getSystemService("window");
            }
            eif eifVar2 = X;
            eifVar2.Q = i;
            eifVar2.c = windowManager;
            eifVar2.d = layoutParams;
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("voippipconfig", 0);
            float f5 = sharedPreferences.getFloat("relativeX", 1.0f);
            float f6 = sharedPreferences.getFloat("relativeY", 0.0f);
            eif eifVar3 = X;
            eifVar3.getClass();
            Point point = nm.q;
            float f7 = point.x;
            float f8 = point.y;
            float M = nm.M(16.0f);
            float M2 = nm.M(16.0f);
            float M3 = nm.M(60.0f);
            float M4 = nm.M(16.0f);
            float f9 = eifVar3.f * 0.25f;
            float f10 = eifVar3.h * 0.25f;
            dif difVar = eifVar3.b;
            if (difVar.getMeasuredWidth() != 0) {
                f9 = difVar.getMeasuredWidth();
            }
            if (difVar.getMeasuredWidth() != 0) {
                f10 = difVar.getMeasuredHeight();
            }
            WindowManager.LayoutParams layoutParams2 = eifVar3.d;
            layoutParams2.x = (int) (((((f7 - M) - M2) - f9) * f5) - (eifVar3.I - M));
            layoutParams2.y = (int) (((((f8 - M3) - M4) - f10) * f6) - (eifVar3.J - M3));
            nm.S3(eifVar3.c, eifVar3.a, layoutParams2);
            yv7.e().a(X, yv7.E2);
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
                    eif eifVar4 = X;
                    sharedInstance.setSinks(eifVar4.r.d, eifVar4.s.d);
                }
            } else if (i4 == 1) {
                X.a.setAlpha(0.0f);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService sharedInstance2 = VoIPService.getSharedInstance();
                    eif eifVar5 = X;
                    sharedInstance2.setBackgroundSinks(eifVar5.r.d, eifVar5.s.d);
                }
            }
            fif.c();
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
            dif difVar = this.b;
            float[] fArr = this.H;
            int i = dif.h;
            difVar.getClass();
            Point point = nm.q;
            eif eifVar = difVar.f;
            int i2 = eifVar.d.x;
            dif difVar2 = eifVar.b;
            float left = difVar2.getLeft() + i2;
            float f = difVar.b;
            fArr[0] = (left - f) / (((point.x - f) - difVar.c) - difVar2.getMeasuredWidth());
            float top = difVar2.getTop() + eifVar.d.y;
            float f2 = difVar.d;
            fArr[1] = (top - f2) / (((point.y - f2) - difVar.e) - difVar2.getMeasuredHeight());
            fArr[0] = Math.min(1.0f, Math.max(0.0f, fArr[0]));
            fArr[1] = Math.min(1.0f, Math.max(0.0f, fArr[1]));
            a.b.getSharedPreferences("voippipconfig", 0).edit().putFloat("relativeX", Math.min(1.0f, Math.max(0.0f, this.H[0]))).putFloat("relativeY", Math.min(1.0f, Math.max(0.0f, this.H[1]))).apply();
            try {
                this.c.removeView(this.a);
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
        yv7.e().n(this, yv7.E2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E2) {
            b();
        }
    }

    public final void e() {
        VoIPService sharedInstance;
        if (!this.e && !ruh.a(a.b) && (sharedInstance = VoIPService.getSharedInstance()) != null && this.K) {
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
            jjf jjfVar = this.r;
            jjfVar.d.setMirror(sharedInstance.isFrontFaceCamera());
            jjfVar.setIsScreencast(sharedInstance.isScreencast());
            jjfVar.d(false, 1.0f);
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
            this.x.setDuration(300L).setInterpolator(h63.f);
            this.x.start();
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        g();
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
        fif.c();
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
            nm.i3(new u0b((byte) 11), 200L);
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
