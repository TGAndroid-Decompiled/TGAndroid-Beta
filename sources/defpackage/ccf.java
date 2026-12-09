package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ccf {
    public static lqc a(View view, nqc nqcVar) {
        lqc lqcVar = nqcVar.b;
        if (lqcVar != null) {
            return lqcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            lqc lqcVar2 = (lqc) viewGroup.getTag(2131296698);
            if (lqcVar2 == null) {
                ep4 ep4Var = new ep4(viewGroup.getContext());
                lqc lqcVar3 = new lqc(ep4Var);
                viewGroup.setTag(2131296698, lqcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ep4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ep4Var, new ViewGroup.LayoutParams(1, 1));
                }
                lqcVar2 = lqcVar3;
            }
            nqcVar.b = lqcVar2;
            return lqcVar2;
        }
        jh6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
