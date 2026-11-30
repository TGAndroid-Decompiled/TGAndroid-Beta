package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class kf8 implements ric {
    public final PhotoViewer a;

    public kf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        jjc jjcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (jjcVar = photoViewer.G2) == null) {
            return;
        }
        hl.d3(new i58(this, jjcVar, (byte) 14));
    }
}
