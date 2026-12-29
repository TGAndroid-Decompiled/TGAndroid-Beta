package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class fqf implements re, sbf, tbf {
    public final wrf a;

    public fqf(wrf wrfVar) {
        this.a = wrfVar;
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(v6fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((v6f) obj, (View) obj2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        wrf wrfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wrfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
