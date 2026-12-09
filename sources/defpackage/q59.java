package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class q59 implements RequestTimeDelegate {
    public final byte a;
    public final ana b;

    public q59(ana anaVar, byte b) {
        this.a = b;
        this.b = anaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final ana anaVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ana anaVar2 = anaVar;
                        switch (b2) {
                            case 0:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(284, anaVar2);
                                return;
                            default:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(284, anaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ana anaVar2 = anaVar;
                        switch (b2) {
                            case 0:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(284, anaVar2);
                                return;
                            default:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(284, anaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
