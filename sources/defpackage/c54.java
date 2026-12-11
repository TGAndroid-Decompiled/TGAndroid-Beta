package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class c54 extends e {
    @Override
    public final View createView(Context context) {
        bva bvaVar = new bva(context, null);
        this.fragmentView = bvaVar;
        return bvaVar;
    }
}
