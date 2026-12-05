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

    public dm3(y27 y27Var, z27 z27Var, int i, x27 x27Var, boolean z) {
        this.a = (byte) 2;
        this.f = y27Var;
        this.c = z27Var;
        this.b = i;
        this.e = x27Var;
        this.d = z;
    }

    public dm3(kh7 kh7Var, TLRPC.Chat chat, boolean z, int i, tn1 tn1Var) {
        this.a = (byte) 3;
        this.f = kh7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = tn1Var;
    }

    public dm3(u38 u38Var, s78 s78Var, int i, boolean z, au5 au5Var) {
        this.a = (byte) 4;
        this.f = u38Var;
        this.c = s78Var;
        this.b = i;
        this.d = z;
        this.e = au5Var;
    }

    public dm3(kea keaVar, TLObject tLObject, wda wdaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = keaVar;
        this.e = tLObject;
        this.c = wdaVar;
        this.d = z;
        this.b = i;
    }

    public dm3(ahc ahcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = ahcVar;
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
