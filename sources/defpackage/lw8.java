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
public abstract class lw8 extends FrameLayout implements VoIPService.StateListener {
    public final boolean H;
    public boolean a;
    public final dff b;
    public final u8 c;
    public final LinearLayout d;
    public final sa9 e;
    public final TextView[] f;
    public final jjf h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public lw8(LaunchActivity launchActivity, boolean z) {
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
        dff dffVar = new dff(launchActivity);
        this.b = dffVar;
        nm.B3(dffVar, 2130706432);
        dffVar.setAdapter(new ai5(this, (byte) 3));
        dffVar.setPageMargin(0);
        dffVar.setOffscreenPageLimit(1);
        addView(dffVar, nqh.c(-1.0f, -1));
        dffVar.b(new iw8(this));
        jjf jjfVar = new jjf(launchActivity, false, false);
        this.h = jjfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ijf ijfVar = jjfVar.d;
        ijfVar.setScalingType(scalingType);
        jjfVar.e0 = (byte) 1;
        jjfVar.g0 = true;
        ijfVar.setAlpha(0.0f);
        ijfVar.setRotateTextureWithScreen(true);
        ijfVar.setUseCameraRotation(true);
        addView(jjfVar, nqh.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new ff0(false));
        aVar.setBackgroundColor(0);
        cke.l(aVar, 1, aje.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new uv8(this, (byte) 3));
        addView(aVar);
        u8 u8Var = new u8(this, getContext());
        this.c = u8Var;
        u8Var.setMinWidth(nm.M(64.0f));
        u8Var.setTag(-1);
        u8Var.setTextSize(1, 14.0f);
        int i3 = aje.Wg;
        cke.X(u8Var, i3, null);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        u8Var.setText(ki6.M0(2131742685, null));
        int M = nm.M(6.0f);
        int p = ro2.p(aje.v0(null, i3, false), 76);
        u8Var.setForeground(aje.h0(M, M, M, M, 0, p, p));
        u8Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        u8Var.setOnClickListener(new fr8(this, (byte) 8));
        addView(u8Var, nqh.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, nqh.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(launchActivity);
            this.f[i4].setTextSize(1, 12.0f);
            this.f[i4].setTextColor(-1);
            this.f[i4].setTypeface(nm.o());
            this.f[i4].setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            this.f[i4].setGravity(16);
            this.f[i4].setSingleLine(true);
            this.d.addView(this.f[i4], nqh.o(-2, -1));
            if (i4 == 0) {
                if (this.H) {
                    this.f[i4].setText(ki6.M0(2131742704, null));
                }
                this.f[i4].setText(ki6.M0(2131742850, null));
            } else {
                if (i4 != 1 || !this.H) {
                    this.f[i4].setText(ki6.M0(2131742938, null));
                }
                this.f[i4].setText(ki6.M0(2131742850, null));
            }
            this.f[i4].setOnClickListener(new v0(this, i4, (byte) 19));
            i4++;
        }
        setAlpha(0.0f);
        setTranslationX(nm.M(32.0f));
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
        imageView.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        imageView.setBackground(aje.I(nm.M(48.0f), ro2.p(-16777216, 76)));
        pa9 pa9Var = new pa9(2131624347, nm.M(24.0f), nm.M(24.0f), true, null);
        imageView.setAnimation(pa9Var);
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
        pa9Var.I(i2);
        imageView.setOnClickListener(new vy5(this, pa9Var, (byte) 29));
        addView((View) imageView, nqh.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        mg5 mg5Var = ((jf5) this).I;
        boolean z3 = mg5Var.s2.w;
        mg5Var.s2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            mg5Var.H1(true, false);
            mg5Var.S2.B();
            mg5Var.z0(true);
            mg5Var.n1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(nm.M(32.0f)).setDuration(150L).setListener(new kw8(this, (byte) 0));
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
        jjf jjfVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = jjfVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), jjfVar.d.getMatrix(), true);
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
        jjf jjfVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            jjfVar.setVisibility(4);
            return;
        }
        jjfVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            jjfVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            jjfVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return ro2.p(aje.v0(null, aje.Pg, false), (int) (getAlpha() * 1.0f * 255.0f));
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
            int M = nm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = nm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        sa9 sa9Var = this.e;
        if (sa9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sa9Var.getLayoutParams();
            if (z) {
                int M3 = nm.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = nm.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = nm.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = nm.M(136.0f) + i;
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
