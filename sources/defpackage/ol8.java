package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class ol8 extends ngb {
    public final pl8 m2;

    public ol8(pl8 pl8Var, Context context, Object obj, TLObject tLObject, k0c k0cVar) {
        super(context, obj, tLObject, k0cVar);
        this.m2 = pl8Var;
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
