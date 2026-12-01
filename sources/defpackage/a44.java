package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class a44 extends e {
    @Override
    public final View createView(Context context) {
        wra wraVar = new wra(context, null);
        this.fragmentView = wraVar;
        return wraVar;
    }
}
