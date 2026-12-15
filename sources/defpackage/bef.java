package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class bef {
    public static gsc a(View view, isc iscVar) {
        gsc gscVar = iscVar.b;
        if (gscVar != null) {
            return gscVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            gsc gscVar2 = (gsc) viewGroup.getTag(2131296698);
            if (gscVar2 == null) {
                ls1 ls1Var = new ls1(viewGroup.getContext());
                gsc gscVar3 = new gsc(ls1Var);
                viewGroup.setTag(2131296698, gscVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ls1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ls1Var, new ViewGroup.LayoutParams(1, 1));
                }
                gscVar2 = gscVar3;
            }
            iscVar.b = gscVar2;
            return gscVar2;
        }
        ji6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
