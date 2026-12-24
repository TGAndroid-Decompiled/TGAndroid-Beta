package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class dkb implements Runnable {
    public final byte a;
    public final hkb b;
    public final qc7 c;

    public dkb(hkb hkbVar, qc7 qc7Var, byte b) {
        this.a = b;
        this.b = hkbVar;
        this.c = qc7Var;
    }

    @Override
    public final void run() {
        dkb dkbVar;
        byte b = this.a;
        qc7 qc7Var = this.c;
        hkb hkbVar = this.b;
        switch (b) {
            case 0:
                qc7Var.a(hkbVar.d1);
                return;
            default:
                hkbVar.getClass();
                try {
                    try {
                        gkb gkbVar = hkbVar.d1;
                        gkb gkbVar2 = gkbVar;
                        if (gkbVar == null) {
                            ?? obj = new Object();
                            hkbVar.d1 = obj;
                            gkbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(hkbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            gkbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            gkbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        hkbVar.d1 = hkbVar.d1;
                        dkbVar = new dkb(hkbVar, qc7Var, (byte) 0);
                    } catch (Exception e) {
                        zf4.g(e, true);
                        hkbVar.d1 = hkbVar.d1;
                        dkbVar = new dkb(hkbVar, qc7Var, (byte) 0);
                    }
                    bm.g3(dkbVar);
                    return;
                } catch (Throwable th) {
                    hkbVar.d1 = hkbVar.d1;
                    bm.g3(new dkb(hkbVar, qc7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
