package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class dj1 implements cxc {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final z6c f;

    public dj1(Object obj, Context context, int i, long j, z6c z6cVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = z6cVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final h01 h01Var = (h01) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final z6c z6cVar = this.f;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        h01 h01Var2 = h01Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b2) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    h01Var2.dismiss();
                                    pj1.R0(context, i, userFull2.starref_program, j, z6cVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    h01Var2.dismiss();
                                    pj1.R0(context, i, userFull2.starref_program, j, z6cVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final h01 h01Var2 = (h01) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final z6c z6cVar2 = this.f;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        h01 h01Var22 = h01Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b2) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    h01Var22.dismiss();
                                    pj1.R0(context2, i2, userFull22.starref_program, j2, z6cVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    h01Var22.dismiss();
                                    pj1.R0(context2, i2, userFull22.starref_program, j2, z6cVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((h01[]) obj2)[0].dismiss();
                pj1.S0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                return;
        }
    }
}
