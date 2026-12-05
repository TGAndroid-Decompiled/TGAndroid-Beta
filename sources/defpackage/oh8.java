package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class oh8 extends zbb {
    public final ph8 m2;

    public oh8(ph8 ph8Var, Context context, Object obj, TLObject tLObject, hvb hvbVar) {
        super(context, obj, tLObject, hvbVar);
        this.m2 = ph8Var;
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
