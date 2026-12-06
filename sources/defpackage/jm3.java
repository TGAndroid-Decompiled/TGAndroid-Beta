package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public jm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, f82 f82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = f82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm3.run():void");
    }

    public jm3(e37 e37Var, f37 f37Var, int i, d37 d37Var, boolean z) {
        this.a = (byte) 2;
        this.f = e37Var;
        this.c = f37Var;
        this.b = i;
        this.e = d37Var;
        this.d = z;
    }

    public jm3(qh7 qh7Var, TLRPC.Chat chat, boolean z, int i, zn1 zn1Var) {
        this.a = (byte) 3;
        this.f = qh7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = zn1Var;
    }

    public jm3(a48 a48Var, z78 z78Var, int i, boolean z, hu5 hu5Var) {
        this.a = (byte) 4;
        this.f = a48Var;
        this.c = z78Var;
        this.b = i;
        this.d = z;
        this.e = hu5Var;
    }

    public jm3(vea veaVar, TLObject tLObject, hea heaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = veaVar;
        this.e = tLObject;
        this.c = heaVar;
        this.d = z;
        this.b = i;
    }

    public jm3(o4b o4bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = o4bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public jm3(hhc hhcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = hhcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public jm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
