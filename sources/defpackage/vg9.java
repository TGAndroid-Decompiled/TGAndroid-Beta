package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vg9 {
    public final RenderNode a;
    public final m41 b;
    public final amb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public vg9(RenderNode renderNode, m41 m41Var) {
        this.a = renderNode;
        this.b = m41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        k35 B;
        k35 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        amb ambVar = this.c;
        ambVar.a = 0L;
        int i = 0;
        ambVar.b = false;
        m41 m41Var = this.b;
        boolean z2 = m41Var.b;
        qn6 qn6Var = (qn6) m41Var.c;
        int themedColor = qn6Var.getThemedColor(lvb.d6);
        RectF rectF = qn6Var.Z;
        ambVar.a(themedColor);
        ambVar.b(tla.f());
        SparseArray sparseArray = qn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((wpc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && pqc.c(view, qn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < qn6Var.fragmentView.getMeasuredWidth()) {
                pn6 pn6Var = (pn6) eVar;
                if (z2) {
                    B2 = pn6Var.j();
                } else {
                    B2 = pn6Var.B();
                }
                if (B2 != null) {
                    ambVar.c(rectF.left);
                    ambVar.c(rectF.top);
                    ambVar.a(eVar.getClassGuid());
                }
            }
        }
        if (ambVar.b) {
            j = -1;
        } else {
            j = ambVar.a;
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
            View view2 = qn6Var.fragmentView;
            SparseArray sparseArray2 = qn6Var.a;
            RectF rectF2 = qn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = qn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(qn6Var.getThemedColor(lvb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((wpc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && pqc.c(view3, qn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < qn6Var.fragmentView.getMeasuredWidth()) {
                    pn6 pn6Var2 = (pn6) eVar2;
                    if (z2) {
                        B = pn6Var2.j();
                    } else {
                        B = pn6Var2.B();
                    }
                    k35 k35Var = B;
                    if (k35Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k35Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
