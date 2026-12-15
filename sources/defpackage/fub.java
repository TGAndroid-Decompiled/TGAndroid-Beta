package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class fub implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public fub(VoIPService voIPService, TLRPC.TL_error tL_error, String str) {
        this.a = (byte) 26;
        this.b = voIPService;
        this.d = tL_error;
        this.c = str;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fub.run():void");
    }

    public fub(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
