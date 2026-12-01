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
public abstract class rs8 extends FrameLayout implements VoIPService.StateListener {
    public final boolean E;
    public boolean a;
    public final hnc b;
    public final t8 c;
    public final LinearLayout d;
    public final u69 e;
    public final TextView[] f;
    public final nrc h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public rs8(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        int i;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.E = z;
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        this.f = new TextView[i];
        hnc hncVar = new hnc(launchActivity);
        this.b = hncVar;
        gl.x3(hncVar, 2130706432);
        hncVar.setAdapter(new he5(this, (byte) 3));
        hncVar.setPageMargin(0);
        hncVar.setOffscreenPageLimit(1);
        addView(hncVar, uxe.c(-1.0f, -1));
        hncVar.b(new ps8(this));
        nrc nrcVar = new nrc(launchActivity, false, false);
        this.h = nrcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        mrc mrcVar = nrcVar.d;
        mrcVar.setScalingType(scalingType);
        nrcVar.b0 = (byte) 1;
        nrcVar.d0 = true;
        mrcVar.setAlpha(0.0f);
        mrcVar.setRotateTextureWithScreen(true);
        mrcVar.setUseCameraRotation(true);
        addView(nrcVar, uxe.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new qd0(false));
        aVar.setBackgroundColor(0);
        aub.l(aVar, 1, ctb.Yg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new ls8(this, (byte) 1));
        addView(aVar);
        t8 t8Var = new t8(this, getContext());
        this.c = t8Var;
        t8Var.setMinWidth(gl.M(64.0f));
        t8Var.setTag(-1);
        t8Var.setTextSize(1, 14.0f);
        int i2 = ctb.eh;
        aub.X(t8Var, i2, null);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        t8Var.setText(ve6.M0(2131742884, null));
        int M = gl.M(6.0f);
        int o = yn2.o(ctb.w0(null, i2, false), 76);
        t8Var.setForeground(ctb.i0(M, M, M, M, 0, o, o));
        t8Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        t8Var.setOnClickListener(new gs8(this, (byte) 1));
        addView(t8Var, uxe.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, uxe.e(-2, 64, 80));
        int i3 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i3 >= textViewArr.length) {
                break;
            }
            textViewArr[i3] = new TextView(launchActivity);
            this.f[i3].setTextSize(1, 12.0f);
            this.f[i3].setTextColor(-1);
            this.f[i3].setTypeface(gl.o());
            this.f[i3].setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            this.f[i3].setGravity(16);
            this.f[i3].setSingleLine(true);
            this.d.addView(this.f[i3], uxe.o(-2, -1));
            if (i3 == 0) {
                if (this.E) {
                    this.f[i3].setText(ve6.M0(2131742903, null));
                }
                this.f[i3].setText(ve6.M0(2131743049, null));
            } else {
                if (i3 != 1 || !this.E) {
                    this.f[i3].setText(ve6.M0(2131743137, null));
                }
                this.f[i3].setText(ve6.M0(2131743049, null));
            }
            this.f[i3].setOnClickListener(new w0(this, i3, (byte) 17));
            i3++;
        }
        setAlpha(0.0f);
        setTranslationX(gl.M(32.0f));
        animate().alpha(1.0f).translationX(0.0f).setDuration(150L).start();
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.h.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.h.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.h.d, false);
        }
        this.b.setCurrentItem(this.E ? 1 : 0);
        ?? imageView = new ImageView(launchActivity);
        this.e = imageView;
        imageView.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        imageView.setBackground(ctb.K(gl.M(48.0f), yn2.o(-16777216, 76)));
        r69 r69Var = new r69(2131624329, gl.M(24.0f), gl.M(24.0f), true, null);
        imageView.setAnimation(r69Var);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.w = true;
        r69Var.H(69);
        imageView.setOnClickListener(new xy5(this, r69Var, (byte) 26));
        addView((View) imageView, uxe.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        jc5 jc5Var = ((bb5) this).F;
        boolean z3 = jc5Var.p2.w;
        jc5Var.p2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            jc5Var.G1(true, false);
            jc5Var.P2.B();
            jc5Var.y0(true);
            jc5Var.k1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(gl.M(32.0f)).setDuration(150L).setListener(new ta8(this, (byte) 20));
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
        nrc nrcVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = nrcVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), nrcVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        File h = org.telegram.messenger.a.h();
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(new File(h, "cthumb" + ((int) this.r) + ".jpg")));
                        View findViewWithTag = this.b.findViewWithTag(Integer.valueOf(this.r - (!this.E ? 1 : 0)));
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
        boolean z = this.E;
        nrc nrcVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            nrcVar.setVisibility(4);
            return;
        }
        nrcVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            nrcVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            nrcVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return yn2.o(ctb.w0(null, ctb.Xg, false), (int) (getAlpha() * 1.0f * 255.0f));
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
            int M = gl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = gl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        u69 u69Var = this.e;
        if (u69Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) u69Var.getLayoutParams();
            if (z) {
                int M3 = gl.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = gl.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(gl.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = gl.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = gl.M(136.0f) + i;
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
