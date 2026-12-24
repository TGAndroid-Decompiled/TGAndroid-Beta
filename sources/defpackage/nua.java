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
public class nua extends FrameLayout implements mc5 {
    public static long F0;
    public static boolean G0;
    private Path A0;
    public ValueAnimator B0;
    public float C0;
    public boolean D0;
    public float E;
    public final gn E0;
    public final RectF F;
    public boolean G;
    public boolean H;
    public StaticLayout I;
    public String J;
    public boolean K;
    public int L;
    public Bitmap M;
    public Paint N;
    public boolean O;
    public final gn P;
    public final io Q;
    public dxb R;
    public CheckBoxBase S;
    public final gt2 T;
    public boolean U;
    public float V;
    public boolean W;
    public int a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final ImageReceiver c;
    public GradientDrawable c0;
    public final ImageReceiver d;
    public boolean d0;
    public boa e;
    public boolean e0;
    public final int f;
    public boolean f0;
    public boolean g0;
    public boolean h;
    private Path h0;
    public d1b i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public fc7 n;
    public c1b n0;
    private final Path o0;
    public dxb p0;
    public dxb q0;
    public int r;
    public dxb r0;
    public po4 s;
    public int s0;
    public final Paint t0;
    public final Paint u0;
    public final gn v0;
    public float w;
    public kc1 w0;
    public boolean x;
    public boolean x0;
    public float y;
    public boolean y0;
    public final RectF z0;

    public nua(Context context, gt2 gt2Var, int i) {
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
        this.E = 1.0f;
        this.F = new RectF();
        this.K = true;
        a73 a73Var = a73.h;
        this.P = new gn(this, 0L, 350L, a73Var);
        io ioVar = new io(false, true, true);
        this.Q = ioVar;
        this.h0 = new Path();
        this.o0 = new Path();
        this.s0 = 0;
        this.t0 = new Paint(1);
        this.u0 = new Paint(1);
        this.v0 = new gn(this, 0L, 200L, a73Var);
        this.z0 = new RectF();
        this.E0 = new gn(this, 0L, 320L, a73Var);
        this.T = gt2Var;
        this.f = i;
        j(false, false);
        imageReceiver2.n0(this);
        imageReceiver.n0(this);
        imageReceiver3.n0(this);
        imageReceiver2.h1 = new eea(this, (byte) 4);
        ioVar.setCallback(this);
        ioVar.w(bm.M(12.0f));
        ioVar.u(-1);
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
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
        return bm.O(f);
    }

