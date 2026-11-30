package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class vd9 {
    public final RenderNode a;
    public final o31 b;
    public final oib c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public vd9(RenderNode renderNode, o31 o31Var) {
        this.a = renderNode;
        this.b = o31Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        j15 z2;
        j15 z3;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        oib oibVar = this.c;
        oibVar.a = 0L;
        int i = 0;
        oibVar.b = false;
        o31 o31Var = this.b;
        boolean z4 = o31Var.b;
        ol6 ol6Var = (ol6) o31Var.c;
        int themedColor = ol6Var.getThemedColor(xrb.d6);
        RectF rectF = ol6Var.Z;
        oibVar.a(themedColor);
        oibVar.b(qia.f());
        SparseArray sparseArray = ol6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((fmc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && xmc.c(view, ol6Var.b, rectF) && rectF.right > 0.0f && rectF.left < ol6Var.fragmentView.getMeasuredWidth()) {
                nl6 nl6Var = (nl6) eVar;
                if (z4) {
                    z3 = nl6Var.j();
                } else {
                    z3 = nl6Var.z();
                }
                if (z3 != null) {
                    oibVar.c(rectF.left);
                    oibVar.c(rectF.top);
                    oibVar.a(eVar.getClassGuid());
                }
            }
        }
        if (oibVar.b) {
            j = -1;
        } else {
            j = oibVar.a;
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
            View view2 = ol6Var.fragmentView;
            SparseArray sparseArray2 = ol6Var.a;
            RectF rectF2 = ol6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = ol6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(ol6Var.getThemedColor(xrb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((fmc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && xmc.c(view3, ol6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < ol6Var.fragmentView.getMeasuredWidth()) {
                    nl6 nl6Var2 = (nl6) eVar2;
                    if (z4) {
                        z2 = nl6Var2.j();
                    } else {
                        z2 = nl6Var2.z();
                    }
                    j15 j15Var = z2;
                    if (j15Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        j15Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
