package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class np3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public np3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, j92 j92Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = j92Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np3.run():void");
    }

    public np3(na7 na7Var, oa7 oa7Var, int i, ma7 ma7Var, boolean z) {
        this.a = (byte) 2;
        this.f = na7Var;
        this.c = oa7Var;
        this.b = i;
        this.e = ma7Var;
        this.d = z;
    }

    public np3(ep7 ep7Var, TLRPC.Chat chat, boolean z, int i, vo1 vo1Var) {
        this.a = (byte) 3;
        this.f = ep7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vo1Var;
    }

    public np3(sc8 sc8Var, tg8 tg8Var, int i, boolean z, f16 f16Var) {
        this.a = (byte) 4;
        this.f = sc8Var;
        this.c = tg8Var;
        this.b = i;
        this.d = z;
        this.e = f16Var;
    }

    public np3(noa noaVar, TLObject tLObject, zna znaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = noaVar;
        this.e = tLObject;
        this.c = znaVar;
        this.d = z;
        this.b = i;
    }

    public np3(reb rebVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = rebVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public np3(ksc kscVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kscVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public np3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
