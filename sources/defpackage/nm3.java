package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public nm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, j82 j82Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = j82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nm3.run():void");
    }

    public nm3(i47 i47Var, j47 j47Var, int i, h47 h47Var, boolean z) {
        this.a = (byte) 2;
        this.f = i47Var;
        this.c = j47Var;
        this.b = i;
        this.e = h47Var;
        this.d = z;
    }

    public nm3(xi7 xi7Var, TLRPC.Chat chat, boolean z, int i, eo1 eo1Var) {
        this.a = (byte) 3;
        this.f = xi7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = eo1Var;
    }

    public nm3(i58 i58Var, e98 e98Var, int i, boolean z, lv5 lv5Var) {
        this.a = (byte) 4;
        this.f = i58Var;
        this.c = e98Var;
        this.b = i;
        this.d = z;
        this.e = lv5Var;
    }

    public nm3(qfa qfaVar, TLObject tLObject, cfa cfaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = qfaVar;
        this.e = tLObject;
        this.c = cfaVar;
        this.d = z;
        this.b = i;
    }

    public nm3(j5b j5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = j5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public nm3(bic bicVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = bicVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public nm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
