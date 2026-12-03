package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dm3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public dm3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, a82 a82Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = a82Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm3.run():void");
    }

    public dm3(m27 m27Var, n27 n27Var, int i, l27 l27Var, boolean z) {
        this.a = (byte) 2;
        this.f = m27Var;
        this.c = n27Var;
        this.b = i;
        this.e = l27Var;
        this.d = z;
    }

    public dm3(yg7 yg7Var, TLRPC.Chat chat, boolean z, int i, un1 un1Var) {
        this.a = (byte) 3;
        this.f = yg7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = un1Var;
    }

    public dm3(l28 l28Var, i68 i68Var, int i, boolean z, rt5 rt5Var) {
        this.a = (byte) 4;
        this.f = l28Var;
        this.c = i68Var;
        this.b = i;
        this.d = z;
        this.e = rt5Var;
    }

    public dm3(cda cdaVar, TLObject tLObject, oca ocaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = cdaVar;
        this.e = tLObject;
        this.c = ocaVar;
        this.d = z;
        this.b = i;
    }

    public dm3(kfc kfcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = kfcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public dm3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
