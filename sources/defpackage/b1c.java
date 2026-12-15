package defpackage;

import android.graphics.PointF;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class b1c {
    public final RenderNode[] a = new RenderNode[8];
    public final RectF[] b = new RectF[8];
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final c1c h;

    public b1c(c1c c1cVar) {
        this.h = c1cVar;
        for (int i = 0; i < 8; i++) {
            this.a[i] = iw1.r();
            this.b[i] = new RectF();
        }
    }

    public final void a(yd2 yd2Var) {
        boolean z;
        float f;
        float f2;
        int width = yd2Var.getWidth();
        int height = yd2Var.getHeight();
        this.c = yd2Var.getLeft();
        this.d = yd2Var.getTop();
        if (hoa.C0 && !yd2Var.getMessageObject().Q3()) {
            z = false;
        } else {
            z = true;
        }
        this.g = z;
        for (int i = 0; i < 8; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            yd2Var.M6 = this.h.a[i];
            if (i != 0 && i != 7) {
                try {
                    yd2Var.draw(beginRecording);
                } catch (Throwable th) {
                    yd2Var.M6 = 255;
                    renderNode.endRecording();
                    throw th;
                }
            } else {
                yd2Var.L0(beginRecording, true, false);
            }
            yd2Var.M6 = 255;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (yd2Var.N1(false) != null) {
                        rectF.set(yd2Var.N1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set((RectF) yd2Var.N6.a);
                    break;
                case 2:
                    rectF.set((RectF) yd2Var.N6.b);
                    break;
                case 3:
                    rectF.set((RectF) yd2Var.N6.c);
                    break;
                case 4:
                    rectF.set((RectF) yd2Var.N6.d);
                    break;
                case 5:
                    if (Float.isNaN(((PointF) yd2Var.N6.f).x)) {
                        f = yd2Var.o0;
                    } else {
                        f = ((PointF) yd2Var.N6.f).x;
                    }
                    this.e = f;
                    if (Float.isNaN(((PointF) yd2Var.N6.f).y)) {
                        f2 = yd2Var.u0;
                    } else {
                        f2 = ((PointF) yd2Var.N6.f).y;
                    }
                    this.f = f2;
                    break;
                case 6:
                    rectF.set((RectF) yd2Var.N6.e);
                    break;
            }
        }
    }
}
