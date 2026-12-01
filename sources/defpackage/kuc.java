package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class kuc implements ed, qhc, rhc {
    public final cwc a;

    public kuc(cwc cwcVar) {
        this.a = cwcVar;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(fdcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((fdc) obj, (View) obj2);
    }

    @Override
    public final void r(hd hdVar, int i) {
        cwc cwcVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            cwcVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
