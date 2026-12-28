package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class dk8 extends rma {
    public final FrameLayout T2;
    public final boolean U2;
    public final PhotoViewer V2;

    public dk8(PhotoViewer photoViewer, Context context, yv1 yv1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, yv1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override
    public final void C() {
        super.C();
        if (this.U2) {
            nm.i3(new hh8(this, (byte) 6), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new ua6(this, this.T2, xo6Var, i, (byte) 20), 250L);
    }
}
