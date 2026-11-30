package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class me8 extends p8b {
    public final ne8 q2;

    public me8(ne8 ne8Var, Context context, Object obj, TLObject tLObject, trb trbVar) {
        super(context, obj, tLObject, trbVar);
        this.q2 = ne8Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        PhotoViewer photoViewer = this.q2.b;
        if (photoViewer.U3 == this) {
            photoViewer.U3 = null;
        }
    }
}
