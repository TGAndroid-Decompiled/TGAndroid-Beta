package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sv0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sv0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        this.a = (byte) 24;
        this.d = em1Var;
        this.c = tL_premiumGiftOption;
        this.b = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sv0.run():void");
    }

    public sv0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }
}
