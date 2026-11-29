package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c80 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;

    public c80(int i, int i2, long j, nh7 nh7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = nh7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c80.run():void");
    }

    public c80(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public c80(ra6 ra6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = ra6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public c80(iu6 iu6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = iu6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public c80(nh7 nh7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = nh7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
