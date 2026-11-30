package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class u09 implements RequestTimeDelegate {
    public final byte a;
    public final pia b;

    public u09(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final pia piaVar = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        pia piaVar2 = piaVar;
                        switch (b2) {
                            case 0:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(282, piaVar2);
                                return;
                            default:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(282, piaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        pia piaVar2 = piaVar;
                        switch (b2) {
                            case 0:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(282, piaVar2);
                                return;
                            default:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(282, piaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
