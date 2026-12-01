package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class b44 extends e {
    @Override
    public final View createView(Context context) {
        vra vraVar = new vra(context, null);
        this.fragmentView = vraVar;
        return vraVar;
    }
}
