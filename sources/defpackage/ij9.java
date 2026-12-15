package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class ij9 {
    public final RenderNode a;
    public final w41 b;
    public final xob c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public ij9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        p55 B;
        p55 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        xob xobVar = this.c;
        xobVar.a = 0L;
        int i = 0;
        xobVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        bq6 bq6Var = (bq6) w41Var.c;
        int themedColor = bq6Var.getThemedColor(gyb.X5);
        RectF rectF = bq6Var.Z;
        xobVar.a(themedColor);
        xobVar.b(joa.f());
        SparseArray sparseArray = bq6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((ssc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && ktc.c(view, bq6Var.b, rectF) && rectF.right > 0.0f && rectF.left < bq6Var.fragmentView.getMeasuredWidth()) {
                aq6 aq6Var = (aq6) eVar;
                if (z2) {
                    B2 = aq6Var.j();
                } else {
                    B2 = aq6Var.B();
                }
                if (B2 != null) {
                    xobVar.c(rectF.left);
                    xobVar.c(rectF.top);
                    xobVar.a(eVar.getClassGuid());
                }
            }
        }
        if (xobVar.b) {
            j = -1;
        } else {
            j = xobVar.a;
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
            View view2 = bq6Var.fragmentView;
            SparseArray sparseArray2 = bq6Var.a;
            RectF rectF2 = bq6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = bq6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(bq6Var.getThemedColor(gyb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((ssc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && ktc.c(view3, bq6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < bq6Var.fragmentView.getMeasuredWidth()) {
                    aq6 aq6Var2 = (aq6) eVar2;
                    if (z2) {
                        B = aq6Var2.j();
                    } else {
                        B = aq6Var2.B();
                    }
                    p55 p55Var = B;
                    if (p55Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        p55Var.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
