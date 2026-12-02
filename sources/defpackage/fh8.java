package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class fh8 implements ukc {
    public final PhotoViewer a;

    public fh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
        mlc mlcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (mlcVar = photoViewer.G2) == null) {
            return;
        }
        ol.d3(new d78(this, mlcVar, (byte) 14));
    }
}
