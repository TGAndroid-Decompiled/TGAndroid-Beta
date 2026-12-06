package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class exc implements td, kkc, lkc {
    public final wyc a;

    public exc(wyc wycVar) {
        this.a = wycVar;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.c0(yfcVar, view));
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((yfc) obj, (View) obj2);
    }

    @Override
    public final void r(wd wdVar, int i) {
        wyc wycVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wycVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
