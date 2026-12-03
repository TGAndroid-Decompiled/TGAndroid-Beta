package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class pf9 {
    public final RenderNode a;
    public final l41 b;
    public final mkb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public pf9(RenderNode renderNode, l41 l41Var) {
        this.a = renderNode;
        this.b = l41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        a35 A;
        a35 A2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        mkb mkbVar = this.c;
        mkbVar.a = 0L;
        int i = 0;
        mkbVar.b = false;
        l41 l41Var = this.b;
        boolean z2 = l41Var.b;
        en6 en6Var = (en6) l41Var.c;
        int themedColor = en6Var.getThemedColor(wtb.d6);
        RectF rectF = en6Var.Z;
        mkbVar.a(themedColor);
        mkbVar.b(lka.f());
        SparseArray sparseArray = en6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((goc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && yoc.c(view, en6Var.b, rectF) && rectF.right > 0.0f && rectF.left < en6Var.fragmentView.getMeasuredWidth()) {
                dn6 dn6Var = (dn6) eVar;
                if (z2) {
                    A2 = dn6Var.j();
                } else {
                    A2 = dn6Var.A();
                }
                if (A2 != null) {
                    mkbVar.c(rectF.left);
                    mkbVar.c(rectF.top);
                    mkbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (mkbVar.b) {
            j = -1;
        } else {
            j = mkbVar.a;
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
            View view2 = en6Var.fragmentView;
            SparseArray sparseArray2 = en6Var.a;
            RectF rectF2 = en6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = en6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(en6Var.getThemedColor(wtb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((goc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && yoc.c(view3, en6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < en6Var.fragmentView.getMeasuredWidth()) {
                    dn6 dn6Var2 = (dn6) eVar2;
                    if (z2) {
                        A = dn6Var2.j();
                    } else {
                        A = dn6Var2.A();
                    }
                    a35 a35Var = A;
                    if (a35Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        a35Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
