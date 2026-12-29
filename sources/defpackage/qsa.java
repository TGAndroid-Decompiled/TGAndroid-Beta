package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.CheckBoxBase;
public class qsa extends FrameLayout implements sd5 {
    public static long I0;
    public static boolean J0;
    public boolean A0;
    public boolean B0;
    public final RectF C0;
    private Path D0;
    public ValueAnimator E0;
    public float F0;
    public boolean G0;
    public float H;
    public final sn H0;
    public final RectF I;
    public boolean J;
    public boolean K;
    public StaticLayout L;
    public String M;
    public boolean N;
    public int O;
    public Bitmap P;
    public Paint Q;
    public boolean R;
    public final sn S;
    public final uo T;
    public mie U;
    public CheckBoxBase V;
    public final us2 W;
    public int a;
    public boolean a0;
    public final ImageReceiver b;
    public float b0;
    public final ImageReceiver c;
    public boolean c0;
    public final ImageReceiver d;
    public boolean d0;
    public uma e;
    public boolean e0;
    public final int f;
    public GradientDrawable f0;
    public boolean g0;
    public boolean h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    private Path k0;
    public kza l0;
    public float m0;
    public dc7 n;
    public float n0;
    public float o0;
    public float p0;
    public jza q0;
    public int r;
    private final Path r0;
    public lp4 s;
    public mie s0;
    public mie t0;
    public mie u0;
    public int v0;
    public float w;
    public final Paint w0;
    public boolean x;
    public final Paint x0;
    public float y;
    public final sn y0;
    public qc1 z0;

    public qsa(Context context, us2 us2Var, int i) {
        super(context);
        this.a = 0;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.b = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.c = imageReceiver2;
        ImageReceiver imageReceiver3 = new ImageReceiver(null);
        this.d = imageReceiver3;
        this.w = 1.0f;
        this.y = 1.0f;
        this.H = 1.0f;
        this.I = new RectF();
        this.N = true;
        i63 i63Var = i63.h;
        this.S = new sn(this, 0L, 350L, i63Var);
        uo uoVar = new uo(false, true, true);
        this.T = uoVar;
        this.k0 = new Path();
        this.r0 = new Path();
        this.v0 = 0;
        this.w0 = new Paint(1);
        this.x0 = new Paint(1);
        this.y0 = new sn(this, 0L, 200L, i63Var);
        this.C0 = new RectF();
        this.H0 = new sn(this, 0L, 320L, i63Var);
        this.W = us2Var;
        this.f = i;
        j(false, false);
        imageReceiver2.n0(this);
        imageReceiver.n0(this);
        imageReceiver3.n0(this);
        imageReceiver2.k1 = new w6a(this, (byte) 9);
        uoVar.setCallback(this);
        uoVar.w(nm.M(12.0f));
        uoVar.u(-1);
        uoVar.x(nm.o());
        uoVar.N = nm.q.x;
        setWillNotDraw(false);
    }

    private float getPadding() {
        float f;
        if (this.x) {
            return 0.0f;
        }
        if (this.r == 9) {
            f = 1.0f;
        } else {
            f = 2.0f;
        }
        return nm.O(f);
    }

