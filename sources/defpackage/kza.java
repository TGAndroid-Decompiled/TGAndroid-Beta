package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
public final class kza extends Drawable {
    public static final short A;
    public static final byte B;
    public static final float[] C;
    public static final float[][] D;
    private static final Path E;
    public static Paint F;
    public final Paint[] a;
    public final float[] b;
    public final Stack c;
    public int d;
    public final float[] e;
    public final int[] f;
    public RectF g;
    public final ArrayList h;
    public View i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public Runnable q;
    public ValueAnimator r;
    public int s;
    public TimeInterpolator t;
    public boolean u;
    public PorterDuffColorFilter v;
    public int w;
    public int x;
    public boolean y;
    public final RectF z;

    static {
        short s;
        byte b;
        if (apa.o() != 2) {
            s = 100;
        } else {
            s = 150;
        }
        A = s;
        if (apa.o() != 2) {
            b = 10;
        } else {
            b = 30;
        }
        B = b;
        C = new float[]{0.3f, 0.6f, 1.0f};
        D = (float[][]) Array.newInstance(Float.TYPE, 3, s * 5);
        E = new Path();
    }

    public kza() {
        float[] fArr = C;
        this.a = new Paint[fArr.length];
        this.b = new float[fArr.length];
        this.c = new Stack();
        this.e = new float[14];
        this.f = new int[fArr.length];
        this.h = new ArrayList();
        this.n = -1.0f;
        this.s = 255;
        this.t = new rc1((byte) 1);
        this.z = new RectF();
        for (int i = 0; i < fArr.length; i++) {
            this.a[i] = new Paint();
            Paint[] paintArr = this.a;
            if (i == 0) {
                paintArr[i].setStrokeWidth(nm.M(1.4f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            } else {
                paintArr[i].setStrokeWidth(nm.M(1.2f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            }
            this.b[i] = this.a[i].getStrokeWidth() * 0.5f;
        }
        apa.o();
        h(0);
    }

    public static void a(View view, Layout layout, int i, int i2, Spanned spanned, Stack stack, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int i4;
        if (layout != null) {
            Object[] objArr = (pke[]) spanned.getSpans(0, layout.getText().length(), pke.class);
            for (int i5 = 0; i5 < Math.min(100, objArr.length); i5++) {
                if (objArr[i5].b()) {
                    int spanStart = spanned.getSpanStart(objArr[i5]);
                    int spanEnd = spanned.getSpanEnd(objArr[i5]);
                    if (i == -1 && i2 == -1) {
                        int lineForOffset = layout.getLineForOffset(spanEnd);
                        int i6 = Integer.MAX_VALUE;
                        int i7 = Integer.MIN_VALUE;
                        for (int lineForOffset2 = layout.getLineForOffset(spanStart); lineForOffset2 <= lineForOffset; lineForOffset2++) {
                            i6 = Math.min(i6, (int) layout.getLineLeft(lineForOffset2));
                            i7 = Math.max(i7, (int) layout.getLineRight(lineForOffset2));
                        }
                        i3 = i6;
                        i4 = i7;
                    } else {
                        i3 = i;
                        i4 = i2;
                    }
                    layout.getSelectionPath(spanStart, spanEnd, new fza(view, layout, stack, arrayList, i3, i4, arrayList2));
                }
            }
            if ((view instanceof TextView) && stack != null) {
                stack.clear();
            }
        }
    }

    public static void b(View view, Layout layout, int i, int i2, Stack stack, ArrayList arrayList) {
        if (layout.getText() instanceof Spanned) {
            a(view, layout, i, i2, (Spanned) layout.getText(), stack, arrayList, null);
        }
    }

    public static void c(View view, Layout layout, Stack stack, ArrayList arrayList) {
        if (layout.getText() instanceof Spanned) {
            a(view, layout, -1, -1, (Spanned) layout.getText(), stack, arrayList, null);
        }
    }

    public static void d(Canvas canvas, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        E.rewind();
        for (int i = 0; i < arrayList.size(); i++) {
            Rect bounds = ((kza) arrayList.get(i)).getBounds();
            E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(E, Region.Op.DIFFERENCE);
    }

    public static void g(View view, boolean z, int i, int i2, AtomicReference atomicReference, int i3, Layout layout, List list, Canvas canvas, boolean z2) {
        StaticLayout staticLayout;
        AtomicReference atomicReference2;
        pke[] pkeVarArr;
        int i4;
        boolean z3;
        TextPaint textPaint;
        if (list != null && !list.isEmpty()) {
            StaticLayout staticLayout2 = (Layout) atomicReference.get();
            int i5 = 0;
            if (staticLayout2 == null || !layout.getText().toString().equals(staticLayout2.getText().toString()) || layout.getWidth() != staticLayout2.getWidth() || layout.getHeight() != staticLayout2.getHeight()) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(layout.getText());
                if (layout.getText() instanceof Spanned) {
                    Spanned spanned = (Spanned) layout.getText();
                    pke[] pkeVarArr2 = (pke[]) spanned.getSpans(0, spanned.length(), pke.class);
                    int i6 = 0;
                    while (i6 < Math.min(100, pkeVarArr2.length)) {
                        pke pkeVar = pkeVarArr2[i6];
                        if (pkeVar.b()) {
                            int spanStart = spanned.getSpanStart(pkeVar);
                            int spanEnd = spanned.getSpanEnd(pkeVar);
                            lz3[] lz3VarArr = (lz3[]) spanned.getSpans(spanStart, spanEnd, lz3.class);
                            int length = lz3VarArr.length;
                            while (true) {
                                pkeVarArr = pkeVarArr2;
                                if (i5 >= length) {
                                    break;
                                }
                                lz3 lz3Var = lz3VarArr[i5];
                                spannableStringBuilder.setSpan(new pi2(lz3Var, (byte) 3), spanned.getSpanStart(lz3Var), spanned.getSpanEnd(lz3Var), spanned.getSpanFlags(pkeVar));
                                spannableStringBuilder.removeSpan(lz3Var);
                                i5++;
                                pkeVarArr2 = pkeVarArr;
                                i6 = i6;
                                length = length;
                                lz3VarArr = lz3VarArr;
                            }
                            i4 = i6;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(0), spanStart, spanEnd, spanned.getSpanFlags(pkeVar));
                            spannableStringBuilder.removeSpan(pkeVar);
                        } else {
                            pkeVarArr = pkeVarArr2;
                            i4 = i6;
                        }
                        i6 = i4 + 1;
                        pkeVarArr2 = pkeVarArr;
                        i5 = 0;
                    }
                }
                if (i3 == 1) {
                    staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, nm.M(1.66f), false);
                } else if (Build.VERSION.SDK_INT >= 24) {
                    staticLayout2 = StaticLayout.Builder.obtain(spannableStringBuilder, 0, spannableStringBuilder.length(), layout.getPaint(), layout.getWidth()).setBreakStrategy(1).setHyphenationFrequency(0).setAlignment(layout.getAlignment()).setLineSpacing(layout.getSpacingAdd(), layout.getSpacingMultiplier()).build();
                    atomicReference2 = atomicReference;
                    atomicReference2.set(staticLayout2);
                } else {
                    staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), layout.getAlignment(), layout.getSpacingMultiplier(), layout.getSpacingAdd(), false);
                }
                atomicReference2 = atomicReference;
                staticLayout2 = staticLayout;
                atomicReference2.set(staticLayout2);
            }
            if (!list.isEmpty()) {
                canvas.save();
                canvas.translate(0.0f, i2);
                staticLayout2.draw(canvas);
                canvas.restore();
            } else {
                layout.draw(canvas);
            }
            if (!list.isEmpty()) {
                E.rewind();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Rect bounds = ((kza) it.next()).getBounds();
                    E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                }
                int i7 = 0;
                if (!list.isEmpty() && ((kza) list.get(0)).n != -1.0f) {
                    canvas.save();
                    Path path = E;
                    canvas.clipPath(path);
                    path.rewind();
                    if (!list.isEmpty()) {
                        ((kza) list.get(0)).e(path);
                    }
                    canvas.clipPath(path);
                    canvas.translate(0.0f, -view.getPaddingTop());
                    layout.draw(canvas);
                    canvas.restore();
                    i7 = 0;
                }
                if (((kza) list.get(i7)).n != -1.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    int measuredWidth = view.getMeasuredWidth();
                    if (z2 && (view.getParent() instanceof View)) {
                        measuredWidth = ((View) view.getParent()).getMeasuredWidth();
                    }
                    canvas.saveLayer(0.0f, 0.0f, measuredWidth, view.getMeasuredHeight(), null, 31);
                } else {
                    canvas.save();
                }
                canvas.translate(0.0f, -view.getPaddingTop());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    kza kzaVar = (kza) it2.next();
                    kzaVar.u = z;
                    if (kzaVar.i != view) {
                        kzaVar.i = view;
                    }
                    boolean z4 = kzaVar.p;
                    kzaVar.p = false;
                    if (z4) {
                        if (i3 == 1) {
                            textPaint = layout.getPaint();
                        } else {
                            textPaint = yle.i2;
                        }
                        kzaVar.h(so2.f(Math.max(0.0f, kzaVar.n), i, textPaint.getColor()));
                    } else {
                        kzaVar.h(i);
                    }
                    kzaVar.draw(canvas);
                }
                if (z3) {
                    Path path2 = E;
                    path2.rewind();
                    ((kza) list.get(0)).e(path2);
                    if (F == null) {
                        Paint paint = new Paint(1);
                        F = paint;
                        paint.setColor(-16777216);
                        F.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                    }
                    canvas.drawPath(path2, F);
                }
                canvas.restore();
                return;
            }
            return;
        }
        layout.draw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            mza mzaVar = mza.l;
            if (mzaVar == null) {
                mzaVar = new mza();
                mza.l = mzaVar;
            }
            int i = mzaVar.k;
            uk9[] uk9VarArr = mzaVar.c;
            if (uk9VarArr[0] == null) {
                uk9VarArr[0] = new uk9(i);
                mzaVar.g = new Paint();
                mzaVar.i = new ArrayList(100);
                float f = i;
                int i2 = (int) (f / 10.0f);
                int M = (int) ((f / nm.M(200.0f)) * 60.0f);
                int i3 = 0;
                while (true) {
                    if (i3 >= 10) {
                        break;
                    }
                    int i4 = 0;
                    for (int i5 = 10; i4 < i5; i5 = 10) {
                        kza kzaVar = new kza();
                        kzaVar.x = i;
                        int i6 = i2 * i3;
                        int i7 = i2 * i4;
                        kzaVar.setBounds(i6, i7 - nm.M(5.0f), nm.M(3.0f) + i6 + i2, nm.M(5.0f) + i7 + i2);
                        int min = Math.min(A * 5, M);
                        kzaVar.d = min;
                        while (true) {
                            Stack stack = kzaVar.c;
                            if (kzaVar.h.size() + stack.size() < min) {
                                stack.push(new Object());
                            }
                        }
                        kzaVar.h(-1);
                        mzaVar.i.add(kzaVar);
                        i4++;
                    }
                    i3++;
                }
                mzaVar.a(new Canvas((Bitmap) uk9VarArr[0].b));
                mzaVar.g.setShader((BitmapShader) uk9VarArr[0].c);
                mzaVar.h = System.currentTimeMillis();
            }
            Paint paint = mzaVar.g;
            paint.setColorFilter(this.v);
            canvas.drawRect(bounds, paint);
            if (tuh.e(128)) {
                ej2 e = ej2.e();
                ej2.d();
                e.c.add(this);
                mza mzaVar2 = mza.l;
                if (mzaVar2 == null) {
                    mzaVar2 = new mza();
                    mza.l = mzaVar2;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - mzaVar2.h > 32 && !mzaVar2.j) {
                    mzaVar2.h = currentTimeMillis;
                    mzaVar2.j = true;
                    mzaVar2.a.postRunnable(new lza(mzaVar2, (mzaVar2.d + 1) % 2, (byte) 0));
                }
            }
        }
    }

    public final void e(Path path) {
        path.addCircle(this.k, this.l, mvh.a(this.n, 0.0f, 1.0f) * this.m, Path.Direction.CW);
    }

    public final boolean f() {
        if (this.m > 0.0f && this.n > 0.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h(int i) {
        if (this.w != i) {
            int i2 = 0;
            while (true) {
                float[] fArr = C;
                if (i2 < fArr.length) {
                    this.a[i2].setColor(so2.p(i, (int) (this.s * fArr[i2])));
                    i2++;
                } else {
                    this.v = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                    this.w = i;
                    return;
                }
            }
        }
    }

    public final void i(float f, float f2, float f3) {
        RectF rectF = this.g;
        if (rectF == null) {
            rectF = new RectF();
            this.g = rectF;
        }
        if (rectF.left == 0.0f && rectF.right == f2 && rectF.top == f && rectF.bottom == f3) {
            return;
        }
        rectF.left = 0.0f;
        rectF.top = f;
        rectF.right = f2;
        rectF.bottom = f3;
        invalidateSelf();
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        View view = this.i;
        if (view != null) {
            if (view.getParent() != null && this.u) {
                ((View) view.getParent()).invalidate();
            } else {
                view.invalidate();
            }
        }
    }

    public final void j(float f, float f2, float f3, boolean z) {
        float f4;
        int alpha;
        this.k = f;
        this.l = f2;
        this.m = f3;
        float f5 = 0.0f;
        if (z) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        this.n = f4;
        this.o = z;
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.o) {
            alpha = 255;
        } else {
            alpha = this.a[C.length - 1].getAlpha();
        }
        float f6 = this.n;
        if (!z) {
            f5 = 1.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f6, f5).setDuration(mvh.a(this.m * 0.3f, 250.0f, 550.0f));
        this.r = duration;
        duration.setInterpolator(this.t);
        this.r.addUpdateListener(new ty0(this, alpha, (byte) 3));
        this.r.addListener(new eza(this, (byte) 0));
        this.r.start();
        invalidateSelf();
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.z;
        rectF.set(rect);
        rectF.inset(0.0f, nm.M(2.5f));
    }

    @Override
    public final void setAlpha(int i) {
        this.s = i;
        int i2 = 0;
        while (true) {
            float[] fArr = C;
            if (i2 < fArr.length) {
                this.a[i2].setAlpha((int) (fArr[i2] * i));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            gza gzaVar = (gza) it.next();
            if (!getBounds().contains((int) gzaVar.a, (int) gzaVar.b)) {
                it.remove();
            }
            Stack stack = this.c;
            if (stack.size() < this.d) {
                stack.push(gzaVar);
            }
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        for (Paint paint : this.a) {
            paint.setColorFilter(colorFilter);
        }
    }
}
