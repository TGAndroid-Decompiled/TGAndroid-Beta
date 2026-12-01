package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class rf8 extends u9b {
    public final sf8 m2;

    public rf8(sf8 sf8Var, Context context, Object obj, TLObject tLObject, atb atbVar) {
        super(context, obj, tLObject, atbVar);
        this.m2 = sf8Var;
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
