package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class deb implements RequestDelegate {
    public final byte a;
    public final afb b;

    public deb(afb afbVar, byte b) {
        this.a = b;
        this.b = afbVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        afb afbVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new gdb(afbVar, tLObject, (byte) 1));
                return;
            case 1:
                cm.f3(new gdb(afbVar, tLObject, (byte) 2));
                return;
            case 2:
                cm.f3(new gdb(afbVar, tLObject, (byte) 3));
                return;
            case 3:
                cm.f3(new gdb(afbVar, tLObject, (byte) 4));
                return;
            default:
                cm.f3(new gdb(afbVar, tLObject, (byte) 0));
                return;
        }
    }
}
