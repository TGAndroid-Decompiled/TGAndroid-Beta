package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class ggb implements Runnable {
    public final byte a;
    public final kgb b;
    public final gb7 c;

    public ggb(kgb kgbVar, gb7 gb7Var, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = gb7Var;
    }

    @Override
    public final void run() {
        ggb ggbVar;
        byte b = this.a;
        gb7 gb7Var = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                gb7Var.a(kgbVar.d1);
                return;
            default:
                kgbVar.getClass();
                try {
                    try {
                        jgb jgbVar = kgbVar.d1;
                        jgb jgbVar2 = jgbVar;
                        if (jgbVar == null) {
                            ?? obj = new Object();
                            kgbVar.d1 = obj;
                            jgbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(kgbVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            jgbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            jgbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, gb7Var, (byte) 0);
                    } catch (Exception e) {
                        tg4.g(e, true);
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, gb7Var, (byte) 0);
                    }
                    nm.h3(ggbVar);
                    return;
                } catch (Throwable th) {
                    kgbVar.d1 = kgbVar.d1;
                    nm.h3(new ggb(kgbVar, gb7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
