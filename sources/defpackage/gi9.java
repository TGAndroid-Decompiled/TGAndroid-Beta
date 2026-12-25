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
public class gi9 extends Path {
    public static final int v = 0;
    public final dg2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final f23 j;
    public final io k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public fi9 q;
    public final int r;
    public final p5c s;
    public final int t;
    public final ArrayList u;

    public gi9(final View view, final ViewParent viewParent, int i, ArrayList<nh7> arrayList, int i2, int i3, float f) {
        int i4;
        float f2;
        int M;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new io(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = gi9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = gi9.v;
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
        }, 350L, 420L, k93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M2 = cn.M(4.0f);
        this.h = M2;
        paint.setPathEffect(new CornerPathEffect(M2));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            nh7 nh7Var = arrayList.get(i5);
            if (nh7Var != null && i2 <= nh7Var.r && i3 >= (i4 = nh7Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = nh7Var.n;
                int min = Math.min(i3 - i6, nh7Var.r - i6);
                float f3 = -f;
                this.n = f3;
                if (nh7Var.L && !nh7Var.M) {
                    if (nh7Var.Y) {
                        M = cn.M(14.0f);
                    } else {
                        M = cn.M(10.0f);
                    }
                    this.n = f3 + M;
                }
                this.o = nh7Var.q(arrayList) + nh7Var.f;
                if (nh7Var.M) {
                    f2 = cn.M(10.0f);
                } else {
                    f2 = 0.0f;
                }
                this.p = f2;
                if (!z && !cn.N1(nh7Var.e.getText())) {
                    z = false;
                } else {
                    z = true;
                }
                StaticLayout staticLayout = nh7Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (nh7Var.N && nh7Var.h()) {
                    this.m.add(Integer.valueOf(nh7Var.c));
                }
            }
        }
        d();
    }

