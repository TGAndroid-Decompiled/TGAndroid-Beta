package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class tk8 implements bpc {
    public final PhotoViewer a;

    public tk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
        tpc tpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (tpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new g28(this, tpcVar, (byte) 28));
    }
}
