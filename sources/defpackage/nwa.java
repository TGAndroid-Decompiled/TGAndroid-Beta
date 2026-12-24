package defpackage;

import org.telegram.tgnet.RequestDelegate;
public final class nwa implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public nwa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r14, org.telegram.tgnet.TLRPC.TL_error r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nwa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }
}
