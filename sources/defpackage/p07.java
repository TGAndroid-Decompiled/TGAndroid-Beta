package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class p07 implements Runnable {
    public final byte a;
    public final int b;
    public final long c;
    public final int d;
    public final Object e;

    public p07(Object obj, int i, long j, int i2, byte b) {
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
                    tL_document.id = xwa.p();
                    mediaController.h1.user_id = yuc.h(i).e();
                    mediaController.h1.mime_type = "audio/ogg";
                    xwa.z();
                    try {
                        mediaController.z1 = new m50(a.b, mk4.B(1), new w07(mediaController));
                        a60 a60Var = mediaController.z1.b;
                        a60Var.getClass();
                        a60.s();
                        if (a60Var.G == 1 && a60Var.g()) {
                            a60Var.h.b("start requested");
                            a60Var.d();
                            a60Var.u(2);
                            a60Var.w(0L, -1L, null);
                            if (e41.a) {
                                rk4.b("AudioRecorderV2 selected: account=" + i + ", dialog=" + j + ", guid=" + i2);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Unable to start AudioRecorderV2");
                    } catch (Exception e) {
                        rk4.e("AudioRecorderV2 failed", e);
                        v28.f(mediaController.j1).k(159, Integer.valueOf(mediaController.i1));
                        mediaController.s(false);
                        return;
                    }
                }
                return;
            case 1:
                qs7 qs7Var = (qs7) this.e;
                int i3 = this.b;
                long j2 = this.c;
                int i4 = this.d;
                try {
                    SQLiteDatabase sQLiteDatabase = qs7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("UPDATE OR REPLACE widget_state SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
                    sQLiteDatabase2.executeFast("UPDATE OR REPLACE widget_heights SET mid = " + i3 + " WHERE uid = " + j2 + " AND mid = " + i4).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    qs7Var.p(e2, true);
                    return;
                }
            default:
                ((nbc) this.e).e(this.b, this.d, this.c);
                return;
        }
    }
}
