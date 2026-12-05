package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class hfb implements Runnable {
    public final byte a;
    public final lfb b;
    public final wm7 c;

    public hfb(lfb lfbVar, wm7 wm7Var, byte b) {
        this.a = b;
        this.b = lfbVar;
        this.c = wm7Var;
    }

    @Override
    public final void run() {
        hfb hfbVar;
        byte b = this.a;
        wm7 wm7Var = this.c;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                wm7Var.a(lfbVar.d1);
                return;
            default:
                lfbVar.getClass();
                try {
                    try {
                        kfb kfbVar = lfbVar.d1;
                        kfb kfbVar2 = kfbVar;
                        if (kfbVar == null) {
                            ?? obj = new Object();
                            lfbVar.d1 = obj;
                            kfbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(lfbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            kfbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            kfbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        lfbVar.d1 = lfbVar.d1;
                        hfbVar = new hfb(lfbVar, wm7Var, (byte) 0);
                    } catch (Exception e) {
                        ef4.g(e, true);
                        lfbVar.d1 = lfbVar.d1;
                        hfbVar = new hfb(lfbVar, wm7Var, (byte) 0);
                    }
                    pl.e3(hfbVar);
                    return;
                } catch (Throwable th) {
                    lfbVar.d1 = lfbVar.d1;
                    pl.e3(new hfb(lfbVar, wm7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
