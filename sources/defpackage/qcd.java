package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class qcd implements we, iyc, jyc {
    public final ied a;

    public qcd(ied iedVar) {
        this.a = iedVar;
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(htcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((htc) obj, (View) obj2);
    }

    @Override
    public final void y(ef efVar, int i) {
        ied iedVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            iedVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
