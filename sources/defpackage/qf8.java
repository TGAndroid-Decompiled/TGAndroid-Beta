package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class qf8 extends t9b {
    public final rf8 m2;

    public qf8(rf8 rf8Var, Context context, Object obj, TLObject tLObject, ysb ysbVar) {
        super(context, obj, tLObject, ysbVar);
        this.m2 = rf8Var;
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
