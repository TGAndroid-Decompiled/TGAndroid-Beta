package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class s54 extends e {
    @Override
    public final View createView(Context context) {
        mwa mwaVar = new mwa(context, null);
        this.fragmentView = mwaVar;
        return mwaVar;
    }
}
