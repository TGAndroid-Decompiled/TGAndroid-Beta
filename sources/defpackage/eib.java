package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class eib implements Runnable {
    public final byte a;
    public final iib b;
    public final ob7 c;

    public eib(iib iibVar, ob7 ob7Var, byte b) {
        this.a = b;
        this.b = iibVar;
        this.c = ob7Var;
    }

    @Override
    public final void run() {
        eib eibVar;
        byte b = this.a;
        ob7 ob7Var = this.c;
        iib iibVar = this.b;
        switch (b) {
            case 0:
                ob7Var.a(iibVar.d1);
                return;
            default:
                iibVar.getClass();
                try {
                    try {
                        hib hibVar = iibVar.d1;
                        hib hibVar2 = hibVar;
                        if (hibVar == null) {
                            ?? obj = new Object();
                            iibVar.d1 = obj;
                            hibVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(iibVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            hibVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            hibVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        iibVar.d1 = iibVar.d1;
                        eibVar = new eib(iibVar, ob7Var, (byte) 0);
                    } catch (Exception e) {
                        cg4.g(e, true);
                        iibVar.d1 = iibVar.d1;
                        eibVar = new eib(iibVar, ob7Var, (byte) 0);
                    }
                    bm.f3(eibVar);
                    return;
                } catch (Throwable th) {
                    iibVar.d1 = iibVar.d1;
                    bm.f3(new eib(iibVar, ob7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
