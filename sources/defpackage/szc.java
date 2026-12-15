package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class szc implements vd, xmc, ymc {
    public final k1d a;

    public szc(k1d k1dVar) {
        this.a = k1dVar;
    }

    @Override
    public final Boolean i(iic iicVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.d0(iicVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((iic) obj, (View) obj2);
    }

    @Override
    public final void o(de deVar, int i) {
        k1d k1dVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            k1dVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
