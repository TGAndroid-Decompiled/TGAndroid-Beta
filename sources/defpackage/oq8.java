package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class oq8 extends lmb {
    public final pq8 p2;

    public oq8(pq8 pq8Var, Context context, Object obj, TLObject tLObject, f6c f6cVar) {
        super(context, obj, tLObject, f6cVar);
        this.p2 = pq8Var;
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
