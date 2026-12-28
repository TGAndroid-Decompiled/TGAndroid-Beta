package defpackage;

import android.content.Context;
public final class lh1 implements d8f {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final wie f;

    public lh1(Object obj, Context context, int i, long j, wie wieVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = wieVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final dz0 dz0Var = (dz0) obj2;
                final rzc rzcVar = (rzc) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final wie wieVar = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        dz0 dz0Var2 = dz0Var;
                        rzc rzcVar2 = rzcVar;
                        switch (b2) {
                            case 0:
                                if (rzcVar2 != null && rzcVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    ai1.R0(context, i, rzcVar2.starref_program, j, wieVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (rzcVar2 != null && rzcVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    ai1.R0(context, i, rzcVar2.starref_program, j, wieVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final dz0 dz0Var2 = (dz0) obj2;
                final rzc rzcVar2 = (rzc) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final wie wieVar2 = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        dz0 dz0Var22 = dz0Var2;
                        rzc rzcVar22 = rzcVar2;
                        switch (b2) {
                            case 0:
                                if (rzcVar22 != null && rzcVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    ai1.R0(context2, i2, rzcVar22.starref_program, j2, wieVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (rzcVar22 != null && rzcVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    ai1.R0(context2, i2, rzcVar22.starref_program, j2, wieVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((dz0[]) obj2)[0].dismiss();
                ai1.S0(this.c, this.d, (qxb) obj, this.e, this.f);
                return;
        }
    }
}
