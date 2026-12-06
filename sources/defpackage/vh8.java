package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class vh8 extends icb {
    public final wh8 m2;

    public vh8(wh8 wh8Var, Context context, Object obj, TLObject tLObject, nvb nvbVar) {
        super(context, obj, tLObject, nvbVar);
        this.m2 = wh8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.m2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
