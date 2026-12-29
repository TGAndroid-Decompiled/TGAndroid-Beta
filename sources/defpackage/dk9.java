package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class dk9 {
    public final RenderNode a;
    public final f51 b;
    public final epb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public dk9(RenderNode renderNode, f51 f51Var) {
        this.a = renderNode;
        this.b = f51Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        e75 F;
        e75 F2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        epb epbVar = this.c;
        epbVar.a = 0L;
        int i = 0;
        epbVar.b = false;
        f51 f51Var = this.b;
        boolean z2 = f51Var.b;
        yq6 yq6Var = (yq6) f51Var.c;
        int themedColor = yq6Var.getThemedColor(yle.X5);
        RectF rectF = yq6Var.c0;
        epbVar.a(themedColor);
        epbVar.b(apa.f());
        SparseArray sparseArray = yq6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((bjf) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && tjf.c(view, yq6Var.b, rectF) && rectF.right > 0.0f && rectF.left < yq6Var.fragmentView.getMeasuredWidth()) {
                xq6 xq6Var = (xq6) eVar;
                if (z2) {
                    F2 = xq6Var.k();
                } else {
                    F2 = xq6Var.F();
                }
                if (F2 != null) {
                    epbVar.c(rectF.left);
                    epbVar.c(rectF.top);
                    epbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (epbVar.b) {
            j = -1;
        } else {
            j = epbVar.a;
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
            View view2 = yq6Var.fragmentView;
            SparseArray sparseArray2 = yq6Var.a;
            RectF rectF2 = yq6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = yq6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(yq6Var.getThemedColor(yle.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((bjf) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && tjf.c(view3, yq6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < yq6Var.fragmentView.getMeasuredWidth()) {
                    xq6 xq6Var2 = (xq6) eVar2;
                    if (z2) {
                        F = xq6Var2.k();
                    } else {
                        F = xq6Var2.F();
                    }
                    e75 e75Var = F;
                    if (e75Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        e75Var.n(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
