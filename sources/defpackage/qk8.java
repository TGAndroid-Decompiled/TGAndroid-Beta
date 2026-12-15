package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class qk8 implements uoc {
    public final PhotoViewer a;

    public qk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
        mpc mpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (mpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new p48(this, mpcVar, (byte) 27));
    }
}
