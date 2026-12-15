package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class t54 extends e {
    @Override
    public final View createView(Context context) {
        nwa nwaVar = new nwa(context, null);
        this.fragmentView = nwaVar;
        return nwaVar;
    }
}
