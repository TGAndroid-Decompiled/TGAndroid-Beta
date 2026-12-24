package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class at8 implements u0d {
    public final PhotoViewer a;

    public at8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, ix4 ix4Var, MediaFormat mediaFormat) {
        m2d m2dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (m2dVar = photoViewer.J2) == null) {
            return;
        }
        cn.g3(new bj8(this, m2dVar, (byte) 13));
    }
}
