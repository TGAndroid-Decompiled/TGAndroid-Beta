package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class h69 implements RequestTimeDelegate {
    public final byte a;
    public final coa b;

    public h69(coa coaVar, byte b) {
        this.a = b;
        this.b = coaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final coa coaVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        coa coaVar2 = coaVar;
                        switch (b2) {
                            case 0:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(284, coaVar2);
                                return;
                            default:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(284, coaVar2);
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
                        coa coaVar2 = coaVar;
                        switch (b2) {
                            case 0:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(284, coaVar2);
                                return;
                            default:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(284, coaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
