package defpackage;

import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.util.SparseArray;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class fj9 {
    public final RenderNode a;
    public final w41 b;
    public final sob c = new Object();
    public long d = 0;
    public int e;
    public int f;

    public fj9(RenderNode renderNode, w41 w41Var) {
        this.a = renderNode;
        this.b = w41Var;
    }

    public final void a() {
        long j;
        boolean z;
        RecordingCanvas recordingCanvas;
        m55 B;
        m55 B2;
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        sob sobVar = this.c;
        sobVar.a = 0L;
        int i = 0;
        sobVar.b = false;
        w41 w41Var = this.b;
        boolean z2 = w41Var.b;
        yp6 yp6Var = (yp6) w41Var.c;
        int themedColor = yp6Var.getThemedColor(cyb.X5);
        RectF rectF = yp6Var.Z;
        sobVar.a(themedColor);
        sobVar.b(goa.f());
        SparseArray sparseArray = yp6Var.a;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            e eVar = ((osc) sparseArray.valueAt(i2)).a;
            View view = eVar.fragmentView;
            if (view != null && gtc.c(view, yp6Var.b, rectF) && rectF.right > 0.0f && rectF.left < yp6Var.fragmentView.getMeasuredWidth()) {
                xp6 xp6Var = (xp6) eVar;
                if (z2) {
                    B2 = xp6Var.j();
                } else {
                    B2 = xp6Var.B();
                }
                if (B2 != null) {
                    sobVar.c(rectF.left);
                    sobVar.c(rectF.top);
                    sobVar.a(eVar.getClassGuid());
                }
            }
        }
        if (sobVar.b) {
            j = -1;
        } else {
            j = sobVar.a;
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
            View view2 = yp6Var.fragmentView;
            SparseArray sparseArray2 = yp6Var.a;
            RectF rectF2 = yp6Var.Z;
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = yp6Var.fragmentView.getMeasuredHeight();
            beginRecording.drawColor(yp6Var.getThemedColor(cyb.X5));
            int size2 = sparseArray2.size();
            while (i < size2) {
                e eVar2 = ((osc) sparseArray2.valueAt(i)).a;
                View view3 = eVar2.fragmentView;
                if (view3 != null && gtc.c(view3, yp6Var.b, rectF2) && rectF2.right > 0.0f && rectF2.left < yp6Var.fragmentView.getMeasuredWidth()) {
                    xp6 xp6Var2 = (xp6) eVar2;
                    if (z2) {
                        B = xp6Var2.j();
                    } else {
                        B = xp6Var2.B();
                    }
                    m55 m55Var = B;
                    if (m55Var != null) {
                        beginRecording.save();
                        beginRecording.translate(rectF2.left, rectF2.top);
                        recordingCanvas = beginRecording;
                        m55Var.J(0.0f, 0.0f, measuredWidth, measuredHeight, recordingCanvas);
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
