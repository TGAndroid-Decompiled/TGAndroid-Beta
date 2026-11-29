package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class me8 implements uhc {
    public final PhotoViewer a;

    public me8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        mic micVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (micVar = photoViewer.G2) == null) {
            return;
        }
        hm.c3(new h78(this, micVar, (byte) 10));
    }
}
