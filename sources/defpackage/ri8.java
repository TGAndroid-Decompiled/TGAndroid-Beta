package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class ri8 extends adb {
    public final si8 m2;

    public ri8(si8 si8Var, Context context, Object obj, TLObject tLObject, ewb ewbVar) {
        super(context, obj, tLObject, ewbVar);
        this.m2 = si8Var;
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
