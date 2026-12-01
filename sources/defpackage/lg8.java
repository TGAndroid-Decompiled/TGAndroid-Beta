package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class lg8 implements tjc {
    public final PhotoViewer a;

    public lg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        lkc lkcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (lkcVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new j68(this, lkcVar, (byte) 13));
    }
}
