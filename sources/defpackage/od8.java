package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class od8 extends p7b {
    public final pd8 q2;

    public od8(pd8 pd8Var, Context context, Object obj, TLObject tLObject, wqb wqbVar) {
        super(context, obj, tLObject, wqbVar);
        this.q2 = pd8Var;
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
