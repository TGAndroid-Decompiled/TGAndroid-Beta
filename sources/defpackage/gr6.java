package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class gr6 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final int d;
    public final Object e;

    public gr6(Object obj, int i, long j, int i2, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                MediaController mediaController = (MediaController) this.e;
                int i = this.b;
                long j = this.c;
                int i2 = this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                mediaController.H1 = null;
                if (mediaController.I1) {
                    MediaController.l0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.g1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = mka.p();
                    mediaController.g1.user_id = ygc.h(i).e();
                    mediaController.g1.mime_type = "audio/ogg";
                    mka.x();
                    try {
                        s30 s30Var = new s30(a.b, qe4.A(1), new sr6(mediaController));
                        mediaController.G1 = s30Var;
                        if (s30Var.c()) {
                            if (e21.a) {
                                ve4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Unable to start AudioRecorderV2");
                    } catch (Exception e) {
                        ve4.e("AudioRecorderV2 failed", e);
                        es7.f(mediaController.i1).k(157, Integer.valueOf(mediaController.h1));
                        mediaController.u(false);
                        return;
                    }
                }
                return;
            default:
                pj7 pj7Var = (pj7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = pj7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    SQLiteDatabase sQLiteDatabase2 = pj7Var.b;
                    sQLiteDatabase2.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    pj7Var.p(e2, true);
                    return;
                }
        }
    }
}