    private void setPrivacyType(int i) {
        int i2;
        if (this.L == i) {
            return;
        }
        this.L = i;
        this.M = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 100) {
                        i2 = 0;
                    } else {
                        i2 = 2131232310;
                    }
                } else {
                    i2 = 2131232174;
                }
            } else {
                i2 = 2131232176;
            }
        } else {
            i2 = 2131232400;
        }
        if (i2 != 0) {
            Context context = getContext();
            HashMap hashMap = (HashMap) this.T.a;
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
                Utilities.stackBlurBitmap(createBitmap, bm.M(1.0f));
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
            this.M = bitmap;
        }
        invalidate();
    }

    @Override
    public final void a(float f, float f2) {
        if (f > 0.0f) {
            if (this.y != f || this.E != f2) {
                this.y = f;
                this.E = f2;
                invalidate();
            }
        }
    }

    public final void b(Canvas canvas, float f, float f2, float f3) {
        canvas.save();
        Path path = this.A0;
        if (path == null) {
            path = new Path();
            this.A0 = path;
        }
        path.rewind();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, f, f2);
        float M = bm.M(12.0f) * f3;
        this.A0.addRoundRect(rectF, M, M, Path.Direction.CW);
        this.A0.close();
        canvas.clipPath(this.A0);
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
        if (this.e0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.R0) && this.h && this.R != null) {
                float M = bm.M(5.33f);
                dxb dxbVar = this.R;
                dxbVar.p = (int) (rectF.width() - (2.0f * M));
                dxbVar.t = bm.M(14.0f);
                dxbVar.a.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(0.66f), p0c.p1(0.4f * f, -16777216));
                float f3 = rectF.left + M;
                float f4 = rectF.top;
                if (this.r <= 2) {
                    f2 = 15.0f;
                } else {
                    f2 = 11.33f;
                }
                dxbVar.c(f3, f4 + bm.M(f2), 1.0f, p0c.p1(f, -1), canvas);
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
        if (this.G) {
            ImageReceiver imageReceiver = this.c;
            if (imageReceiver == null || imageReceiver.R0) {
                float M2 = (bm.M(20.0f) * this.C0) + rectF.width();
                float width = rectF.width() / M2;
                if (f2 < 1.0f) {
                    f2 = (float) Math.pow(f2, 8.0d);
                }
                canvas.save();
                canvas.translate(rectF.left, rectF.top);
                canvas.scale(width, width, 0.0f, rectF.height());
                canvas.clipRect(0.0f, 0.0f, rectF.width(), rectF.height());
                int i4 = this.r;
                gt2 gt2Var = this.T;
                if (i4 != 9 && this.I == null && (str = this.J) != null) {
                    this.I = new StaticLayout(this.J, (TextPaint) gt2Var.b, (int) Math.ceil(((TextPaint) gt2Var.b).measureText(str)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else if ((i4 >= 9 || this.J == null) && this.I != null) {
                    this.I = null;
                }
                boolean q = q(M2);
                int M3 = bm.M(8.0f);
                StaticLayout staticLayout = this.I;
                int i5 = 0;
                if (staticLayout != null) {
                    i = staticLayout.getWidth();
                } else {
                    i = 0;
                }
                int i6 = M3 + i;
                if (this.K) {
                    i2 = bm.M(10.0f);
                } else {
                    i2 = 0;
                }
                int i7 = i6 + i2;
                float M4 = bm.M(5.0f);
                float height = ((rectF.height() + bm.M(1.0f)) - bm.M(17.0f)) - bm.M(4.0f);
                if (q) {
                    i3 = bm.M(22.0f);
                } else {
                    i3 = 0;
                }
                canvas.translate(M4, height - i3);
                RectF rectF2 = bm.P;
                rectF2.set(0.0f, 0.0f, i7, bm.M(17.0f));
                int alpha = p0c.c2.getAlpha();
                p0c.c2.setAlpha((int) (alpha * f2));
                canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), p0c.c2);
                p0c.c2.setAlpha(alpha);
                if (this.K) {
                    canvas.save();
                    if (this.I == null) {
                        M = bm.M(5.0f);
                    } else {
                        M = bm.M(4.0f);
                    }
                    float f3 = M;
                    int M5 = bm.M(17.0f);
                    Drawable drawable = (Drawable) gt2Var.d;
                    canvas.translate(f3, (M5 - ((Drawable) gt2Var.d).getIntrinsicHeight()) / 2.0f);
                    drawable.setAlpha((int) (this.w * 255.0f * f2));
                    drawable.draw(canvas);
                    canvas.restore();
                }
                if (this.I != null) {
                    if (this.K) {
                        i5 = 10;
                    }
                    canvas.translate(bm.M(i5 + 4), (bm.M(17.0f) - this.I.getHeight()) / 2.0f);
                    TextPaint textPaint = (TextPaint) gt2Var.b;
                    int alpha2 = ((TextPaint) gt2Var.b).getAlpha();
                    textPaint.setAlpha((int) (alpha2 * f2));
                    this.I.draw(canvas);
                    textPaint.setAlpha(alpha2);
                }
                canvas.restore();
            }
        }
    }

    public final void e(float r29, float r30, float r31, android.graphics.Canvas r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nua.e(float, float, float, android.graphics.Canvas, boolean):void");
    }

    public final void f(Canvas canvas, RectF rectF, float f) {
        Bitmap bitmap;
        if (this.e0 && (bitmap = this.M) != null && !bitmap.isRecycled()) {
            int M = bm.M((rectF.width() / ((bm.M(20.0f) * this.C0) + rectF.width())) * 17.33f);
            canvas.save();
            float f2 = M;
            canvas.translate((rectF.right - f2) - bm.M(5.66f), rectF.top + bm.M(5.66f));
            Paint paint = this.N;
            if (paint == null) {
                paint = new Paint(3);
                this.N = paint;
            }
            paint.setAlpha((int) (f * 255.0f));
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, f2, f2);
            canvas.drawBitmap(this.M, (Rect) null, rectF2, this.N);
            canvas.restore();
        }
    }

    public final void g(Canvas canvas, RectF rectF, float f) {
        float width;
        float width2;
        gt2 gt2Var;
        if (this.e0) {
            ImageReceiver imageReceiver = this.c;
            if ((imageReceiver == null || imageReceiver.R0) && this.r < 5) {
                float M = (bm.M(20.0f) * this.C0) + rectF.width();
                float width3 = rectF.width() / M;
                boolean q = q(M);
                float e = this.P.e(this.O);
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
                    io ioVar = this.Q;
                    float c = ioVar.c() + bm.M(26.0f);
                    if (q) {
                        width2 = bm.M(5.0f);
                    } else {
                        width2 = (rectF.width() - bm.M(5.0f)) - c;
                    }
                    canvas.translate(width2, ((rectF.height() + bm.M(1.0f)) - bm.M(17.0f)) - bm.M(4.0f));
                    RectF rectF2 = bm.P;
                    rectF2.set(0.0f, 0.0f, c, bm.M(17.0f));
                    int alpha = p0c.c2.getAlpha();
                    p0c.c2.setAlpha((int) (alpha * f2));
                    canvas.drawRoundRect(rectF2, bm.M(4.0f), bm.M(4.0f), p0c.c2);
                    p0c.c2.setAlpha(alpha);
                    canvas.save();
                    int M2 = bm.M(17.0f);
                    Drawable drawable = (Drawable) this.T.e;
                    canvas.translate(bm.M(3.0f), (M2 - ((Drawable) gt2Var.e).getBounds().height()) / 2.0f);
                    drawable.setAlpha((int) (this.w * 255.0f * f2));
                    drawable.draw(canvas);
                    canvas.restore();
                    canvas.translate(bm.M(22.0f), 0.0f);
                    ioVar.setBounds(0, 0, (int) c, bm.M(17.0f));
                    ioVar.C = (int) (f2 * 255.0f);
                    ioVar.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }

    public int getMessageId() {
        fc7 fc7Var = this.n;
        if (fc7Var != null) {
            return fc7Var.i1();
        }
        return 0;
    }

    public fc7 getMessageObject() {
        return this.n;
    }

    public int getStyle() {
        return this.s0;
    }

    public final int h(fc7 fc7Var) {
        TL_stories.StoryItem storyItem;
        if (this.g0) {
            return 100;
        }
        if (this.e0 && fc7Var != null && (storyItem = fc7Var.l) != null) {
            zlb zlbVar = storyItem.parsedPrivacy;
            if (zlbVar == null) {
                zlbVar = new zlb(this.f, storyItem.privacy);
                storyItem.parsedPrivacy = zlbVar;
            }
            int i = zlbVar.a;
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
        CheckBoxBase checkBoxBase = this.S;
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
            this.S = checkBoxBase2;
            checkBoxBase2.h(-1, p0c.ui, p0c.e7);
            if (this.x0 && (i = this.a) != 0) {
                CheckBoxBase checkBoxBase3 = this.S;
                int s = p0c.s(i, p0c.p1(0.25f, -1));
                if (checkBoxBase3.x != s) {
                    checkBoxBase3.x = s;
                    checkBoxBase3.b();
                }
            }
            this.S.k(false);
            this.S.d(1);
            this.S.e(0, 0, bm.M(24.0f), bm.M(24.0f));
            if (this.U) {
                this.S.l = true;
            }
        }
        this.S.f(-1, z, z2);
        ValueAnimator valueAnimator = this.B0;
        if (valueAnimator != null) {
            this.B0 = null;
            valueAnimator.cancel();
        }
        float f = 0.0f;
        if (z2) {
            float f2 = this.C0;
            if (z) {
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.B0 = ofFloat;
            ofFloat.addUpdateListener(new lf0(this, (byte) 12));
            this.B0.setDuration(200L);
            this.B0.addListener(new uma((byte) 2, this, z));
            this.B0.start();
        } else {
            if (z) {
                f = 1.0f;
            }
            this.C0 = f;
        }
        invalidate();
    }

    public final void k(int r31, defpackage.fc7 r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nua.k(int, fc7, boolean):void");
    }

    public final void l(boolean z, boolean z2) {
        if (this.D0 == z) {
            return;
        }
        this.D0 = z;
        if (!z2) {
            this.E0.a(z);
        }
        invalidate();
    }

    public final void m(String str, boolean z) {
        this.J = str;
        this.G = true;
        this.H = false;
        StaticLayout staticLayout = this.I;
        if (staticLayout != null && !staticLayout.getText().toString().equals(str)) {
            this.I = null;
        }
        this.K = z;
    }

    public final void n(float f, float f2) {
        this.k0 = f;
        this.l0 = f2;
        this.m0 = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(t7f.a(this.m0 * 0.3f, 250.0f, 550.0f));
        duration.setInterpolator(a73.j);
        duration.addUpdateListener(new bca(this, (byte) 10));
        duration.addListener(new o29(this, (byte) 24));
        duration.start();
    }

    public final void o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nua.o():void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        CheckBoxBase checkBoxBase = this.S;
        if (checkBoxBase != null) {
            checkBoxBase.l = true;
        }
        if (this.n != null) {
            this.c.H();
            this.b.H();
            this.d.H();
        }
        c1b c1bVar = this.n0;
        if (c1bVar != null) {
            if (c1bVar.i) {
                this.n0 = c1b.e(this);
            } else {
                c1bVar.a(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        CheckBoxBase checkBoxBase = this.S;
        if (checkBoxBase != null) {
            checkBoxBase.l = false;
        }
        if (this.n != null) {
            this.c.J();
            this.b.J();
            this.d.J();
        }
        c1b c1bVar = this.n0;
        if (c1bVar != null) {
            c1bVar.b(this);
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
            zf4.g(e, true);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.e0;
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
        kc1 kc1Var = this.w0;
        if (kc1Var != null && kc1Var.b(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p() {
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0) {
            fc7 fc7Var = this.n;
            if (fc7Var != null && fc7Var.y2()) {
                if (this.n0 == null) {
                    this.n0 = c1b.e(this);
                    return;
                }
                return;
            }
            c1b c1bVar = this.n0;
            if (c1bVar != null) {
                c1bVar.b(this);
                this.n0 = null;
            }
        }
    }

    public final boolean q(float f) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.e0 && this.r < 5) {
            int M = bm.M(26.0f) + ((int) this.Q.c());
            if (this.G) {
                int M2 = bm.M(8.0f);
                StaticLayout staticLayout = this.I;
                if (staticLayout != null) {
                    i3 = staticLayout.getWidth();
                } else {
                    i3 = 0;
                }
                int i5 = M2 + i3;
                if (this.K) {
                    i4 = bm.M(10.0f);
                } else {
                    i4 = 0;
                }
                i = i5 + i4;
            } else {
                i = 0;
            }
            if (M > 0 && i > 0) {
                i2 = bm.M(8.0f);
            } else {
                i2 = 0;
            }
            if (M + i2 + i > f) {
                return true;
            }
        }
        return false;
    }

    public void setGradientView(po4 po4Var) {
        this.s = po4Var;
    }

    public void setHighlightProgress(float f) {
        if (this.V != f) {
            this.V = f;
            invalidate();
        }
    }

    public void setReorder(boolean z) {
        this.y0 = z;
        invalidate();
    }

    public void setSpaced(boolean z) {
        if (this.x != z) {
            this.x = z;
            invalidate();
        }
    }

    public void setStyle(int i) {
        if (this.s0 != i) {
            this.s0 = i;
            if (i == 1) {
                CheckBoxBase checkBoxBase = new CheckBoxBase(21, null, this);
                this.S = checkBoxBase;
                checkBoxBase.h(-1, p0c.ui, p0c.e7);
                this.S.k(true);
                this.S.d(0);
                this.S.e(0, 0, bm.M(24.0f), bm.M(24.0f));
                if (this.U) {
                    this.S.l = true;
                }
                kc1 kc1Var = new kc1(this);
                this.w0 = kc1Var;
                kc1Var.h = new jha(this, (byte) 12);
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.Q != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    public void i() {
    }
}
