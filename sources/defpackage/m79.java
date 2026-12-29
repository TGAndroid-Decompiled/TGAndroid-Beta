package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class m79 implements RequestTimeDelegate {
    public final byte a;
    public final zoa b;

    public m79(zoa zoaVar, byte b) {
        this.a = b;
        this.b = zoaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final zoa zoaVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        zoa zoaVar2 = zoaVar;
                        switch (b2) {
                            case 0:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(288, zoaVar2);
                                return;
                            default:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(288, zoaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        zoa zoaVar2 = zoaVar;
                        switch (b2) {
                            case 0:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(288, zoaVar2);
                                return;
                            default:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(288, zoaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
