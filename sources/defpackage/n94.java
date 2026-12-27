package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class n94 extends e {
    @Override
    public final View createView(Context context) {
        b6b b6bVar = new b6b(context, null);
        this.fragmentView = b6bVar;
        return b6bVar;
    }
}
