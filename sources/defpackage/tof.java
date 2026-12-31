package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class tof implements Runnable {
    public final byte a;
    public final Object b;

    public tof(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        EditTextBoldCursor editTextBoldCursor;
        t3g t3gVar = (t3g) this.b;
        if (t3gVar.X && (editTextBoldCursor = t3gVar.h) != null && editTextBoldCursor.isAttachedToWindow() && t3gVar.h.hasWindowFocus()) {
            t3gVar.h.requestFocus();
            if (pm.J3(t3gVar.h)) {
                t3gVar.X = false;
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tof.run():void");
    }
}
