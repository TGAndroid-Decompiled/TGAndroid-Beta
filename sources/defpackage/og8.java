package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class og8 implements wjc {
    public final PhotoViewer a;

    public og8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, kq4 kq4Var, MediaFormat mediaFormat) {
        okc okcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (okcVar = photoViewer.G2) == null) {
            return;
        }
        gl.d3(new l68(this, okcVar, (byte) 13));
    }
}
