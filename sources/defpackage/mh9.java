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
public class mh9 extends Path {
    public static final int v = 0;
    public final bf2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final f13 j;
    public final hn k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public lh9 q;
    public final int r;
    public final u4c s;
    public final int t;
    public final ArrayList u;

    public mh9(final View view, final ViewParent viewParent, int i, ArrayList<rg7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new hn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = mh9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = mh9.v;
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
        }, 350L, 420L, i83.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = cm.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            rg7 rg7Var = arrayList.get(i5);
            if (rg7Var != null && i2 <= rg7Var.r && i3 >= (i4 = rg7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = rg7Var.n;
                int min = Math.min(i3 - i6, rg7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (rg7Var.L && !rg7Var.M) {
                    if (rg7Var.Y) {
                        M = cm.M(14.0f);
                    } else {
                        M = cm.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = rg7Var.q(arrayList) + rg7Var.f;
                if (rg7Var.M) {
                    f2 = cm.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !cm.M1(rg7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = rg7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (rg7Var.N && rg7Var.h()) {
                    this.m.add(Integer.valueOf(rg7Var.c));
                }
            }
        }
        d();
    }

    public static void b(f13 f13Var, lh9 lh9Var, float f, float f2, Rect rect, float f3) {
        u4c u4cVar;
        float f4;
        u4c u4cVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (lh9Var.j != null) {
            f4 = u4cVar.getX() - lh9Var.k;
        } else {
            f4 = 0.0f;
        }
        if (lh9Var.j != null) {
            f7 = u4cVar2.getY() - lh9Var.l;
        }
        float U1 = cm.U1(rect.left - f, lh9Var.a + f4, f3);
        if (lh9Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = lh9Var.g + f7;
        }
        float U12 = cm.U1(f5, lh9Var.c + f7, f3);
        float U13 = cm.U1(rect.right - f, lh9Var.b + f4, f3);
        if (lh9Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = lh9Var.h + f7;
        }
        f13Var.addRect(U1, U12, U13, cm.U1(f6, lh9Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - cm.M(3.0f);
        obj.b = f10 + cm.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        u4c u4cVar = this.s;
        obj.j = u4cVar;
        if (u4cVar != null) {
            obj.k = u4cVar.getX();
            obj.l = u4cVar.getY();
        }
        lh9 lh9Var = this.q;
        if (lh9Var != null) {
            float f11 = lh9Var.d;
            lh9Var.h = (f11 + f9) / 2.0f;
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
        f13 f13Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        f13 f13Var2 = this.j;
        bf2 bf2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int X1 = cm.X1(e, cm.M(4.0f), 0);
            if (this.h != X1) {
                this.h = X1;
                paint.setPathEffect(new CornerPathEffect(X1));
            }
            f13Var2.rewind();
            int Y1 = bf2Var.Y1(this.g);
            RectF rectF = cm.P;
            rectF.set(bf2Var.getBackgroundDrawableLeft(), bf2Var.X1(Y1), bf2Var.getBackgroundDrawableRight(), bf2Var.W1(Y1));
            cm.a2(rect2, rectF, e, rectF);
            f13Var2.addRect(rectF, Path.Direction.CW);
            f13Var2.a();
        } else if (this.e) {
            int X12 = cm.X1(e, cm.M(4.0f), 0);
            if (this.h != X12) {
                this.h = X12;
                paint.setPathEffect(new CornerPathEffect(X12));
            }
            f13Var2.rewind();
            int f22 = bf2Var.f2(-this.c);
            RectF rectF2 = cm.P;
            rectF2.set(bf2Var.getBackgroundDrawableLeft(), bf2Var.X1(f22), bf2Var.getBackgroundDrawableRight(), bf2Var.W1(f22));
            cm.a2(rect2, rectF2, e, rectF2);
            f13Var2.addRect(rectF2, Path.Direction.CW);
            f13Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                f13 f13Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    lh9 lh9Var = (lh9) arrayList2.get(i4);
                    if (f13Var3 != null) {
                        if (lh9Var.e) {
                            f13Var3.a();
                        }
                        f13 f13Var4 = f13Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(f13Var4, lh9Var, f, f2, rect3, f4);
                        f13Var3 = f13Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new f13());
                    }
                    f13Var3 = (f13) arrayList.get(i3);
                    f13Var3.rewind();
                    f13 f13Var42 = f13Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(f13Var42, lh9Var, f, f2, rect32, f42);
                    f13Var3 = f13Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (f13Var3 != null) {
                    f13Var3.a();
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
            f13Var2.rewind();
            while (i < arrayList2.size()) {
                f13 f13Var5 = f13Var2;
                b(f13Var5, (lh9) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                f13Var2 = f13Var5;
            }
            f13Var = f13Var2;
            f13Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(f13Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        f13Var = f13Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(f13Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                lh9 lh9Var = (lh9) arrayList.get(i);
                if (i == 0 || ((lh9) arrayList.get(i - 1)).i != lh9Var.i) {
                    lh9Var.e = true;
                    lh9Var.c -= cm.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((lh9) arrayList.get(i + 1)).i != lh9Var.i) {
                    lh9Var.f = true;
                    lh9Var.d += cm.M(0.66f);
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

    public mh9(bf2 bf2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bf2Var;
        this.k = new hn(0.0f, new le2(bf2Var, (byte) 14), 350L, 420L, i83.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mh9(bf2 bf2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = bf2Var;
        this.k = new hn(0.0f, new le2(bf2Var, (byte) 13), 350L, 420L, i83.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public mh9(final View view, final ViewParent viewParent, int i, d1a d1aVar, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new hn(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = mh9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = mh9.v;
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
        }, 350L, 420L, i83.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (d1aVar == null) {
            return;
        }
        ArrayList arrayList = d1aVar.n;
        int M = cm.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            u4c u4cVar = (u4c) arrayList.get(i4);
            Layout a = u4cVar == null ? null : u4cVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) d1aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = u4cVar.getX();
                    this.o = u4cVar.getY();
                    this.s = u4cVar;
                    this.q = null;
                    int size = this.l.size();
                    if (cm.M1(a.getText())) {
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
