package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class vbb implements Runnable {
    public final byte a;
    public final zbb b;
    public final uk7 c;

    public vbb(zbb zbbVar, uk7 uk7Var, byte b) {
        this.a = b;
        this.b = zbbVar;
        this.c = uk7Var;
    }

    @Override
    public final void run() {
        vbb vbbVar;
        byte b = this.a;
        uk7 uk7Var = this.c;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                uk7Var.a(zbbVar.d1);
                return;
            default:
                zbbVar.getClass();
                try {
                    try {
                        ybb ybbVar = zbbVar.d1;
                        ybb ybbVar2 = ybbVar;
                        if (ybbVar == null) {
                            ?? obj = new Object();
                            zbbVar.d1 = obj;
                            ybbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(zbbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            ybbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            ybbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        zbbVar.d1 = zbbVar.d1;
                        vbbVar = new vbb(zbbVar, uk7Var, (byte) 0);
                    } catch (Exception e) {
                        ed4.g(e, true);
                        zbbVar.d1 = zbbVar.d1;
                        vbbVar = new vbb(zbbVar, uk7Var, (byte) 0);
                    }
                    hl.d3(vbbVar);
                    return;
                } catch (Throwable th) {
                    zbbVar.d1 = zbbVar.d1;
                    hl.d3(new vbb(zbbVar, uk7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
