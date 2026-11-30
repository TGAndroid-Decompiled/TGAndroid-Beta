package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class ed8 extends i7b {
    public final fd8 q2;

    public ed8(fd8 fd8Var, Context context, Object obj, TLObject tLObject, kqb kqbVar) {
        super(context, obj, tLObject, kqbVar);
        this.q2 = fd8Var;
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
