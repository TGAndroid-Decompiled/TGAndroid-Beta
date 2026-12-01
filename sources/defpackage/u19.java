package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class u19 implements RequestTimeDelegate {
    public final byte a;
    public final rja b;

    public u19(rja rjaVar, byte b) {
        this.a = b;
        this.b = rjaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final rja rjaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        rja rjaVar2 = rjaVar;
                        switch (b2) {
                            case 0:
                                rjaVar2.e = SystemClock.elapsedRealtime();
                                rjaVar2.c = false;
                                if (j2 == -1) {
                                    rjaVar2.d = false;
                                    rjaVar2.b = 0L;
                                } else {
                                    rjaVar2.b = j2;
                                    rjaVar2.d = true;
                                }
                                kr7.e().k(282, rjaVar2);
                                return;
                            default:
                                rjaVar2.e = SystemClock.elapsedRealtime();
                                rjaVar2.c = false;
                                if (j2 == -1) {
                                    rjaVar2.d = false;
                                    rjaVar2.b = 0L;
                                } else {
                                    rjaVar2.b = j2;
                                    rjaVar2.d = true;
                                }
                                kr7.e().k(282, rjaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        rja rjaVar2 = rjaVar;
                        switch (b2) {
                            case 0:
                                rjaVar2.e = SystemClock.elapsedRealtime();
                                rjaVar2.c = false;
                                if (j2 == -1) {
                                    rjaVar2.d = false;
                                    rjaVar2.b = 0L;
                                } else {
                                    rjaVar2.b = j2;
                                    rjaVar2.d = true;
                                }
                                kr7.e().k(282, rjaVar2);
                                return;
                            default:
                                rjaVar2.e = SystemClock.elapsedRealtime();
                                rjaVar2.c = false;
                                if (j2 == -1) {
                                    rjaVar2.d = false;
                                    rjaVar2.b = 0L;
                                } else {
                                    rjaVar2.b = j2;
                                    rjaVar2.d = true;
                                }
                                kr7.e().k(282, rjaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
