package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class vab implements Runnable {
    public final byte a;
    public final zab b;
    public final nk7 c;

    public vab(zab zabVar, nk7 nk7Var, byte b) {
        this.a = b;
        this.b = zabVar;
        this.c = nk7Var;
    }

    @Override
    public final void run() {
        vab vabVar;
        byte b = this.a;
        nk7 nk7Var = this.c;
        zab zabVar = this.b;
        switch (b) {
            case 0:
                nk7Var.a(zabVar.d1);
                return;
            default:
                zabVar.getClass();
                try {
                    try {
                        yab yabVar = zabVar.d1;
                        yab yabVar2 = yabVar;
                        if (yabVar == null) {
                            ?? obj = new Object();
                            zabVar.d1 = obj;
                            yabVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(zabVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            yabVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            yabVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        zabVar.d1 = zabVar.d1;
                        vabVar = new vab(zabVar, nk7Var, (byte) 0);
                    } catch (Exception e) {
                        fd4.g(e, true);
                        zabVar.d1 = zabVar.d1;
                        vabVar = new vab(zabVar, nk7Var, (byte) 0);
                    }
                    hm.c3(vabVar);
                    return;
                } catch (Throwable th) {
                    zabVar.d1 = zabVar.d1;
                    hm.c3(new vab(zabVar, nk7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
