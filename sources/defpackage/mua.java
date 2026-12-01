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
import android.view.Choreographer;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
public final class mua extends Drawable {
    public static final short A;
    public static final byte B;
    public static final float[] C;
    public static final float[][] D;
    private static final Path E;
    public static Paint F;
    public static WeakHashMap G;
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
        if (wja.o() != 2) {
            s = 100;
        } else {
            s = 150;
        }
        A = s;
        if (wja.o() != 2) {
            b = 10;
        } else {
            b = 30;
        }
        B = b;
        C = new float[]{0.3f, 0.6f, 1.0f};
        D = (float[][]) Array.newInstance(Float.TYPE, 3, s * 5);
        E = new Path();
    }

    public mua() {
        float[] fArr = C;
        this.a = new Paint[fArr.length];
        this.b = new float[fArr.length];
        this.c = new Stack();
        this.e = new float[14];
        this.f = new int[fArr.length];
        this.h = new ArrayList();
        this.n = -1.0f;
        this.s = 255;
        this.t = new ob1((byte) 1);
        this.z = new RectF();
        for (int i = 0; i < fArr.length; i++) {
            this.a[i] = new Paint();
            Paint[] paintArr = this.a;
            if (i == 0) {
                paintArr[i].setStrokeWidth(gl.M(1.4f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            } else {
                paintArr[i].setStrokeWidth(gl.M(1.2f));
                this.a[i].setStyle(Paint.Style.STROKE);
                this.a[i].setStrokeCap(Paint.Cap.ROUND);
            }
            this.b[i] = this.a[i].getStrokeWidth() * 0.5f;
        }
        wja.o();
        i(0);
    }

    public static void a(View view, Layout layout, int i, int i2, Spanned spanned, Stack stack, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int i4;
        if (layout != null) {
            Object[] objArr = (xrb[]) spanned.getSpans(0, layout.getText().length(), xrb.class);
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
                    layout.getSelectionPath(spanStart, spanEnd, new hua(view, layout, stack, arrayList, i3, i4, arrayList2));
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
            Rect bounds = ((mua) arrayList.get(i)).getBounds();
            E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
        }
        canvas.clipPath(E, Region.Op.DIFFERENCE);
    }

    public static void g(Canvas canvas, Layout layout) {
        if (canvas instanceof ura) {
            int alpha = layout.getPaint().getAlpha();
            layout.getPaint().setAlpha((int) (alpha * 0.4f));
            WeakHashMap weakHashMap = G;
            if (weakHashMap == null) {
                weakHashMap = new WeakHashMap();
                G = weakHashMap;
            }
            ArrayList arrayList = (ArrayList) weakHashMap.get(layout);
            if (arrayList == null) {
                arrayList = new ArrayList();
                int lineCount = layout.getLineCount();
                for (int i = 0; i < lineCount; i++) {
                    arrayList.add(new RectF(layout.getLineLeft(i), layout.getLineTop(i), layout.getLineRight(i), layout.getLineBottom(i)));
                }
                G.put(layout, arrayList);
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                canvas.drawRect((RectF) arrayList.get(i2), layout.getPaint());
            }
            layout.getPaint().setAlpha(alpha);
            return;
        }
        layout.draw(canvas);
    }

    public static void h(View view, boolean z, int i, int i2, AtomicReference atomicReference, int i3, Layout layout, List list, Canvas canvas, boolean z2) {
        StaticLayout staticLayout;
        AtomicReference atomicReference2;
        xrb[] xrbVarArr;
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
                    xrb[] xrbVarArr2 = (xrb[]) spanned.getSpans(0, spanned.length(), xrb.class);
                    int i6 = 0;
                    while (i6 < Math.min(100, xrbVarArr2.length)) {
                        xrb xrbVar = xrbVarArr2[i6];
                        if (xrbVar.b()) {
                            int spanStart = spanned.getSpanStart(xrbVar);
                            int spanEnd = spanned.getSpanEnd(xrbVar);
                            vw3[] vw3VarArr = (vw3[]) spanned.getSpans(spanStart, spanEnd, vw3.class);
                            int length = vw3VarArr.length;
                            while (true) {
                                xrbVarArr = xrbVarArr2;
                                if (i5 >= length) {
                                    break;
                                }
                                vw3 vw3Var = vw3VarArr[i5];
                                spannableStringBuilder.setSpan(new wh2(vw3Var, (byte) 3), spanned.getSpanStart(vw3Var), spanned.getSpanEnd(vw3Var), spanned.getSpanFlags(xrbVar));
                                spannableStringBuilder.removeSpan(vw3Var);
                                i5++;
                                xrbVarArr2 = xrbVarArr;
                                i6 = i6;
                                length = length;
                                vw3VarArr = vw3VarArr;
                            }
                            i4 = i6;
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(0), spanStart, spanEnd, spanned.getSpanFlags(xrbVar));
                            spannableStringBuilder.removeSpan(xrbVar);
                        } else {
                            xrbVarArr = xrbVarArr2;
                            i4 = i6;
                        }
                        i6 = i4 + 1;
                        xrbVarArr2 = xrbVarArr;
                        i5 = 0;
                    }
                }
                if (i3 == 1) {
                    staticLayout = new StaticLayout(spannableStringBuilder, layout.getPaint(), layout.getWidth(), Layout.Alignment.ALIGN_CENTER, 1.0f, gl.M(1.66f), false);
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
                g(canvas, layout);
            }
            if (!list.isEmpty()) {
                E.rewind();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Rect bounds = ((mua) it.next()).getBounds();
                    E.addRect(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
                }
                int i7 = 0;
                if (!list.isEmpty() && ((mua) list.get(0)).n != -1.0f) {
                    canvas.save();
                    Path path = E;
                    canvas.clipPath(path);
                    path.rewind();
                    if (!list.isEmpty()) {
                        ((mua) list.get(0)).e(path);
                    }
                    canvas.clipPath(path);
                    canvas.translate(0.0f, -view.getPaddingTop());
                    g(canvas, layout);
                    canvas.restore();
                    i7 = 0;
                }
                if (((mua) list.get(i7)).n != -1.0f) {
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
                    mua muaVar = (mua) it2.next();
                    muaVar.u = z;
                    if (muaVar.i != view) {
                        muaVar.i = view;
                    }
                    boolean z4 = muaVar.p;
                    muaVar.p = false;
                    if (z4) {
                        if (i3 == 1) {
                            textPaint = layout.getPaint();
                        } else {
                            textPaint = etb.o2;
                        }
                        muaVar.i(yn2.f(Math.max(0.0f, muaVar.n), i, textPaint.getColor()));
                    } else {
                        muaVar.i(i);
                    }
                    muaVar.draw(canvas);
                }
                if (z3) {
                    Path path2 = E;
                    path2.rewind();
                    ((mua) list.get(0)).e(path2);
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
        g(canvas, layout);
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            oua ouaVar = oua.q;
            if (ouaVar == null) {
                ouaVar = new oua();
                oua.q = ouaVar;
            }
            int i2 = ouaVar.k;
            jl4[] jl4VarArr = ouaVar.c;
            if (jl4VarArr[0] == null) {
                jl4VarArr[0] = new jl4(i2);
                ouaVar.g = new Paint();
                ouaVar.i = new ArrayList(100);
                float f = i2;
                int i3 = (int) (f / 10.0f);
                int M = (int) ((f / gl.M(200.0f)) * 60.0f);
                int i4 = 0;
                while (true) {
                    if (i4 >= 10) {
                        break;
                    }
                    int i5 = 0;
                    for (int i6 = 10; i5 < i6; i6 = 10) {
                        mua muaVar = new mua();
                        muaVar.x = i2;
                        int i7 = i3 * i4;
                        int i8 = i3 * i5;
                        muaVar.setBounds(i7, i8 - gl.M(5.0f), gl.M(3.0f) + i7 + i3, gl.M(5.0f) + i8 + i3);
                        int min = Math.min(A * 5, M);
                        muaVar.d = min;
                        while (true) {
                            Stack stack = muaVar.c;
                            if (muaVar.h.size() + stack.size() < min) {
                                stack.push(new Object());
                            }
                        }
                        muaVar.i(-1);
                        ouaVar.i.add(muaVar);
                        i5++;
                    }
                    i4++;
                }
                i = 128;
                ouaVar.a(new Canvas((Bitmap) jl4VarArr[0].b), new Rect(0, 0, i2, i2));
                ouaVar.g.setShader((BitmapShader) jl4VarArr[0].c);
                ouaVar.h = System.currentTimeMillis();
            } else {
                i = 128;
                if (ouaVar.p && !mb6.e(128)) {
                    ouaVar.d = 0;
                    ouaVar.a(new Canvas((Bitmap) jl4VarArr[0].b), new Rect(0, 0, i2, i2));
                    ouaVar.g.setShader((BitmapShader) jl4VarArr[0].c);
                    ouaVar.h = System.currentTimeMillis();
                    ouaVar.p = false;
                }
            }
            Paint paint = ouaVar.g;
            paint.setColorFilter(this.v);
            canvas.drawRect(bounds, paint);
            if (mb6.e(i)) {
                li2 d = li2.d();
                li2.c();
                d.c.add(this);
                oua ouaVar2 = oua.q;
                if (ouaVar2 == null) {
                    ouaVar2 = new oua();
                    oua.q = ouaVar2;
                }
                int i9 = bounds.left;
                int i10 = ouaVar2.k;
                int i11 = ((i9 % i10) + i10) % i10;
                int i12 = ((bounds.top % i10) + i10) % i10;
                int min2 = Math.min(bounds.width(), i10) + i11;
                int min3 = Math.min(bounds.height(), i10) + i12;
                Rect rect = ouaVar2.m;
                rect.union(i11, i12, Math.min(min2, i10), Math.min(min3, i10));
                if (min2 > i10) {
                    rect.union(0, i12, min2 - i10, Math.min(min3, i10));
                }
                if (min3 > i10) {
                    rect.union(i11, 0, Math.min(min2, i10), min3 - i10);
                }
                if (min2 > i10 && min3 > i10) {
                    rect.union(0, 0, min2 - i10, min3 - i10);
                }
                if (!ouaVar2.l && !rect.isEmpty()) {
                    ouaVar2.l = true;
                    Choreographer.getInstance().postFrameCallback(ouaVar2.n);
                }
            }
        }
    }

    public final void e(Path path) {
        path.addCircle(this.k, this.l, bze.a(this.n, 0.0f, 1.0f) * this.m, Path.Direction.CW);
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

    public final void i(int i) {
        if (this.w != i) {
            int i2 = 0;
            while (true) {
                float[] fArr = C;
                if (i2 < fArr.length) {
                    this.a[i2].setColor(yn2.o(i, (int) (this.s * fArr[i2])));
                    i2++;
                } else {
                    this.v = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                    this.w = i;
                    return;
                }
            }
        }
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        View view = this.i;
        if (view != null) {
            if (view.getParent() != null && this.u) {
                ((View) view.getParent()).invalidate();
            } else if (view instanceof tf0) {
                ((tf0) view).p();
            } else {
                view.invalidate();
            }
        }
    }

    public final void j(float f, float f2, float f3) {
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

    public final void k(float f, float f2, float f3, boolean z) {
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
        ValueAnimator duration = ValueAnimator.ofFloat(f6, f5).setDuration(bze.a(this.m * 0.3f, 250.0f, 550.0f));
        this.r = duration;
        duration.setInterpolator(this.t);
        this.r.addUpdateListener(new ox0(this, alpha, (byte) 4));
        this.r.addListener(new za9(this, (byte) 19));
        this.r.start();
        invalidateSelf();
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.z;
        rectF.set(rect);
        rectF.inset(0.0f, gl.M(2.5f));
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
            iua iuaVar = (iua) it.next();
            if (!getBounds().contains((int) iuaVar.a, (int) iuaVar.b)) {
                it.remove();
            }
            Stack stack = this.c;
            if (stack.size() < this.d) {
                stack.push(iuaVar);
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
