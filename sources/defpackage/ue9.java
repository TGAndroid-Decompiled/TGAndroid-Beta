package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class ue9 implements RequestTimeDelegate {
    public final byte a;
    public final oxa b;

    public ue9(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final oxa oxaVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        oxa oxaVar2 = oxaVar;
                        switch (b2) {
                            case 0:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(288, oxaVar2);
                                return;
                            default:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(288, oxaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        oxa oxaVar2 = oxaVar;
                        switch (b2) {
                            case 0:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(288, oxaVar2);
                                return;
                            default:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(288, oxaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
