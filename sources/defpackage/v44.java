package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class v44 extends e {
    @Override
    public final View createView(Context context) {
        osa osaVar = new osa(context, null);
        this.fragmentView = osaVar;
        return osaVar;
    }
}
