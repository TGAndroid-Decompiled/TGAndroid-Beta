package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class o29 implements RequestTimeDelegate {
    public final byte a;
    public final kka b;

    public o29(kka kkaVar, byte b) {
        this.a = b;
        this.b = kkaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final kka kkaVar = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        kka kkaVar2 = kkaVar;
                        switch (b2) {
                            case 0:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(282, kkaVar2);
                                return;
                            default:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(282, kkaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        kka kkaVar2 = kkaVar;
                        switch (b2) {
                            case 0:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(282, kkaVar2);
                                return;
                            default:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(282, kkaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
