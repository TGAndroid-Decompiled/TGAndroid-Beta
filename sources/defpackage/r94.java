package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class r94 extends e {
    @Override
    public final View createView(Context context) {
        j5b j5bVar = new j5b(context, null);
        this.fragmentView = j5bVar;
        return j5bVar;
    }
}
