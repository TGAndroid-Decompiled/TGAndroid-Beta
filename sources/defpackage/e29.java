package defpackage;

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;
public final class e29 implements RequestTimeDelegate {
    public final byte a;
    public final nia b;

    public e29(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override
    public final void run(final long j) {
        byte b = this.a;
        final nia niaVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        nia niaVar2 = niaVar;
                        switch (b2) {
                            case 0:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(288, niaVar2);
                                return;
                            default:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(288, niaVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        long j2 = j;
                        nia niaVar2 = niaVar;
                        switch (b2) {
                            case 0:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(288, niaVar2);
                                return;
                            default:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(288, niaVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
