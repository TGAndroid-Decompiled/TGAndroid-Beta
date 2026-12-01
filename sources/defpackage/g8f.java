package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class g8f {
    public static tmc a(View view, vmc vmcVar) {
        tmc tmcVar = vmcVar.b;
        if (tmcVar != null) {
            return tmcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            tmc tmcVar2 = (tmc) viewGroup.getTag(2131296698);
            if (tmcVar2 == null) {
                un4 un4Var = new un4(viewGroup.getContext());
                tmc tmcVar3 = new tmc(un4Var);
                viewGroup.setTag(2131296698, tmcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(un4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(un4Var, new ViewGroup.LayoutParams(1, 1));
                }
                tmcVar2 = tmcVar3;
            }
            vmcVar.b = tmcVar2;
            return tmcVar2;
        }
        te6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
