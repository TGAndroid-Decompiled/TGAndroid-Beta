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
public class oa9 extends Path {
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
    public final a03 j;
    public final gn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public na9 q;
    public final int r;
    public final pwb s;
    public final int t;
    public final ArrayList u;

    public oa9(final View view, final ViewParent viewParent, int i, ArrayList<xa7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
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
                        int i5 = oa9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = oa9.v;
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
        }, 350L, 420L, f73.h);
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
            xa7 xa7Var = arrayList.get(i5);
            if (xa7Var != null && i2 <= xa7Var.r && i3 >= (i4 = xa7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = xa7Var.n;
                int min = Math.min(i3 - i6, xa7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (xa7Var.I && !xa7Var.J) {
                    if (xa7Var.V) {
                        M = bm.M(14.0f);
                    } else {
                        M = bm.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = xa7Var.q(arrayList) + xa7Var.f;
                if (xa7Var.J) {
                    f2 = bm.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !bm.M1(xa7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = xa7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (xa7Var.K && xa7Var.h()) {
                    this.m.add(Integer.valueOf(xa7Var.c));
                }
            }
        }
        d();
    }

    public static void b(a03 a03Var, na9 na9Var, float f, float f2, Rect rect, float f3) {
        pwb pwbVar;
        float f4;
        pwb pwbVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (na9Var.j != null) {
            f4 = pwbVar.getX() - na9Var.k;
        } else {
            f4 = 0.0f;
        }
        if (na9Var.j != null) {
            f7 = pwbVar2.getY() - na9Var.l;
        }
        float U1 = bm.U1(rect.left - f, na9Var.a + f4, f3);
        if (na9Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = na9Var.g + f7;
        }
        float U12 = bm.U1(f5, na9Var.c + f7, f3);
        float U13 = bm.U1(rect.right - f, na9Var.b + f4, f3);
        if (na9Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = na9Var.h + f7;
        }
        a03Var.addRect(U1, U12, U13, bm.U1(f6, na9Var.d + f7, f3), Path.Direction.CW);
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
        pwb pwbVar = this.s;
        obj.j = pwbVar;
        if (pwbVar != null) {
            obj.k = pwbVar.getX();
            obj.l = pwbVar.getY();
        }
        na9 na9Var = this.q;
        if (na9Var != null) {
            float f11 = na9Var.d;
            na9Var.h = (f11 + f9) / 2.0f;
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
        a03 a03Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        a03 a03Var2 = this.j;
        yd2 yd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            a03Var2.rewind();
            int X12 = yd2Var.X1(this.g);
            RectF rectF = bm.P;
            rectF.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.W1(X12), yd2Var.getBackgroundDrawableRight(), yd2Var.V1(X12));
            bm.a2(rect2, rectF, e, rectF);
            a03Var2.addRect(rectF, Path.Direction.CW);
            a03Var2.a();
        } else if (this.e) {
            int X13 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X13) {
                this.h = X13;
                paint.setPathEffect(new CornerPathEffect(X13));
            }
            a03Var2.rewind();
            int e2 = yd2Var.e2(-this.c);
            RectF rectF2 = bm.P;
            rectF2.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.W1(e2), yd2Var.getBackgroundDrawableRight(), yd2Var.V1(e2));
            bm.a2(rect2, rectF2, e, rectF2);
            a03Var2.addRect(rectF2, Path.Direction.CW);
            a03Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                a03 a03Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    na9 na9Var = (na9) arrayList2.get(i4);
                    if (a03Var3 != null) {
                        if (na9Var.e) {
                            a03Var3.a();
                        }
                        a03 a03Var4 = a03Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(a03Var4, na9Var, f, f2, rect3, f4);
                        a03Var3 = a03Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new a03());
                    }
                    a03Var3 = (a03) arrayList.get(i3);
                    a03Var3.rewind();
                    a03 a03Var42 = a03Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(a03Var42, na9Var, f, f2, rect32, f42);
                    a03Var3 = a03Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (a03Var3 != null) {
                    a03Var3.a();
                }
                int alpha = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha * f3), 31);
                paint.setAlpha(255);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha);
                canvas.restore();
                canvas.restore();
                return;
            }
            canvas.translate(f, f2);
            a03Var2.rewind();
            while (i < arrayList2.size()) {
                a03 a03Var5 = a03Var2;
                b(a03Var5, (na9) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                a03Var2 = a03Var5;
            }
            a03Var = a03Var2;
            a03Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(a03Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        a03Var = a03Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(a03Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                na9 na9Var = (na9) arrayList.get(i);
                if (i == 0 || ((na9) arrayList.get(i - 1)).i != na9Var.i) {
                    na9Var.e = true;
                    na9Var.c -= bm.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((na9) arrayList.get(i + 1)).i != na9Var.i) {
                    na9Var.f = true;
                    na9Var.d += bm.M(0.66f);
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

    public oa9(yd2 yd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new id2(yd2Var, (byte) 13), 350L, 420L, f73.h);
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

    public oa9(yd2 yd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = yd2Var;
        this.k = new gn(0.0f, new id2(yd2Var, (byte) 12), 350L, 420L, f73.h);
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

    public oa9(final View view, final ViewParent viewParent, int i, cu9 cu9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new a03();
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
                        int i5 = oa9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = oa9.v;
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
        }, 350L, 420L, f73.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (cu9Var == null) {
            return;
        }
        ArrayList arrayList = cu9Var.n;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            pwb pwbVar = (pwb) arrayList.get(i4);
            Layout a = pwbVar == null ? null : pwbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) cu9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = pwbVar.getX();
                    this.o = pwbVar.getY();
                    this.s = pwbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (bm.M1(a.getText())) {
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
