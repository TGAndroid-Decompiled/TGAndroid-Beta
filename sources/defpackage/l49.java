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
public final class l49 extends FrameLayout {
    public static final t43 D0 = new t43(0.05d, 0.7d, 0.1d, 1.0d);
    public static final t43 E0 = new t43(0.3d, 0.0d, 0.1d, 1.0d);
    public final Paint A0;
    public final RectF B0;
    public final js6 C0;
    public final Paint H;
    public final Paint I;
    public final kq9 J;
    public final Drawable K;
    public final Drawable L;
    public final Drawable M;
    public final ze0 N;
    public final TextPaint O;
    public String P;
    public final TextPaint Q;
    public boolean R;
    public zjf S;
    public Runnable T;
    public StaticLayout U;
    public final float V;
    public float W;
    public final j49 a;
    public ValueAnimator a0;
    public CameraView b;
    public boolean b0;
    public Object c;
    public boolean c0;
    public final RectF d;
    public int d0;
    public final RectF e;
    public float e0;
    public final RectF f;
    public float f0;
    public float g0;
    public final RectF h;
    public boolean h0;
    public float i0;
    public final HandlerThread j0;
    public final Handler k0;
    public volatile boolean l0;
    public tg0 m0;
    public final RectF n;
    public fx6 n0;
    public Bitmap o0;
    public boolean p0;
    public PointF[] q0;
    public final RectF r;
    public float r0;
    public final RectF s;
    public Bitmap s0;
    public Bitmap t0;
    public final RectF u0;
    public final Paint v0;
    private final Path w;
    public BitmapShader w0;
    private final Path x;
    public final Paint x0;
    public final Paint y;
    public final Matrix y0;
    public Bitmap z0;

    public l49(Activity activity, RectF rectF, RectF rectF2, j49 j49Var) {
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
        this.H = paint;
        Paint paint2 = new Paint(1);
        this.I = paint2;
        this.J = new kq9();
        ze0 ze0Var = new ze0(true);
        this.N = ze0Var;
        TextPaint textPaint = new TextPaint(1);
        this.O = textPaint;
        this.Q = new TextPaint(1);
        this.S = new vb((byte) 8);
        this.d0 = -1;
        this.e0 = 1.0f;
        this.f0 = 1.0f;
        this.g0 = 1.0f;
        HandlerThread handlerThread = new HandlerThread("QrScan");
        this.j0 = handlerThread;
        this.u0 = new RectF();
        this.v0 = new Paint(2);
        this.x0 = new Paint(3);
        this.y0 = new Matrix();
        this.A0 = new Paint(2);
        this.B0 = new RectF();
        this.C0 = new js6(this, (byte) 16);
        this.a = j49Var;
        rectF3.set(rectF);
        rectF4.set(rectF2);
        setWillNotDraw(false);
        this.K = o(activity, 2131232334);
        this.L = o(activity, 2131232660);
        this.M = o(activity, 2131232661);
        ze0Var.a(-1);
        ze0Var.b(-1);
        textPaint.setColor(-1);
        dd8.n(textPaint, pm.M(22.0f));
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint.setColor(-1);
        paint.setStrokeWidth(pm.M(4.0f));
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
        paint2.setColor(-8697);
        paint2.setStrokeWidth(pm.M(6.0f));
        Activity X = pm.X(getContext());
        if (X != null) {
            view = X.getWindow().getDecorView();
        } else {
            view = this;
        }
        this.V = rz.t(view);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.k0 = handler;
        handler.post(new h49(this, (byte) 2));
        invalidate();
        a(1.0f, 390L, new h49(this, (byte) 3));
    }

