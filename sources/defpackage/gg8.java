package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class gg8 extends mab {
    public final hg8 m2;

    public gg8(hg8 hg8Var, Context context, Object obj, TLObject tLObject, rtb rtbVar) {
        super(context, obj, tLObject, rtbVar);
        this.m2 = hg8Var;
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
