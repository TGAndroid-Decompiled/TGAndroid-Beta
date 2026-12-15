package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class vj8 extends peb {
    public final wj8 m2;

    public vj8(wj8 wj8Var, Context context, Object obj, TLObject tLObject, yxb yxbVar) {
        super(context, obj, tLObject, yxbVar);
        this.m2 = wj8Var;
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
