package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class rs1 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public rs1(gra graVar, boolean z, int i, fc2 fc2Var) {
        this.a = (byte) 9;
        this.d = graVar;
        this.c = z;
        this.b = i;
        this.e = fc2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rs1.run():void");
    }

    public rs1(qu6 qu6Var, int i, boolean z, ngc ngcVar) {
        this.a = (byte) 7;
        this.d = qu6Var;
        this.b = i;
        this.c = z;
        this.e = ngcVar;
    }

    public rs1(ss1 ss1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = ss1Var;
        this.c = z;
        this.e = arrayList;
        this.b = i;
    }

    public rs1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = z;
    }

    public rs1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = z;
    }

    public rs1(Object obj, TLObject tLObject, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.c = z;
        this.b = i;
    }
}
