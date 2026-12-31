package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;
public final class ah8 extends bia {
    public final FrameLayout T2;
    public final boolean U2;
    public final PhotoViewer V2;

    public ah8(PhotoViewer photoViewer, Context context, wu1 wu1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, wu1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override
    public final void C() {
        super.C();
        if (this.U2) {
            pm.i3(new ke8(this, (byte) 5), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = 272;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
        if (!z) {
            return;
        }
        pm.i3(new l76(this, this.T2, bm6Var, i, (byte) 20), 250L);
    }
}
