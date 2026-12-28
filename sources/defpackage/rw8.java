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
public abstract class rw8 extends FrameLayout implements VoIPService.StateListener {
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
    public final qq T;
    public final qq U;
    public final wn7 V;
    public final wn7 W;
    public boolean a;
    public final GestureDetector a0;
    public final sx5 b;
    public ValueAnimator b0;
    public final pw8 c;
    public final oje d;
    public final tjf[] e;
    public final jjf f;
    public int h;
    public boolean n;
    public final a r;
    public float s;
    public int w;
    public int x;
    public int y;

    public rw8(Context context, float f, float f2) {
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
        this.T = new qq(80, 80);
        this.U = new qq(80, 80);
        this.V = new wn7(true, -10497967, -16730994, -5649306, -10833593);
        this.W = new wn7(true, -16735258, -14061833, -15151390, -12602625);
        this.M = f;
        this.N = f2;
        this.e = new tjf[3];
        hhf hhfVar = (hhf) this;
        this.a0 = new GestureDetector(context, new ow8(hhfVar));
        sx5 sx5Var = new sx5((byte) 18, context, hhfVar);
        this.b = sx5Var;
        sx5Var.setClickable(true);
        addView(sx5Var, nqh.c(-1.0f, -1));
        jjf jjfVar = new jjf(context, false, false);
        this.f = jjfVar;
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_FILL;
        ijf ijfVar = jjfVar.d;
        ijfVar.setScalingType(scalingType);
        jjfVar.e0 = (byte) 1;
        jjfVar.g0 = true;
        ijfVar.setAlpha(0.0f);
        ijfVar.setRotateTextureWithScreen(true);
        ijfVar.setUseCameraRotation(true);
        addView(jjfVar, nqh.c(-1.0f, -1));
        a aVar = new a(context, null);
        this.r = aVar;
        aVar.setBackButtonDrawable(new ff0(false));
        aVar.setBackgroundColor(0);
        cke.l(aVar, 1, aje.Qg, null);
        aVar.setOccupyStatusBar(true);
        aVar.setActionBarMenuOnItemClick(new uv8(hhfVar, (byte) 4));
        addView(aVar);
        pw8 pw8Var = new pw8(hhfVar, getContext());
        this.c = pw8Var;
        pw8Var.setMaxLines(1);
        pw8Var.setEllipsize(null);
        pw8Var.setMinWidth(nm.M(64.0f));
        pw8Var.setTag(-1);
        pw8Var.setTextSize(1, 14.0f);
        int i = aje.Wg;
        cke.X(pw8Var, i, null);
        pw8Var.setGravity(17);
        pw8Var.setTypeface(nm.o());
        pw8Var.getPaint().setTextAlign(Paint.Align.CENTER);
        pw8Var.setContentDescription(ki6.M0(2131742685, null));
        int M = nm.M(8.0f);
        int p = ro2.p(aje.v0(null, i, false), 76);
        pw8Var.setForeground(aje.h0(M, M, M, M, 0, p, p));
        pw8Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        pw8Var.setOnClickListener(new fr8(hhfVar, (byte) 9));
        addView(pw8Var, nqh.d(52, 52.0f, 81, 0.0f, 0.0f, 0.0f, 80.0f));
        oje ojeVar = new oje((byte) 12, context, hhfVar);
        this.d = ojeVar;
        ojeVar.setClipChildren(false);
        addView(ojeVar, nqh.e(-1, 64, 80));
        for (int i2 = 0; i2 < this.e.length; i2++) {
            if (i2 == 0) {
                M0 = ki6.M0(2131742704, null);
            } else if (i2 == 1) {
                M0 = ki6.M0(2131742850, null);
            } else {
                M0 = ki6.M0(2131742938, null);
            }
            this.e[i2] = new tjf(context, M0);
            this.e[i2].setContentDescription(M0);
            this.e[i2].setPadding(nm.M(16.0f), 0, nm.M(10.0f), 0);
            this.d.addView(this.e[i2], nqh.o(-2, -1));
            this.e[i2].setOnClickListener(new v0(hhfVar, i2, (byte) 20));
        }
        setWillNotDraw(false);
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            this.f.d.setMirror(sharedInstance.isFrontFaceCamera());
            this.f.d.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), new Object());
            sharedInstance.setLocalSink(this.f.d, false);
        }
        sx5 sx5Var2 = this.b;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackground(new wn7(false, -14602694, -13935795, -14395293, -14203560));
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232710);
        frameLayout.addView(imageView, nqh.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        textView.setText(ki6.M0(2131742668, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        frameLayout.addView(textView, nqh.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        frameLayout.setTag("screencast_stub");
        frameLayout.setVisibility(8);
        sx5Var2.addView(frameLayout);
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setTag("image_stab");
        imageView2.setImageResource(2131231501);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        sx5Var2.addView(imageView2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new iz1(hhfVar, f, f2, (byte) 7));
        ofFloat.addListener(new kw8(hhfVar, (byte) 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ja6(hhfVar, (byte) 28));
        h63 h63Var = h63.f;
        ofFloat.setInterpolator(h63Var);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ofFloat2.setInterpolator(h63Var);
        ofFloat2.setDuration(320L);
        ofFloat2.setStartDelay(32L);
        ofFloat2.start();
        this.d.setAlpha(0.0f);
        this.d.setScaleY(0.8f);
        this.d.setScaleX(0.8f);
        this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(120L).setDuration(250L).start();
        this.c.setTranslationY(nm.M(53.0f));
        this.c.setTranslationX((f - (nm.q.x / 2.0f)) + nm.M(8.0f) + nm.M(26.0f));
        this.c.animate().translationY(0.0f).translationX(0.0f).setDuration(320L).start();
        this.S = true;
        c(1, false);
    }

    public final void a(boolean z, boolean z2) {
        if (!this.a && this.H == 1.0f) {
            hhf hhfVar = (hhf) this;
            hhfVar.c0.w.W = false;
            hhfVar.c0.w.invalidate();
            this.a = true;
            b();
            lhf lhfVar = hhfVar.c0;
            lhfVar.r0 = null;
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            lhfVar.x0.setLockOnScreen(false);
            if (z2) {
                lhfVar.q0 = true;
                if (sharedInstance != null && !z) {
                    sharedInstance.requestVideoCall(false);
                    sharedInstance.setVideoState(false, 2);
                    sharedInstance.switchToSpeaker();
                }
                if (sharedInstance != null) {
                    lhfVar.m(lhfVar.f, sharedInstance, true);
                }
            } else if (sharedInstance != null) {
                sharedInstance.setVideoState(false, 0);
            }
            lhfVar.t0 = lhfVar.s0;
            lhfVar.y();
            if (hhfVar.c0.p0 && z2) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new mw8(this, (byte) 0));
                ofFloat.setInterpolator(h63.f);
                ofFloat.setStartDelay(60L);
                ofFloat.setDuration(350L);
                ofFloat.addListener(new nw8(this, (byte) 2));
                ofFloat.start();
                this.c.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.r.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
                this.d.animate().setStartDelay(60L).alpha(0.0f).setDuration(100L).start();
            } else if (z2) {
                animate().setStartDelay(60L).alpha(0.0f).setDuration(350L).setInterpolator(h63.f).setListener(new nw8(this, (byte) 0));
            } else {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat2.addUpdateListener(new mw8(this, (byte) 1));
                ofFloat2.addListener(new nw8(this, (byte) 1));
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat3.addUpdateListener(new mw8(this, (byte) 2));
                h63 h63Var = h63.f;
                ofFloat2.setInterpolator(h63Var);
                ofFloat2.setDuration(320L);
                ofFloat2.start();
                ofFloat3.setInterpolator(h63Var);
                ofFloat3.setDuration(320L);
                ofFloat3.start();
                this.d.setAlpha(1.0f);
                this.d.setScaleY(1.0f);
                this.d.setScaleX(1.0f);
                this.d.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                this.c.animate().translationY(nm.M(53.0f)).translationX((this.M - (nm.q.x / 2.0f)) + nm.M(8.0f) + nm.M(26.0f)).setDuration(192L).start();
                animate().alpha(0.0f).setDuration(80L).setStartDelay(240L).start();
            }
            invalidate();
        }
    }

    public final void b() {
        jjf jjfVar = this.f;
        if (this.n) {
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
            jjf jjfVar = this.f;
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
                        jjfVar.animate().alpha(1.0f).setDuration(250L).start();
                    }
                } else if (i == 0) {
                    this.b.findViewWithTag("screencast_stub").setVisibility(0);
                    b();
                    d(false, false);
                    jjfVar.animate().alpha(0.0f).setDuration(250L).start();
                } else {
                    b();
                    this.h = i;
                    this.n = false;
                    d(true, false);
                    jjfVar.animate().alpha(0.0f).setDuration(250L).start();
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
                ofFloat.addUpdateListener(new mw8(this, (byte) 3));
                this.b0.addListener(new qo(this, i, (byte) 6));
                this.b0.setInterpolator(h63.f);
                this.b0.setDuration(350L);
                this.b0.start();
                return;
            }
            this.x = i;
            this.w = i;
            this.s = 0.0f;
            e();
            jjfVar.setVisibility(0);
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
            Point point = nm.q;
            int i = point.x;
            int i2 = point.y + nm.m + nm.n;
            float M = nm.M(28.0f) - (nm.M(28.0f) * this.H);
            this.O.reset();
            Path path = this.O;
            float f = this.M;
            float f2 = this.N;
            Path.Direction direction = Path.Direction.CW;
            path.addCircle(f + nm.M(33.5f), f2 + nm.M(26.6f), nm.M(26.0f), direction);
            int M2 = nm.M(52.0f);
            int M3 = nm.M(52.0f);
            int Y1 = nm.Y1(this.H, M2, i);
            int Y12 = nm.Y1(this.H, M3, i2);
            float M4 = this.K - ((1.0f - this.H) * nm.M(20.0f));
            float M5 = this.L - ((1.0f - this.H) * nm.M(51.0f));
            this.O.addRoundRect(M4, M5, M4 + Y1, M5 + Y12, M, M, direction);
            canvas.clipPath(this.O);
        }
        if (this.J > 0.0f) {
            int[] floatingViewLocation = getFloatingViewLocation();
            float f3 = this.J;
            int i3 = floatingViewLocation[2];
            int i4 = nm.q.x;
            float z = rh4.z(1.0f, f3, i4 - i3, i3) / i4;
            this.O.reset();
            this.O.addRoundRect(0.0f, 0.0f, getWidth() * z, getHeight() * z, nm.M(6.0f), nm.M(6.0f), Path.Direction.CW);
            canvas.translate((int) (floatingViewLocation[0] * f3), (int) (floatingViewLocation[1] * f3));
            canvas.clipPath(this.O);
            canvas.scale(z, z);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        tjf tjfVar;
        int i = this.w;
        tjf[] tjfVarArr = this.e;
        tjf tjfVar2 = tjfVarArr[i];
        if (i < tjfVarArr.length - 1) {
            tjfVar = tjfVarArr[i + 1];
        } else {
            tjfVar = null;
        }
        float measuredWidth = (tjfVar2.getMeasuredWidth() / 2) + tjfVar2.getLeft();
        float measuredWidth2 = (getMeasuredWidth() / 2) - measuredWidth;
        if (tjfVar != null) {
            measuredWidth2 -= (((tjfVar.getMeasuredWidth() / 2) + tjfVar.getLeft()) - measuredWidth) * this.s;
        }
        int i2 = 0;
        while (true) {
            float f = 0.7f;
            if (i2 >= tjfVarArr.length) {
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
            tjfVarArr[i2].setAlpha(f);
            tjfVarArr[i2].setScaleX(f2);
            tjfVarArr[i2].setScaleY(f2);
            tjfVarArr[i2].setTranslationX(measuredWidth2);
            i2++;
        }
        this.c.invalidate();
        if (this.x == 0) {
            tjfVarArr[2].setAlpha(this.s * 0.7f);
        }
        if (this.x == 2) {
            float f5 = this.s;
            if (f5 > 0.0f) {
                tjfVarArr[0].setAlpha((1.0f - f5) * 0.7f);
            } else {
                tjfVarArr[0].setAlpha(0.0f);
            }
        }
        if (this.x == 1) {
            if (this.y == 0) {
                tjfVarArr[2].setAlpha(this.s * 0.7f);
            }
            if (this.y == 2) {
                tjfVarArr[0].setAlpha((1.0f - this.s) * 0.7f);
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
        measureChildWithMargins(this.d, 0, 0, View.MeasureSpec.makeMeasureSpec(nm.M(64.0f), 1073741824), 0);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBottomPadding(int i) {
        ((FrameLayout.LayoutParams) this.c.getLayoutParams()).bottomMargin = nm.M(80.0f) + i;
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
