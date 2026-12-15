package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class k69 implements RequestTimeDelegate {
    public final byte a;
    public final foa b;

    public k69(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final foa foaVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        foa foaVar2 = foaVar;
                        switch (b2) {
                            case 0:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(284, foaVar2);
                                return;
                            default:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(284, foaVar2);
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
                        foa foaVar2 = foaVar;
                        switch (b2) {
                            case 0:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(284, foaVar2);
                                return;
                            default:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(284, foaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
