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
public class t99 extends Path {
    public static final int v = 0;
    public final vd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final qz2 j;
    public final gn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public s99 q;
    public final int r;
    public final zub s;
    public final int t;
    public final ArrayList u;

    public t99(final View view, final ViewParent viewParent, int i, ArrayList<ma7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new qz2();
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
                        int i5 = t99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = t99.v;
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
        }, 350L, 420L, t63.h);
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
            ma7 ma7Var = arrayList.get(i5);
            if (ma7Var != null && i2 <= ma7Var.r && i3 >= (i4 = ma7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = ma7Var.n;
                int min = Math.min(i3 - i6, ma7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (ma7Var.I && !ma7Var.J) {
                    if (ma7Var.V) {
                        M = bm.M(14.0f);
                    } else {
                        M = bm.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = ma7Var.q(arrayList) + ma7Var.f;
                if (ma7Var.J) {
                    f2 = bm.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !bm.M1(ma7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = ma7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (ma7Var.K && ma7Var.h()) {
                    this.m.add(Integer.valueOf(ma7Var.c));
                }
            }
        }
        d();
    }

    public static void b(qz2 qz2Var, s99 s99Var, float f, float f2, Rect rect, float f3) {
        zub zubVar;
        float f4;
        zub zubVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (s99Var.j != null) {
            f4 = zubVar.getX() - s99Var.k;
        } else {
            f4 = 0.0f;
        }
        if (s99Var.j != null) {
            f7 = zubVar2.getY() - s99Var.l;
        }
        float U1 = bm.U1(rect.left - f, s99Var.a + f4, f3);
        if (s99Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = s99Var.g + f7;
        }
        float U12 = bm.U1(f5, s99Var.c + f7, f3);
        float U13 = bm.U1(rect.right - f, s99Var.b + f4, f3);
        if (s99Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = s99Var.h + f7;
        }
        qz2Var.addRect(U1, U12, U13, bm.U1(f6, s99Var.d + f7, f3), Path.Direction.CW);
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
        zub zubVar = this.s;
        obj.j = zubVar;
        if (zubVar != null) {
            obj.k = zubVar.getX();
            obj.l = zubVar.getY();
        }
        s99 s99Var = this.q;
        if (s99Var != null) {
            float f11 = s99Var.d;
            s99Var.h = (f11 + f9) / 2.0f;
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
        qz2 qz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        qz2 qz2Var2 = this.j;
        vd2 vd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            qz2Var2.rewind();
            int X12 = vd2Var.X1(this.g);
            RectF rectF = bm.P;
            rectF.set(vd2Var.getBackgroundDrawableLeft(), vd2Var.W1(X12), vd2Var.getBackgroundDrawableRight(), vd2Var.V1(X12));
            bm.a2(rect2, rectF, e, rectF);
            qz2Var2.addRect(rectF, Path.Direction.CW);
            qz2Var2.a();
        } else if (this.e) {
            int X13 = bm.X1(e, bm.M(4.0f), 0);
            if (this.h != X13) {
                this.h = X13;
                paint.setPathEffect(new CornerPathEffect(X13));
            }
            qz2Var2.rewind();
            int d2 = vd2Var.d2(-this.c);
            RectF rectF2 = bm.P;
            rectF2.set(vd2Var.getBackgroundDrawableLeft(), vd2Var.W1(d2), vd2Var.getBackgroundDrawableRight(), vd2Var.V1(d2));
            bm.a2(rect2, rectF2, e, rectF2);
            qz2Var2.addRect(rectF2, Path.Direction.CW);
            qz2Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                qz2 qz2Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    s99 s99Var = (s99) arrayList2.get(i4);
                    if (qz2Var3 != null) {
                        if (s99Var.e) {
                            qz2Var3.a();
                        }
                        qz2 qz2Var4 = qz2Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(qz2Var4, s99Var, f, f2, rect3, f4);
                        qz2Var3 = qz2Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new qz2());
                    }
                    qz2Var3 = (qz2) arrayList.get(i3);
                    qz2Var3.rewind();
                    qz2 qz2Var42 = qz2Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(qz2Var42, s99Var, f, f2, rect32, f42);
                    qz2Var3 = qz2Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (qz2Var3 != null) {
                    qz2Var3.a();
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
            qz2Var2.rewind();
            while (i < arrayList2.size()) {
                qz2 qz2Var5 = qz2Var2;
                b(qz2Var5, (s99) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                qz2Var2 = qz2Var5;
            }
            qz2Var = qz2Var2;
            qz2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(qz2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        qz2Var = qz2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(qz2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                s99 s99Var = (s99) arrayList.get(i);
                if (i == 0 || ((s99) arrayList.get(i - 1)).i != s99Var.i) {
                    s99Var.e = true;
                    s99Var.c -= bm.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((s99) arrayList.get(i + 1)).i != s99Var.i) {
                    s99Var.f = true;
                    s99Var.d += bm.M(0.66f);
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

    public t99(vd2 vd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new qz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = vd2Var;
        this.k = new gn(0.0f, new fd2(vd2Var, (byte) 13), 350L, 420L, t63.h);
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

    public t99(vd2 vd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new qz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = vd2Var;
        this.k = new gn(0.0f, new fd2(vd2Var, (byte) 12), 350L, 420L, t63.h);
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

    public t99(final View view, final ViewParent viewParent, int i, bt9 bt9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new qz2();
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
                        int i5 = t99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = t99.v;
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
        }, 350L, 420L, t63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (bt9Var == null) {
            return;
        }
        ArrayList arrayList = bt9Var.n;
        int M = bm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            zub zubVar = (zub) arrayList.get(i4);
            Layout a = zubVar == null ? null : zubVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) bt9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = zubVar.getX();
                    this.o = zubVar.getY();
                    this.s = zubVar;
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
