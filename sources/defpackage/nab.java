package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class nab implements Runnable {
    public final byte a;
    public final rab b;
    public final sj7 c;

    public nab(rab rabVar, sj7 sj7Var, byte b) {
        this.a = b;
        this.b = rabVar;
        this.c = sj7Var;
    }

    @Override
    public final void run() {
        nab nabVar;
        byte b = this.a;
        sj7 sj7Var = this.c;
        rab rabVar = this.b;
        switch (b) {
            case 0:
                sj7Var.a(rabVar.d1);
                return;
            default:
                rabVar.getClass();
                try {
                    try {
                        qab qabVar = rabVar.d1;
                        qab qabVar2 = qabVar;
                        if (qabVar == null) {
                            ?? obj = new Object();
                            rabVar.d1 = obj;
                            qabVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(rabVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            qabVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            qabVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        rabVar.d1 = rabVar.d1;
                        nabVar = new nab(rabVar, sj7Var, (byte) 0);
                    } catch (Exception e) {
                        yc4.g(e, true);
                        rabVar.d1 = rabVar.d1;
                        nabVar = new nab(rabVar, sj7Var, (byte) 0);
                    }
                    gl.d3(nabVar);
                    return;
                } catch (Throwable th) {
                    rabVar.d1 = rabVar.d1;
                    gl.d3(new nab(rabVar, sj7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
