package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class su0 implements RequestDelegate {
    public final byte a;
    public final bv0 b;
    public final long c;

    public su0(bv0 bv0Var, long j, byte b) {
        this.a = b;
        this.b = bv0Var;
        this.c = j;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final bv0 bv0Var = this.b;
                final long j = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var2 = bv0Var;
                        switch (b) {
                            case 0:
                                boolean z = tLObject2 instanceof egd;
                                HashMap hashMap = bv0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (egd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                bv0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var2.a).k(232, Long.valueOf(j2));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof egd;
                                HashMap hashMap2 = bv0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (egd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                bv0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var2.a).k(232, Long.valueOf(j2));
                                return;
                        }
                    }
                });
                return;
            default:
                final bv0 bv0Var2 = this.b;
                final long j2 = this.c;
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var22 = bv0Var2;
                        switch (b) {
                            case 0:
                                boolean z = tLObject2 instanceof egd;
                                HashMap hashMap = bv0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (egd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                bv0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var22.a).k(232, Long.valueOf(j22));
                                return;
                            default:
                                boolean z2 = tLObject2 instanceof egd;
                                HashMap hashMap2 = bv0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (egd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                bv0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var22.a).k(232, Long.valueOf(j22));
                                return;
                        }
                    }
                });
                return;
        }
    }
}
