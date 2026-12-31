package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class t91 implements RequestDelegate {
    public final byte a;
    public final la1 b;
    public final bf c;
    public final HashSet d;
    public final e2c e;
    public final boolean f;

    public t91(la1 la1Var, bf bfVar, HashSet hashSet, e2c e2cVar, boolean z, byte b) {
        this.a = b;
        this.b = la1Var;
        this.c = bfVar;
        this.d = hashSet;
        this.e = e2cVar;
        this.f = z;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final la1 la1Var = this.b;
                la1Var.getClass();
                final bf bfVar = this.c;
                final HashSet hashSet = this.d;
                final e2c e2cVar = this.e;
                final boolean z = this.f;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                la1Var.p0(bfVar, tLObject, hashSet, e2cVar, z, jxbVar);
                                return;
                            default:
                                la1Var.o0(bfVar, tLObject, hashSet, e2cVar, z, jxbVar);
                                return;
                        }
                    }
                });
                return;
            default:
                final la1 la1Var2 = this.b;
                final bf bfVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final e2c e2cVar2 = this.e;
                final boolean z2 = this.f;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                la1Var2.p0(bfVar2, tLObject, hashSet2, e2cVar2, z2, jxbVar);
                                return;
                            default:
                                la1Var2.o0(bfVar2, tLObject, hashSet2, e2cVar2, z2, jxbVar);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
