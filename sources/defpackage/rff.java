package defpackage;

import org.telegram.tgnet.TLObject;
public final class rff implements Runnable {
    public final byte a;
    public final sff b;
    public final TLObject c;
    public final p71 d;
    public final jxb e;

    public rff(sff sffVar, TLObject tLObject, p71 p71Var, jxb jxbVar) {
        this.a = (byte) 1;
        this.b = sffVar;
        this.c = tLObject;
        this.d = p71Var;
        this.e = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        flb flbVar = flb.boolTrue;
        boolean z = true;
        jxb jxbVar = this.e;
        TLObject tLObject = this.c;
        p71 p71Var = this.d;
        sff sffVar = this.b;
        switch (b) {
            case 0:
                tff tffVar = sffVar.i;
                if (!loa.d(flbVar, tLObject) || jxbVar != null) {
                    tffVar.getClass();
                    z = false;
                }
                p71Var.a(Boolean.valueOf(z));
                tffVar.getClass();
                return;
            case 1:
                tff tffVar2 = sffVar.i;
                boolean z2 = tLObject instanceof g8d;
                if (z2) {
                    gg7.w1(tffVar2.a).d4((g8d) tLObject, false);
                }
                e51.a(tffVar2.a).b();
                if (!z2 || jxbVar != null) {
                    z = false;
                }
                p71Var.a(Boolean.valueOf(z));
                return;
            default:
                tff tffVar3 = sffVar.i;
                if (!loa.d(flbVar, tLObject) || jxbVar != null) {
                    tffVar3.getClass();
                    z = false;
                }
                p71Var.a(Boolean.valueOf(z));
                tffVar3.getClass();
                return;
        }
    }

    public rff(sff sffVar, p71 p71Var, TLObject tLObject, jxb jxbVar, byte b) {
        this.a = b;
        this.b = sffVar;
        this.d = p71Var;
        this.c = tLObject;
        this.e = jxbVar;
    }
}
