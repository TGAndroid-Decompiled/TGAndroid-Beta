package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class cj9 {
    public final RenderNode a;
    public final w41 b;
    public final lob c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public cj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        k55 B;
        k55 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        lob lobVar = this.c;
        lobVar.a = 0L;
        int i = 0;
        lobVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        wp6 wp6Var = (wp6) w41Var.c;
        int themedColor = wp6Var.getThemedColor(vxb.X5);
        RectF rectF = wp6Var.Z;
        lobVar.a(themedColor);
        lobVar.b(doa.f());
        SparseArray sparseArray = wp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((gsc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && ysc.c(view, wp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < wp6Var.fragmentView.getMeasuredWidth()) {
                vp6 vp6Var = (vp6) eVar;
                if (z2) {
                    B2 = vp6Var.j();
                } else {
                    B2 = vp6Var.B();
                }
                if (B2 != null) {
                    lobVar.c(rectF.left);
                    lobVar.c(rectF.top);
                    lobVar.a(eVar.getClassGuid());
                }
            }
        }
        if (lobVar.b) {
            j = -1;
        } else {
            j = lobVar.a;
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
            View view2 = wp6Var.fragmentView;
            SparseArray sparseArray2 = wp6Var.a;
            RectF rectF2 = wp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = wp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(wp6Var.getThemedColor(vxb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((gsc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && ysc.c(view3, wp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < wp6Var.fragmentView.getMeasuredWidth()) {
                    vp6 vp6Var2 = (vp6) eVar2;
                    if (z2) {
                        B = vp6Var2.j();
                    } else {
                        B = vp6Var2.B();
                    }
                    k55 k55Var = B;
                    if (k55Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k55Var.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
