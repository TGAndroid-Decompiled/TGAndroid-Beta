package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class h89 implements RequestTimeDelegate {
    public final byte a;
    public final gqa b;

    public h89(gqa gqaVar, byte b) {
        this.a = b;
        this.b = gqaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final gqa gqaVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        gqa gqaVar2 = gqaVar;
                        switch (b2) {
                            case 0:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(287, gqaVar2);
                                return;
                            default:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(287, gqaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        gqa gqaVar2 = gqaVar;
                        switch (b2) {
                            case 0:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(287, gqaVar2);
                                return;
                            default:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(287, gqaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
