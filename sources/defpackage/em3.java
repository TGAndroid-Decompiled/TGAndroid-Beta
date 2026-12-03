package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class em3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public em3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, b82 b82Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = b82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em3.run():void");
    }

    public em3(o27 o27Var, p27 p27Var, int i, n27 n27Var, boolean z) {
        this.a = (byte) 2;
        this.f = o27Var;
        this.c = p27Var;
        this.b = i;
        this.e = n27Var;
        this.d = z;
    }

    public em3(ah7 ah7Var, TLRPC.Chat chat, boolean z, int i, vn1 vn1Var) {
        this.a = (byte) 3;
        this.f = ah7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = vn1Var;
    }

    public em3(m28 m28Var, j68 j68Var, int i, boolean z, tt5 tt5Var) {
        this.a = (byte) 4;
        this.f = m28Var;
        this.c = j68Var;
        this.b = i;
        this.d = z;
        this.e = tt5Var;
    }

    public em3(dda ddaVar, TLObject tLObject, pca pcaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = ddaVar;
        this.e = tLObject;
        this.c = pcaVar;
        this.d = z;
        this.b = i;
    }

    public em3(lfc lfcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = lfcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public em3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
