package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class oc9 {
    public final RenderNode a;
    public final o31 b;
    public final hhb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public oc9(RenderNode renderNode, o31 o31Var) {
        this.a = renderNode;
        this.b = o31Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        o05 A;
        o05 A2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        hhb hhbVar = this.c;
        hhbVar.a = 0L;
        int i = 0;
        hhbVar.b = false;
        o31 o31Var = this.b;
        boolean z2 = o31Var.b;
        kk6 kk6Var = (kk6) o31Var.c;
        int themedColor = kk6Var.getThemedColor(pqb.d6);
        RectF rectF = kk6Var.Z;
        hhbVar.a(themedColor);
        hhbVar.b(kha.f());
        SparseArray sparseArray = kk6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((xkc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && plc.c(view, kk6Var.b, rectF) && rectF.right > 0.0f && rectF.left < kk6Var.fragmentView.getMeasuredWidth()) {
                jk6 jk6Var = (jk6) eVar;
                if (z2) {
                    A2 = jk6Var.j();
                } else {
                    A2 = jk6Var.A();
                }
                if (A2 != null) {
                    hhbVar.c(rectF.left);
                    hhbVar.c(rectF.top);
                    hhbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (hhbVar.b) {
            j = -1;
        } else {
            j = hhbVar.a;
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
            View view2 = kk6Var.fragmentView;
            SparseArray sparseArray2 = kk6Var.a;
            RectF rectF2 = kk6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = kk6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(kk6Var.getThemedColor(pqb.d6));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((xkc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && plc.c(view3, kk6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < kk6Var.fragmentView.getMeasuredWidth()) {
                    jk6 jk6Var2 = (jk6) eVar2;
                    if (z2) {
                        A = jk6Var2.j();
                    } else {
                        A = jk6Var2.A();
                    }
                    o05 o05Var = A;
                    if (o05Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        o05Var.e(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
