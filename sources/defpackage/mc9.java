package defpackage;

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public class mc9 extends Path {
    public static final int v = 0;
    public final yd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final xz2 j;
    public final gn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public lc9 q;
    public final int r;
    public final azb s;
    public final int t;
    public final ArrayList u;

    public mc9(final View view, final ViewParent viewParent, int i, ArrayList<cc7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new gn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                }
            }
        }, 350L, 420L, a73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = bm.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            cc7 cc7Var = arrayList.get(i5);
            if (cc7Var != null && i2 <= cc7Var.r && i3 >= (i4 = cc7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = cc7Var.n;
                int min = Math.min(i3 - i6, cc7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (cc7Var.I && !cc7Var.J) {
                    if (cc7Var.V) {
                        M = bm.M(14.0f);
                    } else {
                        M = bm.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = cc7Var.q(arrayList) + cc7Var.f;
                if (cc7Var.J) {
                    f2 = bm.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !bm.N1(cc7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = cc7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (cc7Var.K && cc7Var.h()) {
                    this.m.add(Integer.valueOf(cc7Var.c));
                }
            }
        }
        d();
    }

    public static void b(xz2 xz2Var, lc9 lc9Var, float f, float f2, Rect rect, float f3) {
        azb azbVar;
        float f4;
        azb azbVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (lc9Var.j != null) {
            f4 = azbVar.getX() - lc9Var.k;
        } else {
            f4 = 0.0f;
        }
        if (lc9Var.j != null) {
            f7 = azbVar2.getY() - lc9Var.l;
        }
        float V1 = bm.V1(rect.left - f, lc9Var.a + f4, f3);
        if (lc9Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = lc9Var.g + f7;
        }
        float V12 = bm.V1(f5, lc9Var.c + f7, f3);
        float V13 = bm.V1(rect.right - f, lc9Var.b + f4, f3);
        if (lc9Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = lc9Var.h + f7;
        }
        xz2Var.addRect(V1, V12, V13, bm.V1(f6, lc9Var.d + f7, f3), Path.Direction.CW);
    }

    public final void a(float f, float f2, float f3, float f4) {
        if (f >= f3) {
            return;
        }
        float f5 = this.p;
        float max = Math.max(f5, f);
        float max2 = Math.max(f5, f3);
        float f6 = this.n;
        float f7 = max + f6;
        float f8 = this.o;
        float f9 = f2 + f8;
        float f10 = max2 + f6;
        ?? obj = new Object();
        obj.a = f7 - bm.M(3.0f);
        obj.b = f10 + bm.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        azb azbVar = this.s;
        obj.j = azbVar;
        if (azbVar != null) {
            obj.k = azbVar.getX();
            obj.l = azbVar.getY();
        }
        lc9 lc9Var = this.q;
        if (lc9Var != null) {
            float f11 = lc9Var.d;
            lc9Var.h = (f11 + f9) / 2.0f;
            obj.g = (f11 + f9) / 2.0f;
        }
        this.l.add(obj);
        this.q = obj;
    }

    @Override
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        xz2 xz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        xz2 xz2Var2 = this.j;
        yd2 yd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = bm.Y1(f4, bm.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            xz2Var2.rewind();
            int b2 = yd2Var.b2(this.g);
            RectF rectF = bm.P;
            rectF.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.a2(b2), yd2Var.getBackgroundDrawableRight(), yd2Var.Z1(b2));
            bm.b2(rect2, rectF, f4, rectF);
            xz2Var2.addRect(rectF, Path.Direction.CW);
            xz2Var2.a();
        } else if (this.e) {
            int Y12 = bm.Y1(f4, bm.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            xz2Var2.rewind();
            int i2 = yd2Var.i2(-this.c);
            RectF rectF2 = bm.P;
            rectF2.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.a2(i2), yd2Var.getBackgroundDrawableRight(), yd2Var.Z1(i2));
            bm.b2(rect2, rectF2, f4, rectF2);
            xz2Var2.addRect(rectF2, Path.Direction.CW);
            xz2Var2.a();
        } else {
            int i3 = this.t;
            ArrayList arrayList2 = this.l;
            if (i3 > 1) {
                canvas.translate(f, f2);
                xz2 xz2Var3 = null;
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i5 >= size) {
                        break;
                    }
                    lc9 lc9Var = (lc9) arrayList2.get(i5);
                    if (xz2Var3 != null) {
                        if (lc9Var.e) {
                            xz2Var3.a();
                        }
                        xz2 xz2Var4 = xz2Var3;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(xz2Var4, lc9Var, f, f2, rect3, f5);
                        xz2Var3 = xz2Var4;
                        rect2 = rect3;
                        f4 = f5;
                        i5++;
                    }
                    i4++;
                    if (i4 >= arrayList.size()) {
                        arrayList.add(new xz2());
                    }
                    xz2Var3 = (xz2) arrayList.get(i4);
                    xz2Var3.rewind();
                    xz2 xz2Var42 = xz2Var3;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(xz2Var42, lc9Var, f, f2, rect32, f52);
                    xz2Var3 = xz2Var42;
                    rect2 = rect32;
                    f4 = f52;
                    i5++;
                }
                if (xz2Var3 != null) {
                    xz2Var3.a();
                }
                int alpha = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha * f3), 31);
                paint.setAlpha(255);
                while (i <= i4) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha);
                canvas.restore();
                canvas.restore();
                return;
            }
            canvas.translate(f, f2);
            xz2Var2.rewind();
            while (i < arrayList2.size()) {
                xz2 xz2Var5 = xz2Var2;
                b(xz2Var5, (lc9) arrayList2.get(i), f, f2, rect2, f4);
                i++;
                rect2 = rect;
                xz2Var2 = xz2Var5;
            }
            xz2Var = xz2Var2;
            xz2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(xz2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        xz2Var = xz2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(xz2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                lc9 lc9Var = (lc9) arrayList.get(i);
                if (i == 0 || ((lc9) arrayList.get(i - 1)).i != lc9Var.i) {
                    lc9Var.e = true;
                    lc9Var.c -= bm.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((lc9) arrayList.get(i + 1)).i != lc9Var.i) {
                    lc9Var.f = true;
                    lc9Var.d += bm.M(0.66f);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void e(Layout layout, int i, int i2) {
        float lineLeft;
        float lineRight;
        if (i != i2) {
            if (i2 < i) {
                i2 = i;
                i = i2;
            }
            int lineForOffset = layout.getLineForOffset(i);
            int lineForOffset2 = layout.getLineForOffset(i2);
            for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
                int lineStart = layout.getLineStart(i3);
                int lineEnd = layout.getLineEnd(i3);
                if (lineEnd != lineStart && (lineStart + 1 != lineEnd || !Character.isWhitespace(layout.getText().charAt(lineStart)))) {
                    if (i3 == lineForOffset && i > lineStart) {
                        lineLeft = layout.getPrimaryHorizontal(i);
                    } else {
                        lineLeft = layout.getLineLeft(i3);
                    }
                    if (i3 == lineForOffset2 && i2 < lineEnd) {
                        lineRight = layout.getPrimaryHorizontal(i2);
                    } else {
                        lineRight = layout.getLineRight(i3);
                    }
                    a(Math.min(lineLeft, lineRight), layout.getLineTop(i3), Math.max(lineLeft, lineRight), layout.getLineBottom(i3));
                }
            }
        }
    }

    public mc9(yd2 yd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new hd2(yd2Var, (byte) 13), 350L, 420L, a73.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mc9(yd2 yd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new hd2(yd2Var, (byte) 12), 350L, 420L, a73.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mc9(final View view, final ViewParent viewParent, int i, aw9 aw9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new xz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new gn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = mc9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                }
            }
        }, 350L, 420L, a73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (aw9Var == null) {
            return;
        }
        ArrayList arrayList = aw9Var.n;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            azb azbVar = (azb) arrayList.get(i4);
            Layout a = azbVar == null ? null : azbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) aw9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = azbVar.getX();
                    this.o = azbVar.getY();
                    this.s = azbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (bm.N1(a.getText())) {
                        a.getSelectionPath(j, j2, this);
                    } else {
                        e(a, j, j2);
                    }
                    if (this.l.size() > size) {
                        this.r++;
                    }
                }
            }
        }
        this.t = Math.max(1, this.r);
        d();
    }
}
