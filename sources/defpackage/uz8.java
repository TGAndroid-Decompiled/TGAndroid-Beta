package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class uz8 implements RequestTimeDelegate {
    public final byte a;
    public final qha b;

    public uz8(qha qhaVar, byte b) {
        this.a = b;
        this.b = qhaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final qha qhaVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        qha qhaVar2 = qhaVar;
                        switch (b2) {
                            case 0:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(282, qhaVar2);
                                return;
                            default:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(282, qhaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        qha qhaVar2 = qhaVar;
                        switch (b2) {
                            case 0:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(282, qhaVar2);
                                return;
                            default:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(282, qhaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
