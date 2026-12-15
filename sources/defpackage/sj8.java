package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class sj8 extends meb {
    public final tj8 m2;

    public sj8(tj8 tj8Var, Context context, Object obj, TLObject tLObject, rxb rxbVar) {
        super(context, obj, tLObject, rxbVar);
        this.m2 = tj8Var;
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
