package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class gh9 {
    public final RenderNode a;
    public final r41 b;
    public final imb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public gh9(RenderNode renderNode, r41 r41Var) {
        this.a = renderNode;
        this.b = r41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        q35 B;
        q35 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        imb imbVar = this.c;
        imbVar.a = 0L;
        int i = 0;
        imbVar.b = false;
        r41 r41Var = this.b;
        boolean z2 = r41Var.b;
        wn6 wn6Var = (wn6) r41Var.c;
        int themedColor = wn6Var.getThemedColor(svb.d6);
        RectF rectF = wn6Var.Z;
        imbVar.a(themedColor);
        imbVar.b(fma.f());
        SparseArray sparseArray = wn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((dqc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && wqc.c(view, wn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < wn6Var.fragmentView.getMeasuredWidth()) {
                vn6 vn6Var = (vn6) eVar;
                if (z2) {
                    B2 = vn6Var.j();
                } else {
                    B2 = vn6Var.B();
                }
                if (B2 != null) {
                    imbVar.c(rectF.left);
                    imbVar.c(rectF.top);
                    imbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (imbVar.b) {
            j = -1;
        } else {
            j = imbVar.a;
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
            View view2 = wn6Var.fragmentView;
            SparseArray sparseArray2 = wn6Var.a;
            RectF rectF2 = wn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = wn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(wn6Var.getThemedColor(svb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((dqc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && wqc.c(view3, wn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < wn6Var.fragmentView.getMeasuredWidth()) {
                    vn6 vn6Var2 = (vn6) eVar2;
                    if (z2) {
                        B = vn6Var2.j();
                    } else {
                        B = vn6Var2.B();
                    }
                    q35 q35Var = B;
                    if (q35Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        q35Var.B(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
