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
public final class r8b extends Drawable {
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
        if (pxa.o() != 2) {
            s = 100;
        } else {
            s = 150;
        }
        A = s;
        if (pxa.o() != 2) {
            b = 10;
        } else {
            b = 30;
        }
        B = b;
        C = new float[]{0.3f, 0.6f, 1.0f};
        D = (float[][]) Array.newInstance(Float.TYPE, 3, s * 5);
        E = new Path();
    }

    public r8b() {
        float[] fArr = C;
        this.a = new Paint[fArr.length];
        this.b = new float[fArr.length];
        this.c = new Stack();
        this.e = new float[14];
        this.f = new int[fArr.length];
        this.h = new ArrayList();
        this.n = -1.0f;
        this.s = 255;
        this.t = new yd1((byte) 1);
        this.z = new RectF();
        for (int i = 0; i < fArr.length; i++) {
            this.a[i] = new Paint();
            Paint[] paintArr = this.a;
            if (i == 0) {
                paintArr[i].setStrokeWidth(an.M(1.4f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            } else {
                paintArr[i].setStrokeWidth(an.M(1.2f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            }
            this.b[i] = this.a[i].getStrokeWidth() * 0.5f;
        }
        pxa.o();
        h(0);
    }

    public static void a(View view, Layout layout, int i, int i2, Spanned spanned, Stack stack, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int i4;
        if (layout != null) {
            Object[] objArr = (hqd[]) spanned.getSpans(0, layout.getText().length(), hqd.class);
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
                    layout.getSelectionPath(spanStart, spanEnd, new m8b(view, layout, stack, arrayList, i3, i4, arrayList2));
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
            Rect bounds = ((r8b) arrayList.get(i)).getBounds();
            E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(E, Region.Op.DIFFERENCE);
    }

    public static void g(View view, boolean z, int i, int i2, AtomicReference atomicReference, int i3, Layout layout, List list, Canvas canvas, boolean z2) {
        StaticLayout staticLayout;
        AtomicReference atomicReference2;
        hqd[] hqdVarArr;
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
                    hqd[] hqdVarArr2 = (hqd[]) spanned.getSpans(0, spanned.length(), hqd.class);
                    int i6 = 0;
                    while (i6 < Math.min(100, hqdVarArr2.length)) {
                        hqd hqdVar = hqdVarArr2[i6];
                        if (hqdVar.b()) {
                            int spanStart = spanned.getSpanStart(hqdVar);
                            int spanEnd = spanned.getSpanEnd(hqdVar);
                            m24[] m24VarArr = (m24[]) spanned.getSpans(spanStart, spanEnd, m24.class);
                            int length = m24VarArr.length;
                            while (true) {
                                hqdVarArr = hqdVarArr2;
                                if (i5 >= length) {
                                    break;
                                }
                                m24 m24Var = m24VarArr[i5];
                                spannableStringBuilder.setSpan(new bl2(m24Var, (byte) 3), spanned.getSpanStart(m24Var), spanned.getSpanEnd(m24Var), spanned.getSpanFlags(hqdVar));
                                spannableStringBuilder.removeSpan(m24Var);
                                i5++;
                                hqdVarArr2 = hqdVarArr;
                                i6 = i6;
                                length = length;
                                m24VarArr = m24VarArr;
                            }
                            i4 = i6;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(0), spanStart, spanEnd, spanned.getSpanFlags(hqdVar));
                            spannableStringBuilder.removeSpan(hqdVar);
                        } else {
                            hqdVarArr = hqdVarArr2;
                            i4 = i6;
                        }
                        i6 = i4 + 1;
                        hqdVarArr2 = hqdVarArr;
                        i5 = 0;
                    }
                }
                if (i3 == 1) {
                    staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, an.M(1.66f), false);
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
                    Rect bounds = ((r8b) it.next()).getBounds();
                    E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                }
                int i7 = 0;
                if (!list.isEmpty() && ((r8b) list.get(0)).n != -1.0f) {
                    canvas.save();
                    Path path = E;
                    canvas.clipPath(path);
                    path.rewind();
                    if (!list.isEmpty()) {
                        ((r8b) list.get(0)).e(path);
                    }
                    canvas.clipPath(path);
                    canvas.translate(0.0f, -view.getPaddingTop());
                    layout.draw(canvas);
                    canvas.restore();
                    i7 = 0;
                }
                if (((r8b) list.get(i7)).n != -1.0f) {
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
                    r8b r8bVar = (r8b) it2.next();
                    r8bVar.u = z;
                    if (r8bVar.i != view) {
                        r8bVar.i = view;
                    }
                    boolean z4 = r8bVar.p;
                    r8bVar.p = false;
                    if (z4) {
                        if (i3 == 1) {
                            textPaint = layout.getPaint();
                        } else {
                            textPaint = ord.i2;
                        }
                        r8bVar.h(gr2.f(Math.max(0.0f, r8bVar.n), i, textPaint.getColor()));
                    } else {
                        r8bVar.h(i);
                    }
                    r8bVar.draw(canvas);
                }
                if (z3) {
                    Path path2 = E;
                    path2.rewind();
                    ((r8b) list.get(0)).e(path2);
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
            t8b t8bVar = t8b.l;
            if (t8bVar == null) {
                t8bVar = new t8b();
                t8b.l = t8bVar;
            }
            int i = t8bVar.k;
            x5b[] x5bVarArr = t8bVar.c;
            if (x5bVarArr[0] == null) {
                x5bVarArr[0] = new x5b(i);
                t8bVar.g = new Paint();
                t8bVar.i = new ArrayList(100);
                float f = i;
                int i2 = (int) (f / 10.0f);
                int M = (int) ((f / an.M(200.0f)) * 60.0f);
                int i3 = 0;
                while (true) {
                    if (i3 >= 10) {
                        break;
                    }
                    int i4 = 0;
                    for (int i5 = 10; i4 < i5; i5 = 10) {
                        r8b r8bVar = new r8b();
                        r8bVar.x = i;
                        int i6 = i2 * i3;
                        int i7 = i2 * i4;
                        r8bVar.setBounds(i6, i7 - an.M(5.0f), an.M(3.0f) + i6 + i2, an.M(5.0f) + i7 + i2);
                        int min = Math.min(A * 5, M);
                        r8bVar.d = min;
                        while (true) {
                            Stack stack = r8bVar.c;
                            if (r8bVar.h.size() + stack.size() < min) {
                                stack.push(new Object());
                            }
                        }
                        r8bVar.h(-1);
                        t8bVar.i.add(r8bVar);
                        i4++;
                    }
                    i3++;
                }
                t8bVar.a(new Canvas((Bitmap) x5bVarArr[0].b));
                t8bVar.g.setShader((BitmapShader) x5bVarArr[0].c);
                t8bVar.h = System.currentTimeMillis();
            }
            Paint paint = t8bVar.g;
            paint.setColorFilter(this.v);
            canvas.drawRect(bounds, paint);
            if (il6.e(128)) {
                ql2 e = ql2.e();
                ql2.d();
                e.c.add(this);
                t8b t8bVar2 = t8b.l;
                if (t8bVar2 == null) {
                    t8bVar2 = new t8b();
                    t8b.l = t8bVar2;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - t8bVar2.h > 32 && !t8bVar2.j) {
                    t8bVar2.h = currentTimeMillis;
                    t8bVar2.j = true;
                    t8bVar2.a.postRunnable(new s8b(t8bVar2, (t8bVar2.d + 1) % 2, (byte) 0));
                }
            }
        }
    }

    public final void e(Path path) {
        path.addCircle(this.k, this.l, x0h.a(this.n, 0.0f, 1.0f) * this.m, Path.Direction.CW);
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
                    this.a[i2].setColor(gr2.p(i, (int) (this.s * fArr[i2])));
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
        ValueAnimator duration = ValueAnimator.ofFloat(f6, f5).setDuration(x0h.a(this.m * 0.3f, 250.0f, 550.0f));
        this.r = duration;
        duration.setInterpolator(this.t);
        this.r.addUpdateListener(new tz0(this, alpha, (byte) 3));
        this.r.addListener(new e59(this, (byte) 29));
        this.r.start();
        invalidateSelf();
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.z;
        rectF.set(rect);
        rectF.inset(0.0f, an.M(2.5f));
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
            n8b n8bVar = (n8b) it.next();
            if (!getBounds().contains((int) n8bVar.a, (int) n8bVar.b)) {
                it.remove();
            }
            Stack stack = this.c;
            if (stack.size() < this.d) {
                stack.push(n8bVar);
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
