package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class s7d implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final lmc b;

    public s7d(lmc lmcVar, byte b) {
        this.a = b;
        this.b = lmcVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        lmc lmcVar = this.b;
        switch (b) {
            case 0:
                e8d e8dVar = (e8d) lmcVar;
                Runnable runnable = e8dVar.K;
                if (z && e8dVar.J && (editTextBoldCursor = e8dVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e8dVar.I.post(runnable);
                    return;
                }
                return;
            default:
                u8d u8dVar = (u8d) lmcVar;
                if (z) {
                    j6d j6dVar = u8dVar.V;
                    if (u8dVar.U && (editTextBoldCursor2 = u8dVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(j6dVar);
                        u8dVar.h.post(j6dVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
