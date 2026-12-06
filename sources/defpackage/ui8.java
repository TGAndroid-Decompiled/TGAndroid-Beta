package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class ui8 implements pmc {
    public final PhotoViewer a;

    public ui8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, or4 or4Var, MediaFormat mediaFormat) {
        inc incVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (incVar = photoViewer.G2) == null) {
            return;
        }
        ul.e3(new b58(this, incVar, (byte) 24));
    }
}
