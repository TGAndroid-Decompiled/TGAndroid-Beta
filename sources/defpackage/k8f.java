package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class k8f {
    public static anc a(View view, cnc cncVar) {
        anc ancVar = cncVar.b;
        if (ancVar != null) {
            return ancVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            anc ancVar2 = (anc) viewGroup.getTag(2131296698);
            if (ancVar2 == null) {
                un4 un4Var = new un4(viewGroup.getContext());
                anc ancVar3 = new anc(un4Var);
                viewGroup.setTag(2131296698, ancVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(un4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(un4Var, new ViewGroup.LayoutParams(1, 1));
                }
                ancVar2 = ancVar3;
            }
            cncVar.b = ancVar2;
            return ancVar2;
        }
        te6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
