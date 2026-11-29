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
public class b49 extends Path {
    public static final int v = 0;
    public final bd2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final py2 j;
    public final mn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public a49 q;
    public final int r;
    public final mpb s;
    public final int t;
    public final ArrayList u;

    public b49(final View view, final ViewParent viewParent, int i, ArrayList<p67> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int L;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new mn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = b49.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = b49.v;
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
        }, 350L, 420L, r53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int L2 = hm.L(4.0f);
        this.h = L2;
        paint.setPathEffect(new CornerPathEffect(L2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            p67 p67Var = arrayList.get(i5);
            if (p67Var != null && i2 <= p67Var.r && i3 >= (i4 = p67Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = p67Var.n;
                int min = Math.min(i3 - i6, p67Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (p67Var.I && !p67Var.J) {
                    if (p67Var.V) {
                        L = hm.L(14.0f);
                    } else {
                        L = hm.L(10.0f);
                    }
                    this.n = f3 + L;
                }
                this.o = p67Var.o(arrayList) + p67Var.f;
                if (p67Var.J) {
                    f2 = hm.L(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !hm.J1(p67Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = p67Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (p67Var.K && p67Var.f()) {
                    this.m.add(Integer.valueOf(p67Var.c));
                }
            }
        }
        d();
    }

    public static void b(py2 py2Var, a49 a49Var, float f, float f2, Rect rect, float f3) {
        mpb mpbVar;
        float f4;
        mpb mpbVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (a49Var.j != null) {
            f4 = mpbVar.getX() - a49Var.k;
        } else {
            f4 = 0.0f;
        }
        if (a49Var.j != null) {
            f7 = mpbVar2.getY() - a49Var.l;
        }
        float R1 = hm.R1(rect.left - f, a49Var.a + f4, f3);
        if (a49Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = a49Var.g + f7;
        }
        float R12 = hm.R1(f5, a49Var.c + f7, f3);
        float R13 = hm.R1(rect.right - f, a49Var.b + f4, f3);
        if (a49Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = a49Var.h + f7;
        }
        py2Var.addRect(R1, R12, R13, hm.R1(f6, a49Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - hm.L(3.0f);
        obj.b = f10 + hm.L(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        mpb mpbVar = this.s;
        obj.j = mpbVar;
        if (mpbVar != null) {
            obj.k = mpbVar.getX();
            obj.l = mpbVar.getY();
        }
        a49 a49Var = this.q;
        if (a49Var != null) {
            float f11 = a49Var.d;
            a49Var.h = (f11 + f9) / 2.0f;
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
        py2 py2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        py2 py2Var2 = this.j;
        bd2 bd2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int U1 = hm.U1(e, hm.L(4.0f), 0);
            if (this.h != U1) {
                this.h = U1;
                paint.setPathEffect(new CornerPathEffect(U1));
            }
            py2Var2.rewind();
            int Y1 = bd2Var.Y1(this.g);
            RectF rectF = hm.P;
            rectF.set(bd2Var.getBackgroundDrawableLeft(), bd2Var.X1(Y1), bd2Var.getBackgroundDrawableRight(), bd2Var.W1(Y1));
            hm.W1(rect2, rectF, e, rectF);
            py2Var2.addRect(rectF, Path.Direction.CW);
            py2Var2.a();
        } else if (this.e) {
            int U12 = hm.U1(e, hm.L(4.0f), 0);
            if (this.h != U12) {
                this.h = U12;
                paint.setPathEffect(new CornerPathEffect(U12));
            }
            py2Var2.rewind();
            int e2 = bd2Var.e2(-this.c);
            RectF rectF2 = hm.P;
            rectF2.set(bd2Var.getBackgroundDrawableLeft(), bd2Var.X1(e2), bd2Var.getBackgroundDrawableRight(), bd2Var.W1(e2));
            hm.W1(rect2, rectF2, e, rectF2);
            py2Var2.addRect(rectF2, Path.Direction.CW);
            py2Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                py2 py2Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    a49 a49Var = (a49) arrayList2.get(i4);
                    if (py2Var3 != null) {
                        if (a49Var.e) {
                            py2Var3.a();
                        }
                        py2 py2Var4 = py2Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(py2Var4, a49Var, f, f2, rect3, f4);
                        py2Var3 = py2Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new py2());
                    }
                    py2Var3 = (py2) arrayList.get(i3);
                    py2Var3.rewind();
                    py2 py2Var42 = py2Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(py2Var42, a49Var, f, f2, rect32, f42);
                    py2Var3 = py2Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (py2Var3 != null) {
                    py2Var3.a();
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
            py2Var2.rewind();
            while (i < arrayList2.size()) {
                py2 py2Var5 = py2Var2;
                b(py2Var5, (a49) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                py2Var2 = py2Var5;
            }
            py2Var = py2Var2;
            py2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(py2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        py2Var = py2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(py2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                a49 a49Var = (a49) arrayList.get(i);
                if (i == 0 || ((a49) arrayList.get(i - 1)).i != a49Var.i) {
                    a49Var.e = true;
                    a49Var.c -= hm.L(0.66f);
                }
                if (i == arrayList.size() - 1 || ((a49) arrayList.get(i + 1)).i != a49Var.i) {
                    a49Var.f = true;
                    a49Var.d += hm.L(0.66f);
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

    public b49(bd2 bd2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bd2Var;
        this.k = new mn(0.0f, new mc2(bd2Var, (byte) 13), 350L, 420L, r53.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
    }

    public b49(bd2 bd2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bd2Var;
        this.k = new mn(0.0f, new mc2(bd2Var, (byte) 12), 350L, 420L, r53.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
    }

    public b49(final View view, final ViewParent viewParent, int i, zn9 zn9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new py2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new mn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = b49.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = b49.v;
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
        }, 350L, 420L, r53.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (zn9Var == null) {
            return;
        }
        ArrayList arrayList = zn9Var.n;
        int L = hm.L(4.0f);
        this.h = L;
        paint.setPathEffect(new CornerPathEffect(L));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            mpb mpbVar = (mpb) arrayList.get(i4);
            Layout a = mpbVar == null ? null : mpbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) zn9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = mpbVar.getX();
                    this.o = mpbVar.getY();
                    this.s = mpbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (hm.J1(a.getText())) {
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
