package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class vg8 extends yja {
    public final FrameLayout Q2;
    public final boolean R2;
    public final PhotoViewer S2;

    public vg8(PhotoViewer photoViewer, Context context, bw1 bw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, bw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override
    public final void E() {
        super.E();
        if (this.R2) {
            ol.e3(new u58(this, (byte) 17), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ol.e3(new u76(this, this.Q2, zl6Var, i, (byte) 20), 250L);
    }
}
