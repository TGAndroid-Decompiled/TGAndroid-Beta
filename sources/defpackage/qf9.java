package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class qf9 {
    public final RenderNode a;
    public final l41 b;
    public final nkb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public qf9(RenderNode renderNode, l41 l41Var) {
        this.a = renderNode;
        this.b = l41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        b35 A;
        b35 A2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        nkb nkbVar = this.c;
        nkbVar.a = 0L;
        int i = 0;
        nkbVar.b = false;
        l41 l41Var = this.b;
        boolean z2 = l41Var.b;
        fn6 fn6Var = (fn6) l41Var.c;
        int themedColor = fn6Var.getThemedColor(xtb.d6);
        RectF rectF = fn6Var.Z;
        nkbVar.a(themedColor);
        nkbVar.b(mka.f());
        SparseArray sparseArray = fn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((hoc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && zoc.c(view, fn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < fn6Var.fragmentView.getMeasuredWidth()) {
                en6 en6Var = (en6) eVar;
                if (z2) {
                    A2 = en6Var.j();
                } else {
                    A2 = en6Var.A();
                }
                if (A2 != null) {
                    nkbVar.c(rectF.left);
                    nkbVar.c(rectF.top);
                    nkbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (nkbVar.b) {
            j = -1;
        } else {
            j = nkbVar.a;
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
            View view2 = fn6Var.fragmentView;
            SparseArray sparseArray2 = fn6Var.a;
            RectF rectF2 = fn6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = fn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(fn6Var.getThemedColor(xtb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((hoc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && zoc.c(view3, fn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < fn6Var.fragmentView.getMeasuredWidth()) {
                    en6 en6Var2 = (en6) eVar2;
                    if (z2) {
                        A = en6Var2.j();
                    } else {
                        A = en6Var2.A();
                    }
                    b35 b35Var = A;
                    if (b35Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        b35Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
