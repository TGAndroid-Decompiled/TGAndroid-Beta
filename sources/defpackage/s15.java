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
public final class s15 {
    public static final ColorMatrixColorFilter v = new ColorMatrixColorFilter(new ColorMatrix());
    public int b;
    public tm5 c;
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
    public final r15 f = new r15(this, 1);
    public final r15 g = new r15(this, 2);
    public final r15 h = new r15(this, 3);
    public final r15 i = new r15(this, 4);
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
            q15 q15Var = (q15) this.a.get(i3);
            if (RectF.intersects(q15Var.a, rectF)) {
                if (jg4.c(i)) {
                    rectF2 = q15Var.d;
                } else {
                    rectF2 = q15Var.c;
                }
                if (jg4.c(i)) {
                    b = q15Var.p;
                } else {
                    b = q15Var.o;
                }
                canvas.save();
                float f3 = i2 << 1;
                RectF rectF3 = q15Var.a;
                float f4 = i2;
                canvas.clipRect(((rectF3.left - f3) - f) / f4, ((rectF3.top - f3) - f2) / f4, ((rectF3.right + f3) - f) / f4, ((rectF3.bottom + f3) - f2) / f4);
                canvas.translate((rectF2.left - f) / f4, (rectF2.top - f2) / f4);
                if (b != i2) {
                    float f5 = b / f4;
                    canvas.scale(f5, f5);
                }
                canvas.drawRenderNode(q15Var.a(i));
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        RectF rectF;
        byte b;
        for (int i2 = 0; i2 < this.b; i2++) {
            q15 q15Var = (q15) this.a.get(i2);
            if (q15Var.a.intersects(f, f2, f3, f4)) {
                if (jg4.c(i)) {
                    rectF = q15Var.d;
                } else {
                    rectF = q15Var.c;
                }
                if (jg4.c(i)) {
                    b = q15Var.p;
                } else {
                    b = q15Var.o;
                }
                RenderNode a = q15Var.a(i);
                canvas.save();
                canvas.clipRect(q15Var.a);
                canvas.translate(rectF.left, rectF.top);
                float f5 = b;
                canvas.scale(f5, f5);
                canvas.drawRenderNode(a);
                canvas.restore();
            }
        }
    }

