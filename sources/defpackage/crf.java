package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class crf implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final q4f b;

    public crf(q4f q4fVar, byte b) {
        this.a = b;
        this.b = q4fVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        q4f q4fVar = this.b;
        switch (b) {
            case 0:
                nrf nrfVar = (nrf) q4fVar;
                Runnable runnable = nrfVar.N;
                if (z && nrfVar.M && (editTextBoldCursor = nrfVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    nrfVar.L.post(runnable);
                    return;
                }
                return;
            default:
                dsf dsfVar = (dsf) q4fVar;
                if (z) {
                    ehf ehfVar = dsfVar.Y;
                    if (dsfVar.X && (editTextBoldCursor2 = dsfVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(ehfVar);
                        dsfVar.h.post(ehfVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
