package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class h25 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public hn5 c;
    public FrameLayout d;
    public boolean j;
    public ColorMatrixColorFilter k;
    public boolean l;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public final ArrayList a = new ArrayList();
    public final RenderNode e = cm1.m();
    public final g25 f = new g25(this, 1);
    public final g25 g = new g25(this, 2);
    public final g25 h = new g25(this, 3);
    public final g25 i = new g25(this, 4);
    public byte m = 1;
    public byte n = 1;
    public int o = 1;

    public static int a(int i, int i2) {
        int i3 = i % i2;
        if (i3 > i2 / 2) {
            return i3 - i2;
        }
        if (i3 < (-i2) / 2) {
            return i3 + i2;
        }
        return i3;
    }

    public final void b(int i, Canvas canvas, RectF rectF, int i2, float f, float f2) {
        RectF rectF2;
        byte b;
        for (int i3 = 0; i3 < this.b; i3++) {
            f25 f25Var = (f25) this.a.get(i3);
            if (RectF.intersects(f25Var.a, rectF)) {
                if (xg4.c(i)) {
                    rectF2 = f25Var.d;
                } else {
                    rectF2 = f25Var.c;
                }
                if (xg4.c(i)) {
                    b = f25Var.p;
                } else {
                    b = f25Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = f25Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(f25Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            f25 f25Var = (f25) this.a.get(i2);
            if (f25Var.a.intersects(f, f2, f3, f4)) {
                if (xg4.c(i)) {
                    rectF = f25Var.d;
                } else {
                    rectF = f25Var.c;
                }
                if (xg4.c(i)) {
                    b = f25Var.p;
                } else {
                    b = f25Var.o;
                }
                RenderNode a = f25Var.a(i);
                canvas.save();
                canvas.clipRect(f25Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final g25 d(int i) {
        int F = er8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    eg6.i("Unknown source index: ".concat(xg4.B(i)));
                    return null;
                }
                return this.h;
            }
            return this.g;
        }
        return this.f;
    }

    public final void e() {
        int i;
        int ceil;
        int ceil2;
        f25 f25Var;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            ArrayList arrayList = this.a;
            if (i2 < i3) {
                f25 f25Var2 = (f25) arrayList.get(i2);
                hn5 hn5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = f25Var2.c;
                RectF rectF2 = f25Var2.d;
                float f7 = f25Var2.s;
                byte b = f25Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(pvb.z(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = f25Var2.t;
                byte b2 = f25Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(pvb.z(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = f25Var2.r;
                rectF3.set(f25Var2.a);
                float f9 = -((f25Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = f25Var2.b;
                int i4 = f25Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(f25Var2.u, f25Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(f25Var2.w, f25Var2.x);
                    byte b3 = f25Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        f25Var = f25Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        f25Var = f25Var2;
                    }
                    float f12 = rectF2.top;
                    if (f12 < 0.0f) {
                        rectF2.top = (((float) Math.ceil((-f12) / f5)) * b3) + f12;
                    }
                    if (width > 0) {
                        float f13 = rectF2.right;
                        if (f13 > width) {
                            rectF2.right = f13 - (((float) Math.ceil((f13 - f3) / f4)) * b3);
                        }
                    }
                    if (height > 0) {
                        float f14 = rectF2.bottom;
                        if (f14 > height) {
                            rectF2.bottom = f14 - (((float) Math.ceil((f14 - f) / f2)) * b3);
                        }
                    }
                    f25Var.k = rect.width() / f25Var.o;
                    f25Var.l = rect.height() / f25Var.o;
                    f25Var.m = Math.max(1, Math.round(rectF2.width() / f25Var.p));
                    f25Var.n = Math.max(1, Math.round(rectF2.height() / f25Var.p));
                    f25Var.e.setPosition(0, 0, f25Var.k, f25Var.l);
                    RecordingCanvas beginRecording = f25Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / f25Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    hn5Var.f(beginRecording, rectF);
                    beginRecording.restore();
                    f25Var.e.endRecording();
                    f25Var.f.setPosition(0, 0, f25Var.k, f25Var.l);
                    f25Var.f.beginRecording().drawRenderNode(f25Var.e);
                    f25Var.f.endRecording();
                    f25Var.g.setPosition(0, 0, f25Var.m, f25Var.n);
                    RecordingCanvas beginRecording2 = f25Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = f25Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = f25Var.o;
                    byte b5 = f25Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(f25Var.f);
                    f25Var.g.endRecording();
                    if (z) {
                        f25Var.h.setPosition(0, 0, f25Var.k, f25Var.l);
                        f25Var.h.beginRecording().drawRenderNode(f25Var.e);
                        f25Var.h.endRecording();
                        f25Var.i.setPosition(0, 0, f25Var.m, f25Var.n);
                        RecordingCanvas beginRecording3 = f25Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = f25Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = f25Var.o;
                        byte b7 = f25Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(f25Var.h);
                        f25Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    eg6.i("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    f25 f25Var3 = (f25) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = f25Var3.a;
                    RectF rectF5 = f25Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = f25Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(f25Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(f25Var3.a, svb.Hm);
                    beginRecording4.drawRect(rectF5, svb.Gm);
                }
                this.e.endRecording();
                return;
            }
        }
    }

    public final void f(boolean z) {
        byte b;
        if (this.l == z) {
            return;
        }
        this.l = z;
        byte b2 = 1;
        if (z) {
            b = 5;
        } else {
            b = 1;
        }
        this.m = b;
        if (z) {
            b2 = 10;
        }
        this.n = b2;
        this.o = Math.max((int) b, (int) b2);
        for (int i = 0; i < this.b; i++) {
            ((f25) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(d35 d35Var) {
        ArrayList arrayList;
        this.b = d35Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new f25(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            f25 f25Var = (f25) arrayList.get(i2);
            f25Var.a.set(d35Var.c(i2));
            f25Var.b(this.m, this.n, this.o);
            f25Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            f25Var.u = i3;
            f25Var.v = i4;
            f25Var.w = i5;
            f25Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            f25 f25Var = (f25) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            f25Var.u = i2;
            f25Var.v = i3;
            f25Var.w = i4;
            f25Var.x = i5;
        }
    }
}
