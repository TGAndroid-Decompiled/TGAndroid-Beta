package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class ms8 extends bxa {
    public final FrameLayout T2;
    public final boolean U2;
    public final PhotoViewer V2;

    public ms8(PhotoViewer photoViewer, Context context, rx1 rx1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, rx1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override
    public final void C() {
        super.C();
        if (this.U2) {
            an.i3(new vp8(this, (byte) 4), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        an.i3(new wg6(this, this.T2, fv6Var, i, (byte) 20), 250L);
    }
}
