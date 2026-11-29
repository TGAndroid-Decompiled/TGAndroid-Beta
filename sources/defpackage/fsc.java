package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class fsc implements fe, pfc, qfc {
    public final ytc a;

    public fsc(ytc ytcVar) {
        this.a = ytcVar;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(ebcVar, view));
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((ebc) obj, (View) obj2);
    }

    @Override
    public final void v(ie ieVar, int i) {
        ytc ytcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ytcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
