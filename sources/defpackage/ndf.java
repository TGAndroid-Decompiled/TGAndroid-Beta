package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ndf {
    public static urc a(View view, wrc wrcVar) {
        urc urcVar = wrcVar.b;
        if (urcVar != null) {
            return urcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            urc urcVar2 = (urc) viewGroup.getTag(2131296698);
            if (urcVar2 == null) {
                ls1 ls1Var = new ls1(viewGroup.getContext());
                urc urcVar3 = new urc(ls1Var);
                viewGroup.setTag(2131296698, urcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
                }
                urcVar2 = urcVar3;
            }
            wrcVar.b = urcVar2;
            return urcVar2;
        }
        ei6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
