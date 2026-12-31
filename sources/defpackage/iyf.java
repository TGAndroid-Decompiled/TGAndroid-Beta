package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class iyf implements te, wjf, xjf {
    public final wzf a;

    public iyf(wzf wzfVar) {
        this.a = wzfVar;
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.j0(affVar, view));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.i0((aff) obj, (View) obj2);
    }

    @Override
    public final void q(bf bfVar, int i) {
        wzf wzfVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            wzfVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
