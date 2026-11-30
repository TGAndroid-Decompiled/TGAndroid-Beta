package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class g7f {
    public static slc a(View view, ulc ulcVar) {
        slc slcVar = ulcVar.b;
        if (slcVar != null) {
            return slcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            slc slcVar2 = (slc) viewGroup.getTag(2131296698);
            if (slcVar2 == null) {
                xm4 xm4Var = new xm4(viewGroup.getContext());
                slc slcVar3 = new slc(xm4Var);
                viewGroup.setTag(2131296698, slcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(xm4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(xm4Var, new ViewGroup.LayoutParams(1, 1));
                }
                slcVar2 = slcVar3;
            }
            ulcVar.b = slcVar2;
            return slcVar2;
        }
        wd6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