    public final r15 d(int i) {
        int F = op8.F(i);
        if (F != 0) {
            if (F != 1) {
                if (F != 2) {
                    if (F == 3) {
                        this.j = true;
                        return this.i;
                    }
                    of6.i("Unknown source index: ".concat(jg4.B(i)));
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
        q15 q15Var;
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
                q15 q15Var2 = (q15) arrayList.get(i2);
                tm5 tm5Var = this.c;
                boolean z = this.j;
                int width = this.d.getWidth();
                int height = this.d.getHeight();
                RectF rectF = q15Var2.c;
                RectF rectF2 = q15Var2.d;
                float f7 = q15Var2.s;
                byte b = q15Var2.o;
                if (f7 <= 0.0f) {
                    i = i2;
                    ceil = 0;
                } else {
                    i = i2;
                    ceil = ((int) Math.ceil(utb.z(f7, 0.57735f, 0.5f, 3.0f))) * b;
                }
                float f8 = q15Var2.t;
                byte b2 = q15Var2.p;
                if (f8 <= 0.0f) {
                    ceil2 = 0;
                } else {
                    ceil2 = ((int) Math.ceil(utb.z(f8, 0.57735f, 0.5f, 3.0f))) * b2;
                }
                RectF rectF3 = q15Var2.r;
                rectF3.set(q15Var2.a);
                float f9 = -((q15Var2.q / 2) + ceil2 + ceil + 1);
                rectF3.inset(f9, f9);
                Rect rect = q15Var2.b;
                int i4 = q15Var2.q;
                if (i4 > 0) {
                    float f10 = i4;
                    rect.left = ((int) Math.floor(rectF3.left / f10)) * i4;
                    rect.top = ((int) Math.floor(rectF3.top / f10)) * i4;
                    rect.right = ((int) Math.ceil(rectF3.right / f10)) * i4;
                    rect.bottom = ((int) Math.ceil(rectF3.bottom / f10)) * i4;
                    rectF.set(rect);
                    rectF.offset(q15Var2.u, q15Var2.v);
                    rectF2.set(rect);
                    rectF2.offset(q15Var2.w, q15Var2.x);
                    byte b3 = q15Var2.p;
                    float f11 = rectF2.left;
                    if (f11 < 0.0f) {
                        q15Var = q15Var2;
                        rectF2.left = (((float) Math.ceil((-f11) / f6)) * b3) + f11;
                    } else {
                        q15Var = q15Var2;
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
                    q15Var.k = rect.width() / q15Var.o;
                    q15Var.l = rect.height() / q15Var.o;
                    q15Var.m = Math.max(1, Math.round(rectF2.width() / q15Var.p));
                    q15Var.n = Math.max(1, Math.round(rectF2.height() / q15Var.p));
                    q15Var.e.setPosition(0, 0, q15Var.k, q15Var.l);
                    RecordingCanvas beginRecording = q15Var.e.beginRecording();
                    beginRecording.save();
                    float f15 = 1.0f / q15Var.o;
                    beginRecording.scale(f15, f15, 0.0f, 0.0f);
                    beginRecording.translate(-rectF.left, -rectF.top);
                    tm5Var.e(beginRecording, rectF);
                    beginRecording.restore();
                    q15Var.e.endRecording();
                    q15Var.f.setPosition(0, 0, q15Var.k, q15Var.l);
                    q15Var.f.beginRecording().drawRenderNode(q15Var.e);
                    q15Var.f.endRecording();
                    q15Var.g.setPosition(0, 0, q15Var.m, q15Var.n);
                    RecordingCanvas beginRecording2 = q15Var.g.beginRecording();
                    float f16 = rectF.left - rectF2.left;
                    float f17 = q15Var.p;
                    beginRecording2.translate(f16 / f17, (rectF.top - rectF2.top) / f17);
                    byte b4 = q15Var.o;
                    byte b5 = q15Var.p;
                    if (b4 != b5) {
                        float f18 = b4 / b5;
                        beginRecording2.scale(f18, f18);
                    }
                    beginRecording2.drawRenderNode(q15Var.f);
                    q15Var.g.endRecording();
                    if (z) {
                        q15Var.h.setPosition(0, 0, q15Var.k, q15Var.l);
                        q15Var.h.beginRecording().drawRenderNode(q15Var.e);
                        q15Var.h.endRecording();
                        q15Var.i.setPosition(0, 0, q15Var.m, q15Var.n);
                        RecordingCanvas beginRecording3 = q15Var.i.beginRecording();
                        float f19 = rectF.left - rectF2.left;
                        float f20 = q15Var.p;
                        beginRecording3.translate(f19 / f20, (rectF.top - rectF2.top) / f20);
                        byte b6 = q15Var.o;
                        byte b7 = q15Var.p;
                        if (b6 != b7) {
                            float f21 = b6 / b7;
                            beginRecording3.scale(f21, f21);
                        }
                        beginRecording3.drawRenderNode(q15Var.h);
                        q15Var.i.endRecording();
                    }
                    i2 = i + 1;
                } else {
                    of6.i("n must be positive");
                    return;
                }
            } else {
                this.e.setPosition(0, 0, this.d.getWidth(), this.d.getHeight());
                RecordingCanvas beginRecording4 = this.e.beginRecording();
                for (int i5 = 0; i5 < this.b; i5++) {
                    q15 q15Var3 = (q15) arrayList.get(i5);
                    beginRecording4.save();
                    RectF rectF4 = q15Var3.a;
                    RectF rectF5 = q15Var3.c;
                    beginRecording4.clipRect(rectF4);
                    beginRecording4.translate(rectF5.left, rectF5.top);
                    float f22 = q15Var3.o;
                    beginRecording4.scale(f22, f22);
                    beginRecording4.drawRenderNode(q15Var3.e);
                    beginRecording4.restore();
                    beginRecording4.drawRect(q15Var3.a, xtb.Jm);
                    beginRecording4.drawRect(rectF5, xtb.Im);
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
            ((q15) this.a.get(i)).b(this.m, this.n, this.o);
        }
        h();
    }

    public final void g(o25 o25Var) {
        ArrayList arrayList;
        this.b = o25Var.b;
        while (true) {
            int i = this.b;
            arrayList = this.a;
            if (i <= arrayList.size()) {
                break;
            }
            arrayList.add(new q15(arrayList.size()));
        }
        for (int i2 = 0; i2 < this.b; i2++) {
            q15 q15Var = (q15) arrayList.get(i2);
            q15Var.a.set(o25Var.c(i2));
            q15Var.b(this.m, this.n, this.o);
            q15Var.c(this.k);
            int i3 = this.p;
            int i4 = this.q;
            int i5 = this.r;
            int i6 = this.s;
            q15Var.u = i3;
            q15Var.v = i4;
            q15Var.w = i5;
            q15Var.x = i6;
        }
    }

    public final void h() {
        this.p = -a(this.t, this.m);
        this.q = -a(this.u, this.m);
        this.r = -a(this.t, this.n);
        this.s = -a(this.u, this.n);
        for (int i = 0; i < this.b; i++) {
            q15 q15Var = (q15) this.a.get(i);
            int i2 = this.p;
            int i3 = this.q;
            int i4 = this.r;
            int i5 = this.s;
            q15Var.u = i2;
            q15Var.v = i3;
            q15Var.w = i4;
            q15Var.x = i5;
        }
    }
}
