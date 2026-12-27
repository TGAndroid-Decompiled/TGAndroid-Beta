package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class p0f implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final yde b;

    public p0f(yde ydeVar, byte b) {
        this.a = b;
        this.b = ydeVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        yde ydeVar = this.b;
        switch (b) {
            case 0:
                c1f c1fVar = (c1f) ydeVar;
                Runnable runnable = c1fVar.N;
                if (z && c1fVar.M && (editTextBoldCursor = c1fVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    c1fVar.L.post(runnable);
                    return;
                }
                return;
            default:
                r1f r1fVar = (r1f) ydeVar;
                if (z) {
                    mre mreVar = r1fVar.Y;
                    if (r1fVar.X && (editTextBoldCursor2 = r1fVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(mreVar);
                        r1fVar.h.post(mreVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
