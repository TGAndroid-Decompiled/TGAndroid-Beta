package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class te9 {
    public final RenderNode a;
    public final t41 b;
    public final thb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public te9(RenderNode renderNode, t41 t41Var) {
        this.a = renderNode;
        this.b = t41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        k45 F;
        k45 F2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        thb thbVar = this.c;
        thbVar.a = 0L;
        int i = 0;
        thbVar.b = false;
        t41 t41Var = this.b;
        boolean z2 = t41Var.b;
        hn6 hn6Var = (hn6) t41Var.c;
        int themedColor = hn6Var.getThemedColor(ave.X5);
        RectF rectF = hn6Var.c0;
        thbVar.a(themedColor);
        thbVar.b(oia.f());
        SparseArray sparseArray = hn6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((frf) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && xrf.c(view, hn6Var.b, rectF) && rectF.right > 0.0f && rectF.left < hn6Var.fragmentView.getMeasuredWidth()) {
                gn6 gn6Var = (gn6) eVar;
                if (z2) {
                    F2 = gn6Var.j();
                } else {
                    F2 = gn6Var.F();
                }
                if (F2 != null) {
                    thbVar.c(rectF.left);
                    thbVar.c(rectF.top);
                    thbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (thbVar.b) {
            j = -1;
        } else {
            j = thbVar.a;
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
            View view2 = hn6Var.fragmentView;
            SparseArray sparseArray2 = hn6Var.a;
            RectF rectF2 = hn6Var.c0;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = hn6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(hn6Var.getThemedColor(ave.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((frf) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && xrf.c(view3, hn6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < hn6Var.fragmentView.getMeasuredWidth()) {
                    gn6 gn6Var2 = (gn6) eVar2;
                    if (z2) {
                        F = gn6Var2.j();
                    } else {
                        F = gn6Var2.F();
                    }
                    k45 k45Var = F;
                    if (k45Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        k45Var.f(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
