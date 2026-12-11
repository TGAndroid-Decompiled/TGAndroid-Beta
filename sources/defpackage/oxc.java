package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class oxc implements ud, vkc, wkc {
    public final hzc a;

    public oxc(hzc hzcVar) {
        this.a = hzcVar;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(ggcVar, view));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((ggc) obj, (View) obj2);
    }

    @Override
    public final void p(ce ceVar, int i) {
        hzc hzcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            hzcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
