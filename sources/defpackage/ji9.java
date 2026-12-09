package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ji9 {
    public final RenderNode a;
    public final w41 b;
    public final enb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public ji9(RenderNode renderNode, w41 w41Var) {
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
        enb enbVar = this.c;
        enbVar.a = 0L;
        int i = 0;
        enbVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        cp6 cp6Var = (cp6) w41Var.c;
        int themedColor = cp6Var.getThemedColor(nwb.d6);
        RectF rectF = cp6Var.Z;
        enbVar.a(themedColor);
        enbVar.b(bna.f());
        SparseArray sparseArray = cp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((xqc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && prc.c(view, cp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < cp6Var.fragmentView.getMeasuredWidth()) {
                bp6 bp6Var = (bp6) eVar;
                if (z2) {
                    B2 = bp6Var.j();
                } else {
                    B2 = bp6Var.B();
                }
                if (B2 != null) {
                    enbVar.c(rectF.left);
                    enbVar.c(rectF.top);
                    enbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (enbVar.b) {
            j = -1;
        } else {
            j = enbVar.a;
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
            View view2 = cp6Var.fragmentView;
            SparseArray sparseArray2 = cp6Var.a;
            RectF rectF2 = cp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = cp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(cp6Var.getThemedColor(nwb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((xqc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && prc.c(view3, cp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < cp6Var.fragmentView.getMeasuredWidth()) {
                    bp6 bp6Var2 = (bp6) eVar2;
                    if (z2) {
                        B = bp6Var2.j();
                    } else {
                        B = bp6Var2.B();
                    }
                    v45 v45Var = B;
                    if (v45Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        v45Var.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
