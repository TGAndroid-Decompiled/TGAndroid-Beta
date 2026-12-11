package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class g59 implements RequestTimeDelegate {
    public final byte a;
    public final tma b;

    public g59(tma tmaVar, byte b) {
        this.a = b;
        this.b = tmaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final tma tmaVar = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        tma tmaVar2 = tmaVar;
                        switch (b2) {
                            case 0:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(284, tmaVar2);
                                return;
                            default:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(284, tmaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        tma tmaVar2 = tmaVar;
                        switch (b2) {
                            case 0:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(284, tmaVar2);
                                return;
                            default:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(284, tmaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
