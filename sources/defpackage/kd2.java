package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class kd2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public kd2(hx5 hx5Var, int i, long j, long j2, ov1 ov1Var, atb atbVar) {
        this.a = (byte) 0;
        this.e = hx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ov1Var;
        this.h = atbVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd2.run():void");
    }

    public kd2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public kd2(uc6 uc6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = uc6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public kd2(nv6 nv6Var, long j, long j2, TL_bots.BotInfo botInfo, mc7 mc7Var, int i) {
        this.a = (byte) 2;
        this.e = nv6Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = mc7Var;
        this.b = i;
    }

    public kd2(fg7 fg7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = fg7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public kd2(vi7 vi7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = vi7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public kd2(vi7 vi7Var, long j, String str, long j2, int i, ux7 ux7Var) {
        this.a = (byte) 4;
        this.e = vi7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = ux7Var;
    }
}
