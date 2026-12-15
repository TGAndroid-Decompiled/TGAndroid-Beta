package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class cib implements Runnable {
    public final byte a;
    public final gib b;
    public final mb7 c;

    public cib(gib gibVar, mb7 mb7Var, byte b) {
        this.a = b;
        this.b = gibVar;
        this.c = mb7Var;
    }

    @Override
    public final void run() {
        cib cibVar;
        byte b = this.a;
        mb7 mb7Var = this.c;
        gib gibVar = this.b;
        switch (b) {
            case 0:
                mb7Var.a(gibVar.d1);
                return;
            default:
                gibVar.getClass();
                try {
                    try {
                        fib fibVar = gibVar.d1;
                        fib fibVar2 = fibVar;
                        if (fibVar == null) {
                            ?? obj = new Object();
                            gibVar.d1 = obj;
                            fibVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(gibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            fibVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            fibVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        gibVar.d1 = gibVar.d1;
                        cibVar = new cib(gibVar, mb7Var, (byte) 0);
                    } catch (Exception e) {
                        cg4.g(e, true);
                        gibVar.d1 = gibVar.d1;
                        cibVar = new cib(gibVar, mb7Var, (byte) 0);
                    }
                    bm.f3(cibVar);
                    return;
                } catch (Throwable th) {
                    gibVar.d1 = gibVar.d1;
                    bm.f3(new cib(gibVar, mb7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
