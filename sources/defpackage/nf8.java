package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class nf8 extends q9b {
    public final of8 m2;

    public nf8(of8 of8Var, Context context, Object obj, TLObject tLObject, vsb vsbVar) {
        super(context, obj, tLObject, vsbVar);
        this.m2 = of8Var;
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
