package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kl3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public kl3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, n72 n72Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = n72Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kl3.run():void");
    }

    public kl3(t17 t17Var, u17 u17Var, int i, s17 s17Var, boolean z) {
        this.a = (byte) 2;
        this.f = t17Var;
        this.c = u17Var;
        this.b = i;
        this.e = s17Var;
        this.d = z;
    }

    public kl3(fg7 fg7Var, TLRPC.Chat chat, boolean z, int i, hn1 hn1Var) {
        this.a = (byte) 3;
        this.f = fg7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = hn1Var;
    }

    public kl3(w18 w18Var, t58 t58Var, int i, boolean z, xs5 xs5Var) {
        this.a = (byte) 4;
        this.f = w18Var;
        this.c = t58Var;
        this.b = i;
        this.d = z;
        this.e = xs5Var;
    }

    public kl3(oca ocaVar, TLObject tLObject, aca acaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ocaVar;
        this.e = tLObject;
        this.c = acaVar;
        this.d = z;
        this.b = i;
    }

    public kl3(qec qecVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = qecVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public kl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
