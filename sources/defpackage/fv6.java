package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class fv6 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final int d;
    public final Object e;

    public fv6(Object obj, int i, long j, int i2, byte b) {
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
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                mediaController.A1 = null;
                if (mediaController.B1) {
                    MediaController.h0(true);
                    TLRPC.TL_document tL_document = new TLRPC.TL_document();
                    mediaController.h1 = tL_document;
                    tL_document.file_reference = new byte[0];
                    tL_document.dc_id = Integer.MIN_VALUE;
                    tL_document.id = apa.p();
                    mediaController.h1.user_id = t9f.h(i).e();
                    mediaController.h1.mime_type = "audio/ogg";
                    apa.z();
                    try {
                        mediaController.z1 = new v40(a.b, pg4.B(1), new mv6(mediaController));
                        j50 j50Var = mediaController.z1.b;
                        j50Var.getClass();
                        j50.s();
                        if (j50Var.G == 1 && j50Var.g()) {
                            j50Var.h.b("start requested");
                            j50Var.d();
                            j50Var.u(2);
                            j50Var.w(0L, -1L, null);
                            if (z21.a) {
                                ug4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Unable to start AudioRecorderV2");
                    } catch (Exception e) {
                        ug4.e("AudioRecorderV2 failed", e);
                        ex7.f(mediaController.j1).k(159, Integer.valueOf(mediaController.i1));
                        mediaController.s(false);
                        return;
                    }
                }
                return;
            case 1:
                cn7 cn7Var = (cn7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = cn7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                    sQLiteDatabase2.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    cn7Var.p(e2, true);
                    return;
                }
            default:
                ((fqe) this.e).e(this.b, this.d, this.c);
                return;
        }
    }
}