    private void setPrivacyType(int i) {
        int i2;
        if (this.O == i) {
            return;
        }
        this.O = i;
        this.P = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 100) {
                        i2 = 0;
                    } else {
                        i2 = 2131232311;
                    }
                } else {
                    i2 = 2131232175;
                }
            } else {
                i2 = 2131232177;
            }
        } else {
            i2 = 2131232401;
        }
        if (i2 != 0) {
            Context context = getContext();
            HashMap hashMap = (HashMap) this.W.a;
            Bitmap bitmap = (Bitmap) hashMap.get(Integer.valueOf(i2));
            if (bitmap == null) {
                Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), i2);
                int width = decodeResource.getWidth();
                int height = decodeResource.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                Canvas canvas = new Canvas(createBitmap);
                Paint paint = new Paint(3);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                paint.setColorFilter(new PorterDuffColorFilter(-10461088, mode));
                canvas.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                Utilities.stackBlurBitmap(createBitmap, nm.M(1.0f));
                Bitmap createBitmap2 = Bitmap.createBitmap(decodeResource.getWidth(), decodeResource.getHeight(), config);
                Canvas canvas2 = new Canvas(createBitmap2);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                canvas2.drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                paint.setColorFilter(new PorterDuffColorFilter(-1, mode));
                canvas2.drawBitmap(decodeResource, 0.0f, 0.0f, paint);
                createBitmap.recycle();
                decodeResource.recycle();
                hashMap.put(Integer.valueOf(i2), createBitmap2);
                bitmap = createBitmap2;
            }
            this.P = bitmap;
        }
        invalidate();
    }

    @Override
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.y != f || this.H != f2) {
                this.y = f;
                this.H = f2;
                invalidate();
            }
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        Path path = this.D0;
        if (path == null) {
            path = new Path();
            this.D0 = path;
        }
        path.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, f, f2);
        float M = nm.M(12.0f) * f3;
        this.D0.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.D0.close();
        canvas.clipPath(this.D0);
        canvas.scale(f / getWidth(), f2 / getHeight());
        boolean B = this.b.B();
        if (!B || f3 < 1.0f) {
            float f4 = 1.0f - f3;
            e(f4, 1.0f, f4, canvas, false);
        }
        if (B && f3 > 0.0f) {
            e(1.0f - f3, f3, 0.0f, canvas, true);
        }
        canvas.restore();
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        float f2;
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.h && this.U != null) {
                float M = nm.M(5.33f);
                mie mieVar = this.U;
                mieVar.p = (int) (rectF.width() - (2.0f * M));
                mieVar.t = nm.M(14.0f);
                mieVar.a.setShadowLayer(nm.M(1.0f), 0.0f, nm.M(0.66f), yle.q1(0.4f * f, -16777216));
                float f3 = rectF.left + M;
                float f4 = rectF.top;
                if (this.r <= 2) {
                    f2 = 15.0f;
                } else {
                    f2 = 11.33f;
                }
                mieVar.c(f3, f4 + nm.M(f2), 1.0f, yle.q1(f, -1), canvas);
            }
        }
    }

    public final void d(Canvas canvas, RectF rectF, float f) {
        int i;
        int i2;
        int i3;
        int M;
        String str;
        float f2 = f;
        if (this.J) {
            ImageReceiver imageReceiver = this.c;
            if (imageReceiver == null || imageReceiver.U0) {
                float M2 = (nm.M(20.0f) * this.F0) + rectF.width();
                float width = rectF.width() / M2;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(width, width, 0.0f, rectF.height());
                canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                int i4 = this.r;
                us2 us2Var = this.W;
                if (i4 != 9 && this.L == null && (str = this.M) != null) {
                    this.L = new StaticLayout(this.M, (TextPaint) us2Var.b, (int) Math.ceil(((TextPaint) us2Var.b).measureText(str)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else if ((i4 >= 9 || this.M == null) && this.L != null) {
                    this.L = null;
                }
                boolean q = q(M2);
                int M3 = nm.M(8.0f);
                StaticLayout staticLayout = this.L;
                int i5 = 0;
                if (staticLayout != null) {
                    i = staticLayout.getWidth();
                } else {
                    i = 0;
                }
                int i6 = M3 + i;
                if (this.N) {
                    i2 = nm.M(10.0f);
                } else {
                    i2 = 0;
                }
                int i7 = i6 + i2;
                float M4 = nm.M(5.0f);
                float height = ((rectF.height() + nm.M(1.0f)) - nm.M(17.0f)) - nm.M(4.0f);
                if (q) {
                    i3 = nm.M(22.0f);
                } else {
                    i3 = 0;
                }
                canvas.translate(M4, height - i3);
                RectF rectF2 = nm.P;
                rectF2.set(0.0f, 0.0f, i7, nm.M(17.0f));
                int alpha = yle.c2.getAlpha();
                yle.c2.setAlpha((int) (alpha * f2));
                canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), yle.c2);
                yle.c2.setAlpha(alpha);
                if (this.N) {
                    canvas.save();
                    if (this.L == null) {
                        M = nm.M(5.0f);
                    } else {
                        M = nm.M(4.0f);
                    }
                    float f3 = M;
                    int M5 = nm.M(17.0f);
                    Drawable drawable = (Drawable) us2Var.d;
                    canvas.translate(f3, (M5 - ((Drawable) us2Var.d).getIntrinsicHeight()) / 2.0f);
                    drawable.setAlpha((int) (this.w * 255.0f * f2));
                    drawable.draw(canvas);
                    canvas.restore();
                }
                if (this.L != null) {
                    if (this.N) {
                        i5 = 10;
                    }
                    canvas.translate(nm.M(i5 + 4), (nm.M(17.0f) - this.L.getHeight()) / 2.0f);
                    TextPaint textPaint = (TextPaint) us2Var.b;
                    int alpha2 = ((TextPaint) us2Var.b).getAlpha();
                    textPaint.setAlpha((int) (alpha2 * f2));
                    this.L.draw(canvas);
                    textPaint.setAlpha(alpha2);
                }
                canvas.restore();
            }
        }
    }

    public final void e(float r29, float r30, float r31, android.graphics.Canvas r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.e(float, float, float, android.graphics.Canvas, boolean):void");
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap;
        if (this.h0 && (bitmap = this.P) != null && !bitmap.isRecycled()) {
            int M = nm.M((rectF.width() / ((nm.M(20.0f) * this.F0) + rectF.width())) * 17.33f);
            canvas.save();
            float f2 = M;
            canvas.translate((rectF.right - f2) - nm.M(5.66f), rectF.top + nm.M(5.66f));
            Paint paint = this.Q;
            if (paint == null) {
                paint = new Paint(3);
                this.Q = paint;
            }
            paint.setAlpha((int) (f * 255.0f));
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, 0.0f, f2, f2);
            canvas.drawBitmap(this.P, (Rect) null, rectF2, this.Q);
            canvas.restore();
        }
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float width;
        float width2;
        us2 us2Var;
        if (this.h0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.U0) && this.r < 5) {
                float M = (nm.M(20.0f) * this.F0) + rectF.width();
                float width3 = rectF.width() / M;
                boolean q = q(M);
                float e = this.S.e(this.R);
                float f2 = f * e;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                if (e > 0.0f) {
                    canvas.save();
                    canvas.translate(rectF.left, rectF.top);
                    if (q) {
                        width = 0.0f;
                    } else {
                        width = rectF.width();
                    }
                    canvas.scale(width3, width3, width, rectF.height());
                    canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                    uo uoVar = this.T;
                    float c = uoVar.c() + nm.M(26.0f);
                    if (q) {
                        width2 = nm.M(5.0f);
                    } else {
                        width2 = (rectF.width() - nm.M(5.0f)) - c;
                    }
                    canvas.translate(width2, ((rectF.height() + nm.M(1.0f)) - nm.M(17.0f)) - nm.M(4.0f));
                    RectF rectF2 = nm.P;
                    rectF2.set(0.0f, 0.0f, c, nm.M(17.0f));
                    int alpha = yle.c2.getAlpha();
                    yle.c2.setAlpha((int) (alpha * f2));
                    canvas.drawRoundRect(rectF2, nm.M(4.0f), nm.M(4.0f), yle.c2);
                    yle.c2.setAlpha(alpha);
                    canvas.save();
                    int M2 = nm.M(17.0f);
                    Drawable drawable = (Drawable) this.W.e;
                    canvas.translate(nm.M(3.0f), (M2 - ((Drawable) us2Var.e).getBounds().height()) / 2.0f);
                    drawable.setAlpha((int) (this.w * 255.0f * f2));
                    drawable.draw(canvas);
                    canvas.restore();
                    canvas.translate(nm.M(22.0f), 0.0f);
                    uoVar.setBounds(0, 0, (int) c, nm.M(17.0f));
                    uoVar.C = (int) (f2 * 255.0f);
                    uoVar.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public int getMessageId() {
        dc7 dc7Var = this.n;
        if (dc7Var != null) {
            return dc7Var.j1();
        }
        return 0;
    }

    public dc7 getMessageObject() {
        return this.n;
    }

    public int getStyle() {
        return this.v0;
    }

    public final int h(dc7 dc7Var) {
        TL_stories.StoryItem storyItem;
        if (this.j0) {
            return 100;
        }
        if (this.h0 && dc7Var != null && (storyItem = dc7Var.l) != null) {
            vjb vjbVar = storyItem.parsedPrivacy;
            if (vjbVar == null) {
                vjbVar = new vjb(this.f, storyItem.privacy);
                storyItem.parsedPrivacy = vjbVar;
            }
            int i = vjbVar.a;
            if (i == 2 || i == 1 || i == 3) {
                return i;
            }
            return -1;
        }
        return -1;
    }

    public final void j(boolean z, boolean z2) {
        boolean z3;
        int i;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null && checkBoxBase.q) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 == z) {
            return;
        }
        if (checkBoxBase == null) {
            CheckBoxBase checkBoxBase2 = new CheckBoxBase(21, null, this);
            this.V = checkBoxBase2;
            checkBoxBase2.h(-1, yle.ui, yle.e7);
            if (this.A0 && (i = this.a) != 0) {
                CheckBoxBase checkBoxBase3 = this.V;
                int s = yle.s(i, yle.q1(0.25f, -1));
                if (checkBoxBase3.x != s) {
                    checkBoxBase3.x = s;
                    checkBoxBase3.b();
                }
            }
            this.V.k(false);
            this.V.d(1);
            this.V.e(0, 0, nm.M(24.0f), nm.M(24.0f));
            if (this.a0) {
                this.V.l = true;
            }
        }
        this.V.f(-1, z, z2);
        ValueAnimator valueAnimator = this.E0;
        if (valueAnimator != null) {
            this.E0 = null;
            valueAnimator.cancel();
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.F0;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.E0 = ofFloat;
            ofFloat.addUpdateListener(new bg0(this, (byte) 12));
            this.E0.setDuration(200L);
            this.E0.addListener(new uqa(this, z, (byte) 1));
            this.E0.start();
        } else {
            if (z) {
                f = 1.0f;
            }
            this.F0 = f;
        }
        invalidate();
    }

    public final void k(int r31, defpackage.dc7 r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.k(int, dc7, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        if (this.G0 == z) {
            return;
        }
        this.G0 = z;
        if (!z2) {
            this.H0.a(z);
        }
        invalidate();
    }

    public final void m(String str, boolean z) {
        this.M = str;
        this.J = true;
        this.K = false;
        StaticLayout staticLayout = this.L;
        if (staticLayout != null && !staticLayout.getText().toString().equals(str)) {
            this.L = null;
        }
        this.N = z;
    }

    public final void n(float f, float f2) {
        this.n0 = f;
        this.o0 = f2;
        this.p0 = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(mvh.a(this.p0 * 0.3f, 250.0f, 550.0f));
        duration.setInterpolator(i63.j);
        duration.addUpdateListener(new f8a(this, (byte) 13));
        duration.addListener(new by8(this, (byte) 28));
        duration.start();
    }

    public final void o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qsa.o():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a0 = true;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        if (this.n != null) {
            this.c.H();
            this.b.H();
            this.d.H();
        }
        jza jzaVar = this.q0;
        if (jzaVar != null) {
            if (jzaVar.i) {
                this.q0 = jza.e(this);
            } else {
                jzaVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a0 = false;
        CheckBoxBase checkBoxBase = this.V;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        if (this.n != null) {
            this.c.J();
            this.b.J();
            this.d.J();
        }
        jza jzaVar = this.q0;
        if (jzaVar != null) {
            jzaVar.b(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(1.0f, 1.0f, 1.0f, canvas, false);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        try {
            if (this.n != null) {
                accessibilityNodeInfo.setEnabled(true);
                accessibilityNodeInfo.setClickable(true);
                accessibilityNodeInfo.addAction(16);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.h0;
        if (z) {
            i3 = (int) (size * 1.25f);
        } else {
            i3 = size;
        }
        if (z && this.r == 1) {
            i3 /= 2;
        }
        setMeasuredDimension(size, i3);
        p();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qc1 qc1Var = this.z0;
        if (qc1Var != null && qc1Var.b(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p() {
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0) {
            dc7 dc7Var = this.n;
            if (dc7Var != null && dc7Var.E2()) {
                if (this.q0 == null) {
                    this.q0 = jza.e(this);
                    return;
                }
                return;
            }
            jza jzaVar = this.q0;
            if (jzaVar != null) {
                jzaVar.b(this);
                this.q0 = null;
            }
        }
    }

    public final boolean q(float f) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.h0 && this.r < 5) {
            int M = nm.M(26.0f) + ((int) this.T.c());
            if (this.J) {
                int M2 = nm.M(8.0f);
                StaticLayout staticLayout = this.L;
                if (staticLayout != null) {
                    i3 = staticLayout.getWidth();
                } else {
                    i3 = 0;
                }
                int i5 = M2 + i3;
                if (this.N) {
                    i4 = nm.M(10.0f);
                } else {
                    i4 = 0;
                }
                i = i5 + i4;
            } else {
                i = 0;
            }
            if (M > 0 && i > 0) {
                i2 = nm.M(8.0f);
            } else {
                i2 = 0;
            }
            if (M + i2 + i > f) {
                return true;
            }
        }
        return false;
    }

    public void setGradientView(lp4 lp4Var) {
        this.s = lp4Var;
    }

    public void setHighlightProgress(float f) {
        if (this.b0 != f) {
            this.b0 = f;
            invalidate();
        }
    }

    public void setReorder(boolean z) {
        this.B0 = z;
        invalidate();
    }

    public void setSpaced(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public void setStyle(int i) {
        if (this.v0 != i) {
            this.v0 = i;
            if (i == 1) {
                CheckBoxBase checkBoxBase = new CheckBoxBase(21, null, this);
                this.V = checkBoxBase;
                checkBoxBase.h(-1, yle.ui, yle.e7);
                this.V.k(true);
                this.V.d(0);
                this.V.e(0, 0, nm.M(24.0f), nm.M(24.0f));
                if (this.a0) {
                    this.V.l = true;
                }
                qc1 qc1Var = new qc1(this);
                this.z0 = qc1Var;
                qc1Var.h = new l8a(this, (byte) 27);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.T != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void i() {
    }
}
