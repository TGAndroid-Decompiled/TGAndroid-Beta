package defpackage;

import org.telegram.tgnet.TLObject;
public final class rt2 implements Runnable {
    public final byte a;
    public final rjf b;
    public final TLObject c;
    public final jxb d;

    public rt2(rjf rjfVar, TLObject tLObject, jxb jxbVar, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = tLObject;
        this.d = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = null;
        jxb jxbVar = this.d;
        TLObject tLObject = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a(tLObject, jxbVar);
                return;
            case 1:
                if (tLObject instanceof rrd) {
                    obj = ((rrd) tLObject).status;
                }
                rjfVar.a(obj, jxbVar);
                return;
            case 2:
                if (tLObject instanceof gjd) {
                    obj = (gjd) tLObject;
                }
                rjfVar.a(obj, jxbVar);
                return;
            default:
                rjfVar.a(tLObject, jxbVar);
                return;
        }
    }
}
