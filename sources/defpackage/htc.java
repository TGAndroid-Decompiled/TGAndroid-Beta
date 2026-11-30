package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import java.io.Serializable;
import org.telegram.messenger.a;
public final class htc implements fd, lgc, mgc {
    public final zuc a;

    public htc(zuc zucVar) {
        this.a = zucVar;
    }

    @Override
    public final Boolean e(acc accVar, View view, Integer num, Float f, Float f2) {
        return Boolean.valueOf(this.a.b0(accVar, view));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((acc) obj, (View) obj2);
    }

    @Override
    public final void u(id idVar, int i) {
        zuc zucVar = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            zucVar.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
