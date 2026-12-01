package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class pg8 implements zjc {
    public final PhotoViewer a;

    public pg8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, jq4 jq4Var, MediaFormat mediaFormat) {
        rkc rkcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (rkcVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new n68(this, rkcVar, (byte) 14));
    }
}
