package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hhd implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final uuc b;

    public hhd(uuc uucVar, byte b) {
        this.a = b;
        this.b = uucVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        uuc uucVar = this.b;
        switch (b) {
            case 0:
                thd thdVar = (thd) uucVar;
                Runnable runnable = thdVar.N;
                if (z && thdVar.M && (editTextBoldCursor = thdVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    thdVar.L.post(runnable);
                    return;
                }
                return;
            default:
                jid jidVar = (jid) uucVar;
                if (z) {
                    g8d g8dVar = jidVar.Y;
                    if (jidVar.X && (editTextBoldCursor2 = jidVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(g8dVar);
                        jidVar.h.post(g8dVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
