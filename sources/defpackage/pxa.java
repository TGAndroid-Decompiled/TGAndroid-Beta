package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pxa implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pxa(ndb ndbVar, Runnable runnable, j31 j31Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 15;
        this.b = runnable;
        this.c = j31Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        pnb pnbVar = (pnb) this.b;
        TLRPC.TL_messages_foundStickerSets tL_messages_foundStickerSets = (TLRPC.TL_messages_foundStickerSets) this.d;
        String str = ((TLMethod_messages_searchStickerSets) this.c).q;
        qnb qnbVar = pnbVar.a;
        String str2 = qnbVar.V;
        opc opcVar = qnbVar.e;
        if (str.equals(str2)) {
            pnbVar.a();
            opcVar.b.h.getProgressDrawable().e = false;
            qnbVar.R = 0;
            opcVar.b(true);
            qnbVar.I.addAll(tL_messages_foundStickerSets.sets);
            qnbVar.f();
        }
    }

    private final void b() {
        uob uobVar = (uob) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        int i = uobVar.a;
        uobVar.R = true;
        boolean z = tLObject instanceof TLRPC.TL_boolTrue;
        int i2 = v28.e3;
        if (z) {
            uobVar.S = null;
            v28.f(i).k(i2, new Object[0]);
        } else if (tLObject instanceof TL_stories.canSendStoryCount) {
            uobVar.S = new zz(1, ((TL_stories.canSendStoryCount) tLObject).count_remains, -1L);
            v28.f(i).k(i2, new Object[0]);
        } else {
            uobVar.m(tL_error);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxa.run():void");
    }

    public pxa(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public pxa(Object obj, Object obj2, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }
}
