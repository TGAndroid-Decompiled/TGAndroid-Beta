package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class le5 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final uv7 d;
    public final Object e;
    public final Object f;
    public final TLMethod g;

    public le5(mg5 mg5Var, long j, ze[] zeVarArr, qzc qzcVar, boolean z, g8e g8eVar) {
        this.d = mg5Var;
        this.b = j;
        this.e = zeVarArr;
        this.f = qzcVar;
        this.c = z;
        this.g = g8eVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        uv7 uv7Var = this.d;
        switch (b) {
            case 0:
                mg5 mg5Var = (mg5) uv7Var;
                ze[] zeVarArr = (ze[]) obj2;
                qzc qzcVar = (qzc) obj;
                g8e g8eVar = (g8e) tLMethod;
                long j = this.b;
                if (tLObject != null) {
                    gj7.w1(mg5Var.m1.a).f4((ezc) tLObject, false);
                    nm.h3(new kg7(mg5Var, j, zeVarArr, qzcVar, (byte) 11));
                    return;
                }
                nm.h3(new mu0(mg5Var, zeVarArr, this.c, tL_error, j, g8eVar));
                return;
            default:
                gj7 gj7Var = (gj7) uv7Var;
                z11 z11Var = (z11) obj2;
                e eVar = (e) obj;
                kqd kqdVar = (kqd) tLMethod;
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                    nm.i3(new fh7(gj7Var, this.b, (byte) 18), 1000L);
                    if (z11Var != null) {
                        nm.h3(z11Var);
                        return;
                    }
                    return;
                }
                nm.h3(new gh7(gj7Var, tL_error, eVar, kqdVar, this.c, (byte) 0));
                return;
        }
    }

    public le5(gj7 gj7Var, long j, z11 z11Var, e eVar, kqd kqdVar, boolean z) {
        this.d = gj7Var;
        this.b = j;
        this.e = z11Var;
        this.f = eVar;
        this.g = kqdVar;
        this.c = z;
    }
}
