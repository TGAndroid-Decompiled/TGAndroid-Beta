package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class n69 implements RequestTimeDelegate {
    public final byte a;
    public final ioa b;

    public n69(ioa ioaVar, byte b) {
        this.a = b;
        this.b = ioaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final ioa ioaVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        ioa ioaVar2 = ioaVar;
                        switch (b2) {
                            case 0:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(284, ioaVar2);
                                return;
                            default:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(284, ioaVar2);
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
                        ioa ioaVar2 = ioaVar;
                        switch (b2) {
                            case 0:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(284, ioaVar2);
                                return;
                            default:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(284, ioaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
