package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class eq9 {
    public final RenderNode a;
    public final n51 b;
    public final xwb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public eq9(RenderNode renderNode, n51 n51Var) {
        this.a = renderNode;
        this.b = n51Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        ca5 E;
        ca5 E2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        xwb xwbVar = this.c;
        xwbVar.a = 0L;
        int i = 0;
        xwbVar.b = false;
        n51 n51Var = this.b;
        boolean z2 = n51Var.b;
        iv6 iv6Var = (iv6) n51Var.c;
        int themedColor = iv6Var.getThemedColor(j6c.X5);
        RectF rectF = iv6Var.c0;
        xwbVar.a(themedColor);
        xwbVar.b(hwa.f());
        SparseArray sparseArray = iv6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((a3d) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && s3d.c(view, iv6Var.b, rectF) && rectF.right > 0.0f && rectF.left < iv6Var.fragmentView.getMeasuredWidth()) {
                hv6 hv6Var = (hv6) eVar;
                if (z2) {
                    E2 = hv6Var.k();
                } else {
                    E2 = hv6Var.E();
                }
                if (E2 != null) {
                    xwbVar.c(rectF.left);
                    xwbVar.c(rectF.top);
                    xwbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (xwbVar.b) {
            j = -1;
        } else {
            j = xwbVar.a;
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
            View view2 = iv6Var.fragmentView;
            SparseArray sparseArray2 = iv6Var.a;
            RectF rectF2 = iv6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = iv6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(iv6Var.getThemedColor(j6c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((a3d) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && s3d.c(view3, iv6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < iv6Var.fragmentView.getMeasuredWidth()) {
                    hv6 hv6Var2 = (hv6) eVar2;
                    if (z2) {
                        E = hv6Var2.k();
                    } else {
                        E = hv6Var2.E();
                    }
                    ca5 ca5Var = E;
                    if (ca5Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        ca5Var.t(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
