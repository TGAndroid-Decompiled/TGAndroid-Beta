package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.text.Layout;
public final class nxe {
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
    public final oxe m;

    public nxe(oxe oxeVar) {
        this.m = oxeVar;
        for (int i = 0; i < 10; i++) {
            this.a[i] = yu1.t();
            this.b[i] = new RectF();
        }
    }

    public final void a(hc2 hc2Var) {
        boolean z;
        float f;
        float f2;
        int width = hc2Var.getWidth();
        int height = hc2Var.getHeight();
        this.h = hc2Var.getLeft();
        this.i = hc2Var.getTop();
        if (oia.B0 && !hc2Var.getMessageObject().c4()) {
            z = false;
        } else {
            z = true;
        }
        this.l = z;
        for (int i = 0; i < 10; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            hc2Var.P6 = this.m.a[i];
            if (i != 0 && i != 7) {
                try {
                    hc2Var.draw(beginRecording);
                } catch (Throwable th) {
                    hc2Var.P6 = 511;
                    renderNode.endRecording();
                    throw th;
                }
            } else {
                hc2Var.N0(beginRecording, true, false);
            }
            hc2Var.P6 = 511;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (hc2Var.U1(false) != null) {
                        rectF.set(hc2Var.U1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set(hc2Var.Q6.a);
                    break;
                case 2:
                    rectF.set(hc2Var.Q6.b);
                    this.e = hc2Var.Q6.h;
                    break;
                case 3:
                    rectF.set(hc2Var.Q6.c);
                    break;
                case 4:
                    rectF.set(hc2Var.Q6.d);
                    break;
                case 5:
                    if (Float.isNaN(hc2Var.Q6.i.x)) {
                        f = hc2Var.r0;
                    } else {
                        f = hc2Var.Q6.i.x;
                    }
                    this.j = f;
                    if (Float.isNaN(hc2Var.Q6.i.y)) {
                        f2 = hc2Var.x0;
                    } else {
                        f2 = hc2Var.Q6.i.y;
                    }
                    this.k = f2;
                    break;
                case 6:
                    rectF.set(hc2Var.Q6.e);
                    break;
                case 8:
                    this.c.set(hc2Var.Q6.f);
                    this.d = hc2Var.Q6.g;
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
