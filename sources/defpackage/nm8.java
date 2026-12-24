package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class nm8 implements ksc {
    public final PhotoViewer a;

    public nm8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        ctc ctcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (ctcVar = photoViewer.G2) == null) {
            return;
        }
        bm.g3(new vk8(this, ctcVar, (byte) 3));
    }
}
