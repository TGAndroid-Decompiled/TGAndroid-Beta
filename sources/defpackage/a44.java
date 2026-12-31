package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public abstract class a44 extends e {
    @Override
    public final View createView(Context context) {
        cqa cqaVar = new cqa(context, null);
        this.fragmentView = cqaVar;
        return cqaVar;
    }
}
