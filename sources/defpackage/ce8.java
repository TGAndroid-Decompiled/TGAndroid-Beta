package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class ce8 implements jhc {
    public final PhotoViewer a;

    public ce8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, ip4 ip4Var, MediaFormat mediaFormat) {
        bic bicVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (bicVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new b48(this, bicVar, (byte) 13));
    }
}
