package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class a54 extends e {
    @Override
    public final View createView(Context context) {
        kua kuaVar = new kua(context, null);
        this.fragmentView = kuaVar;
        return kuaVar;
    }
}
