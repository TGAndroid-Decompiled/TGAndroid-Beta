package defpackage;

import java.util.ArrayList;
public final class ae4 implements Runnable {
    public final byte a;
    public final wf b;

    public ae4(wf wfVar, byte b) {
        this.a = b;
        this.b = wfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf wfVar = this.b;
        switch (b) {
            case 0:
                ((ie4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                return;
            case 1:
                ((ie4) wfVar.c).a(wfVar.b, -3, (ArrayList) wfVar.d);
                return;
            default:
                ((ie4) wfVar.c).a(wfVar.b, -4, (ArrayList) wfVar.d);
                return;
        }
    }
}
