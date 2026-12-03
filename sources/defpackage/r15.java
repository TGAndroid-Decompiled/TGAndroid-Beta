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
public final class r15 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public sm5 c;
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
    public final RenderNode e = wl1.m();
    public final q15 f = new q15(this, 1);
    public final q15 g = new q15(this, 2);
    public final q15 h = new q15(this, 3);
    public final q15 i = new q15(this, 4);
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
            p15 p15Var = (p15) this.a.get(i3);
            if (RectF.intersects(p15Var.a, rectF)) {
                if (ig4.c(i)) {
                    rectF2 = p15Var.d;
                } else {
                    rectF2 = p15Var.c;
                }
                if (ig4.c(i)) {
                    b = p15Var.p;
                } else {
                    b = p15Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = p15Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(p15Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            p15 p15Var = (p15) this.a.get(i2);
            if (p15Var.a.intersects(f, f2, f3, f4)) {
                if (ig4.c(i)) {
                    rectF = p15Var.d;
                } else {
                    rectF = p15Var.c;
                }
                if (ig4.c(i)) {
                    b = p15Var.p;
                } else {
                    b = p15Var.o;
                }
                RenderNode a = p15Var.a(i);
                canvas.save();
                canvas.clipRect(p15Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final q15 d(int i) {
        int F = np8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    nf6.i("Unknown source index: ".concat(ig4.B(i)));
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
        p15 p15Var;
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
                p15 p15Var2 = (p15) arrayList.get(i2);
                sm5 sm5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = p15Var2.c;
                RectF rectF2 = p15Var2.d;
                float f7 = p15Var2.s;
                byte b = p15Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(ttb.z(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = p15Var2.t;
                byte b2 = p15Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(ttb.z(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = p15Var2.r;
                rectF3.set(p15Var2.a);
                float f9 = -((p15Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = p15Var2.b;
                int i4 = p15Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(p15Var2.u, p15Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(p15Var2.w, p15Var2.x);
                    byte b3 = p15Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        p15Var = p15Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        p15Var = p15Var2;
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
                    p15Var.k = rect.width() / p15Var.o;
                    p15Var.l = rect.height() / p15Var.o;
                    p15Var.m = Math.max(1, Math.round(rectF2.width() / p15Var.p));
                    p15Var.n = Math.max(1, Math.round(rectF2.height() / p15Var.p));
                    p15Var.e.setPosition(0, 0, p15Var.k, p15Var.l);
                    RecordingCanvas beginRecording = p15Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / p15Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    sm5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    p15Var.e.endRecording();
                    p15Var.f.setPosition(0, 0, p15Var.k, p15Var.l);
                    p15Var.f.beginRecording().drawRenderNode(p15Var.e);
                    p15Var.f.endRecording();
                    p15Var.g.setPosition(0, 0, p15Var.m, p15Var.n);
                    RecordingCanvas beginRecording2 = p15Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = p15Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = p15Var.o;
                    byte b5 = p15Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(p15Var.f);
                    p15Var.g.endRecording();
                    if (z) {
                        p15Var.h.setPosition(0, 0, p15Var.k, p15Var.l);
                        p15Var.h.beginRecording().drawRenderNode(p15Var.e);
                        p15Var.h.endRecording();
                        p15Var.i.setPosition(0, 0, p15Var.m, p15Var.n);
                        RecordingCanvas beginRecording3 = p15Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = p15Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = p15Var.o;
                        byte b7 = p15Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(p15Var.h);
                        p15Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    nf6.i("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    p15 p15Var3 = (p15) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = p15Var3.a;
                    RectF rectF5 = p15Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = p15Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(p15Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(p15Var3.a, wtb.Jm);
                    beginRecording4.drawRect(rectF5, wtb.Im);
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
            ((p15) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(n25 n25Var) {
        ArrayList arrayList;
        this.b = n25Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new p15(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            p15 p15Var = (p15) arrayList.get(i2);
            p15Var.a.set(n25Var.c(i2));
            p15Var.b(this.m, this.n, this.o);
            p15Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            p15Var.u = i3;
            p15Var.v = i4;
            p15Var.w = i5;
            p15Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            p15 p15Var = (p15) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            p15Var.u = i2;
            p15Var.v = i3;
            p15Var.w = i4;
            p15Var.x = i5;
        }
    }
}
