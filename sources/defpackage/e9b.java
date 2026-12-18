package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e9b implements RequestDelegate {
    public final byte a = 1;
    public final pcb b;
    public final long c;
    public final long d;
    public final long e;
    public final Object f;

    public e9b(pcb pcbVar, long j, long j2, yvc yvcVar, long j3) {
        this.b = pcbVar;
        this.c = j;
        this.d = j2;
        this.f = yvcVar;
        this.e = j3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                pcb pcbVar = this.b;
                pcbVar.getClass();
                cm.f3(new t9b(pcbVar, (ee) obj, tLObject, this.c, this.d, this.e, tL_error));
                return;
            default:
                cm.f3(new t9b(this.b, tLObject, this.c, this.d, (yvc) obj, tL_error, this.e));
                return;
        }
    }

    public e9b(pcb pcbVar, ee eeVar, long j, long j2, long j3) {
        this.b = pcbVar;
        this.f = eeVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
