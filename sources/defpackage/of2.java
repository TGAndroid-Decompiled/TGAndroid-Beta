package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class of2 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public of2(y56 y56Var, int i, long j, long j2, zw1 zw1Var, f6c f6cVar) {
        this.a = (byte) 0;
        this.e = y56Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = zw1Var;
        this.h = f6cVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.of2.run():void");
    }

    public of2(int i, Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.e = obj;
        this.c = j;
        this.d = j2;
        this.f = obj2;
        this.h = obj3;
    }

    public of2(ol6 ol6Var, int i, TLRPC.TL_error tL_error, long j, long j2, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.a = (byte) 1;
        this.e = ol6Var;
        this.b = i;
        this.f = tL_error;
        this.c = j;
        this.d = j2;
        this.h = tL_textWithEntities;
    }

    public of2(l47 l47Var, long j, long j2, TL_bots.BotInfo botInfo, gl7 gl7Var, int i) {
        this.a = (byte) 2;
        this.e = l47Var;
        this.c = j;
        this.d = j2;
        this.f = botInfo;
        this.h = gl7Var;
        this.b = i;
    }

    public of2(ep7 ep7Var, long j, long j2, TLRPC.InputPeer inputPeer, int i, int[] iArr) {
        this.a = (byte) 3;
        this.e = ep7Var;
        this.c = j;
        this.d = j2;
        this.f = inputPeer;
        this.b = i;
        this.h = iArr;
    }

    public of2(sr7 sr7Var, int i, long j, String str, long j2, String str2) {
        this.a = (byte) 5;
        this.e = sr7Var;
        this.b = i;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.h = str2;
    }

    public of2(sr7 sr7Var, long j, String str, long j2, int i, tz7 tz7Var) {
        this.a = (byte) 4;
        this.e = sr7Var;
        this.c = j;
        this.f = str;
        this.d = j2;
        this.b = i;
        this.h = tz7Var;
    }
}
