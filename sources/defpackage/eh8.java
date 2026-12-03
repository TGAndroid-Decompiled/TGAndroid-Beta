package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class eh8 implements tkc {
    public final PhotoViewer a;

    public eh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
        llc llcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (llcVar = photoViewer.G2) == null) {
            return;
        }
        ol.d3(new c78(this, llcVar, (byte) 14));
    }
}
