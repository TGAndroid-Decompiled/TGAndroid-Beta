package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class as8 implements izc {
    public final PhotoViewer a;

    public as8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        a1d a1dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (a1dVar = photoViewer.J2) == null) {
            return;
        }
        cn.g3(new vk8(this, a1dVar, (byte) 10));
    }
}
