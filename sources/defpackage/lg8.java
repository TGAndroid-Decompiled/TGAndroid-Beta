package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class lg8 extends l7b {
    public final mg8 p2;

    public lg8(mg8 mg8Var, Context context, Object obj, TLObject tLObject, wue wueVar) {
        super(context, obj, tLObject, wueVar);
        this.p2 = mg8Var;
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
