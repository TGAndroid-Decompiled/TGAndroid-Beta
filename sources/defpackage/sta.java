package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.ui.TwoStepVerificationActivity;
public final class sta implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public sta(meb mebVar, Runnable runnable, l31 l31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 16;
        this.c = runnable;
        this.b = l31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        oob oobVar = (oob) this.c;
        TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
        String str = ((TLMethod_messages_searchStickerSets) this.b).q;
        pob pobVar = oobVar.a;
        String str2 = pobVar.V;
        xqc xqcVar = pobVar.e;
        if (str.equals(str2)) {
            oobVar.a();
            xqcVar.b.h.getProgressDrawable().e = false;
            pobVar.R = 0;
            xqcVar.b(true);
            pobVar.I.addAll(tL_messages_foundStickerSets.sets);
            pobVar.f();
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sta.run():void");
    }

    public sta(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = str;
    }

    public sta(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }
}
