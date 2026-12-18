package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class j42 extends FragmentContextView {
    public final FrameLayout a1;
    public final n42 b1;

    public j42(n42 n42Var, Context context, e eVar, FrameLayout frameLayout, f6c f6cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, f6cVar);
        this.b1 = n42Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        ep3 ep3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        ep3Var.j(this.a1, z, true);
    }
}
