package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ha1 implements RequestDelegate {
    public final byte a;
    public final ab1 b;
    public final ze c;
    public final HashSet d;
    public final a7c e;
    public final boolean f;

    public ha1(ab1 ab1Var, ze zeVar, HashSet hashSet, a7c a7cVar, boolean z, byte b) {
        this.a = b;
        this.b = ab1Var;
        this.c = zeVar;
        this.d = hashSet;
        this.e = a7cVar;
        this.f = z;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ab1 ab1Var = this.b;
                ab1Var.getClass();
                final ze zeVar = this.c;
                final HashSet hashSet = this.d;
                final a7c a7cVar = this.e;
                final boolean z = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                ab1Var.q0(zeVar, tLObject, hashSet, a7cVar, z, tL_error);
                                return;
                            default:
                                ab1Var.p0(zeVar, tLObject, hashSet, a7cVar, z, tL_error);
                                return;
                        }
                    }
                });
                return;
            default:
                final ab1 ab1Var2 = this.b;
                final ze zeVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final a7c a7cVar2 = this.e;
                final boolean z2 = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                ab1Var2.q0(zeVar2, tLObject, hashSet2, a7cVar2, z2, tL_error);
                                return;
                            default:
                                ab1Var2.p0(zeVar2, tLObject, hashSet2, a7cVar2, z2, tL_error);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
