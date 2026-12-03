package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class gvc implements md, nic, oic {
    public final xwc a;

    public gvc(xwc xwcVar) {
        this.a = xwcVar;
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(becVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((bec) obj, (View) obj2);
    }

    @Override
    public final void n(pd pdVar, int i) {
        xwc xwcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            xwcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
