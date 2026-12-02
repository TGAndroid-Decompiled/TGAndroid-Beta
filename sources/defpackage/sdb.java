package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class sdb implements Runnable {
    public final byte a;
    public final wdb b;
    public final lm7 c;

    public sdb(wdb wdbVar, lm7 lm7Var, byte b) {
        this.a = b;
        this.b = wdbVar;
        this.c = lm7Var;
    }

    @Override
    public final void run() {
        sdb sdbVar;
        byte b = this.a;
        lm7 lm7Var = this.c;
        wdb wdbVar = this.b;
        switch (b) {
            case 0:
                lm7Var.a(wdbVar.d1);
                return;
            default:
                wdbVar.getClass();
                try {
                    try {
                        vdb vdbVar = wdbVar.d1;
                        vdb vdbVar2 = vdbVar;
                        if (vdbVar == null) {
                            ?? obj = new Object();
                            wdbVar.d1 = obj;
                            vdbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(wdbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            vdbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            vdbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        wdbVar.d1 = wdbVar.d1;
                        sdbVar = new sdb(wdbVar, lm7Var, (byte) 0);
                    } catch (Exception e) {
                        ve4.g(e, true);
                        wdbVar.d1 = wdbVar.d1;
                        sdbVar = new sdb(wdbVar, lm7Var, (byte) 0);
                    }
                    ol.d3(sdbVar);
                    return;
                } catch (Throwable th) {
                    wdbVar.d1 = wdbVar.d1;
                    ol.d3(new sdb(wdbVar, lm7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
