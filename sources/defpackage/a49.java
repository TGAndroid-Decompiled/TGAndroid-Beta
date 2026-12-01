package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
public final class a49 extends FrameLayout {
    public static final q53 A0 = new q53(0.05d, 0.7d, 0.1d, 1.0d);
    public static final q53 B0 = new q53(0.3d, 0.0d, 0.1d, 1.0d);
    public final Paint E;
    public final Paint F;
    public final lr9 G;
    public final Drawable H;
    public final Drawable I;
    public final Drawable J;
    public final qd0 K;
    public final TextPaint L;
    public String M;
    public final TextPaint N;
    public boolean O;
    public thc P;
    public Runnable Q;
    public StaticLayout R;
    public final float S;
    public float T;
    public ValueAnimator U;
    public boolean V;
    public boolean W;
    public final z39 a;
    public int a0;
    public CameraView b;
    public float b0;
    public Object c;
    public float c0;
    public final RectF d;
    public float d0;
    public final RectF e;
    public boolean e0;
    public final RectF f;
    public float f0;
    public final HandlerThread g0;
    public final RectF h;
    public final Handler h0;
    public volatile boolean i0;
    public kf0 j0;
    public fo3 k0;
    public Bitmap l0;
    public boolean m0;
    public final RectF n;
    public PointF[] n0;
    public float o0;
    public Bitmap p0;
    public Bitmap q0;
    public final RectF r;
    public final RectF r0;
    public final RectF s;
    public final Paint s0;
    public BitmapShader t0;
    public final Paint u0;
    public final Matrix v0;
    private final Path w;
    public Bitmap w0;
    private final Path x;
    public final Paint x0;
    public final Paint y;
    public final RectF y0;
    public final g87 z0;

