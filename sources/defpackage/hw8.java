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
public abstract class hw8 extends FrameLayout implements VoIPService.StateListener {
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
    public final dq Q;
    public final dq R;
    public final kn7 S;
    public final kn7 T;
    public final GestureDetector U;
    public ValueAnimator V;
    public boolean a;
    public final i46 b;
    public final fw8 c;
    public final bxb d;
    public final ivc[] e;
    public final yuc f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public hw8(Context context, float f, float f2) {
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
        this.Q = new dq(80, 80);
        this.R = new dq(80, 80);
        this.S = new kn7(true, -10497967, -16730994, -5649306, -10833593);
        this.T = new kn7(true, -16735258, -14061833, -15151390, -12602625);
        this.J = f;
        this.K = f2;
        this.e = new ivc[3];
        ysc yscVar = (ysc) this;
        this.U = new GestureDetector(context, new ew8(yscVar));
        i46 i46Var = new i46((byte) 16, context, yscVar);
        this.b = i46Var;
        i46Var.setClickable(true);
        addView(i46Var, k1f.c(-1.0f, -1));
        yuc yucVar = new yuc(context, false, false);
        this.f = yucVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        xuc xucVar = yucVar.d;
        xucVar.setScalingType(scalingType);
        yucVar.b0 = (byte) 1;
        yucVar.d0 = true;
        xucVar.setAlpha(0.0f);
        xucVar.setRotateTextureWithScreen(true);
        xucVar.setUseCameraRotation(true);
        addView(yucVar, k1f.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new oe0(false));
        aVar.setBackgroundColor(0);
        lxb.l(aVar, 1, nwb.Wg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new vv8(yscVar, (byte) 2));
        addView(aVar);
        fw8 fw8Var = new fw8(yscVar, getContext());
        this.c = fw8Var;
        fw8Var.setMaxLines(1);
        fw8Var.setEllipsize(null);
        fw8Var.setMinWidth(bm.M(64.0f));
        fw8Var.setTag(-1);
        fw8Var.setTextSize(1, 14.0f);
        int i = nwb.ch;
        lxb.X(fw8Var, i, null);
        fw8Var.setGravity(17);
        fw8Var.setTypeface(bm.o());
        fw8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        fw8Var.setContentDescription(kh6.M0(2131742825, null));
        int M = bm.M(8.0f);
        int o = vo2.o(nwb.x0(null, i, false), 76);
        fw8Var.setForeground(nwb.i0(M, M, M, M, 0, o, o));
        fw8Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        fw8Var.setOnClickListener(new zt8(yscVar, (byte) 5));
        addView(fw8Var, k1f.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        bxb bxbVar = new bxb((byte) 11, context, yscVar);
        this.d = bxbVar;
        bxbVar.setClipChildren(false);
        addView(bxbVar, k1f.e(-1, 64, 80));
        for (int i2 = 0; i2 < this.e.length; i2++) {
            if (i2 == 0) {
                M0 = kh6.M0(2131742844, null);
            } else if (i2 == 1) {
                M0 = kh6.M0(2131742990, null);
            } else {
                M0 = kh6.M0(2131743078, null);
            }
            this.e[i2] = new ivc(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(bm.M(16.0f), 0, bm.M(10.0f), 0);
            this.d.addView(this.e[i2], k1f.o(-2, -1));
            this.e[i2].setOnClickListener(new w0(yscVar, i2, (byte) 20));
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        i46 i46Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new kn7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232705);
        frameLayout.addView(imageView, k1f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(kh6.M0(2131742808, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        frameLayout.addView(textView, k1f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        i46Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231498);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        i46Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new rz1(yscVar, f, f2, (byte) 6));
        ofFloat.addListener(new v48(yscVar, (byte) 27));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new oe6(yscVar, (byte) 26));
        t63 t63Var = t63.f;
        ofFloat.setInterpolator(t63Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(t63Var);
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
            ysc yscVar = (ysc) this;
            yscVar.W.w.T = false;
            yscVar.W.w.invalidate();
            this.a = true;
            b();
            etc etcVar = yscVar.W;
            etcVar.o0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            etcVar.u0.setLockOnScreen(false);
            if (z2) {
                etcVar.n0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    etcVar.m(etcVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            etcVar.q0 = etcVar.p0;
            etcVar.y();
            if (yscVar.W.m0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new cw8(this, (byte) 0));
                ofFloat.setInterpolator(t63.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new dw8(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(t63.f).setListener(new dw8(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new cw8(this, (byte) 1));
                ofFloat2.addListener(new dw8(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new cw8(this, (byte) 2));
                t63 t63Var = t63.f;
                ofFloat2.setInterpolator(t63Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(t63Var);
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
        yuc yucVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = yucVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), yucVar.d.getMatrix(), true);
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
            yuc yucVar = this.f;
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
                        yucVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    yucVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    yucVar.animate().alpha(0.0f).setDuration(250L).start();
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
                ofFloat.addUpdateListener(new cw8(this, (byte) 3));
                this.V.addListener(new co(this, i, (byte) 6));
                this.V.setInterpolator(t63.f);
                this.V.setDuration(350L);
                this.V.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            yucVar.setVisibility(0);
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
            float A = bh4.A(1.0f, f3, i4 - i3, i3) / i4;
            this.L.reset();
            this.L.addRoundRect(0.0f, 0.0f, getWidth() * A, getHeight() * A, bm.M(6.0f), bm.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.L);
            canvas.scale(A, A);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        ivc ivcVar;
        int i = this.w;
        ivc[] ivcVarArr = this.e;
        ivc ivcVar2 = ivcVarArr[i];
        if (i < ivcVarArr.length - 1) {
            ivcVar = ivcVarArr[i + 1];
        } else {
            ivcVar = null;
        }
        float measuredWidth = (ivcVar2.getMeasuredWidth() / 2) + ivcVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (ivcVar != null) {
            measuredWidth2 -= (((ivcVar.getMeasuredWidth() / 2) + ivcVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= ivcVarArr.length) {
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
            ivcVarArr[i2].setAlpha(f);
            ivcVarArr[i2].setScaleX(f2);
            ivcVarArr[i2].setScaleY(f2);
            ivcVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            ivcVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                ivcVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                ivcVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                ivcVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                ivcVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
