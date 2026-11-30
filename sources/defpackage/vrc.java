package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class vrc implements ed, efc, ffc {
    public final otc a;

    public vrc(otc otcVar) {
        this.a = otcVar;
    }

    @Override
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.a0(tacVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.Z((tac) obj, (View) obj2);
    }

    @Override
    public final void w(hd hdVar, int i) {
        otc otcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            otcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
