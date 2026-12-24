package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class dl9 {
    public final RenderNode a;
    public final t41 b;
    public final erb c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public dl9(RenderNode renderNode, t41 t41Var) {
        this.a = renderNode;
        this.b = t41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        y55 B;
        y55 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        erb erbVar = this.c;
        erbVar.a = 0L;
        int i = 0;
        erbVar.b = false;
        t41 t41Var = this.b;
        boolean z2 = t41Var.b;
        qq6 qq6Var = (qq6) t41Var.c;
        int themedColor = qq6Var.getThemedColor(p0c.X5);
        RectF rectF = qq6Var.Z;
        erbVar.a(themedColor);
        erbVar.b(hqa.f());
        SparseArray sparseArray = qq6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((zvc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && rwc.c(view, qq6Var.b, rectF) && rectF.right > 0.0f && rectF.left < qq6Var.fragmentView.getMeasuredWidth()) {
                pq6 pq6Var = (pq6) eVar;
                if (z2) {
                    B2 = pq6Var.j();
                } else {
                    B2 = pq6Var.B();
                }
                if (B2 != null) {
                    erbVar.c(rectF.left);
                    erbVar.c(rectF.top);
                    erbVar.a(eVar.getClassGuid());
                }
            }
        }
        if (erbVar.b) {
            j = -1;
        } else {
            j = erbVar.a;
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
            View view2 = qq6Var.fragmentView;
            SparseArray sparseArray2 = qq6Var.a;
            RectF rectF2 = qq6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = qq6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(qq6Var.getThemedColor(p0c.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((zvc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && rwc.c(view3, qq6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < qq6Var.fragmentView.getMeasuredWidth()) {
                    pq6 pq6Var2 = (pq6) eVar2;
                    if (z2) {
                        B = pq6Var2.j();
                    } else {
                        B = pq6Var2.B();
                    }
                    y55 y55Var = B;
                    if (y55Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        y55Var.f(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
