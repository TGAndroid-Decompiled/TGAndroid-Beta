package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class mi8 implements imc {
    public final PhotoViewer a;

    public mi8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, mr4 mr4Var, MediaFormat mediaFormat) {
        bnc bncVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (bncVar = photoViewer.G2) == null) {
            return;
        }
        pl.e3(new s38(this, bncVar, (byte) 24));
    }
}
