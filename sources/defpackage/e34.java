package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class e34 extends e {
    @Override
    public final View createView(Context context) {
        rqa rqaVar = new rqa(context, null);
        this.fragmentView = rqaVar;
        return rqaVar;
    }
}
