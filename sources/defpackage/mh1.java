package defpackage;

import android.content.Context;
public final class mh1 implements ubf {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final ule f;

    public mh1(Object obj, Context context, int i, long j, ule uleVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = uleVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final dz0 dz0Var = (dz0) obj2;
                final l2d l2dVar = (l2d) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final ule uleVar = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        dz0 dz0Var2 = dz0Var;
                        l2d l2dVar2 = l2dVar;
                        switch (b2) {
                            case 0:
                                if (l2dVar2 != null && l2dVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    bi1.R0(context, i, l2dVar2.starref_program, j, uleVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (l2dVar2 != null && l2dVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    bi1.R0(context, i, l2dVar2.starref_program, j, uleVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final dz0 dz0Var2 = (dz0) obj2;
                final l2d l2dVar2 = (l2d) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final ule uleVar2 = this.f;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        dz0 dz0Var22 = dz0Var2;
                        l2d l2dVar22 = l2dVar2;
                        switch (b2) {
                            case 0:
                                if (l2dVar22 != null && l2dVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    bi1.R0(context2, i2, l2dVar22.starref_program, j2, uleVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (l2dVar22 != null && l2dVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    bi1.R0(context2, i2, l2dVar22.starref_program, j2, uleVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((dz0[]) obj2)[0].dismiss();
                bi1.S0(this.c, this.d, (yzb) obj, this.e, this.f);
                return;
        }
    }
}
