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
public class k99 extends Path {
    public static final int v = 0;
    public final td2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final nz2 j;
    public final fn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public j99 q;
    public final int r;
    public final vub s;
    public final int t;
    public final ArrayList u;

    public k99(final View view, final ViewParent viewParent, int i, ArrayList<z97> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new fn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = k99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = k99.v;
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
        }, 350L, 420L, r63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = am.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            z97 z97Var = arrayList.get(i5);
            if (z97Var != null && i2 <= z97Var.r && i3 >= (i4 = z97Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = z97Var.n;
                int min = Math.min(i3 - i6, z97Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (z97Var.I && !z97Var.J) {
                    if (z97Var.V) {
                        M = am.M(14.0f);
                    } else {
                        M = am.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = z97Var.q(arrayList) + z97Var.f;
                if (z97Var.J) {
                    f2 = am.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !am.M1(z97Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = z97Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (z97Var.K && z97Var.h()) {
                    this.m.add(Integer.valueOf(z97Var.c));
                }
            }
        }
        d();
    }

    public static void b(nz2 nz2Var, j99 j99Var, float f, float f2, Rect rect, float f3) {
        vub vubVar;
        float f4;
        vub vubVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (j99Var.j != null) {
            f4 = vubVar.getX() - j99Var.k;
        } else {
            f4 = 0.0f;
        }
        if (j99Var.j != null) {
            f7 = vubVar2.getY() - j99Var.l;
        }
        float U1 = am.U1(rect.left - f, j99Var.a + f4, f3);
        if (j99Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = j99Var.g + f7;
        }
        float U12 = am.U1(f5, j99Var.c + f7, f3);
        float U13 = am.U1(rect.right - f, j99Var.b + f4, f3);
        if (j99Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = j99Var.h + f7;
        }
        nz2Var.addRect(U1, U12, U13, am.U1(f6, j99Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - am.M(3.0f);
        obj.b = f10 + am.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        vub vubVar = this.s;
        obj.j = vubVar;
        if (vubVar != null) {
            obj.k = vubVar.getX();
            obj.l = vubVar.getY();
        }
        j99 j99Var = this.q;
        if (j99Var != null) {
            float f11 = j99Var.d;
            j99Var.h = (f11 + f9) / 2.0f;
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
        nz2 nz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        nz2 nz2Var2 = this.j;
        td2 td2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = am.X1(e, am.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            nz2Var2.rewind();
            int a2 = td2Var.a2(this.g);
            RectF rectF = am.P;
            rectF.set(td2Var.getBackgroundDrawableLeft(), td2Var.Z1(a2), td2Var.getBackgroundDrawableRight(), td2Var.Y1(a2));
            am.a2(rect2, rectF, e, rectF);
            nz2Var2.addRect(rectF, Path.Direction.CW);
            nz2Var2.a();
        } else if (this.e) {
            int X12 = am.X1(e, am.M(4.0f), 0);
            if (this.h != X12) {
                this.h = X12;
                paint.setPathEffect(new CornerPathEffect(X12));
            }
            nz2Var2.rewind();
            int g2 = td2Var.g2(-this.c);
            RectF rectF2 = am.P;
            rectF2.set(td2Var.getBackgroundDrawableLeft(), td2Var.Z1(g2), td2Var.getBackgroundDrawableRight(), td2Var.Y1(g2));
            am.a2(rect2, rectF2, e, rectF2);
            nz2Var2.addRect(rectF2, Path.Direction.CW);
            nz2Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                nz2 nz2Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    j99 j99Var = (j99) arrayList2.get(i4);
                    if (nz2Var3 != null) {
                        if (j99Var.e) {
                            nz2Var3.a();
                        }
                        nz2 nz2Var4 = nz2Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(nz2Var4, j99Var, f, f2, rect3, f4);
                        nz2Var3 = nz2Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new nz2());
                    }
                    nz2Var3 = (nz2) arrayList.get(i3);
                    nz2Var3.rewind();
                    nz2 nz2Var42 = nz2Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(nz2Var42, j99Var, f, f2, rect32, f42);
                    nz2Var3 = nz2Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (nz2Var3 != null) {
                    nz2Var3.a();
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
            nz2Var2.rewind();
            while (i < arrayList2.size()) {
                nz2 nz2Var5 = nz2Var2;
                b(nz2Var5, (j99) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                nz2Var2 = nz2Var5;
            }
            nz2Var = nz2Var2;
            nz2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(nz2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        nz2Var = nz2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(nz2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                j99 j99Var = (j99) arrayList.get(i);
                if (i == 0 || ((j99) arrayList.get(i - 1)).i != j99Var.i) {
                    j99Var.e = true;
                    j99Var.c -= am.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((j99) arrayList.get(i + 1)).i != j99Var.i) {
                    j99Var.f = true;
                    j99Var.d += am.M(0.66f);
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

    public k99(td2 td2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = td2Var;
        this.k = new fn(0.0f, new dd2(td2Var, (byte) 13), 350L, 420L, r63.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public k99(td2 td2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = td2Var;
        this.k = new fn(0.0f, new dd2(td2Var, (byte) 12), 350L, 420L, r63.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public k99(final View view, final ViewParent viewParent, int i, us9 us9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new nz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new fn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = k99.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = k99.v;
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
        }, 350L, 420L, r63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (us9Var == null) {
            return;
        }
        ArrayList arrayList = us9Var.n;
        int M = am.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vub vubVar = (vub) arrayList.get(i4);
            Layout a = vubVar == null ? null : vubVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) us9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = vubVar.getX();
                    this.o = vubVar.getY();
                    this.s = vubVar;
                    this.q = null;
                    int size = this.l.size();
                    if (am.M1(a.getText())) {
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
