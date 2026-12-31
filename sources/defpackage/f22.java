package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class f22 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;

    public f22(int i, hp2 hp2Var) {
        this.a = (byte) 7;
        this.b = i;
        this.c = hp2Var;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r12, defpackage.jxb r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f22.run(org.telegram.tgnet.TLObject, jxb):void");
    }

    public f22(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