    public static void b(f23 f23Var, fi9 fi9Var, float f, float f2, Rect rect, float f3) {
        p5c p5cVar;
        float f4;
        p5c p5cVar2;
        float f5;
        float f6;
        float f7 = 0.0f;
        if (fi9Var.j != null) {
            f4 = p5cVar.getX() - fi9Var.k;
        } else {
            f4 = 0.0f;
        }
        if (fi9Var.j != null) {
            f7 = p5cVar2.getY() - fi9Var.l;
        }
        float V1 = cn.V1(rect.left - f, fi9Var.a + f4, f3);
        if (fi9Var.e) {
            f5 = rect.top - f2;
        } else {
            f5 = fi9Var.g + f7;
        }
        float V12 = cn.V1(f5, fi9Var.c + f7, f3);
        float V13 = cn.V1(rect.right - f, fi9Var.b + f4, f3);
        if (fi9Var.f) {
            f6 = rect.bottom - f2;
        } else {
            f6 = fi9Var.h + f7;
        }
        f23Var.addRect(V1, V12, V13, cn.V1(f6, fi9Var.d + f7, f3), Path.Direction.CW);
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
        obj.a = f7 - cn.M(3.0f);
        obj.b = f10 + cn.M(3.0f);
        obj.c = f9;
        obj.d = f4 + f8;
        obj.i = this.r;
        p5c p5cVar = this.s;
        obj.j = p5cVar;
        if (p5cVar != null) {
            obj.k = p5cVar.getX();
            obj.l = p5cVar.getY();
        }
        fi9 fi9Var = this.q;
        if (fi9Var != null) {
            float f11 = fi9Var.d;
            fi9Var.h = (f11 + f9) / 2.0f;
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
        f23 f23Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float f4 = this.k.f(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        f23 f23Var2 = this.j;
        dg2 dg2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int Y1 = cn.Y1(f4, cn.M(4.0f), 0);
            if (this.h != Y1) {
                this.h = Y1;
                paint.setPathEffect(new CornerPathEffect(Y1));
            }
            f23Var2.rewind();
            int b2 = dg2Var.b2(this.g);
            RectF rectF = cn.P;
            rectF.set(dg2Var.getBackgroundDrawableLeft(), dg2Var.a2(b2), dg2Var.getBackgroundDrawableRight(), dg2Var.Z1(b2));
            cn.b2(rect2, rectF, f4, rectF);
            f23Var2.addRect(rectF, Path.Direction.CW);
            f23Var2.a();
        } else if (this.e) {
            int Y12 = cn.Y1(f4, cn.M(4.0f), 0);
            if (this.h != Y12) {
                this.h = Y12;
                paint.setPathEffect(new CornerPathEffect(Y12));
            }
            f23Var2.rewind();
            int i2 = dg2Var.i2(-this.c);
            RectF rectF2 = cn.P;
            rectF2.set(dg2Var.getBackgroundDrawableLeft(), dg2Var.a2(i2), dg2Var.getBackgroundDrawableRight(), dg2Var.Z1(i2));
            cn.b2(rect2, rectF2, f4, rectF2);
            f23Var2.addRect(rectF2, Path.Direction.CW);
            f23Var2.a();
        } else {
            int i3 = this.t;
            ArrayList arrayList2 = this.l;
            if (i3 > 1) {
                canvas.translate(f, f2);
                f23 f23Var3 = null;
                int i4 = -1;
                int i5 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i5 >= size) {
                        break;
                    }
                    fi9 fi9Var = (fi9) arrayList2.get(i5);
                    if (f23Var3 != null) {
                        if (fi9Var.e) {
                            f23Var3.a();
                        }
                        f23 f23Var4 = f23Var3;
                        float f5 = f4;
                        Rect rect3 = rect2;
                        b(f23Var4, fi9Var, f, f2, rect3, f5);
                        f23Var3 = f23Var4;
                        rect2 = rect3;
                        f4 = f5;
                        i5++;
                    }
                    i4++;
                    if (i4 >= arrayList.size()) {
                        arrayList.add(new f23());
                    }
                    f23Var3 = (f23) arrayList.get(i4);
                    f23Var3.rewind();
                    f23 f23Var42 = f23Var3;
                    float f52 = f4;
                    Rect rect32 = rect2;
                    b(f23Var42, fi9Var, f, f2, rect32, f52);
                    f23Var3 = f23Var42;
                    rect2 = rect32;
                    f4 = f52;
                    i5++;
                }
                if (f23Var3 != null) {
                    f23Var3.a();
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
            f23Var2.rewind();
            while (i < arrayList2.size()) {
                f23 f23Var5 = f23Var2;
                b(f23Var5, (fi9) arrayList2.get(i), f, f2, rect2, f4);
                i++;
                rect2 = rect;
                f23Var2 = f23Var5;
            }
            f23Var = f23Var2;
            f23Var.a();
            int alpha2 = paint.getAlpha();
            paint.setAlpha((int) (alpha2 * f3));
            canvas.drawPath(f23Var, paint);
            paint.setAlpha(alpha2);
            canvas.restore();
        }
        f23Var = f23Var2;
        int alpha22 = paint.getAlpha();
        paint.setAlpha((int) (alpha22 * f3));
        canvas.drawPath(f23Var, paint);
        paint.setAlpha(alpha22);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i < arrayList.size()) {
                fi9 fi9Var = (fi9) arrayList.get(i);
                if (i == 0 || ((fi9) arrayList.get(i - 1)).i != fi9Var.i) {
                    fi9Var.e = true;
                    fi9Var.c -= cn.M(0.66f);
                }
                if (i == arrayList.size() - 1 || ((fi9) arrayList.get(i + 1)).i != fi9Var.i) {
                    fi9Var.f = true;
                    fi9Var.d += cn.M(0.66f);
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

    public gi9(dg2 dg2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = dg2Var;
        this.k = new io(0.0f, new lf2(dg2Var, (byte) 14), 350L, 420L, k93.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public gi9(dg2 dg2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = dg2Var;
        this.k = new io(0.0f, new lf2(dg2Var, (byte) 13), 350L, 420L, k93.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public gi9(final View view, final ViewParent viewParent, int i, s1a s1aVar, int i2, int i3) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new f23();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new io(0.0f, new Runnable() {
            @Override
            public final void run() {
                byte b = r3;
                ViewParent viewParent2 = viewParent;
                View view2 = view;
                switch (b) {
                    case 0:
                        int i5 = gi9.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (viewParent2 instanceof View) {
                            ((View) viewParent2).invalidate();
                            return;
                        }
                        return;
                    default:
                        int i6 = gi9.v;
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
        }, 350L, 420L, k93.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (s1aVar == null) {
            return;
        }
        ArrayList arrayList = s1aVar.n;
        int M = cn.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            p5c p5cVar = (p5c) arrayList.get(i4);
            Layout a = p5cVar == null ? null : p5cVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) s1aVar.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = p5cVar.getX();
                    this.o = p5cVar.getY();
                    this.s = p5cVar;
                    this.q = null;
                    int size = this.l.size();
                    if (cn.N1(a.getText())) {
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
