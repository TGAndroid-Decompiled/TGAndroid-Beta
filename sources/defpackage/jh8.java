package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class jh8 implements jmf {
    public final PhotoViewer a;

    public jh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void a(long j, long j2, qq4 qq4Var, MediaFormat mediaFormat) {
        bof bofVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.L4 || (bofVar = photoViewer.J2) == null) {
            return;
        }
        pm.h3(new y78(this, bofVar, (byte) 15));
    }
}
