package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class g52 extends FragmentContextView {
    public final FrameLayout a1;
    public final k52 b1;

    public g52(k52 k52Var, Context context, e eVar, FrameLayout frameLayout, h8c h8cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, h8cVar);
        this.b1 = k52Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        jq3 jq3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        jq3Var.j(this.a1, z, true);
    }
}
