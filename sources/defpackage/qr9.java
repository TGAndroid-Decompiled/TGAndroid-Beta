package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class qr9 {
    public final RenderNode a;
    public final h61 b;
    public final tyb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public qr9(RenderNode renderNode, h61 h61Var) {
        this.a = renderNode;
        this.b = h61Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        fb5 E;
        fb5 E2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        tyb tybVar = this.c;
        tybVar.a = 0L;
        int i = 0;
        tybVar.b = false;
        h61 h61Var = this.b;
        boolean z2 = h61Var.b;
        lw6 lw6Var = (lw6) h61Var.c;
        int themedColor = lw6Var.getThemedColor(ord.X5);
        RectF rectF = lw6Var.c0;
        tybVar.a(themedColor);
        tybVar.b(pxa.f());
        SparseArray sparseArray = lw6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((qoe) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && ipe.c(view, lw6Var.b, rectF) && rectF.right > 0.0f && rectF.left < lw6Var.fragmentView.getMeasuredWidth()) {
                kw6 kw6Var = (kw6) eVar;
                if (z2) {
                    E2 = kw6Var.k();
                } else {
                    E2 = kw6Var.E();
                }
                if (E2 != null) {
                    tybVar.c(rectF.left);
                    tybVar.c(rectF.top);
                    tybVar.a(eVar.getClassGuid());
                }
            }
        }
        if (tybVar.b) {
            j = -1;
        } else {
            j = tybVar.a;
        }
        if (this.a.hasDisplayList() && width == this.e && height == this.f && j == this.d && j != -1) {
            z = false;
        } else {
            z = true;
        }
        this.e = width;
        this.f = height;
        this.d = j;
        if (z) {
            RecordingCanvas beginRecording = this.a.beginRecording();
            View view2 = lw6Var.fragmentView;
            SparseArray sparseArray2 = lw6Var.a;
            RectF rectF2 = lw6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = lw6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(lw6Var.getThemedColor(ord.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((qoe) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && ipe.c(view3, lw6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < lw6Var.fragmentView.getMeasuredWidth()) {
                    kw6 kw6Var2 = (kw6) eVar2;
                    if (z2) {
                        E = kw6Var2.k();
                    } else {
                        E = kw6Var2.E();
                    }
                    fb5 fb5Var = E;
                    if (fb5Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        fb5Var.h(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
                        recordingCanvas.restore();
                        i++;
                        beginRecording = recordingCanvas;
                    }
                }
                recordingCanvas = beginRecording;
                i++;
                beginRecording = recordingCanvas;
            }
            this.a.endRecording();
        }
    }
}
