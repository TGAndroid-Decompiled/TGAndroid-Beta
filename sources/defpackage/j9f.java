package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class j9f {
    public static unc a(View view, wnc wncVar) {
        unc uncVar = wncVar.b;
        if (uncVar != null) {
            return uncVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            unc uncVar2 = (unc) viewGroup.getTag(2131296698);
            if (uncVar2 == null) {
                no4 no4Var = new no4(viewGroup.getContext());
                unc uncVar3 = new unc(no4Var);
                viewGroup.setTag(2131296698, uncVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(no4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(no4Var, new ViewGroup.LayoutParams(1, 1));
                }
                uncVar2 = uncVar3;
            }
            wncVar.b = uncVar2;
            return uncVar2;
        }
        nf6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
