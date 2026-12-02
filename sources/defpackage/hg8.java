package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class hg8 extends nab {
    public final ig8 m2;

    public hg8(ig8 ig8Var, Context context, Object obj, TLObject tLObject, stb stbVar) {
        super(context, obj, tLObject, stbVar);
        this.m2 = ig8Var;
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
