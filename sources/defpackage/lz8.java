package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class lz8 implements RequestTimeDelegate {
    public final byte a;
    public final jha b;

    public lz8(jha jhaVar, byte b) {
        this.a = b;
        this.b = jhaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final jha jhaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        jha jhaVar2 = jhaVar;
                        switch (b2) {
                            case 0:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(282, jhaVar2);
                                return;
                            default:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(282, jhaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        jha jhaVar2 = jhaVar;
                        switch (b2) {
                            case 0:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(282, jhaVar2);
                                return;
                            default:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(282, jhaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
