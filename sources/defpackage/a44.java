package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class a44 extends e {
    @Override
    public final View createView(Context context) {
        sra sraVar = new sra(context, null);
        this.fragmentView = sraVar;
        return sraVar;
    }
}
