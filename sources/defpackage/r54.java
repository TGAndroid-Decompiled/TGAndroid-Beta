package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class r54 extends e {
    @Override
    public final View createView(Context context) {
        oya oyaVar = new oya(context, null);
        this.fragmentView = oyaVar;
        return oyaVar;
    }
}
