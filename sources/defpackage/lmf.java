package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class lmf implements re, b8f, c8f {
    public final cof a;

    public lmf(cof cofVar) {
        this.a = cofVar;
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.k0(d3fVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((d3f) obj, (View) obj2);
    }

    @Override
    public final void u(ze zeVar, int i) {
        cof cofVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            cofVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