    public static boolean c() {
        if (rz.q() && a3i.e(256)) {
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

    public static defpackage.k49 f(android.graphics.Bitmap r11, defpackage.tg0 r12, defpackage.fx6 r13, defpackage.zjf r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l49.f(android.graphics.Bitmap, tg0, fx6, zjf):k49");
    }

    public static boolean j(float f, float f2, RectF rectF) {
        if (f >= rectF.left - pm.M(8.0f) && f <= rectF.right + pm.M(8.0f) && f2 >= rectF.top - pm.M(8.0f) && f2 <= rectF.bottom + pm.M(8.0f)) {
            return true;
        }
        return false;
    }

    public static l49 k(mgf mgfVar, View view, zjf zjfVar, yjf yjfVar, Runnable runnable) {
        FrameLayout frameLayout;
        int[] iArr;
        int[] iArr2;
        fo5 parentLayout = mgfVar.getParentLayout();
        if (parentLayout != null) {
            frameLayout = parentLayout.getOverlayContainerView();
        } else {
            frameLayout = null;
        }
        if (frameLayout == null || mgfVar.getParentActivity() == null) {
            return null;
        }
        frameLayout.getLocationInWindow(new int[2]);
        view.getLocationInWindow(new int[2]);
        float width = (view.getWidth() / 2.0f) + (iArr2[0] - iArr[0]);
        float height = (view.getHeight() / 2.0f) + (iArr2[1] - iArr[1]);
        float min = Math.min(view.getWidth(), view.getHeight()) / 2.0f;
        l49 l49Var = new l49(mgfVar.getParentActivity(), new RectF(width - min, height - min, width + min, height + min), new RectF(), new oj3(yjfVar, runnable, false, (byte) 29));
        l49Var.setPlainButton(true);
        l49Var.setAccept(zjfVar);
        l49Var.setOnGallery(new pu8(mgfVar, l49Var, zjfVar, yjfVar, (byte) 7));
        frameLayout.addView(l49Var, g2i.c(-1.0f, -1));
        return l49Var;
    }

    public static String l(Bitmap bitmap, zjf zjfVar) {
        tg0 tg0Var;
        String str = null;
        try {
            Context context = a.b;
            ?? obj = new Object();
            obj.a = 256;
            tg0Var = new tg0(new bpg(context, (i5i) obj));
        } catch (Throwable th) {
            qe4.g(th, true);
            tg0Var = null;
        }
        try {
            k49 f = f(bitmap, tg0Var, new fx6((byte) 15), zjfVar);
            if (f != null) {
                str = (String) f.b;
            }
            return str;
        } finally {
            if (tg0Var != null) {
                tg0Var.d();
            }
        }
    }

    public static Drawable o(Activity activity, int i) {
        Drawable mutate = activity.getDrawable(i).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        return mutate;
    }

    public static void p(e eVar, int i, i49 i49Var) {
        if (eVar.isFinished) {
            return;
        }
        fo5 parentLayout = eVar.getParentLayout();
        if (parentLayout != null && ((parentLayout.getLastFragment() != eVar || ((ActionBarLayout) parentLayout).z()) && i < 40)) {
            pm.i3(new lw8(eVar, i, i49Var, (byte) 2), 50L);
        } else {
            i49Var.run();
        }
    }

    public final void a(float f, long j, Runnable runnable) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, f);
        ofFloat.addUpdateListener(new gv8(this, (byte) 7));
        ofFloat.addListener(new ux(this, runnable, (byte) 8));
        ofFloat.setDuration(Math.abs(f - this.W) * ((float) j));
        ofFloat.setInterpolator(new LinearInterpolator());
        this.a0 = ofFloat;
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
        float V1 = pm.V1(centerX - width, 0.0f, n);
        float V12 = pm.V1(centerY - height, 0.0f, n);
        float V13 = pm.V1(centerX + width, getWidth(), n);
        float V14 = pm.V1(centerY + height, getHeight(), n);
        RectF rectF3 = this.e;
        rectF3.set(V1, V12, V13, V14);
        float V15 = pm.V1(rectF2.height() / 2.0f, this.V, n());
        int save = canvas2.save();
        if (this.W < 1.0f) {
            this.w.rewind();
            this.w.addRoundRect(rectF3, V15, V15, Path.Direction.CW);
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
        if (this.W < 1.0f && width2 > 0 && height2 > 0) {
            float max = Math.max(rectF3.width() / width2, rectF3.height() / height2);
            canvas2.translate(rectF3.centerX(), rectF3.centerY());
            canvas2.scale(max, max);
            canvas2.translate((-width2) / 2.0f, (-height2) / 2.0f);
        }
        super.dispatchDraw(canvas);
        if (this.s0 != null) {
            Paint paint2 = this.v0;
            paint2.setAlpha((int) (Utilities.l((n() - 0.15f) / 0.45f) * 255.0f));
            canvas2.drawBitmap(this.s0, (Rect) null, this.u0, paint2);
        }
        float l3 = Utilities.l((n() - 0.15f) / 0.45f);
        if (l3 > 0.0f) {
            float M = pm.M(14.0f);
            paint.setColor(1073741824);
            paint.setAlpha((int) (64.0f * l3));
            int i2 = Build.VERSION.SDK_INT;
            RectF rectF4 = this.r;
            if (i2 >= 29) {
                RectF rectF5 = this.B0;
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
            float f11 = (1.0f - this.r0) * l3;
            int i3 = 1;
            if (f11 <= 0.004f) {
                f = 2.0f;
                f2 = 0.0f;
                f3 = 1.0f;
                rectF = rectF4;
            } else {
                float M2 = pm.M(28.0f);
                f2 = 0.0f;
                Paint paint3 = this.H;
                f3 = 1.0f;
                f = 2.0f;
                int ceil = ((int) Math.ceil(paint3.getStrokeWidth() / 2.0f)) + 1;
                if (this.z0 == null) {
                    rectF = rectF4;
                    int ceil2 = ((int) Math.ceil(M2)) + (ceil << 1);
                    this.z0 = Bitmap.createBitmap(ceil2, ceil2, Bitmap.Config.ARGB_8888);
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
                    new Canvas(this.z0).drawPath(path, paint4);
                    this.z0.prepareToDraw();
                } else {
                    rectF = rectF4;
                }
                Paint paint5 = this.A0;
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
                    canvas2.drawBitmap(this.z0, f16, f16, paint5);
                    canvas2.restore();
                }
            }
            if (this.U != null) {
                canvas2.save();
                canvas2.translate((getWidth() / f) - (this.U.getWidth() / f), (rectF.top - pm.M(36.0f)) - this.U.getHeight());
                this.O.setAlpha((int) (l3 * 255.0f));
                this.U.draw(canvas2);
                canvas2.restore();
            }
            float f17 = this.r0;
            if (this.q0 != null) {
                f7 = f3;
            } else {
                f7 = f2;
            }
            float b = b(f17, f7);
            this.r0 = b;
            PointF[] pointFArr = this.q0;
            if (pointFArr != null && pointFArr.length >= 3 && (cameraView = this.b) != null && b > f2) {
                TextureView textureView = cameraView.getTextureView();
                float left = textureView.getLeft() + this.b.getLeft();
                float top = textureView.getTop() + this.b.getTop();
                float right = textureView.getRight() + this.b.getLeft();
                int top2 = this.b.getTop();
                RectF rectF6 = this.s;
                rectF6.set(left, top, right, textureView.getBottom() + top2);
                int min = Math.min(4, this.q0.length);
                float f18 = f2;
                float f19 = f18;
                for (int i5 = 0; i5 < min; i5++) {
                    PointF pointF = this.q0[i5];
                    f18 += pointF.x;
                    f19 += pointF.y;
                }
                float f20 = min;
                float width3 = (rectF6.width() * (f18 / f20)) + rectF6.left;
                float height3 = (rectF6.height() * (f19 / f20)) + rectF6.top;
                this.x.rewind();
                int i6 = 0;
                while (i6 < min) {
                    PointF[] pointFArr2 = this.q0;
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
                float V16 = pm.V1(0.5f, 1.1f, this.r0);
                canvas2.scale(V16, V16, width3, height3);
                Paint paint6 = this.I;
                paint6.setAlpha((int) (this.r0 * 255.0f * l3));
                canvas2.drawPath(this.x, paint6);
                canvas2.restore();
            }
            float f21 = this.e0;
            float f22 = 0.88f;
            if (this.d0 == 0) {
                f8 = 0.88f;
            } else {
                f8 = f3;
            }
            this.e0 = b(f21, f8);
            float f23 = this.f0;
            if (this.d0 == 1) {
                f9 = 0.88f;
            } else {
                f9 = f3;
            }
            this.f0 = b(f23, f9);
            float f24 = this.g0;
            if (this.d0 != 2) {
                f22 = f3;
            }
            this.g0 = b(f24, f22);
            float f25 = this.i0;
            if (this.h0) {
                f10 = f3;
            } else {
                f10 = f2;
            }
            this.i0 = b(f25, f10);
            h(canvas2, this.f, this.e0, l3, null);
            h(canvas, this.h, this.f0, l3, this.L);
            if (this.T != null) {
                canvas2 = canvas;
                h(canvas2, this.n, this.g0, l3, this.M);
            } else {
                canvas2 = canvas;
            }
        } else {
            f = 2.0f;
            f2 = 0.0f;
            f3 = 1.0f;
        }
        canvas2.restoreToCount(save);
        if (l > f2 && !this.R) {
            Canvas canvas3 = canvas2;
            i(V15, l, canvas3, rectF3, false);
            String str = this.P;
            Drawable drawable = this.K;
            if (str != null) {
                float M3 = ((pm.M(10.0f) + pm.M(12.0f)) * f3) + rectF3.left;
                float M4 = ((int) (pm.M(20.0f) * f3)) / f;
                drawable.setBounds((int) (M3 - M4), (int) (rectF3.centerY() - M4), (int) (M3 + M4), (int) (rectF3.centerY() + M4));
                int i9 = (int) (l * 255.0f);
                drawable.setAlpha(i9);
                drawable.draw(canvas3);
                TextPaint textPaint = this.Q;
                textPaint.setTextSize(pm.M(14.0f) * f3);
                textPaint.setAlpha(i9);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                canvas3.drawText(this.P, ((pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f)) * f3) + rectF3.left, os2.B(fontMetrics.ascent, fontMetrics.descent, f, rectF3.centerY()), textPaint);
                return;
            }
            float M5 = ((int) (pm.M(22.0f) * f3)) / f;
            drawable.setBounds((int) (rectF3.centerX() - M5), (int) (rectF3.centerY() - M5), (int) (rectF3.centerX() + M5), (int) (rectF3.centerY() + M5));
            drawable.setAlpha((int) (l * 255.0f));
            drawable.draw(canvas3);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CameraSessionWrapper cameraSessionWrapper;
        String str;
        if (this.W >= 1.0f && !this.b0) {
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
                            this.d0 = -1;
                            invalidate();
                            return true;
                        }
                    } else if ((this.d0 == 0 && !j(x, y, rectF3)) || ((this.d0 == 1 && !j(x, y, rectF2)) || (this.d0 == 2 && !j(x, y, rectF)))) {
                        this.d0 = -1;
                        invalidate();
                        return true;
                    }
                } else {
                    int i2 = this.d0;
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
                            boolean z = this.h0;
                            this.h0 = !z;
                            if (!z) {
                                str = "torch";
                            } else {
                                str = "off";
                            }
                            cameraSessionWrapper.setCurrentFlashMode(str);
                            invalidate();
                        }
                    } else if (i2 == 2 && this.T != null) {
                        performHapticFeedback(3);
                        this.T.run();
                    } else {
                        CameraView cameraView2 = this.b;
                        if (cameraView2 != null) {
                            cameraView2.focusToPoint((int) x, (int) y);
                        }
                    }
                    this.d0 = -1;
                    invalidate();
                    return true;
                }
            } else {
                if (j(x, y, rectF3)) {
                    i = 0;
                } else if (j(x, y, rectF2)) {
                    i = 1;
                } else if (this.T != null && j(x, y, rectF)) {
                    i = 2;
                }
                this.d0 = i;
                invalidate();
            }
        }
        return true;
    }

    public final void e() {
        TextureView textureView;
        if (!this.b0 && !this.c0) {
            this.b0 = true;
            this.l0 = false;
            Matrix matrix = this.y0;
            RectF rectF = this.u0;
            CameraView cameraView = this.b;
            if (cameraView != null && cameraView.getAlpha() >= 0.5f && (textureView = cameraView.getTextureView()) != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
                try {
                    this.s0 = textureView.getBitmap(Math.max(1, textureView.getWidth() / 2), Math.max(1, textureView.getHeight() / 2));
                } catch (Throwable th) {
                    qe4.g(th, true);
                    this.s0 = null;
                }
                if (this.s0 != null) {
                    rectF.set(textureView.getLeft() + cameraView.getLeft(), textureView.getTop() + cameraView.getTop(), textureView.getRight() + cameraView.getLeft(), textureView.getBottom() + cameraView.getTop());
                    if (c()) {
                        Bitmap bitmap = this.s0;
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / 8), Math.max(1, this.s0.getHeight() / 8), true);
                        this.t0 = createScaledBitmap;
                        Utilities.stackBlurBitmap(createScaledBitmap, 6);
                        Bitmap bitmap2 = this.t0;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        this.w0 = new BitmapShader(bitmap2, tileMode, tileMode);
                        matrix.setScale(rectF.width() / this.t0.getWidth(), rectF.height() / this.t0.getHeight());
                        matrix.postTranslate(rectF.left, rectF.top);
                        this.w0.setLocalMatrix(matrix);
                        this.x0.setShader(this.w0);
                    }
                }
            }
            m();
            a(0.0f, 330L, new h49(this, (byte) 0));
        }
    }

    public final void g() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        this.l0 = false;
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        m();
        this.k0.removeCallbacksAndMessages(null);
        this.k0.post(new h49(this, (byte) 1));
    }

    public final void h(Canvas canvas, RectF rectF, float f, float f2, Drawable drawable) {
        canvas.save();
        canvas.scale(f, f, rectF.centerX(), rectF.centerY());
        float height = rectF.height() / 2.0f;
        i(height, f2, canvas, rectF, true);
        if (drawable == this.L && this.i0 > 0.0f) {
            Paint paint = this.y;
            paint.setColor(-1);
            paint.setAlpha((int) (this.i0 * 102.0f * f2));
            canvas.drawRoundRect(rectF, height, height, paint);
        }
        if (drawable != null) {
            float M = pm.M(28.0f) / 2.0f;
            drawable.setBounds((int) (rectF.centerX() - M), (int) (rectF.centerY() - M), (int) (rectF.centerX() + M), (int) (rectF.centerY() + M));
            drawable.setAlpha((int) (f2 * 255.0f));
            drawable.draw(canvas);
        } else {
            ze0 ze0Var = this.N;
            ze0Var.setAlpha((int) (f2 * 255.0f));
            canvas.save();
            float centerX = rectF.centerX() - (pm.M(24.0f) / 2.0f);
            loa.r(pm.M(24.0f), 2.0f, rectF.centerY(), centerX, canvas);
            ze0Var.draw(canvas);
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
        int l = (int) (Utilities.l(oqg.b[3] / 100.0f) * 255.0f);
        Paint paint = this.y;
        if (z) {
            if (this.b != null && canvas.isHardwareAccelerated() && c()) {
                if (this.c == null) {
                    this.c = this.b.getBlurRenderNode();
                    invalidate();
                }
                z2 = rz.p(this.c);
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
                rz.u(this.c, f2);
                rz.j(canvas, this.c);
                canvas.restore();
                paint.setColor((l << 24) | 16777215);
                paint.setAlpha((int) (l * f2));
                canvas.drawRect(rectF, paint);
                g49.b(canvas, rectF, f2);
                canvas.restore();
                this.J.a(f, f2, 0, canvas, rectF);
            }
        }
        if (z && this.t0 != null) {
            Paint paint2 = this.x0;
            paint2.setAlpha((int) (255.0f * f2));
            canvas.drawRoundRect(rectF, f, f, paint2);
            paint.setColor((l << 24) | 16777215);
            paint.setAlpha((int) (l * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            g49.c(canvas, rectF, f, f2);
        } else {
            int i2 = (l << 24) | 16777215;
            if (c()) {
                i = 687865856;
            } else {
                i = Integer.MIN_VALUE;
            }
            paint.setColor(en2.l(i2, i));
            paint.setAlpha((int) (Color.alpha(paint.getColor()) * f2));
            canvas.drawRoundRect(rectF, f, f, paint);
            g49.c(canvas, rectF, f, f2);
        }
        this.J.a(f, f2, 0, canvas, rectF);
    }

    public final void m() {
        CameraView cameraView = this.b;
        if (cameraView == null) {
            return;
        }
        this.b = null;
        this.c = null;
        CameraSessionWrapper cameraSession = cameraView.getCameraSession();
        if (this.h0 && cameraSession != null) {
            cameraSession.setCurrentFlashMode("off");
        }
        cameraView.animate().cancel();
        cameraView.destroy(true, null);
        removeView(cameraView);
    }

    public final float n() {
        if (this.b0) {
            return 1.0f - E0.getInterpolation(1.0f - this.W);
        }
        return D0.getInterpolation(Utilities.l(this.W));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        l49 l49Var = this;
        super.onLayout(z, i, i2, i3, i4);
        int i6 = i3 - i;
        float M = ((i4 - i2) / 2.0f) - pm.M(20.0f);
        float f2 = i6 / 2.0f;
        float min = (Math.min(i6, i5) * 0.66f) / 2.0f;
        float f3 = f2 - min;
        float f4 = M - min;
        float f5 = f2 + min;
        float f6 = M + min;
        RectF rectF = l49Var.r;
        rectF.set(f3, f4, f5, f6);
        float M2 = pm.M(56.0f);
        float M3 = rectF.bottom + pm.M(64.0f);
        if (l49Var.T != null) {
            f = (M2 / 2.0f) + pm.M(35.0f) + f2;
        } else {
            f = f2;
        }
        float f7 = M2 / 2.0f;
        float f8 = M2 + M3;
        l49Var.h.set(f - f7, M3, f + f7, f8);
        float M4 = (f2 - pm.M(35.0f)) - f7;
        l49Var.n.set(M4 - f7, M3, M4 + f7, f8);
        l49Var.U = new StaticLayout(rf6.M0(2131745390, null), l49Var.O, c50.d(72.0f, i6, 1), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        RectF rectF2 = l49Var.f;
        if (rectF2.isEmpty()) {
            String[] strArr = h59.K9;
            int i7 = pm.m;
            int i8 = 0;
            View view = l49Var;
            while (true) {
                int top = view.getTop() + i8;
                if (!(view.getParent() instanceof View)) {
                    float currentActionBarHeight = (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() / 2.0f) + Math.max(0, i7 - top);
                    rectF2.set(pm.M(9.0f), currentActionBarHeight - pm.M(20.0f), pm.M(49.0f), currentActionBarHeight + pm.M(20.0f));
                    return;
                }
                View view2 = (View) view.getParent();
                i8 = top - view2.getScrollY();
                view = view2;
            }
        }
    }

    public void setAccept(zjf zjfVar) {
        this.S = zjfVar;
    }

    public void setButtonLabel(String str) {
        this.P = str;
        Typeface o = pm.o();
        TextPaint textPaint = this.Q;
        textPaint.setTypeface(o);
        textPaint.setColor(-1);
        invalidate();
    }

    public void setOnGallery(Runnable runnable) {
        this.T = runnable;
        requestLayout();
        invalidate();
    }

    public void setPlainButton(boolean z) {
        this.R = z;
        invalidate();
    }
}
