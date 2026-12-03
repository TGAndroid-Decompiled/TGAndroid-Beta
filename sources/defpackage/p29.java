package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class p29 implements RequestTimeDelegate {
    public final byte a;
    public final lka b;

    public p29(lka lkaVar, byte b) {
        this.a = b;
        this.b = lkaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final lka lkaVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        lka lkaVar2 = lkaVar;
                        switch (b2) {
                            case 0:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(282, lkaVar2);
                                return;
                            default:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(282, lkaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        lka lkaVar2 = lkaVar;
                        switch (b2) {
                            case 0:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(282, lkaVar2);
                                return;
                            default:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(282, lkaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
