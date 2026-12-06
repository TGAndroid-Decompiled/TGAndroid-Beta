package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class ce2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ce2(sy5 sy5Var, int i, long j, long j2, gw1 gw1Var, nvb nvbVar) {
        this.a = (byte) 0;
        this.e = sy5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = gw1Var;
        this.h = nvbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce2.run():void");
    }

    public ce2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public ce2(fe6 fe6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = fe6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public ce2(yw6 yw6Var, long j, long j2, TL_bots.BotInfo botInfo, vd7 vd7Var, int i) {
        this.a = (byte) 2;
        this.e = yw6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = vd7Var;
        this.b = i;
    }

    public ce2(qh7 qh7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = qh7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public ce2(gk7 gk7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = gk7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public ce2(gk7 gk7Var, long j, String str, long j2, int i, vr7 vr7Var) {
        this.a = (byte) 4;
        this.e = gk7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = vr7Var;
    }
}
