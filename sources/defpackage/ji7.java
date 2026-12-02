package defpackage;

import java.util.ArrayList;
public final class ji7 implements Runnable {
    public final byte a;
    public final pj7 b;
    public final int c;
    public final ArrayList d;

    public ji7(pj7 pj7Var, ArrayList arrayList, int i) {
        this.a = (byte) 2;
        this.b = pj7Var;
        this.d = arrayList;
        this.c = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji7.run():void");
    }

    public ji7(pj7 pj7Var, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pj7Var;
        this.c = i;
        this.d = arrayList;
    }
}
