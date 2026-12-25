package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class rq3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public rq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, ea2 ea2Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = ea2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq3.run():void");
    }

    public rq3(lb7 lb7Var, mb7 mb7Var, int i, kb7 kb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = lb7Var;
        this.c = mb7Var;
        this.b = i;
        this.e = kb7Var;
        this.d = z;
    }

    public rq3(cq7 cq7Var, TLRPC.Chat chat, boolean z, int i, rp1 rp1Var) {
        this.a = (byte) 3;
        this.f = cq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = rp1Var;
    }

    public rq3(hd8 hd8Var, fh8 fh8Var, int i, boolean z, i26 i26Var) {
        this.a = (byte) 4;
        this.f = hd8Var;
        this.c = fh8Var;
        this.b = i;
        this.d = z;
        this.e = i26Var;
    }

    public rq3(epa epaVar, TLObject tLObject, qoa qoaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = epaVar;
        this.e = tLObject;
        this.c = qoaVar;
        this.d = z;
        this.b = i;
    }

    public rq3(qfb qfbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = qfbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public rq3(jtc jtcVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = jtcVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public rq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
