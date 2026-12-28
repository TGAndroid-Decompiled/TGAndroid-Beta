package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class b32 extends FragmentContextView {
    public final FrameLayout a1;
    public final f32 b1;

    public b32(f32 f32Var, Context context, e eVar, FrameLayout frameLayout, wie wieVar, FrameLayout frameLayout2) {
        super(context, eVar, frameLayout, false, wieVar);
        this.b1 = f32Var;
        this.a1 = frameLayout2;
    }

    @Override
    public final void setVisibility(int i) {
        boolean z;
        cn3 cn3Var = this.b1.R;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        cn3Var.j(this.a1, z, true);
    }
}
