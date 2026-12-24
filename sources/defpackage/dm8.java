package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class dm8 extends tpa {
    public final FrameLayout Q2;
    public final boolean R2;
    public final PhotoViewer S2;

    public dm8(PhotoViewer photoViewer, Context context, zv1 zv1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, zv1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override
    public final void E() {
        super.E();
        if (this.R2) {
            bm.h3(new a58(this, (byte) 26), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.h3(new cb6(this, this.Q2, kp6Var, i, (byte) 20), 250L);
    }
}
