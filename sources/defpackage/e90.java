package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e90 implements Runnable {
    public final byte a;
    public final Object b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;

    public e90(int i, int i2, long j, xl7 xl7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = xl7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e90.run():void");
    }

    public e90(j5 j5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = j5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public e90(nf6 nf6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = nf6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public e90(sy6 sy6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = sy6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public e90(xl7 xl7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = xl7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}
