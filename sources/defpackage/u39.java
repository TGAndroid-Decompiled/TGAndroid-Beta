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
public class u39 extends Path {
    public static final int v = 0;
    public final ec2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final sx2 j;
    public final lm k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public t39 q;
    public final int r;
    public final apb s;
    public final int t;
    public final ArrayList u;

    public u39(final View view, final ViewParent viewParent, int i, ArrayList<v57> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new sx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new lm(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = u39.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = u39.v;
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
        }, 350L, 420L, t43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = gl.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            v57 v57Var = arrayList.get(i5);
            if (v57Var != null && i2 <= v57Var.r && i3 >= (i4 = v57Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = v57Var.n;
                int min = Math.min(i3 - i6, v57Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (v57Var.I && !v57Var.J) {
                    if (v57Var.V) {
                        M = gl.M(14.0f);
                    } else {
                        M = gl.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = v57Var.o(arrayList) + v57Var.f;
                if (v57Var.J) {
                    f2 = gl.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !gl.K1(v57Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = v57Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (v57Var.K && v57Var.f()) {
                    this.m.add(Integer.valueOf(v57Var.c));
                }
            }
        }
        d();
    }

    public static void b(sx2 sx2Var, t39 t39Var, float f, float f2, Rect rect, float f3) {
        apb apbVar;
        float f4;
        apb apbVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (t39Var.j != null) {
            f4 = apbVar.getX() - t39Var.k;
        } else {
            f4 = 0.0f;
        }
        if (t39Var.j != null) {
            f7 = apbVar2.getY() - t39Var.l;
        }
        float S1 = gl.S1(rect.left - f, t39Var.a + f4, f3);
        if (t39Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = t39Var.g + f7;
        }
        float S12 = gl.S1(f5, t39Var.c + f7, f3);
        float S13 = gl.S1(rect.right - f, t39Var.b + f4, f3);
        if (t39Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = t39Var.h + f7;
        }
        sx2Var.addRect(S1, S12, S13, gl.S1(f6, t39Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - gl.M(3.0f);
        obj.b = f10 + gl.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        apb apbVar = this.s;
        obj.j = apbVar;
        if (apbVar != null) {
            obj.k = apbVar.getX();
            obj.l = apbVar.getY();
        }
        t39 t39Var = this.q;
        if (t39Var != null) {
            float f11 = t39Var.d;
            t39Var.h = (f11 + f9) / 2.0f;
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
        sx2 sx2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        sx2 sx2Var2 = this.j;
        ec2 ec2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int V1 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V1) {
                this.h = V1;
                paint.setPathEffect(new CornerPathEffect(V1));
            }
            sx2Var2.rewind();
            int Y1 = ec2Var.Y1(this.g);
            RectF rectF = gl.P;
            rectF.set(ec2Var.getBackgroundDrawableLeft(), ec2Var.X1(Y1), ec2Var.getBackgroundDrawableRight(), ec2Var.W1(Y1));
            gl.Y1(rect2, rectF, e, rectF);
            sx2Var2.addRect(rectF, Path.Direction.CW);
            sx2Var2.a();
        } else if (this.e) {
            int V12 = gl.V1(e, gl.M(4.0f), 0);
            if (this.h != V12) {
                this.h = V12;
                paint.setPathEffect(new CornerPathEffect(V12));
            }
            sx2Var2.rewind();
            int e2 = ec2Var.e2(-this.c);
            RectF rectF2 = gl.P;
            rectF2.set(ec2Var.getBackgroundDrawableLeft(), ec2Var.X1(e2), ec2Var.getBackgroundDrawableRight(), ec2Var.W1(e2));
            gl.Y1(rect2, rectF2, e, rectF2);
            sx2Var2.addRect(rectF2, Path.Direction.CW);
            sx2Var2.a();
        } else {
            int i2 = this.t;
            ArrayList arrayList2 = this.l;
            if (i2 > 1) {
                canvas.translate(f, f2);
                sx2 sx2Var3 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    t39 t39Var = (t39) arrayList2.get(i4);
                    if (sx2Var3 != null) {
                        if (t39Var.e) {
                            sx2Var3.a();
                        }
                        sx2 sx2Var4 = sx2Var3;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(sx2Var4, t39Var, f, f2, rect3, f4);
                        sx2Var3 = sx2Var4;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new sx2());
                    }
                    sx2Var3 = (sx2) arrayList.get(i3);
                    sx2Var3.rewind();
                    sx2 sx2Var42 = sx2Var3;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(sx2Var42, t39Var, f, f2, rect32, f42);
                    sx2Var3 = sx2Var42;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (sx2Var3 != null) {
                    sx2Var3.a();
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
            sx2Var2.rewind();
            while (i < arrayList2.size()) {
                sx2 sx2Var5 = sx2Var2;
                b(sx2Var5, (t39) arrayList2.get(i), f, f2, rect2, e);
                i++;
                rect2 = rect;
                sx2Var2 = sx2Var5;
            }
            sx2Var = sx2Var2;
            sx2Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(sx2Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        sx2Var = sx2Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(sx2Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                t39 t39Var = (t39) arrayList.get(i);
                if (i == 0 || ((t39) arrayList.get(i - 1)).i != t39Var.i) {
                    t39Var.e = true;
                    t39Var.c -= gl.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((t39) arrayList.get(i + 1)).i != t39Var.i) {
                    t39Var.f = true;
                    t39Var.d += gl.M(0.66f);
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

    public u39(ec2 ec2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new sx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = ec2Var;
        this.k = new lm(0.0f, new pb2(ec2Var, (byte) 13), 350L, 420L, t43.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public u39(ec2 ec2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new sx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = ec2Var;
        this.k = new lm(0.0f, new pb2(ec2Var, (byte) 12), 350L, 420L, t43.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public u39(final View view, final ViewParent viewParent, int i, pn9 pn9Var, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new sx2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new lm(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = u39.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = u39.v;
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
        }, 350L, 420L, t43.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (pn9Var == null) {
            return;
        }
        ArrayList arrayList = pn9Var.n;
        int M = gl.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            apb apbVar = (apb) arrayList.get(i4);
            Layout a = apbVar == null ? null : apbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) pn9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = apbVar.getX();
                    this.o = apbVar.getY();
                    this.s = apbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (gl.K1(a.getText())) {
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
