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
public class bj9 extends Path {
    public static final int v = 0;
    public final wf2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final z13 j;
    public final go k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public aj9 q;
    public final int r;
    public final aqd s;
    public final int t;
    public final ArrayList u;

    public bj9(final View view, final ViewParent viewParent, int i, ArrayList<sh7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new z13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new go(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = bj9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = bj9.v;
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
        }, 350L, 420L, d93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = an.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            sh7 sh7Var = arrayList.get(i5);
            if (sh7Var != null && i2 <= sh7Var.r && i3 >= (i4 = sh7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = sh7Var.n;
                int min = Math.min(i3 - i6, sh7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (sh7Var.L && !sh7Var.M) {
                    if (sh7Var.Y) {
                        M = an.M(14.0f);
                    } else {
                        M = an.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = sh7Var.q(arrayList) + sh7Var.f;
                if (sh7Var.M) {
                    f2 = an.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !an.N1(sh7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = sh7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (sh7Var.N && sh7Var.h()) {
                    this.m.add(Integer.valueOf(sh7Var.c));
                }
            }
        }
        d();
    }

    public static void b(z13 z13Var, aj9 aj9Var, float f, float f2, Rect rect, float f3) {
        aqd aqdVar;
        float f4;
        aqd aqdVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (aj9Var.j != null) {
            f4 = aqdVar.getX() - aj9Var.k;
        } else {
            f4 = 0.0f;
        }
        if (aj9Var.j != null) {
            f7 = aqdVar2.getY() - aj9Var.l;
        }
        float V1 = an.V1(rect.left - f, aj9Var.a + f4, f3);
        if (aj9Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = aj9Var.g + f7;
        }
        float V12 = an.V1(f5, aj9Var.c + f7, f3);
        float V13 = an.V1(rect.right - f, aj9Var.b + f4, f3);
        if (aj9Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = aj9Var.h + f7;
        }
        z13Var.addRect(V1, V12, V13, an.V1(f6, aj9Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - an.M(3.0f);
        obj.b = f10 + an.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        aqd aqdVar = this.s;
        obj.j = aqdVar;
        if (aqdVar != null) {
            obj.k = aqdVar.getX();
            obj.l = aqdVar.getY();
        }
        aj9 aj9Var = this.q;
        if (aj9Var != null) {
            float f11 = aj9Var.d;
            aj9Var.h = (f11 + f9) / 2.0f;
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
        z13 z13Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        z13 z13Var2 = this.j;
        wf2 wf2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = an.Y1(f4, an.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            z13Var2.rewind();
            int c2 = wf2Var.c2(this.g);
            RectF rectF = an.P;
            rectF.set(wf2Var.getBackgroundDrawableLeft(), wf2Var.b2(c2), wf2Var.getBackgroundDrawableRight(), wf2Var.a2(c2));
            an.b2(rect2, rectF, f4, rectF);
            z13Var2.addRect(rectF, Path.Direction.CW);
            z13Var2.a();
        } else if (this.e) {
            int Y12 = an.Y1(f4, an.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            z13Var2.rewind();
            int j2 = wf2Var.j2(-this.c);
            RectF rectF2 = an.P;
            rectF2.set(wf2Var.getBackgroundDrawableLeft(), wf2Var.b2(j2), wf2Var.getBackgroundDrawableRight(), wf2Var.a2(j2));
            an.b2(rect2, rectF2, f4, rectF2);
            z13Var2.addRect(rectF2, Path.Direction.CW);
            z13Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                z13 z13Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    aj9 aj9Var = (aj9) arrayList2.get(i4);
                    if (z13Var3 != null) {
                        if (aj9Var.e) {
                            z13Var3.a();
                        }
                        z13 z13Var4 = z13Var3;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(z13Var4, aj9Var, f, f2, rect3, f5);
                        z13Var3 = z13Var4;
                        rect2 = rect3;
                        f4 = f5;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new z13());
                    }
                    z13Var3 = (z13) arrayList.get(i3);
                    z13Var3.rewind();
                    z13 z13Var42 = z13Var3;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(z13Var42, aj9Var, f, f2, rect32, f52);
                    z13Var3 = z13Var42;
                    rect2 = rect32;
                    f4 = f52;
                    i4++;
                }
                if (z13Var3 != null) {
                    z13Var3.a();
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
            z13Var2.rewind();
            while (i < arrayList2.size()) {
                z13 z13Var5 = z13Var2;
                b(z13Var5, (aj9) arrayList2.get(i), f, f2, rect2, f4);
                i++;
                rect2 = rect;
                z13Var2 = z13Var5;
            }
            z13Var = z13Var2;
            z13Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(z13Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        z13Var = z13Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(z13Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                aj9 aj9Var = (aj9) arrayList.get(i);
                if (i == 0 || ((aj9) arrayList.get(i - 1)).i != aj9Var.i) {
                    aj9Var.e = true;
                    aj9Var.c -= an.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((aj9) arrayList.get(i + 1)).i != aj9Var.i) {
                    aj9Var.f = true;
                    aj9Var.d += an.M(0.66f);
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

    public bj9(wf2 wf2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new z13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = wf2Var;
        this.k = new go(0.0f, new ef2(wf2Var, (byte) 14), 350L, 420L, d93.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public bj9(wf2 wf2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new z13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = wf2Var;
        this.k = new go(0.0f, new ef2(wf2Var, (byte) 13), 350L, 420L, d93.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public bj9(final View view, final ViewParent viewParent, int i, m2a m2aVar, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new z13();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new go(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = bj9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = bj9.v;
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
        }, 350L, 420L, d93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (m2aVar == null) {
            return;
        }
        ArrayList arrayList = m2aVar.n;
        int M = an.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            aqd aqdVar = (aqd) arrayList.get(i4);
            Layout a = aqdVar == null ? null : aqdVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) m2aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = aqdVar.getX();
                    this.o = aqdVar.getY();
                    this.s = aqdVar;
                    this.q = null;
                    int size = this.l.size();
                    if (an.N1(a.getText())) {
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
