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
public abstract class sv8 extends FrameLayout implements VoIPService.StateListener {
    public final boolean E;
    public boolean a;
    public final mqc b;
    public final v8 c;
    public final LinearLayout d;
    public final ca9 e;
    public final TextView[] f;
    public final puc h;
    public byte n;
    public byte r;
    public boolean s;
    public boolean w;
    public float x;
    public int y;

    public sv8(LaunchActivity launchActivity, boolean z) {
        super(launchActivity);
        int i;
        int i2;
        boolean z2 = true;
        this.n = (byte) 1;
        this.r = (byte) 1;
        this.E = z;
        if (z) {
            i = 3;
        } else {
            i = 2;
        }
        this.f = new TextView[i];
        mqc mqcVar = new mqc(launchActivity);
        this.b = mqcVar;
        am.z3(mqcVar, 2130706432);
        mqcVar.setAdapter(new tg5(this, (byte) 3));
        mqcVar.setPageMargin(0);
        mqcVar.setOffscreenPageLimit(1);
        addView(mqcVar, b1f.c(-1.0f, -1));
        mqcVar.b(new qv8(this));
        puc pucVar = new puc(launchActivity, false, false);
        this.h = pucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ouc oucVar = pucVar.d;
        oucVar.setScalingType(scalingType);
        pucVar.b0 = (byte) 1;
        pucVar.d0 = true;
        oucVar.setAlpha(0.0f);
        oucVar.setRotateTextureWithScreen(true);
        oucVar.setUseCameraRotation(true);
        addView(pucVar, b1f.c(-1.0f, -1));
        a aVar = new a(launchActivity, null);
        aVar.setBackButtonDrawable(new oe0(false));
        aVar.setBackgroundColor(0);
        hxb.l(aVar, 1, jwb.Wg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new mv8(this, (byte) 1));
        addView(aVar);
        v8 v8Var = new v8(this, getContext());
        this.c = v8Var;
        v8Var.setMinWidth(am.M(64.0f));
        v8Var.setTag(-1);
        v8Var.setTextSize(1, 14.0f);
        int i3 = jwb.ch;
        hxb.X(v8Var, i3, null);
        v8Var.setGravity(17);
        v8Var.setTypeface(am.o());
        v8Var.setText(jh6.M0(2131742811, null));
        int M = am.M(6.0f);
        int o = vo2.o(jwb.x0(null, i3, false), 76);
        v8Var.setForeground(jwb.i0(M, M, M, M, 0, o, o));
        v8Var.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
        v8Var.setOnClickListener(new mt8(this, (byte) 5));
        addView(v8Var, b1f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(launchActivity);
        this.d = linearLayout;
        addView(linearLayout, b1f.e(-2, 64, 80));
        int i4 = 0;
        while (true) {
            TextView[] textViewArr = this.f;
            if (i4 >= textViewArr.length) {
                break;
            }
            textViewArr[i4] = new TextView(launchActivity);
            this.f[i4].setTextSize(1, 12.0f);
            this.f[i4].setTextColor(-1);
            this.f[i4].setTypeface(am.o());
            this.f[i4].setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            this.f[i4].setGravity(16);
            this.f[i4].setSingleLine(true);
            this.d.addView(this.f[i4], b1f.o(-2, -1));
            if (i4 == 0) {
                if (this.E) {
                    this.f[i4].setText(jh6.M0(2131742830, null));
                }
                this.f[i4].setText(jh6.M0(2131742976, null));
            } else {
                if (i4 != 1 || !this.E) {
                    this.f[i4].setText(jh6.M0(2131743064, null));
                }
                this.f[i4].setText(jh6.M0(2131742976, null));
            }
            this.f[i4].setOnClickListener(new w0(this, i4, (byte) 19));
            i4++;
        }
        setAlpha(0.0f);
        setTranslationX(am.M(32.0f));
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
        imageView.setPadding(am.M(9.0f), am.M(9.0f), am.M(9.0f), am.M(9.0f));
        imageView.setBackground(jwb.K(am.M(48.0f), vo2.o(-16777216, 76)));
        z99 z99Var = new z99(2131624330, am.M(24.0f), am.M(24.0f), true, null);
        imageView.setAnimation(z99Var);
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
        z99Var.I(i2);
        imageView.setOnClickListener(new gx5(this, z99Var, (byte) 29));
        addView((View) imageView, b1f.d(48, 48.0f, 83, 24.0f, 0.0f, 0.0f, 136.0f));
    }

    public final void a(boolean z, boolean z2) {
        if (this.a) {
            return;
        }
        this.a = true;
        c();
        xe5 xe5Var = ((pd5) this).F;
        boolean z3 = xe5Var.p2.w;
        xe5Var.p2 = null;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (z2) {
            if (sharedInstance != null) {
                sharedInstance.setupCaptureDevice(z, z3);
            }
            if (z && sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            xe5Var.G1(true, false);
            xe5Var.P2.B();
            xe5Var.y0(true);
            xe5Var.k1.requestLayout();
        } else if (sharedInstance != null) {
            sharedInstance.setVideoState(false, 0);
        }
        animate().alpha(0.0f).translationX(am.M(32.0f)).setDuration(150L).setListener(new j48(this, (byte) 26));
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
        puc pucVar = this.h;
        if (this.s) {
            try {
                Bitmap bitmap = pucVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), pucVar.d.getMatrix(), true);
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
        puc pucVar = this.h;
        if (z && this.y == 0 && this.x <= 0.0f) {
            pucVar.setVisibility(4);
            return;
        }
        pucVar.setVisibility(0);
        int i4 = this.y + (!z ? 1 : 0);
        byte b = this.n;
        float f5 = this.x;
        if (i4 == b) {
            pucVar.setTranslationX((-f5) * getMeasuredWidth());
        } else {
            pucVar.setTranslationX((1.0f - f5) * getMeasuredWidth());
        }
    }

    public int getBackgroundColor() {
        return vo2.o(jwb.x0(null, jwb.Vg, false), (int) (getAlpha() * 1.0f * 255.0f));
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
            int M = am.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = am.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        ca9 ca9Var = this.e;
        if (ca9Var != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) ca9Var.getLayoutParams();
            if (z) {
                int M3 = am.M(88.0f);
                marginLayoutParams2.leftMargin = M3;
                marginLayoutParams2.rightMargin = M3;
            } else {
                int M4 = am.M(24.0f);
                marginLayoutParams2.leftMargin = M4;
                marginLayoutParams2.rightMargin = M4;
            }
        }
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(am.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = am.M(64.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).bottomMargin = am.M(136.0f) + i;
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
