package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class em8 implements gef {
    public final PhotoViewer a;

    public em8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        yff yffVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (yffVar = photoViewer.J2) == null) {
            return;
        }
        nm.h3(new oc8(this, yffVar, (byte) 15));
    }
}
