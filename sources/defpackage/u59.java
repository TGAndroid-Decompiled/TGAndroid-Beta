package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class u59 implements RequestTimeDelegate {
    public final byte a;
    public final ena b;

    public u59(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final ena enaVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ena enaVar2 = enaVar;
                        switch (b2) {
                            case 0:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(288, enaVar2);
                                return;
                            default:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(288, enaVar2);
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
                        ena enaVar2 = enaVar;
                        switch (b2) {
                            case 0:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(288, enaVar2);
                                return;
                            default:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(288, enaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
