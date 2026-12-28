package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class oj8 extends tcb {
    public final pj8 p2;

    public oj8(pj8 pj8Var, Context context, Object obj, TLObject tLObject, wie wieVar) {
        super(context, obj, tLObject, wieVar);
        this.p2 = pj8Var;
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
