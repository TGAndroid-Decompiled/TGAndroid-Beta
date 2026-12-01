package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class huc implements ed, nhc, ohc {
    public final zvc a;

    public huc(zvc zvcVar) {
        this.a = zvcVar;
    }

    @Override
    public final Boolean e(cdc cdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(cdcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((cdc) obj, (View) obj2);
    }

    @Override
    public final void r(hd hdVar, int i) {
        zvc zvcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            zvcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
