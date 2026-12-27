package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class qrb implements Runnable {
    public final byte a;
    public final urb b;
    public final gi7 c;

    public qrb(urb urbVar, gi7 gi7Var, byte b) {
        this.a = b;
        this.b = urbVar;
        this.c = gi7Var;
    }

    @Override
    public final void run() {
        qrb qrbVar;
        byte b = this.a;
        gi7 gi7Var = this.c;
        urb urbVar = this.b;
        switch (b) {
            case 0:
                gi7Var.a(urbVar.d1);
                return;
            default:
                urbVar.getClass();
                try {
                    try {
                        trb trbVar = urbVar.d1;
                        trb trbVar2 = trbVar;
                        if (trbVar == null) {
                            ?? obj = new Object();
                            urbVar.d1 = obj;
                            trbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(urbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            trbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            trbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        urbVar.d1 = urbVar.d1;
                        qrbVar = new qrb(urbVar, gi7Var, (byte) 0);
                    } catch (Exception e) {
                        mk4.g(e, true);
                        urbVar.d1 = urbVar.d1;
                        qrbVar = new qrb(urbVar, gi7Var, (byte) 0);
                    }
                    an.h3(qrbVar);
                    return;
                } catch (Throwable th) {
                    urbVar.d1 = urbVar.d1;
                    an.h3(new qrb(urbVar, gi7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
