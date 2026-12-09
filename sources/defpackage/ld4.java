package defpackage;

import java.util.ArrayList;
public final class ld4 implements Runnable {
    public final byte a;
    public final wf b;

    public ld4(wf wfVar, byte b) {
        this.a = b;
        this.b = wfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf wfVar = this.b;
        switch (b) {
            case 0:
                ((td4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                return;
            case 1:
                ((td4) wfVar.c).a(wfVar.b, -3, (ArrayList) wfVar.d);
                return;
            default:
                ((td4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                return;
        }
    }
}
