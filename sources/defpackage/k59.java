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
public abstract class k59 extends FrameLayout implements VoIPService.StateListener {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public final float M;
    public final float N;
    private final Path O;
    public final Camera P;
    public final Matrix Q;
    public final Matrix R;
    public final boolean S;
    public final fr T;
    public final fr U;
    public final dv7 V;
    public final dv7 W;
    public boolean a;
    public final GestureDetector a0;
    public final if6 b;
    public ValueAnimator b0;
    public final h59 c;
    public final z8c d;
    public final bad[] e;
    public final r9d f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public k59(Context context, float f, float f2) {
        super(context);
        String M0;
        this.h = 1;
        this.y = -1;
        this.H = 0.0f;
        this.I = 0.0f;
        this.J = 0.0f;
        this.O = new Path();
        this.P = new Camera();
        this.Q = new Matrix();
        this.R = new Matrix();
        this.T = new fr(80, 80);
        this.U = new fr(80, 80);
        this.V = new dv7(true, -10497967, -16730994, -5649306, -10833593);
        this.W = new dv7(true, -16735258, -14061833, -15151390, -12602625);
        this.M = f;
        this.N = f2;
        this.e = new bad[3];
        l7d l7dVar = (l7d) this;
        this.a0 = new GestureDetector(context, new g59(l7dVar));
        if6 if6Var = new if6((byte) 15, context, l7dVar);
        this.b = if6Var;
        if6Var.setClickable(true);
        addView(if6Var, mgf.c(-1.0f, -1));
        r9d r9dVar = new r9d(context, false, false);
        this.f = r9dVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        p9d p9dVar = r9dVar.d;
        p9dVar.setScalingType(scalingType);
        r9dVar.e0 = (byte) 1;
        r9dVar.g0 = true;
        p9dVar.setAlpha(0.0f);
        p9dVar.setRotateTextureWithScreen(true);
        p9dVar.setUseCameraRotation(true);
        addView(r9dVar, mgf.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new ag0(false));
        aVar.setBackgroundColor(0);
        n9c.l(aVar, 1, l8c.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new v49(l7dVar, (byte) 3));
        addView(aVar);
        h59 h59Var = new h59(l7dVar, getContext());
        this.c = h59Var;
        h59Var.setMaxLines(1);
        h59Var.setEllipsize(null);
        h59Var.setMinWidth(cn.M(64.0f));
        h59Var.setTag(-1);
        h59Var.setTextSize(1, 14.0f);
        int i = l8c.Wg;
        n9c.X(h59Var, i, null);
        h59Var.setGravity(17);
        h59Var.setTypeface(cn.o());
        h59Var.getPaint().setTextAlign(Paint.Align.CENTER);
        h59Var.setContentDescription(xo6.M0(2131742682, null));
        int M = cn.M(8.0f);
        int p = or2.p(l8c.v0(null, i, false), 76);
        h59Var.setForeground(l8c.h0(M, M, M, M, 0, p, p));
        h59Var.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
        h59Var.setOnClickListener(new h29(l7dVar, (byte) 8));
        addView(h59Var, mgf.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        z8c z8cVar = new z8c((byte) 11, context, l7dVar);
        this.d = z8cVar;
        z8cVar.setClipChildren(false);
        addView(z8cVar, mgf.e(-1, 64, 80));
        for (int i2 = 0; i2 < this.e.length; i2++) {
            if (i2 == 0) {
                M0 = xo6.M0(2131742701, null);
            } else if (i2 == 1) {
                M0 = xo6.M0(2131742847, null);
            } else {
                M0 = xo6.M0(2131742935, null);
            }
            this.e[i2] = new bad(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(cn.M(16.0f), 0, cn.M(10.0f), 0);
            this.d.addView(this.e[i2], mgf.o(-2, -1));
            this.e[i2].setOnClickListener(new v0(l7dVar, i2, (byte) 20));
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        if6 if6Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new dv7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232710);
        frameLayout.addView(imageView, mgf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(xo6.M0(2131742665, null));
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cn.o());
        frameLayout.addView(textView, mgf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        if6Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231501);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        if6Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new k12(l7dVar, f, f2, (byte) 8));
        ofFloat.addListener(new j59(l7dVar, (byte) 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new bm6(l7dVar, (byte) 27));
        m93 m93Var = m93.f;
        ofFloat.setInterpolator(m93Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(m93Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(cn.M(53.0f));
        this.c.setTranslationX((f - (cn.q.x / 2.0f)) + cn.M(8.0f) + cn.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.S = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (!this.a && this.H == 1.0f) {
            l7d l7dVar = (l7d) this;
            l7dVar.c0.w.W = false;
            l7dVar.c0.w.invalidate();
            this.a = true;
            b();
            r7d r7dVar = l7dVar.c0;
            r7dVar.r0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            r7dVar.x0.setLockOnScreen(false);
            if (z2) {
                r7dVar.q0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    r7dVar.m(r7dVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            r7dVar.t0 = r7dVar.s0;
            r7dVar.y();
            if (l7dVar.c0.p0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new e59(this, (byte) 0));
                ofFloat.setInterpolator(m93.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new f59(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(m93.f).setListener(new f59(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new e59(this, (byte) 1));
                ofFloat2.addListener(new f59(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new e59(this, (byte) 2));
                m93 m93Var = m93.f;
                ofFloat2.setInterpolator(m93Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(m93Var);
                ofFloat3.setDuration(320L);
                ofFloat3.start();
                this.d.setAlpha(1.0f);
                this.d.setScaleY(1.0f);
                this.d.setScaleX(1.0f);
                this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                this.c.animate().translationY(cn.M(53.0f)).translationX((this.M - (cn.q.x / 2.0f)) + cn.M(8.0f) + cn.M(26.0f)).setDuration(192L).start();
                animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
            }
            invalidate();
        }
    }

    public final void b() {
        r9d r9dVar = this.f;
        if (this.n) {
            try {
                Bitmap bitmap = r9dVar.d.getBitmap();
                if (bitmap != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), r9dVar.d.getMatrix(), true);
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
            r9d r9dVar = this.f;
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
                        r9dVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    r9dVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    r9dVar.animate().alpha(0.0f).setDuration(250L).start();
                    if (VoIPService.getSharedInstance() != null) {
                        VoIPService.getSharedInstance().switchCamera();
                    }
                }
                int i3 = this.x;
                if (i > i3) {
                    this.y = i3;
                    this.x = i3 + 1;
                    ofFloat = ValueAnimator.ofFloat(0.1f, 1.0f);
                    this.b0 = ofFloat;
                } else {
                    this.y = i3;
                    this.x = i3 - 1;
                    this.w = i;
                    ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    this.b0 = ofFloat;
                }
                ofFloat.addUpdateListener(new e59(this, (byte) 3));
                this.b0.addListener(new fp(this, i, (byte) 6));
                this.b0.setInterpolator(m93.f);
                this.b0.setDuration(350L);
                this.b0.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            r9dVar.setVisibility(0);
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
            imageView.setImageResource(2131231501);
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
        if (this.H < 1.0f) {
            Point point = cn.q;
            int i = point.x;
            int i2 = point.y + cn.m + cn.n;
            float M = cn.M(28.0f) - (cn.M(28.0f) * this.H);
            this.O.reset();
            Path path = this.O;
            float f = this.M;
            float f2 = this.N;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f + cn.M(33.5f), f2 + cn.M(26.6f), cn.M(26.0f), direction);
            int M2 = cn.M(52.0f);
            int M3 = cn.M(52.0f);
            int Y1 = cn.Y1(this.H, M2, i);
            int Y12 = cn.Y1(this.H, M3, i2);
            float M4 = this.K - ((1.0f - this.H) * cn.M(20.0f));
            float M5 = this.L - ((1.0f - this.H) * cn.M(51.0f));
            this.O.addRoundRect(M4, M5, M4 + Y1, M5 + Y12, M, M, direction);
            canvas.clipPath(this.O);
        }
        if (this.J > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f3 = this.J;
            int i3 = floatingViewLocation[2];
            int i4 = cn.q.x;
            float z = rl4.z(1.0f, f3, i4 - i3, i3) / i4;
            this.O.reset();
            this.O.addRoundRect(0.0f, 0.0f, getWidth() * z, getHeight() * z, cn.M(6.0f), cn.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.O);
            canvas.scale(z, z);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        bad badVar;
        int i = this.w;
        bad[] badVarArr = this.e;
        bad badVar2 = badVarArr[i];
        if (i < badVarArr.length - 1) {
            badVar = badVarArr[i + 1];
        } else {
            badVar = null;
        }
        float measuredWidth = (badVar2.getMeasuredWidth() / 2) + badVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (badVar != null) {
            measuredWidth2 -= (((badVar.getMeasuredWidth() / 2) + badVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= badVarArr.length) {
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
            badVarArr[i2].setAlpha(f);
            badVarArr[i2].setScaleX(f2);
            badVarArr[i2].setScaleY(f2);
            badVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            badVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                badVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                badVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                badVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                badVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(cn.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = cn.M(80.0f) + i;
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
