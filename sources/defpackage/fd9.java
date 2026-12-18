package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class fd9 implements RequestTimeDelegate {
    public final byte a;
    public final gwa b;

    public fd9(gwa gwaVar, byte b) {
        this.a = b;
        this.b = gwaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final gwa gwaVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        gwa gwaVar2 = gwaVar;
                        switch (b2) {
                            case 0:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(284, gwaVar2);
                                return;
                            default:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(284, gwaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        gwa gwaVar2 = gwaVar;
                        switch (b2) {
                            case 0:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(284, gwaVar2);
                                return;
                            default:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(284, gwaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
