package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.StaticLayout;
public final class n3c {
    public final RenderNode[] a = new RenderNode[10];
    public final RectF[] b = new RectF[10];
    public final RectF c = new RectF();
    public int d;
    public StaticLayout e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public final o3c m;

    public n3c(o3c o3cVar) {
        this.m = o3cVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = bw1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(yd2 yd2Var) {
        boolean z;
        float f;
        float f2;
        int width = yd2Var.getWidth();
        int height = yd2Var.getHeight();
        this.h = yd2Var.getLeft();
        this.i = yd2Var.getTop();
        if (hqa.B0 && !yd2Var.getMessageObject().Y3()) {
            z = false;
        } else {
            z = true;
        }
        this.l = z;
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            yd2Var.M6 = this.m.a[i];
            if (i != 0 && i != 7) {
                try {
                    yd2Var.draw(beginRecording);
                } catch (Throwable th) {
                    yd2Var.M6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            } else {
                yd2Var.M0(beginRecording, true, false);
            }
            yd2Var.M6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (yd2Var.Q1(false) != null) {
                        rectF.set(yd2Var.Q1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(yd2Var.N6.a);
                    break;
                case 2:
                    rectF.set(yd2Var.N6.b);
                    this.e = yd2Var.N6.h;
                    break;
                case 3:
                    rectF.set(yd2Var.N6.c);
                    break;
                case 4:
                    rectF.set(yd2Var.N6.d);
                    break;
                case 5:
                    if (Float.isNaN(yd2Var.N6.i.x)) {
                        f = yd2Var.o0;
                    } else {
                        f = yd2Var.N6.i.x;
                    }
                    this.j = f;
                    if (Float.isNaN(yd2Var.N6.i.y)) {
                        f2 = yd2Var.u0;
                    } else {
                        f2 = yd2Var.N6.i.y;
                    }
                    this.k = f2;
                    break;
                case 6:
                    rectF.set(yd2Var.N6.e);
                    break;
                case 8:
                    this.c.set(yd2Var.N6.f);
                    this.d = yd2Var.N6.g;
                    break;
            }
        }
    }

    public final void b(int i) {
        float primaryHorizontal = this.e.getPrimaryHorizontal(0);
        float primaryHorizontal2 = this.e.getPrimaryHorizontal(i);
        float lineLeft = this.b[2].left - this.e.getLineLeft(0);
        this.f = Math.min(primaryHorizontal, primaryHorizontal2) + lineLeft;
        this.g = Math.max(primaryHorizontal, primaryHorizontal2) + lineLeft;
    }
}
