package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
public final class tq3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public tq3(int i, String str, boolean z, TLRPC.WallPaper wallPaper, ga2 ga2Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = wallPaper;
        this.e = ga2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq3.run():void");
    }

    public tq3(ac7 ac7Var, bc7 bc7Var, int i, zb7 zb7Var, boolean z) {
        this.a = (byte) 2;
        this.f = ac7Var;
        this.c = bc7Var;
        this.b = i;
        this.e = zb7Var;
        this.d = z;
    }

    public tq3(pq7 pq7Var, TLRPC.Chat chat, boolean z, int i, tp1 tp1Var) {
        this.a = (byte) 3;
        this.f = pq7Var;
        this.c = chat;
        this.d = z;
        this.b = i;
        this.e = tp1Var;
    }

    public tq3(he8 he8Var, fi8 fi8Var, int i, boolean z, m26 m26Var) {
        this.a = (byte) 4;
        this.f = he8Var;
        this.c = fi8Var;
        this.b = i;
        this.d = z;
        this.e = m26Var;
    }

    public tq3(eqa eqaVar, TLObject tLObject, qpa qpaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = eqaVar;
        this.e = tLObject;
        this.c = qpaVar;
        this.d = z;
        this.b = i;
    }

    public tq3(pgb pgbVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = pgbVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public tq3(suc sucVar, int i, TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = sucVar;
        this.b = i;
        this.c = tLMethod_messages_searchGlobal;
        this.d = z;
        this.e = tLObject;
    }

    public tq3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
