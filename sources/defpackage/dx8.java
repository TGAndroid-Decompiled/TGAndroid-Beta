package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.a;
import org.webrtc.RendererCommon;
public abstract class dx8 extends FrameLayout implements VoIPService.StateListener {
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public final float J;
    public final float K;
    private final Path L;
    public final Camera M;
    public final Matrix N;
    public final Matrix O;
    public final boolean P;
    public final eq Q;
    public final eq R;
    public final ao7 S;
    public final ao7 T;
    public final GestureDetector U;
    public ValueAnimator V;
    public boolean a;
    public final v86 b;
    public final bx8 c;
    public final uyb d;
    public final gxc[] e;
    public final vwc f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public dx8(Context context, float f, float f2) {
        super(context);
        String M0;
        this.h = 1;
        this.y = -1;
        this.E = 0.0f;
        this.F = 0.0f;
        this.G = 0.0f;
        this.L = new Path();
        this.M = new Camera();
        this.N = new Matrix();
        this.O = new Matrix();
        this.Q = new eq(80, 80);
        this.R = new eq(80, 80);
        this.S = new ao7(true, -10497967, -16730994, -5649306, -10833593);
        this.T = new ao7(true, -16735258, -14061833, -15151390, -12602625);
        this.J = f;
        this.K = f2;
        this.e = new gxc[3];
        uuc uucVar = (uuc) this;
        this.U = new GestureDetector(context, new ax8(uucVar));
        v86 v86Var = new v86((byte) 15, context, uucVar);
        this.b = v86Var;
        v86Var.setClickable(true);
        addView(v86Var, l3f.c(-1.0f, -1));
        vwc vwcVar = new vwc(context, false, false);
        this.f = vwcVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        uwc uwcVar = vwcVar.d;
        uwcVar.setScalingType(scalingType);
        vwcVar.b0 = (byte) 1;
        vwcVar.d0 = true;
        uwcVar.setAlpha(0.0f);
        uwcVar.setRotateTextureWithScreen(true);
        uwcVar.setUseCameraRotation(true);
        addView(vwcVar, l3f.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new pe0(false));
        aVar.setBackgroundColor(0);
        izb.l(aVar, 1, gyb.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new rw8(uucVar, (byte) 2));
        addView(aVar);
        bx8 bx8Var = new bx8(uucVar, getContext());
        this.c = bx8Var;
        bx8Var.setMaxLines(1);
        bx8Var.setEllipsize(null);
        bx8Var.setMinWidth(bm.M(64.0f));
        bx8Var.setTag(-1);
        bx8Var.setTextSize(1, 14.0f);
        int i = gyb.Wg;
        izb.X(bx8Var, i, null);
        bx8Var.setGravity(17);
        bx8Var.setTypeface(bm.o());
        bx8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        bx8Var.setContentDescription(ki6.M0(2131742794, null));
        int M = bm.M(8.0f);
        int o = hp2.o(gyb.v0(null, i, false), 76);
        bx8Var.setForeground(gyb.g0(M, M, M, M, 0, o, o));
        bx8Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        bx8Var.setOnClickListener(new su8(uucVar, (byte) 6));
        addView(bx8Var, l3f.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        uyb uybVar = new uyb((byte) 10, context, uucVar);
        this.d = uybVar;
        uybVar.setClipChildren(false);
        addView(uybVar, l3f.e(-1, 64, 80));
        for (int i2 = 0; i2 < this.e.length; i2++) {
            if (i2 == 0) {
                M0 = ki6.M0(2131742813, null);
            } else if (i2 == 1) {
                M0 = ki6.M0(2131742959, null);
            } else {
                M0 = ki6.M0(2131743047, null);
            }
            this.e[i2] = new gxc(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(bm.M(16.0f), 0, bm.M(10.0f), 0);
            this.d.addView(this.e[i2], l3f.o(-2, -1));
            this.e[i2].setOnClickListener(new w0(uucVar, i2, (byte) 20));
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        v86 v86Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new ao7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232705);
        frameLayout.addView(imageView, l3f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(ki6.M0(2131742777, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, l3f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        v86Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231498);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        v86Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new nz1(uucVar, f, f2, (byte) 7));
        ofFloat.addListener(new e48(uucVar, (byte) 28));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new vf6(uucVar, (byte) 25));
        f73 f73Var = f73.f;
        ofFloat.setInterpolator(f73Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(f73Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(bm.M(53.0f));
        this.c.setTranslationX((f - (bm.q.x / 2.0f)) + bm.M(8.0f) + bm.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.P = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (!this.a && this.E == 1.0f) {
            uuc uucVar = (uuc) this;
            uucVar.W.w.T = false;
            uucVar.W.w.invalidate();
            this.a = true;
            b();
            avc avcVar = uucVar.W;
            avcVar.o0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            avcVar.u0.setLockOnScreen(false);
            if (z2) {
                avcVar.n0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    avcVar.m(avcVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            avcVar.q0 = avcVar.p0;
            avcVar.y();
            if (uucVar.W.m0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new yw8(this, (byte) 0));
                ofFloat.setInterpolator(f73.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new zw8(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(f73.f).setListener(new zw8(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new yw8(this, (byte) 1));
                ofFloat2.addListener(new zw8(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new yw8(this, (byte) 2));
                f73 f73Var = f73.f;
                ofFloat2.setInterpolator(f73Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(f73Var);
                ofFloat3.setDuration(320L);
                ofFloat3.start();
                this.d.setAlpha(1.0f);
                this.d.setScaleY(1.0f);
                this.d.setScaleX(1.0f);
                this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                this.c.animate().translationY(bm.M(53.0f)).translationX((this.J - (bm.q.x / 2.0f)) + bm.M(8.0f) + bm.M(26.0f)).setDuration(192L).start();
                animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
            }
            invalidate();
        }
    }

    public final void b() {
        vwc vwcVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = vwcVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), vwcVar.d.getMatrix(), true);
                    bitmap.recycle();
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, 80, (int) (createBitmap.getHeight() / (createBitmap.getWidth() / 80.0f)), true);
                    if (createScaledBitmap != null) {
                        if (createScaledBitmap != createBitmap) {
                            createBitmap.recycle();
                        }
                        Utilities.blurBitmap(createScaledBitmap, 7);
                        File h = org.telegram.messenger.a.h();
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(h, "cthumb" + this.h + ".jpg"));
                        createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 87, fileOutputStream);
                        fileOutputStream.close();
                        View findViewWithTag = this.b.findViewWithTag("image_stab");
                        if (findViewWithTag instanceof ImageView) {
                            ((ImageView) findViewWithTag).setImageBitmap(createScaledBitmap);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void c(int i, boolean z) {
        int i2;
        ValueAnimator ofFloat;
        if (this.w != i && (i2 = this.x) != i) {
            vwc vwcVar = this.f;
            if (z) {
                if (i2 == 0) {
                    if (this.h != i) {
                        this.h = i;
                        this.n = false;
                        d(true, true);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().switchCamera();
                        }
                    } else {
                        d(false, false);
                        vwcVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    vwcVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    vwcVar.animate().alpha(0.0f).setDuration(250L).start();
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().switchCamera();
                    }
                }
                int i3 = this.x;
                if (i > i3) {
                    this.y = i3;
                    this.x = i3 + 1;
                    ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
                    this.V = ofFloat;
                } else {
                    this.y = i3;
                    this.x = i3 - 1;
                    this.w = i;
                    ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.V = ofFloat;
                }
                ofFloat.addUpdateListener(new yw8(this, (byte) 3));
                this.V.addListener(new eo(this, i, (byte) 6));
                this.V.setInterpolator(f73.f);
                this.V.setDuration(350L);
                this.V.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            vwcVar.setVisibility(0);
            this.n = false;
            this.h = 1;
            d(true, false);
        }
    }

    public final void d(boolean z, boolean z2) {
        Bitmap bitmap;
        ImageView imageView = (ImageView) this.b.findViewWithTag("image_stab");
        if (!z) {
            imageView.setVisibility(8);
            return;
        }
        try {
            File h = org.telegram.messenger.a.h();
            bitmap = BitmapFactory.decodeFile(new File(h, "cthumb" + this.h + ".jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            imageView.setImageBitmap(bitmap);
        } else {
            imageView.setImageResource(2131231498);
        }
        if (z2) {
            imageView.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(250L).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setVisibility(0);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.E < 1.0f) {
            Point point = bm.q;
            int i = point.x;
            int i2 = point.y + bm.m + bm.n;
            float M = bm.M(28.0f) - (bm.M(28.0f) * this.E);
            this.L.reset();
            Path path = this.L;
            float f = this.J;
            float f2 = this.K;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f + bm.M(33.5f), f2 + bm.M(26.6f), bm.M(26.0f), direction);
            int M2 = bm.M(52.0f);
            int M3 = bm.M(52.0f);
            int X1 = bm.X1(this.E, M2, i);
            int X12 = bm.X1(this.E, M3, i2);
            float M4 = this.H - ((1.0f - this.E) * bm.M(20.0f));
            float M5 = this.I - ((1.0f - this.E) * bm.M(51.0f));
            this.L.addRoundRect(M4, M5, M4 + X1, M5 + X12, M, M, direction);
            canvas.clipPath(this.L);
        }
        if (this.G > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f3 = this.G;
            int i3 = floatingViewLocation[2];
            int i4 = bm.q.x;
            float z = jo4.z(1.0f, f3, i4 - i3, i3) / i4;
            this.L.reset();
            this.L.addRoundRect(0.0f, 0.0f, getWidth() * z, getHeight() * z, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.L);
            canvas.scale(z, z);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        gxc gxcVar;
        int i = this.w;
        gxc[] gxcVarArr = this.e;
        gxc gxcVar2 = gxcVarArr[i];
        if (i < gxcVarArr.length - 1) {
            gxcVar = gxcVarArr[i + 1];
        } else {
            gxcVar = null;
        }
        float measuredWidth = (gxcVar2.getMeasuredWidth() / 2) + gxcVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (gxcVar != null) {
            measuredWidth2 -= (((gxcVar.getMeasuredWidth() / 2) + gxcVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= gxcVarArr.length) {
                break;
            }
            int i3 = this.w;
            float f2 = 0.9f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.s;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f = 1.0f - f4;
                    f2 = 1.0f - (f3 * 0.1f);
                } else {
                    f = 0.7f + f4;
                    f2 = 0.9f + (f3 * 0.1f);
                }
            }
            gxcVarArr[i2].setAlpha(f);
            gxcVarArr[i2].setScaleX(f2);
            gxcVarArr[i2].setScaleY(f2);
            gxcVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            gxcVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                gxcVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                gxcVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                gxcVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                gxcVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
            }
        }
    }

    public int[] getFloatingViewLocation() {
        return null;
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
        if (!this.n) {
            this.n = true;
            if (this.x != 0) {
                this.f.animate().alpha(1.0f).setDuration(250L).start();
            }
        }
    }

    @Override
    public final void onCameraSwitch(boolean z) {
        if (VoIPService.getSharedInstance() != null) {
            this.f.d.setMirror(VoIPService.getSharedInstance().isFrontFaceCamera());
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
        e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = bm.M(80.0f) + i;
        ((FrameLayout.LayoutParams) this.d.getLayoutParams()).bottomMargin = i;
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
