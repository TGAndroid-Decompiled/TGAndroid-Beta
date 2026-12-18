package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class ead implements wd, wvc, xvc {
    public final vbd a;

    public ead(vbd vbdVar) {
        this.a = vbdVar;
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(zqcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((zqc) obj, (View) obj2);
    }

    @Override
    public final void p(ee eeVar, int i) {
        vbd vbdVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            vbdVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
