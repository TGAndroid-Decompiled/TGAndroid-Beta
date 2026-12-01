package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nt0 implements RequestDelegate {
    public final byte a;
    public final wt0 b;
    public final long c;

    public nt0(wt0 wt0Var, long j, byte b) {
        this.a = b;
        this.b = wt0Var;
        this.c = j;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final wt0 wt0Var = this.b;
                final long j = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        wt0 wt0Var2 = wt0Var;
                        switch (b) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = wt0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                wt0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                nr7.f(wt0Var2.a).k(227, Long.valueOf(j2));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = wt0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                wt0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                nr7.f(wt0Var2.a).k(227, Long.valueOf(j2));
                                return;
                        }
                    }
                });
                return;
            default:
                final wt0 wt0Var2 = this.b;
                final long j2 = this.c;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        wt0 wt0Var22 = wt0Var2;
                        switch (b) {
                            case 0:
                                boolean z = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap = wt0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                wt0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                nr7.f(wt0Var22.a).k(227, Long.valueOf(j22));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats;
                                HashMap hashMap2 = wt0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                wt0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                nr7.f(wt0Var22.a).k(227, Long.valueOf(j22));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
