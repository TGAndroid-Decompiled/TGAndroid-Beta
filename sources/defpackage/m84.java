package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class m84 extends e {
    @Override
    public final View createView(Context context) {
        l4b l4bVar = new l4b(context, null);
        this.fragmentView = l4bVar;
        return l4bVar;
    }
}
