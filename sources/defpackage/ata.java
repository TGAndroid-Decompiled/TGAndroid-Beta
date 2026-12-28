package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class ata implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ata(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r12, org.telegram.tgnet.TLRPC.TL_error r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ata.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }
}
