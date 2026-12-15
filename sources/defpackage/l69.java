package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class l69 implements RequestTimeDelegate {
    public final byte a;
    public final goa b;

    public l69(goa goaVar, byte b) {
        this.a = b;
        this.b = goaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final goa goaVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        goa goaVar2 = goaVar;
                        switch (b2) {
                            case 0:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(284, goaVar2);
                                return;
                            default:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(284, goaVar2);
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
                        goa goaVar2 = goaVar;
                        switch (b2) {
                            case 0:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(284, goaVar2);
                                return;
                            default:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(284, goaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
