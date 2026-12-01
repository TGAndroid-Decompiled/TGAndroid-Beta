package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class j8f {
    public static wmc a(View view, ymc ymcVar) {
        wmc wmcVar = ymcVar.b;
        if (wmcVar != null) {
            return wmcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            wmc wmcVar2 = (wmc) viewGroup.getTag(2131296698);
            if (wmcVar2 == null) {
                vn4 vn4Var = new vn4(viewGroup.getContext());
                wmc wmcVar3 = new wmc(vn4Var);
                viewGroup.setTag(2131296698, wmcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(vn4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(vn4Var, new ViewGroup.LayoutParams(1, 1));
                }
                wmcVar2 = wmcVar3;
            }
            ymcVar.b = wmcVar2;
            return wmcVar2;
        }
        ue6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
