package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class pt1 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;

    public pt1(hqa hqaVar, boolean z, int i, bd2 bd2Var) {
        this.a = (byte) 9;
        this.d = hqaVar;
        this.c = z;
        this.b = i;
        this.e = bd2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pt1.run():void");
    }

    public pt1(iu6 iu6Var, int i, boolean z, rfc rfcVar) {
        this.a = (byte) 7;
        this.d = iu6Var;
        this.b = i;
        this.c = z;
        this.e = rfcVar;
    }

    public pt1(qt1 qt1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = qt1Var;
        this.c = z;
        this.e = arrayList;
        this.b = i;
    }

    public pt1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = z;
    }

    public pt1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = z;
    }

    public pt1(Object obj, TLObject tLObject, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.c = z;
        this.b = i;
    }
}
