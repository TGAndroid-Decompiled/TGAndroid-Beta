package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class e52 extends FragmentContextView {
    public final FrameLayout a1;
    public final i52 b1;

    public e52(i52 i52Var, Context context, e eVar, FrameLayout frameLayout, z6c z6cVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, z6cVar);
        this.b1 = i52Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        hq3 hq3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        hq3Var.j(this.a1, z, true);
    }
}
