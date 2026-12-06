package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class g49 implements RequestTimeDelegate {
    public final byte a;
    public final ema b;

    public g49(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final ema emaVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ema emaVar2 = emaVar;
                        switch (b2) {
                            case 0:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(284, emaVar2);
                                return;
                            default:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(284, emaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ema emaVar2 = emaVar;
                        switch (b2) {
                            case 0:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(284, emaVar2);
                                return;
                            default:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(284, emaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
