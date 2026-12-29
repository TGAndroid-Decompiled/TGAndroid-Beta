package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class bib implements Runnable {
    public final byte a;
    public final fib b;
    public final mc7 c;

    public bib(fib fibVar, mc7 mc7Var, byte b) {
        this.a = b;
        this.b = fibVar;
        this.c = mc7Var;
    }

    @Override
    public final void run() {
        bib bibVar;
        byte b = this.a;
        mc7 mc7Var = this.c;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                mc7Var.a(fibVar.d1);
                return;
            default:
                fibVar.getClass();
                try {
                    try {
                        eib eibVar = fibVar.d1;
                        eib eibVar2 = eibVar;
                        if (eibVar == null) {
                            ?? obj = new Object();
                            fibVar.d1 = obj;
                            eibVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(fibVar.L.getAbsolutePath());
                        int r = MediaController.r(mediaExtractor, false);
                        mediaExtractor.selectTrack(r);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(r);
                        if (trackFormat.containsKey("color-transfer")) {
                            eibVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            eibVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        fibVar.d1 = fibVar.d1;
                        bibVar = new bib(fibVar, mc7Var, (byte) 0);
                    } catch (Exception e) {
                        ug4.g(e, true);
                        fibVar.d1 = fibVar.d1;
                        bibVar = new bib(fibVar, mc7Var, (byte) 0);
                    }
                    nm.h3(bibVar);
                    return;
                } catch (Throwable th) {
                    fibVar.d1 = fibVar.d1;
                    nm.h3(new bib(fibVar, mc7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
