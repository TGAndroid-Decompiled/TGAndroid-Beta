package defpackage;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
import org.webrtc.RendererCommon;
public abstract class q39 extends FrameLayout implements VoIPService.StateListener {
    public final boolean H;
    public boolean a;
    public final z2d b;
    public final w8 c;
    public final LinearLayout d;
    public final ei9 e;
    public final TextView[] f;
    public final e7d h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public q39(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        int i;
        int i2;
        boolean z2 = true;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.H = z;
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        this.f = new TextView[i];
        z2d z2dVar = new z2d(launchActivity);
        this.b = z2dVar;
        cm.z3(z2dVar, 2130706432);
        z2dVar.setAdapter(new mm5(this, (byte) 3));
        z2dVar.setPageMargin(0);
        z2dVar.setOffscreenPageLimit(1);
        addView(z2dVar, zdf.c(-1.0f, -1));
        z2dVar.b(new o39(this));
        e7d e7dVar = new e7d(launchActivity, false, false);
        this.h = e7dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        d7d d7dVar = e7dVar.d;
        d7dVar.setScalingType(scalingType);
        e7dVar.e0 = (byte) 1;
        e7dVar.g0 = true;
        d7dVar.setAlpha(0.0f);
        d7dVar.setRotateTextureWithScreen(true);
        d7dVar.setUseCameraRotation(true);
        addView(e7dVar, zdf.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new af0(false));
        aVar.setBackgroundColor(0);
        m7c.l(aVar, 1, j6c.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new h39(this, (byte) 2));
        addView(aVar);
        w8 w8Var = new w8(this, getContext());
        this.c = w8Var;
        w8Var.setMinWidth(cm.M(64.0f));
        w8Var.setTag(-1);
        w8Var.setTextSize(1, 14.0f);
        int i3 = j6c.Wg;
        m7c.X(w8Var, i3, null);
        w8Var.setGravity(17);
        w8Var.setTypeface(cm.o());
        w8Var.setText(on6.M0(2131742758, null));
        int M = cm.M(6.0f);
        int o = lq2.o(j6c.v0(null, i3, false), 76);
        w8Var.setForeground(j6c.g0(M, M, M, M, 0, o, o));
        w8Var.setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
        w8Var.setOnClickListener(new b19(this, (byte) 6));
        addView(w8Var, zdf.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, zdf.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(launchActivity);
            this.f[i4].setTextSize(1, 12.0f);
            this.f[i4].setTextColor(-1);
            this.f[i4].setTypeface(cm.o());
            this.f[i4].setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            this.f[i4].setGravity(16);
            this.f[i4].setSingleLine(true);
            this.d.addView(this.f[i4], zdf.o(-2, -1));
            if (i4 == 0) {
                if (this.H) {
                    this.f[i4].setText(on6.M0(2131742777, null));
                }
                this.f[i4].setText(on6.M0(2131742923, null));
            } else {
                if (i4 != 1 || !this.H) {
                    this.f[i4].setText(on6.M0(2131743011, null));
                }
                this.f[i4].setText(on6.M0(2131742923, null));
            }
            this.f[i4].setOnClickListener(new v0(this, i4, (byte) 19));
            i4++;
        }
        setAlpha(0.0f);
        setTranslationX(cm.M(32.0f));
        animate().alpha(1.0f).translationX(0.0f).setDuration(150L).start();
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.h.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.h.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.h.d, false);
        }
        this.b.setCurrentItem(this.H ? 1 : 0);
        ?? imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setPadding(cm.M(9.0f), cm.M(9.0f), cm.M(9.0f), cm.M(9.0f));
        imageView.setBackground(j6c.H(cm.M(48.0f), lq2.o(-16777216, 76)));
        bi9 bi9Var = new bi9(2131624346, cm.M(24.0f), cm.M(24.0f), true, null);
        imageView.setAnimation(bi9Var);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (sharedInstance != null && sharedInstance.isMicMute()) {
            z2 = false;
        }
        this.w = z2;
        if (z2) {
            i2 = 69;
        } else {
            i2 = 36;
        }
        bi9Var.I(i2);
        imageView.setOnClickListener(new k36(this, bi9Var, (byte) 29));
        addView((View) imageView, zdf.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        rk5 rk5Var = ((ij5) this).I;
        boolean z3 = rk5Var.s2.w;
        rk5Var.s2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            rk5Var.G1(true, false);
            rk5Var.S2.B();
            rk5Var.x0(true);
            rk5Var.n1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(cm.M(32.0f)).setDuration(150L).setListener(new ra8(this, (byte) 27));
        invalidate();
    }

    public final void b() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (this.n != this.r && sharedInstance != null) {
            boolean isFrontFaceCamera = sharedInstance.isFrontFaceCamera();
            byte b = this.n;
            if ((b == 1 && !isFrontFaceCamera) || (b == 2 && isFrontFaceCamera)) {
                c();
                this.s = false;
                VoIPService.getSharedInstance().switchCamera();
                this.h.setAlpha(0.0f);
            }
            this.r = this.n;
        }
    }

    public final void c() {
        e7d e7dVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = e7dVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), e7dVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        File h = org.telegram.messenger.a.h();
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(new File(h, "cthumb" + ((int) this.r) + ".jpg")));
                        View findViewWithTag = this.b.findViewWithTag(Integer.valueOf(this.r - (!this.H ? 1 : 0)));
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void d() {
        TextView textView;
        int i = this.y;
        TextView[] textViewArr = this.f;
        TextView textView2 = textViewArr[i];
        if (i < textViewArr.length - 1) {
            textView = textViewArr[i + 1];
        } else {
            textView = null;
        }
        getMeasuredWidth();
        float measuredWidth = (textView2.getMeasuredWidth() / 2) + textView2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (textView != null) {
            measuredWidth2 -= (((textView.getMeasuredWidth() / 2) + textView.getLeft()) - measuredWidth) * this.x;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.y;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.x;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.d.setTranslationX(measuredWidth2);
        this.c.invalidate();
        boolean z = this.H;
        e7d e7dVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            e7dVar.setVisibility(4);
            return;
        }
        e7dVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            e7dVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            e7dVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return lq2.o(j6c.v0(null, j6c.Pg, false), (int) (getAlpha() * 1.0f * 255.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.registerStateListener(this);
        }
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
        if (!this.s) {
            this.s = true;
            this.h.animate().alpha(1.0f).setDuration(250L);
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.h.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        if (View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2)) {
            z = true;
        } else {
            z = false;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        if (z) {
            int M = cm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        ei9 ei9Var = this.e;
        if (ei9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ei9Var.getLayoutParams();
            if (z) {
                int M3 = cm.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = cm.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = cm.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = cm.M(136.0f) + i;
    }

    @Override
    public final void onAudioSettingsChanged() {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onStateChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
