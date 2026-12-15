package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class t54 extends e {
    @Override
    public final View createView(Context context) {
        pwa pwaVar = new pwa(context, null);
        this.fragmentView = pwaVar;
        return pwaVar;
    }
}
