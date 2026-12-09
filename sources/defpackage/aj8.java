package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class aj8 extends fdb {
    public final bj8 m2;

    public aj8(bj8 bj8Var, Context context, Object obj, TLObject tLObject, iwb iwbVar) {
        super(context, obj, tLObject, iwbVar);
        this.m2 = bj8Var;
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
