package defpackage;

import java.util.ArrayList;
public final class mq7 implements Runnable {
    public final byte a;
    public final qs7 b;
    public final ArrayList c;
    public final boolean d;

    public mq7(qs7 qs7Var, boolean z, ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = qs7Var;
        this.d = z;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq7.run():void");
    }

    public mq7(qs7 qs7Var, ArrayList arrayList, boolean z, byte b) {
        this.a = b;
        this.b = qs7Var;
        this.c = arrayList;
        this.d = z;
    }
}
