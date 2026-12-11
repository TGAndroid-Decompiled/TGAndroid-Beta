package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ai9 {
    public final RenderNode a;
    public final w41 b;
    public final anb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public ai9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        v45 B;
        v45 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        anb anbVar = this.c;
        anbVar.a = 0L;
        int i = 0;
        anbVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        bp6 bp6Var = (bp6) w41Var.c;
        int themedColor = bp6Var.getThemedColor(jwb.d6);
        RectF rectF = bp6Var.Z;
        anbVar.a(themedColor);
        anbVar.b(uma.f());
        SparseArray sparseArray = bp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((nqc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && frc.c(view, bp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < bp6Var.fragmentView.getMeasuredWidth()) {
                ap6 ap6Var = (ap6) eVar;
                if (z2) {
                    B2 = ap6Var.j();
                } else {
                    B2 = ap6Var.B();
                }
                if (B2 != null) {
                    anbVar.c(rectF.left);
                    anbVar.c(rectF.top);
                    anbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (anbVar.b) {
            j = -1;
        } else {
            j = anbVar.a;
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
            View view2 = bp6Var.fragmentView;
            SparseArray sparseArray2 = bp6Var.a;
            RectF rectF2 = bp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = bp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(bp6Var.getThemedColor(jwb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((nqc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && frc.c(view3, bp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < bp6Var.fragmentView.getMeasuredWidth()) {
                    ap6 ap6Var2 = (ap6) eVar2;
                    if (z2) {
                        B = ap6Var2.j();
                    } else {
                        B = ap6Var2.B();
                    }
                    v45 v45Var = B;
                    if (v45Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        v45Var.P(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
