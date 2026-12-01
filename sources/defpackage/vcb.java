package defpackage;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import org.telegram.messenger.MediaController;
public final class vcb implements Runnable {
    public final byte a;
    public final zcb b;
    public final ul7 c;

    public vcb(zcb zcbVar, ul7 ul7Var, byte b) {
        this.a = b;
        this.b = zcbVar;
        this.c = ul7Var;
    }

    @Override
    public final void run() {
        vcb vcbVar;
        byte b = this.a;
        ul7 ul7Var = this.c;
        zcb zcbVar = this.b;
        switch (b) {
            case 0:
                ul7Var.a(zcbVar.d1);
                return;
            default:
                zcbVar.getClass();
                try {
                    try {
                        ycb ycbVar = zcbVar.d1;
                        ycb ycbVar2 = ycbVar;
                        if (ycbVar == null) {
                            ?? obj = new Object();
                            zcbVar.d1 = obj;
                            ycbVar2 = obj;
                        }
                        MediaExtractor mediaExtractor = new MediaExtractor();
                        mediaExtractor.setDataSource(zcbVar.L.getAbsolutePath());
                        int t = MediaController.t(mediaExtractor, false);
                        mediaExtractor.selectTrack(t);
                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(t);
                        if (trackFormat.containsKey("color-transfer")) {
                            ycbVar2.b = trackFormat.getInteger("color-transfer");
                        }
                        if (trackFormat.containsKey("color-standard")) {
                            ycbVar2.a = trackFormat.getInteger("color-standard");
                        }
                        if (trackFormat.containsKey("color-range")) {
                            trackFormat.getInteger("color-range");
                        }
                        zcbVar.d1 = zcbVar.d1;
                        vcbVar = new vcb(zcbVar, ul7Var, (byte) 0);
                    } catch (Exception e) {
                        zd4.g(e, true);
                        zcbVar.d1 = zcbVar.d1;
                        vcbVar = new vcb(zcbVar, ul7Var, (byte) 0);
                    }
                    gl.d3(vcbVar);
                    return;
                } catch (Throwable th) {
                    zcbVar.d1 = zcbVar.d1;
                    gl.d3(new vcb(zcbVar, ul7Var, (byte) 0));
                    throw th;
                }
        }
    }
}
