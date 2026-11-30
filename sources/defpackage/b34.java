package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class b34 extends e {
    @Override
    public final View createView(Context context) {
        jpa jpaVar = new jpa(context, null);
        this.fragmentView = jpaVar;
        return jpaVar;
    }
}
