package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class qj8 implements anc {
    public final PhotoViewer a;

    public qj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, sr4 sr4Var, MediaFormat mediaFormat) {
        tnc tncVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (tncVar = photoViewer.G2) == null) {
            return;
        }
        am.f3(new m38(this, tncVar, (byte) 27));
    }
}
