package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class af9 {
    public final RenderNode a;
    public final z31 b;
    public final ujb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public af9(RenderNode renderNode, z31 z31Var) {
        this.a = renderNode;
        this.b = z31Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        g25 A;
        g25 A2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        ujb ujbVar = this.c;
        ujbVar.a = 0L;
        int i = 0;
        ujbVar.b = false;
        z31 z31Var = this.b;
        boolean z2 = z31Var.b;
        lm6 lm6Var = (lm6) z31Var.c;
        int themedColor = lm6Var.getThemedColor(etb.d6);
        RectF rectF = lm6Var.Z;
        ujbVar.a(themedColor);
        ujbVar.b(wja.f());
        SparseArray sparseArray = lm6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((mnc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && eoc.c(view, lm6Var.b, rectF) && rectF.right > 0.0f && rectF.left < lm6Var.fragmentView.getMeasuredWidth()) {
                km6 km6Var = (km6) eVar;
                if (z2) {
                    A2 = km6Var.j();
                } else {
                    A2 = km6Var.A();
                }
                if (A2 != null) {
                    ujbVar.c(rectF.left);
                    ujbVar.c(rectF.top);
                    ujbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (ujbVar.b) {
            j = -1;
        } else {
            j = ujbVar.a;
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
            View view2 = lm6Var.fragmentView;
            SparseArray sparseArray2 = lm6Var.a;
            RectF rectF2 = lm6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = lm6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(lm6Var.getThemedColor(etb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((mnc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && eoc.c(view3, lm6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < lm6Var.fragmentView.getMeasuredWidth()) {
                    km6 km6Var2 = (km6) eVar2;
                    if (z2) {
                        A = km6Var2.j();
                    } else {
                        A = km6Var2.A();
                    }
                    g25 g25Var = A;
                    if (g25Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        g25Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
