package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nl3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public nl3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, p72 p72Var) {
        this.a = (byte) 7;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = p72Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl3.run():void");
    }

    public nl3(n07 n07Var, o07 o07Var, int i, m07 m07Var, boolean z) {
        this.a = (byte) 2;
        this.f = n07Var;
        this.c = o07Var;
        this.b = i;
        this.e = m07Var;
        this.d = z;
    }

    public nl3(ye7 ye7Var, TLRPC.Chat chat, boolean z, int i, tn1 tn1Var) {
        this.a = (byte) 3;
        this.f = ye7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = tn1Var;
    }

    public nl3(wz7 wz7Var, r38 r38Var, int i, boolean z, tr5 tr5Var) {
        this.a = (byte) 4;
        this.f = wz7Var;
        this.c = r38Var;
        this.b = i;
        this.d = z;
        this.e = tr5Var;
    }

    public nl3(jaa jaaVar, TLObject tLObject, v9a v9aVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = jaaVar;
        this.e = tLObject;
        this.c = v9aVar;
        this.d = z;
        this.b = i;
    }

    public nl3(ncc nccVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = nccVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public nl3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 6;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
