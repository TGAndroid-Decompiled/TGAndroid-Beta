package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class ggb implements Runnable {
    public final byte a;
    public final kgb b;
    public final vn7 c;

    public ggb(kgb kgbVar, vn7 vn7Var, byte b) {
        this.a = b;
        this.b = kgbVar;
        this.c = vn7Var;
    }

    @Override
    public final void run() {
        ggb ggbVar;
        byte b = this.a;
        vn7 vn7Var = this.c;
        kgb kgbVar = this.b;
        switch (b) {
            case 0:
                vn7Var.a(kgbVar.d1);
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
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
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
                        ggbVar = new ggb(kgbVar, vn7Var, (byte) 0);
                    } catch (Exception e) {
                        lf4.g(e, true);
                        kgbVar.d1 = kgbVar.d1;
                        ggbVar = new ggb(kgbVar, vn7Var, (byte) 0);
                    }
                    am.f3(ggbVar);
                    return;
                } catch (Throwable th) {
                    kgbVar.d1 = kgbVar.d1;
                    am.f3(new ggb(kgbVar, vn7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
