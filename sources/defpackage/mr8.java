package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class mr8 implements jyc {
    public final PhotoViewer a;

    public mr8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        b0d b0dVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (b0dVar = photoViewer.J2) == null) {
            return;
        }
        cm.f3(new ik8(this, b0dVar, (byte) 10));
    }
}
