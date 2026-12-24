package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class cs8 extends iob {
    public final ds8 p2;

    public cs8(ds8 ds8Var, Context context, Object obj, TLObject tLObject, h8c h8cVar) {
        super(context, obj, tLObject, h8cVar);
        this.p2 = ds8Var;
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
