package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class gl8 extends meb {
    public final hl8 p2;

    public gl8(hl8 hl8Var, Context context, Object obj, TLObject tLObject, ule uleVar) {
        super(context, obj, tLObject, uleVar);
        this.p2 = hl8Var;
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
