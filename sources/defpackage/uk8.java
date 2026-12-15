package defpackage;

import android.media.MediaFormat;
import org.telegram.ui.PhotoViewer;
public final class uk8 implements dpc {
    public final PhotoViewer a;

    public uk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        vpc vpcVar;
        PhotoViewer photoViewer = this.a;
        if (!photoViewer.I4 || (vpcVar = photoViewer.G2) == null) {
            return;
        }
        bm.f3(new h28(this, vpcVar, (byte) 28));
    }
}
