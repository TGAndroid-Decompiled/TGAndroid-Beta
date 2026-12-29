package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;
public final class roe {
    public final RenderNode[] a = new RenderNode[10];
    public final RectF[] b = new RectF[10];
    public final RectF c = new RectF();
    public int d;
    public Layout e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public final soe m;

    public roe(soe soeVar) {
        this.m = soeVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = aw1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(pd2 pd2Var) {
        boolean z;
        float f;
        float f2;
        int width = pd2Var.getWidth();
        int height = pd2Var.getHeight();
        this.h = pd2Var.getLeft();
        this.i = pd2Var.getTop();
        if (apa.B0 && !pd2Var.getMessageObject().c4()) {
            z = false;
        } else {
            z = true;
        }
        this.l = z;
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            pd2Var.P6 = this.m.a[i];
            if (i != 0 && i != 7) {
                try {
                    pd2Var.draw(beginRecording);
                } catch (Throwable th) {
                    pd2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            } else {
                pd2Var.N0(beginRecording, true, false);
            }
            pd2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (pd2Var.U1(false) != null) {
                        rectF.set(pd2Var.U1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(pd2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(pd2Var.Q6.b);
                    this.e = pd2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(pd2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(pd2Var.Q6.d);
                    break;
                case 5:
                    if (Float.isNaN(pd2Var.Q6.i.x)) {
                        f = pd2Var.r0;
                    } else {
                        f = pd2Var.Q6.i.x;
                    }
                    this.j = f;
                    if (Float.isNaN(pd2Var.Q6.i.y)) {
                        f2 = pd2Var.x0;
                    } else {
                        f2 = pd2Var.Q6.i.y;
                    }
                    this.k = f2;
                    break;
                case 6:
                    rectF.set(pd2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(pd2Var.Q6.f);
                    this.d = pd2Var.Q6.g;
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
