package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ga1 implements RequestDelegate {
    public final byte a;
    public final za1 b;
    public final ze c;
    public final HashSet d;
    public final j4c e;
    public final boolean f;

    public ga1(za1 za1Var, ze zeVar, HashSet hashSet, j4c j4cVar, boolean z, byte b) {
        this.a = b;
        this.b = za1Var;
        this.c = zeVar;
        this.d = hashSet;
        this.e = j4cVar;
        this.f = z;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final za1 za1Var = this.b;
                za1Var.getClass();
                final ze zeVar = this.c;
                final HashSet hashSet = this.d;
                final j4c j4cVar = this.e;
                final boolean z = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                za1Var.q0(zeVar, tLObject, hashSet, j4cVar, z, tL_error);
                                return;
                            default:
                                za1Var.p0(zeVar, tLObject, hashSet, j4cVar, z, tL_error);
                                return;
                        }
                    }
                });
                return;
            default:
                final za1 za1Var2 = this.b;
                final ze zeVar2 = this.c;
                final HashSet hashSet2 = this.d;
                final j4c j4cVar2 = this.e;
                final boolean z2 = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        switch (r8) {
                            case 0:
                                za1Var2.q0(zeVar2, tLObject, hashSet2, j4cVar2, z2, tL_error);
                                return;
                            default:
                                za1Var2.p0(zeVar2, tLObject, hashSet2, j4cVar2, z2, tL_error);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
