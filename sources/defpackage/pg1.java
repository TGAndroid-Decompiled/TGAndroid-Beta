package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class pg1 implements phc {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final vsb f;

    public pg1(Object obj, Context context, int i, long j, vsb vsbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = vsbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final yx0 yx0Var = (yx0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final vsb vsbVar = this.f;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        yx0 yx0Var2 = yx0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b2) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    yx0Var2.dismiss();
                                    bh1.I0(context, i, userFull2.starref_program, j, vsbVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    yx0Var2.dismiss();
                                    bh1.I0(context, i, userFull2.starref_program, j, vsbVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final yx0 yx0Var2 = (yx0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final vsb vsbVar2 = this.f;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        yx0 yx0Var22 = yx0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b2) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    yx0Var22.dismiss();
                                    bh1.I0(context2, i2, userFull22.starref_program, j2, vsbVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    yx0Var22.dismiss();
                                    bh1.I0(context2, i2, userFull22.starref_program, j2, vsbVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((yx0[]) obj2)[0].dismiss();
                bh1.J0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                return;
        }
    }
}
