package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class mk8 implements kaf {
    public final PhotoViewer a;

    public mk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, dt4 dt4Var, MediaFormat mediaFormat) {
        ccf ccfVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (ccfVar = photoViewer.J2) == null) {
            return;
        }
        nm.h3(new nd8(this, ccfVar, (byte) 10));
    }
}
