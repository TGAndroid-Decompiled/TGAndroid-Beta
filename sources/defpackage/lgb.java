package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class lgb implements Runnable {
    public final byte a;
    public final pgb b;
    public final io7 c;

    public lgb(pgb pgbVar, io7 io7Var, byte b) {
        this.a = b;
        this.b = pgbVar;
        this.c = io7Var;
    }

    @Override
    public final void run() {
        lgb lgbVar;
        byte b = this.a;
        io7 io7Var = this.c;
        pgb pgbVar = this.b;
        switch (b) {
            case 0:
                io7Var.a(pgbVar.d1);
                return;
            default:
                pgbVar.getClass();
                try {
                    try {
                        ogb ogbVar = pgbVar.d1;
                        ogb ogbVar2 = ogbVar;
                        if (ogbVar == null) {
                            ?? obj = new Object();
                            pgbVar.d1 = obj;
                            ogbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(pgbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            ogbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            ogbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        pgbVar.d1 = pgbVar.d1;
                        lgbVar = new lgb(pgbVar, io7Var, (byte) 0);
                    } catch (Exception e) {
                        mf4.g(e, true);
                        pgbVar.d1 = pgbVar.d1;
                        lgbVar = new lgb(pgbVar, io7Var, (byte) 0);
                    }
                    bm.f3(lgbVar);
                    return;
                } catch (Throwable th) {
                    pgbVar.d1 = pgbVar.d1;
                    bm.f3(new lgb(pgbVar, io7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
