package defpackage;

import android.view.ViewTreeObserver;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t2g implements ViewTreeObserver.OnWindowFocusChangeListener {
    public final byte a;
    public final mgf b;

    public t2g(mgf mgfVar, byte b) {
        this.a = b;
        this.b = mgfVar;
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        EditTextBoldCursor editTextBoldCursor;
        EditTextBoldCursor editTextBoldCursor2;
        byte b = this.a;
        mgf mgfVar = this.b;
        switch (b) {
            case 0:
                e3g e3gVar = (e3g) mgfVar;
                Runnable runnable = e3gVar.N;
                if (z && e3gVar.M && (editTextBoldCursor = e3gVar.L) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    e3gVar.L.post(runnable);
                    return;
                }
                return;
            default:
                t3g t3gVar = (t3g) mgfVar;
                if (z) {
                    tof tofVar = t3gVar.Y;
                    if (t3gVar.X && (editTextBoldCursor2 = t3gVar.h) != null) {
                        editTextBoldCursor2.removeCallbacks(tofVar);
                        t3gVar.h.post(tofVar);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
