package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class qfb implements Runnable {
    public final byte a;
    public final ufb b;
    public final cn7 c;

    public qfb(ufb ufbVar, cn7 cn7Var, byte b) {
        this.a = b;
        this.b = ufbVar;
        this.c = cn7Var;
    }

    @Override
    public final void run() {
        qfb qfbVar;
        byte b = this.a;
        cn7 cn7Var = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                cn7Var.a(ufbVar.d1);
                return;
            default:
                ufbVar.getClass();
                try {
                    try {
                        tfb tfbVar = ufbVar.d1;
                        tfb tfbVar2 = tfbVar;
                        if (tfbVar == null) {
                            ?? obj = new Object();
                            ufbVar.d1 = obj;
                            tfbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(ufbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            tfbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            tfbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        ufbVar.d1 = ufbVar.d1;
                        qfbVar = new qfb(ufbVar, cn7Var, (byte) 0);
                    } catch (Exception e) {
                        if4.g(e, true);
                        ufbVar.d1 = ufbVar.d1;
                        qfbVar = new qfb(ufbVar, cn7Var, (byte) 0);
                    }
                    ul.e3(qfbVar);
                    return;
                } catch (Throwable th) {
                    ufbVar.d1 = ufbVar.d1;
                    ul.e3(new qfb(ufbVar, cn7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