    public a49(Activity activity, RectF rectF, RectF rectF2, z39 z39Var) {
        super(activity);
        View view;
        RectF rectF3 = new RectF();
        this.d = rectF3;
        this.e = new RectF();
        RectF rectF4 = new RectF();
        this.f = rectF4;
        this.h = new RectF();
        this.n = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.w = new Path();
        this.x = new Path();
        this.y = new Paint(1);
        Paint paint = new Paint(1);
        this.E = paint;
        Paint paint2 = new Paint(1);
        this.F = paint2;
        this.G = new lr9();
        qd0 qd0Var = new qd0(true);
        this.K = qd0Var;
        TextPaint textPaint = new TextPaint(1);
        this.L = textPaint;
        this.N = new TextPaint(1);
        this.P = new rb((byte) 8);
        this.a0 = -1;
        this.b0 = 1.0f;
        this.c0 = 1.0f;
        this.d0 = 1.0f;
        HandlerThread handlerThread = new HandlerThread("QrScan");
        this.g0 = handlerThread;
        this.r0 = new RectF();
        this.s0 = new Paint(2);
        this.u0 = new Paint(3);
        this.v0 = new Matrix();
        this.x0 = new Paint(2);
        this.y0 = new RectF();
        this.z0 = new g87(this, (byte) 13);
        this.a = z39Var;
        rectF3.set(rectF);
        rectF4.set(rectF2);
        setWillNotDraw(false);
        this.H = o(activity, 2131232327);
        this.I = o(activity, 2131232648);
        this.J = o(activity, 2131232649);
        qd0Var.a(-1);
        qd0Var.b(-1);
        textPaint.setColor(-1);
        mm9.o(textPaint, gl.M(22.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setColor(-1);
        paint.setStrokeWidth(gl.M(4.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setColor(-8697);
        paint2.setStrokeWidth(gl.M(6.0f));
        Activity X = gl.X(getContext());
        if (X != null) {
            view = X.getWindow().getDecorView();
        } else {
            view = this;
        }
        this.S = hy.t(view);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.h0 = handler;
        handler.post(new x39(this, (byte) 2));
        invalidate();
        a(1.0f, 390L, new x39(this, (byte) 3));
    }

    public static boolean c() {
        if (hy.q() && mb6.e(256)) {
            return true;
        }
        return false;
    }

    public static boolean d(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0) {
                activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                return false;
            }
            return true;
        } else if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
            activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
            return false;
        } else {
            return true;
        }
    }

    public static defpackage.jl4 f(android.graphics.Bitmap r16, defpackage.kf0 r17, defpackage.fo3 r18, defpackage.thc r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a49.f(android.graphics.Bitmap, kf0, fo3, thc):jl4");
    }

    public static boolean j(float f, float f2, RectF rectF) {
        if (f >= rectF.left - gl.M(8.0f) && f <= rectF.right + gl.M(8.0f) && f2 >= rectF.top - gl.M(8.0f) && f2 <= rectF.bottom + gl.M(8.0f)) {
            return true;
        }
        return false;
    }

    public static a49 k(qec qecVar, View view, thc thcVar, shc shcVar, Runnable runnable) {
        FrameLayout frameLayout;
        int[] iArr;
        int[] iArr2;
        xn5 parentLayout = qecVar.getParentLayout();
        if (parentLayout != null) {
            frameLayout = parentLayout.getOverlayContainerView();
        } else {
            frameLayout = null;
        }
        if (frameLayout == null || qecVar.getParentActivity() == null) {
            return null;
        }
        frameLayout.getLocationInWindow(new int[2]);
        view.getLocationInWindow(new int[2]);
        float width = (view.getWidth() / 2.0f) + (iArr2[0] - iArr[0]);
        float height = (view.getHeight() / 2.0f) + (iArr2[1] - iArr[1]);
        float min = Math.min(view.getWidth(), view.getHeight()) / 2.0f;
        a49 a49Var = new a49(qecVar.getParentActivity(), new RectF(width - min, height - min, width + min, height + min), new RectF(), new ap4(shcVar, runnable, (byte) 20));
        a49Var.setPlainButton(true);
        a49Var.setAccept(thcVar);
        a49Var.setOnGallery(new du8(qecVar, a49Var, thcVar, shcVar, (byte) 6));
        frameLayout.addView(a49Var, uxe.c(-1.0f, -1));
        return a49Var;
    }

    public static String l(Bitmap bitmap, thc thcVar) {
        kf0 kf0Var;
        String str = null;
        try {
            Context context = a.b;
            ?? obj = new Object();
            obj.a = 256;
            kf0Var = new kf0(new uld(context, (i2f) obj));
        } catch (Throwable th) {
            ae4.g(th, true);
            kf0Var = null;
        }
        try {
            jl4 f = f(bitmap, kf0Var, new fo3((byte) 28), thcVar);
            if (f != null) {
                str = (String) f.b;
            }
            return str;
        } finally {
            if (kf0Var != null) {
                kf0Var.d();
            }
        }
    }

    public static Drawable o(Activity activity, int i) {
        Drawable mutate = activity.getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        return mutate;
    }

    public static void p(e eVar, int i, y39 y39Var) {
        if (eVar.isFinished) {
            return;
        }
        xn5 parentLayout = eVar.getParentLayout();
        if (parentLayout != null && ((parentLayout.getLastFragment() != eVar || ((ActionBarLayout) parentLayout).z()) && i < 40)) {
            gl.e3(new k95(eVar, i, y39Var, (byte) 29), 50L);
        } else {
            y39Var.run();
        }
    }

    public final void a(float f, long j, Runnable runnable) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T, f);
        ofFloat.addUpdateListener(new vs7(this, (byte) 27));
        ofFloat.addListener(new pw(this, runnable, (byte) 8));
        ofFloat.setDuration(Math.abs(f - this.T) * ((float) j));
        ofFloat.setInterpolator(new LinearInterpolator());
        this.U = ofFloat;
        ofFloat.start();
    }

    public final float b(float f, float f2) {
        if (Math.abs(f - f2) < 0.005f) {
            return f2;
        }
        invalidate();
        return ((f2 - f) * 0.3f) + f;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        RectF rectF;
        boolean z;
        boolean z2;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        CameraView cameraView;
        Canvas canvas2 = canvas;
        float n = n();
        RectF rectF2 = this.d;
        float width = rectF2.width() / 2.0f;
        float height = rectF2.height() / 2.0f;
        float centerX = rectF2.centerX();
        float centerY = rectF2.centerY();
        float S1 = gl.S1(centerX - width, 0.0f, n);
        float S12 = gl.S1(centerY - height, 0.0f, n);
        float S13 = gl.S1(centerX + width, getWidth(), n);
        float S14 = gl.S1(centerY + height, getHeight(), n);
        RectF rectF3 = this.e;
        rectF3.set(S1, S12, S13, S14);
        float S15 = gl.S1(rectF2.height() / 2.0f, this.S, n());
        int save = canvas2.save();
        if (this.T < 1.0f) {
            this.w.rewind();
            this.w.addRoundRect(rectF3, S15, S15, Path.Direction.CW);
            canvas2.clipPath(this.w);
        }
        float l = 1.0f - Utilities.l(n() / 0.35f);
        float l2 = Utilities.l(n() / 0.3f);
        int i = (l2 > 0.0f ? 1 : (l2 == 0.0f ? 0 : -1));
        Paint paint = this.y;
        if (i > 0) {
            paint.setColor(-16777216);
            paint.setAlpha((int) (l2 * 255.0f));
            canvas2.drawRect(rectF3, paint);
        }
        int width2 = getWidth();
        int height2 = getHeight();
        if (this.T < 1.0f && width2 > 0 && height2 > 0) {
            float max = Math.max(rectF3.width() / width2, rectF3.height() / height2);
            canvas2.translate(rectF3.centerX(), rectF3.centerY());
            canvas2.scale(max, max);
            canvas2.translate((-width2) / 2.0f, (-height2) / 2.0f);
        }
        super.dispatchDraw(canvas);
        if (this.p0 != null) {
            Paint paint2 = this.s0;
            paint2.setAlpha((int) (Utilities.l((n() - 0.15f) / 0.45f) * 255.0f));
            canvas2.drawBitmap(this.p0, (Rect) null, this.r0, paint2);
        }
        float l3 = Utilities.l((n() - 0.15f) / 0.45f);
        if (l3 > 0.0f) {
            float M = gl.M(14.0f);
            paint.setColor(1073741824);
            paint.setAlpha((int) (64.0f * l3));
            int i2 = Build.VERSION.SDK_INT;
            RectF rectF4 = this.r;
            if (i2 >= 29) {
                RectF rectF5 = this.y0;
                rectF5.set(0.0f, 0.0f, getWidth(), getHeight());
                canvas2.drawDoubleRoundRect(rectF5, 0.0f, 0.0f, rectF4, M, M, paint);
            } else {
                this.x.rewind();
                this.x.setFillType(Path.FillType.EVEN_ODD);
                Path.Direction direction = Path.Direction.CW;
                this.x.addRect(0.0f, 0.0f, getWidth(), getHeight(), direction);
                this.x.addRoundRect(rectF4, M, M, direction);
                canvas2.drawPath(this.x, paint);
                this.x.setFillType(Path.FillType.WINDING);
            }
            float f11 = (1.0f - this.o0) * l3;
            int i3 = 1;
            if (f11 <= 0.004f) {
                f = 2.0f;
                f2 = 0.0f;
                f3 = 1.0f;
                rectF = rectF4;
            } else {
                float M2 = gl.M(28.0f);
                f2 = 0.0f;
                Paint paint3 = this.E;
                f3 = 1.0f;
                f = 2.0f;
                int ceil = ((int) Math.ceil(paint3.getStrokeWidth() / 2.0f)) + 1;
                if (this.w0 == null) {
                    rectF = rectF4;
                    int ceil2 = ((int) Math.ceil(M2)) + (ceil << 1);
                    this.w0 = Bitmap.createBitmap(ceil2, ceil2, Bitmap.Config.ARGB_8888);
                    Path path = new Path();
                    float f12 = ceil;
                    float f13 = M2 + f12;
                    path.moveTo(f12, f13);
                    float f14 = M + f12;
                    path.lineTo(f12, f14);
                    path.quadTo(f12, f12, f14, f12);
                    path.lineTo(f13, f12);
                    Paint paint4 = new Paint(paint3);
                    paint4.setAlpha(255);
                    new Canvas(this.w0).drawPath(path, paint4);
                    this.w0.prepareToDraw();
                } else {
                    rectF = rectF4;
                }
                Paint paint5 = this.x0;
                paint5.setAlpha((int) (f11 * 255.0f));
                for (int i4 = 0; i4 < 4; i4++) {
                    if (i4 != 1 && i4 != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (i4 >= 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    canvas2.save();
                    if (z) {
                        f4 = rectF.right;
                    } else {
                        f4 = rectF.left;
                    }
                    if (z2) {
                        f5 = rectF.bottom;
                    } else {
                        f5 = rectF.top;
                    }
                    canvas2.translate(f4, f5);
                    float f15 = -1.0f;
                    if (z) {
                        f6 = -1.0f;
                    } else {
                        f6 = 1.0f;
                    }
                    if (!z2) {
                        f15 = 1.0f;
                    }
                    canvas2.scale(f6, f15);
                    float f16 = -ceil;
                    canvas2.drawBitmap(this.w0, f16, f16, paint5);
                    canvas2.restore();
                }
            }
            if (this.R != null) {
                canvas2.save();
                canvas2.translate((getWidth() / f) - (this.R.getWidth() / f), (rectF.top - gl.M(36.0f)) - this.R.getHeight());
                this.L.setAlpha((int) (l3 * 255.0f));
                this.R.draw(canvas2);
                canvas2.restore();
            }
            float f17 = this.o0;
            if (this.n0 != null) {
                f7 = f3;
            } else {
                f7 = f2;
            }
            float b = b(f17, f7);
            this.o0 = b;
            PointF[] pointFArr = this.n0;
            if (pointFArr != null && pointFArr.length >= 3 && (cameraView = this.b) != null && b > f2) {
                TextureView textureView = cameraView.getTextureView();
                float left = textureView.getLeft() + this.b.getLeft();
                float top = textureView.getTop() + this.b.getTop();
                float right = textureView.getRight() + this.b.getLeft();
                int top2 = this.b.getTop();
                RectF rectF6 = this.s;
                rectF6.set(left, top, right, textureView.getBottom() + top2);
                int min = Math.min(4, this.n0.length);
                float f18 = f2;
                float f19 = f18;
                for (int i5 = 0; i5 < min; i5++) {
                    PointF pointF = this.n0[i5];
                    f18 += pointF.x;
                    f19 += pointF.y;
                }
                float f20 = min;
                float width3 = (rectF6.width() * (f18 / f20)) + rectF6.left;
                float height3 = (rectF6.height() * (f19 / f20)) + rectF6.top;
                this.x.rewind();
                int i6 = 0;
                while (i6 < min) {
                    PointF[] pointFArr2 = this.n0;
                    PointF pointF2 = pointFArr2[((i6 + min) - i3) % min];
                    PointF pointF3 = pointFArr2[i6];
                    int i7 = i6 + 1;
                    PointF pointF4 = pointFArr2[i7 % min];
                    float width4 = (rectF6.width() * pointF3.x) + rectF6.left;
                    float height4 = (rectF6.height() * pointF3.y) + rectF6.top;
                    int i8 = min;
                    float width5 = (rectF6.width() * pointF2.x) + rectF6.left;
                    float height5 = (rectF6.height() * pointF2.y) + rectF6.top;
                    float width6 = (rectF6.width() * pointF4.x) + rectF6.left;
                    float height6 = (rectF6.height() * pointF4.y) + rectF6.top;
                    this.x.moveTo(of4.A(width5, width4, 0.18f, width4), of4.A(height5, height4, 0.18f, height4));
                    this.x.lineTo(width4, height4);
                    this.x.lineTo(of4.A(width6, width4, 0.18f, width4), of4.A(height6, height4, 0.18f, height4));
                    min = i8;
                    i6 = i7;
                    rectF6 = rectF6;
                    i3 = 1;
                }
                canvas2.save();
                float S16 = gl.S1(0.5f, 1.1f, this.o0);
                canvas2.scale(S16, S16, width3, height3);
                Paint paint6 = this.F;
                paint6.setAlpha((int) (this.o0 * 255.0f * l3));
                canvas2.drawPath(this.x, paint6);
                canvas2.restore();
            }
            float f21 = this.b0;
            float f22 = 0.88f;
            if (this.a0 == 0) {
                f8 = 0.88f;
            } else {
                f8 = f3;
            }
            this.b0 = b(f21, f8);
            float f23 = this.c0;
            if (this.a0 == 1) {
                f9 = 0.88f;
            } else {
                f9 = f3;
            }
            this.c0 = b(f23, f9);
            float f24 = this.d0;
            if (this.a0 != 2) {
                f22 = f3;
            }
            this.d0 = b(f24, f22);
            float f25 = this.f0;
            if (this.e0) {
                f10 = f3;
            } else {
                f10 = f2;
            }
            this.f0 = b(f25, f10);
            h(canvas2, this.f, this.b0, l3, null);
            h(canvas, this.h, this.c0, l3, this.I);
            if (this.Q != null) {
                canvas2 = canvas;
                h(canvas2, this.n, this.d0, l3, this.J);
            } else {
                canvas2 = canvas;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        canvas2.restoreToCount(save);
        if (l > f2 && !this.O) {
            Canvas canvas3 = canvas2;
            i(S15, l, canvas3, rectF3, false);
            String str = this.M;
            Drawable drawable = this.H;
            if (str != null) {
                float M3 = ((gl.M(10.0f) + gl.M(12.0f)) * f3) + rectF3.left;
                float M4 = ((int) (gl.M(20.0f) * f3)) / f;
                drawable.setBounds((int) (M3 - M4), (int) (rectF3.centerY() - M4), (int) (M3 + M4), (int) (rectF3.centerY() + M4));
                int i9 = (int) (l * 255.0f);
                drawable.setAlpha(i9);
                drawable.draw(canvas3);
                TextPaint textPaint = this.N;
                textPaint.setTextSize(gl.M(14.0f) * f3);
                textPaint.setAlpha(i9);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                canvas3.drawText(this.M, ((gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f)) * f3) + rectF3.left, et2.B(fontMetrics.ascent, fontMetrics.descent, f, rectF3.centerY()), textPaint);
                return;
            }
            float M5 = ((int) (gl.M(22.0f) * f3)) / f;
            drawable.setBounds((int) (rectF3.centerX() - M5), (int) (rectF3.centerY() - M5), (int) (rectF3.centerX() + M5), (int) (rectF3.centerY() + M5));
            drawable.setAlpha((int) (l * 255.0f));
            drawable.draw(canvas3);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CameraSessionWrapper cameraSessionWrapper;
        String str;
        if (this.T >= 1.0f && !this.V) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            RectF rectF = this.n;
            RectF rectF2 = this.h;
            RectF rectF3 = this.f;
            int i = -1;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.a0 = -1;
                            invalidate();
                            return true;
                        }
                    } else if ((this.a0 == 0 && !j(x, y, rectF3)) || ((this.a0 == 1 && !j(x, y, rectF2)) || (this.a0 == 2 && !j(x, y, rectF)))) {
                        this.a0 = -1;
                        invalidate();
                        return true;
                    }
                } else {
                    int i2 = this.a0;
                    if (i2 == 0) {
                        performHapticFeedback(3);
                        e();
                    } else if (i2 == 1) {
                        performHapticFeedback(3);
                        CameraView cameraView = this.b;
                        if (cameraView != null) {
                            cameraSessionWrapper = cameraView.getCameraSession();
                        } else {
                            cameraSessionWrapper = null;
                        }
                        if (cameraSessionWrapper != null) {
                            boolean z = this.e0;
                            this.e0 = !z;
                            if (!z) {
                                str = "torch";
                            } else {
                                str = "off";
                            }
                            cameraSessionWrapper.setCurrentFlashMode(str);
                            invalidate();
                        }
                    } else if (i2 == 2 && this.Q != null) {
                        performHapticFeedback(3);
                        this.Q.run();
                    } else {
                        CameraView cameraView2 = this.b;
                        if (cameraView2 != null) {
                            cameraView2.focusToPoint((int) x, (int) y);
                        }
                    }
                    this.a0 = -1;
                    invalidate();
                    return true;
                }
            } else {
                if (j(x, y, rectF3)) {
                    i = 0;
                } else if (j(x, y, rectF2)) {
                    i = 1;
                } else if (this.Q != null && j(x, y, rectF)) {
                    i = 2;
                }
                this.a0 = i;
                invalidate();
            }
        }
        return true;
    }

    public final void e() {
        TextureView textureView;
        if (!this.V && !this.W) {
            this.V = true;
            this.i0 = false;
            Matrix matrix = this.v0;
            RectF rectF = this.r0;
            CameraView cameraView = this.b;
            if (cameraView != null && cameraView.getAlpha() >= 0.5f && (textureView = cameraView.getTextureView()) != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                try {
                    this.p0 = textureView.getBitmap(Math.max(1, textureView.getWidth() / 2), Math.max(1, textureView.getHeight() / 2));
                } catch (Throwable th) {
                    ae4.g(th, true);
                    this.p0 = null;
                }
                if (this.p0 != null) {
                    rectF.set(textureView.getLeft() + cameraView.getLeft(), textureView.getTop() + cameraView.getTop(), textureView.getRight() + cameraView.getLeft(), textureView.getBottom() + cameraView.getTop());
                    if (c()) {
                        Bitmap bitmap = this.p0;
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / 8), Math.max(1, this.p0.getHeight() / 8), true);
                        this.q0 = createScaledBitmap;
                        Utilities.stackBlurBitmap(createScaledBitmap, 6);
                        Bitmap bitmap2 = this.q0;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        this.t0 = new BitmapShader(bitmap2, tileMode, tileMode);
                        matrix.setScale(rectF.width() / this.q0.getWidth(), rectF.height() / this.q0.getHeight());
                        matrix.postTranslate(rectF.left, rectF.top);
                        this.t0.setLocalMatrix(matrix);
                        this.u0.setShader(this.t0);
                    }
                }
            }
            m();
            a(0.0f, 330L, new x39(this, (byte) 0));
        }
    }

    public final void g() {
        if (this.W) {
            return;
        }
        this.W = true;
        this.i0 = false;
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U = null;
        }
        m();
        this.h0.removeCallbacksAndMessages(null);
        this.h0.post(new x39(this, (byte) 1));
    }

    public final void h(Canvas canvas, RectF rectF, float f, float f2, Drawable drawable) {
        canvas.save();
        canvas.scale(f, f, rectF.centerX(), rectF.centerY());
        float height = rectF.height() / 2.0f;
        i(height, f2, canvas, rectF, true);
        if (drawable == this.I && this.f0 > 0.0f) {
            Paint paint = this.y;
            paint.setColor(-1);
            paint.setAlpha((int) (this.f0 * 102.0f * f2));
            canvas.drawRoundRect(rectF, height, height, paint);
        }
        if (drawable != null) {
            float M = gl.M(28.0f) / 2.0f;
            drawable.setBounds((int) (rectF.centerX() - M), (int) (rectF.centerY() - M), (int) (rectF.centerX() + M), (int) (rectF.centerY() + M));
            drawable.setAlpha((int) (f2 * 255.0f));
            drawable.draw(canvas);
        } else {
            qd0 qd0Var = this.K;
            qd0Var.setAlpha((int) (f2 * 255.0f));
            canvas.save();
            float centerX = rectF.centerX() - (gl.M(24.0f) / 2.0f);
            mm9.m(gl.M(24.0f), 2.0f, rectF.centerY(), centerX, canvas);
            qd0Var.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void i(float f, float f2, Canvas canvas, RectF rectF, boolean z) {
        int i;
        boolean z2;
        if (f2 <= 0.0f) {
            return;
        }
        int l = (int) (Utilities.l(dnd.b[3] / 100.0f) * 255.0f);
        Paint paint = this.y;
        if (z) {
            if (this.b != null && canvas.isHardwareAccelerated() && c()) {
                if (this.c == null) {
                    this.c = this.b.getBlurRenderNode();
                    invalidate();
                }
                z2 = hy.p(this.c);
            } else {
                z2 = false;
            }
            if (z2) {
                this.x.rewind();
                this.x.addRoundRect(rectF, f, f, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.x);
                canvas.save();
                canvas.translate(this.b.getLeft(), this.b.getTop());
                hy.u(this.c, f2);
                hy.j(canvas, this.c);
                canvas.restore();
                paint.setColor((l << 24) | 16777215);
                paint.setAlpha((int) (l * f2));
                canvas.drawRect(rectF, paint);
                w39.b(canvas, rectF, f2);
                canvas.restore();
                this.G.a(f, f2, 0, canvas, rectF);
            }
        }
        if (z && this.q0 != null) {
            Paint paint2 = this.u0;
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f, f, paint2);
            paint.setColor((l << 24) | 16777215);
            paint.setAlpha((int) (l * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w39.c(canvas, rectF, f, f2);
        } else {
            int i2 = (l << 24) | 16777215;
            if (c()) {
                i = 687865856;
            } else {
                i = Integer.MIN_VALUE;
            }
            paint.setColor(yn2.k(i2, i));
            paint.setAlpha((int) (Color.alpha(paint.getColor()) * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            w39.c(canvas, rectF, f, f2);
        }
        this.G.a(f, f2, 0, canvas, rectF);
    }

    public final void m() {
        CameraView cameraView = this.b;
        if (cameraView == null) {
            return;
        }
        this.b = null;
        this.c = null;
        CameraSessionWrapper cameraSession = cameraView.getCameraSession();
        if (this.e0 && cameraSession != null) {
            cameraSession.setCurrentFlashMode("off");
        }
        cameraView.animate().cancel();
        cameraView.destroy(true, null);
        removeView(cameraView);
    }

    public final float n() {
        if (this.V) {
            return 1.0f - B0.getInterpolation(1.0f - this.T);
        }
        return A0.getInterpolation(Utilities.l(this.T));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        a49 a49Var = this;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        float M = ((i4 - i2) / 2.0f) - gl.M(20.0f);
        float f2 = i6 / 2.0f;
        float min = (Math.min(i6, i5) * 0.66f) / 2.0f;
        float f3 = f2 - min;
        float f4 = M - min;
        float f5 = f2 + min;
        float f6 = M + min;
        RectF rectF = a49Var.r;
        rectF.set(f3, f4, f5, f6);
        float M2 = gl.M(56.0f);
        float M3 = rectF.bottom + gl.M(64.0f);
        if (a49Var.Q != null) {
            f = (M2 / 2.0f) + gl.M(35.0f) + f2;
        } else {
            f = f2;
        }
        float f7 = M2 / 2.0f;
        float f8 = M2 + M3;
        a49Var.h.set(f - f7, M3, f + f7, f8);
        float M4 = (f2 - gl.M(35.0f)) - f7;
        a49Var.n.set(M4 - f7, M3, M4 + f7, f8);
        a49Var.R = new StaticLayout(ve6.M0(2131745581, null), a49Var.L, m00.d(72.0f, i6, 1), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        RectF rectF2 = a49Var.f;
        if (rectF2.isEmpty()) {
            String[] strArr = x49.C9;
            int i7 = gl.m;
            int i8 = 0;
            View view = a49Var;
            while (true) {
                int top = view.getTop() + i8;
                if (!(view.getParent() instanceof View)) {
                    float currentActionBarHeight = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + Math.max(0, i7 - top);
                    rectF2.set(gl.M(9.0f), currentActionBarHeight - gl.M(20.0f), gl.M(49.0f), currentActionBarHeight + gl.M(20.0f));
                    return;
                }
                View view2 = (View) view.getParent();
                i8 = top - view2.getScrollY();
                view = view2;
            }
        }
    }

    public void setAccept(thc thcVar) {
        this.P = thcVar;
    }

    public void setButtonLabel(String str) {
        this.M = str;
        Typeface o = gl.o();
        TextPaint textPaint = this.N;
        textPaint.setTypeface(o);
        textPaint.setColor(-1);
        invalidate();
    }

    public void setOnGallery(Runnable runnable) {
        this.Q = runnable;
        requestLayout();
        invalidate();
    }

    public void setPlainButton(boolean z) {
        this.O = z;
        invalidate();
    }
}
