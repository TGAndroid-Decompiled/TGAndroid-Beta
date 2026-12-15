package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class gj9 {
    public final RenderNode a;
    public final w41 b;
    public final vob c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public gj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        n55 B;
        n55 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        vob vobVar = this.c;
        vobVar.a = 0L;
        int i = 0;
        vobVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        zp6 zp6Var = (zp6) w41Var.c;
        int themedColor = zp6Var.getThemedColor(eyb.X5);
        RectF rectF = zp6Var.Z;
        vobVar.a(themedColor);
        vobVar.b(hoa.f());
        SparseArray sparseArray = zp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((qsc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && itc.c(view, zp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < zp6Var.fragmentView.getMeasuredWidth()) {
                yp6 yp6Var = (yp6) eVar;
                if (z2) {
                    B2 = yp6Var.j();
                } else {
                    B2 = yp6Var.B();
                }
                if (B2 != null) {
                    vobVar.c(rectF.left);
                    vobVar.c(rectF.top);
                    vobVar.a(eVar.getClassGuid());
                }
            }
        }
        if (vobVar.b) {
            j = -1;
        } else {
            j = vobVar.a;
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
            View view2 = zp6Var.fragmentView;
            SparseArray sparseArray2 = zp6Var.a;
            RectF rectF2 = zp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = zp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(zp6Var.getThemedColor(eyb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((qsc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && itc.c(view3, zp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < zp6Var.fragmentView.getMeasuredWidth()) {
                    yp6 yp6Var2 = (yp6) eVar2;
                    if (z2) {
                        B = yp6Var2.j();
                    } else {
                        B = yp6Var2.B();
                    }
                    n55 n55Var = B;
                    if (n55Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        n55Var.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
