package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class shb implements Runnable {
    public final byte a;
    public final whb b;
    public final lc7 c;

    public shb(whb whbVar, lc7 lc7Var, byte b) {
        this.a = b;
        this.b = whbVar;
        this.c = lc7Var;
    }

    @Override
    public final void run() {
        shb shbVar;
        byte b = this.a;
        lc7 lc7Var = this.c;
        whb whbVar = this.b;
        switch (b) {
            case 0:
                lc7Var.a(whbVar.d1);
                return;
            default:
                whbVar.getClass();
                try {
                    try {
                        vhb vhbVar = whbVar.d1;
                        vhb vhbVar2 = vhbVar;
                        if (vhbVar == null) {
                            ?? obj = new Object();
                            whbVar.d1 = obj;
                            vhbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(whbVar.L.getAbsolutePath());
                        int s = MediaController.s(mediaExtractor, false);
                        mediaExtractor.selectTrack(s);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(s);
                        if (trackFormat.containsKey("color-transfer")) {
                            vhbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            vhbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        whbVar.d1 = whbVar.d1;
                        shbVar = new shb(whbVar, lc7Var, (byte) 0);
                    } catch (Exception e) {
                        zf4.g(e, true);
                        whbVar.d1 = whbVar.d1;
                        shbVar = new shb(whbVar, lc7Var, (byte) 0);
                    }
                    bm.f3(shbVar);
                    return;
                } catch (Throwable th) {
                    whbVar.d1 = whbVar.d1;
                    bm.f3(new shb(whbVar, lc7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
