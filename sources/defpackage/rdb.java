package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class rdb implements Runnable {
    public final byte a;
    public final vdb b;
    public final km7 c;

    public rdb(vdb vdbVar, km7 km7Var, byte b) {
        this.a = b;
        this.b = vdbVar;
        this.c = km7Var;
    }

    @Override
    public final void run() {
        rdb rdbVar;
        byte b = this.a;
        km7 km7Var = this.c;
        vdb vdbVar = this.b;
        switch (b) {
            case 0:
                km7Var.a(vdbVar.d1);
                return;
            default:
                vdbVar.getClass();
                try {
                    try {
                        udb udbVar = vdbVar.d1;
                        udb udbVar2 = udbVar;
                        if (udbVar == null) {
                            ?? obj = new Object();
                            vdbVar.d1 = obj;
                            udbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(vdbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            udbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            udbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        vdbVar.d1 = vdbVar.d1;
                        rdbVar = new rdb(vdbVar, km7Var, (byte) 0);
                    } catch (Exception e) {
                        ue4.g(e, true);
                        vdbVar.d1 = vdbVar.d1;
                        rdbVar = new rdb(vdbVar, km7Var, (byte) 0);
                    }
                    ol.d3(rdbVar);
                    return;
                } catch (Throwable th) {
                    vdbVar.d1 = vdbVar.d1;
                    ol.d3(new rdb(vdbVar, km7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
