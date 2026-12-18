package defpackage;

import android.graphics.PointF;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
public final class i9c {
    public final RenderNode[] a = new RenderNode[8];
    public final RectF[] b = new RectF[8];
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public final j9c h;

    public i9c(j9c j9cVar) {
        this.h = j9cVar;
        for (int i = 0; i < 8; i++) {
            this.a[i] = bx1.r();
            this.b[i] = new RectF();
        }
    }

    public final void a(bf2 bf2Var) {
        boolean z;
        float f;
        float f2;
        int width = bf2Var.getWidth();
        int height = bf2Var.getHeight();
        this.c = bf2Var.getLeft();
        this.d = bf2Var.getTop();
        if (hwa.C0 && !bf2Var.getMessageObject().T3()) {
            z = false;
        } else {
            z = true;
        }
        this.g = z;
        for (int i = 0; i < 8; i++) {
            RenderNode renderNode = this.a[i];
            renderNode.setPosition(0, 0, width, height);
            RecordingCanvas beginRecording = renderNode.beginRecording(width, height);
            bf2Var.P6 = this.h.a[i];
            if (i != 0 && i != 7) {
                try {
                    bf2Var.draw(beginRecording);
                } catch (Throwable th) {
                    bf2Var.P6 = 255;
                    renderNode.endRecording();
                    throw th;
                }
            } else {
                bf2Var.L0(beginRecording, true, false);
            }
            bf2Var.P6 = 255;
            renderNode.endRecording();
            RectF rectF = this.b[i];
            switch (i) {
                case 0:
                    if (bf2Var.O1(false) != null) {
                        rectF.set(bf2Var.O1(false).getBounds());
                        break;
                    } else {
                        rectF.setEmpty();
                        break;
                    }
                case 1:
                    rectF.set((RectF) bf2Var.Q6.a);
                    break;
                case 2:
                    rectF.set((RectF) bf2Var.Q6.b);
                    break;
                case 3:
                    rectF.set((RectF) bf2Var.Q6.c);
                    break;
                case 4:
                    rectF.set((RectF) bf2Var.Q6.d);
                    break;
                case 5:
                    if (Float.isNaN(((PointF) bf2Var.Q6.f).x)) {
                        f = bf2Var.r0;
                    } else {
                        f = ((PointF) bf2Var.Q6.f).x;
                    }
                    this.e = f;
                    if (Float.isNaN(((PointF) bf2Var.Q6.f).y)) {
                        f2 = bf2Var.x0;
                    } else {
                        f2 = ((PointF) bf2Var.Q6.f).y;
                    }
                    this.f = f2;
                    break;
                case 6:
                    rectF.set((RectF) bf2Var.Q6.e);
                    break;
            }
        }
    }
}
