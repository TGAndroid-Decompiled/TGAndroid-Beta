package defpackage;

import android.view.MotionEvent;
public final class vc5 {
    public final byte a;
    public final wga b;

    public vc5(wga wgaVar, byte b) {
        this.a = b;
        this.b = wgaVar;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        wga wgaVar = this.b;
        switch (b) {
            case 0:
                return wgaVar.c(motionEvent);
            default:
                return wgaVar.d(motionEvent);
        }
    }
}
