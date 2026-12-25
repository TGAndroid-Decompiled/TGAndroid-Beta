package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class cr8 extends jnb {
    public final dr8 p2;

    public cr8(dr8 dr8Var, Context context, Object obj, TLObject tLObject, z6c z6cVar) {
        super(context, obj, tLObject, z6cVar);
        this.p2 = dr8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.p2.b;
        if (photoViewer.X3 == this) {
            photoViewer.X3 = null;
        }
    }
}
