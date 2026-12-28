package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class mn3 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public mn3(int i, String str, boolean z, s1d s1dVar, z72 z72Var) {
        this.a = (byte) 8;
        this.b = i;
        this.f = str;
        this.d = z;
        this.c = s1dVar;
        this.e = z72Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn3.run():void");
    }

    public mn3(v47 v47Var, w47 w47Var, int i, u47 u47Var, boolean z) {
        this.a = (byte) 2;
        this.f = v47Var;
        this.c = w47Var;
        this.b = i;
        this.e = u47Var;
        this.d = z;
    }

    public mn3(gj7 gj7Var, tub tubVar, boolean z, int i, co1 co1Var) {
        this.a = (byte) 3;
        this.f = gj7Var;
        this.c = tubVar;
        this.d = z;
        this.b = i;
        this.e = co1Var;
    }

    public mn3(i68 i68Var, ca8 ca8Var, int i, boolean z, ow5 ow5Var) {
        this.a = (byte) 4;
        this.f = i68Var;
        this.c = ca8Var;
        this.b = i;
        this.d = z;
        this.e = ow5Var;
    }

    public mn3(vfa vfaVar, TLObject tLObject, hfa hfaVar, boolean z, int i) {
        this.a = (byte) 5;
        this.f = vfaVar;
        this.e = tLObject;
        this.c = hfaVar;
        this.d = z;
        this.b = i;
    }

    public mn3(f5b f5bVar, int[] iArr, TLObject tLObject, int i, boolean z) {
        this.a = (byte) 6;
        this.f = f5bVar;
        this.c = iArr;
        this.e = tLObject;
        this.b = i;
        this.d = z;
    }

    public mn3(o4f o4fVar, int i, q2e q2eVar, boolean z, TLObject tLObject, byte b) {
        this.a = b;
        this.f = o4fVar;
        this.b = i;
        this.c = q2eVar;
        this.d = z;
        this.e = tLObject;
    }

    public mn3(boolean z, int i, String str, ImageReceiver imageReceiver, boolean[] zArr) {
        this.a = (byte) 7;
        this.d = z;
        this.b = i;
        this.f = str;
        this.c = imageReceiver;
        this.e = zArr;
    }
}
