package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class bbf {
    public static kpc a(View view, mpc mpcVar) {
        kpc kpcVar = mpcVar.b;
        if (kpcVar != null) {
            return kpcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            kpc kpcVar2 = (kpc) viewGroup.getTag(2131296698);
            if (kpcVar2 == null) {
                xo4 xo4Var = new xo4(viewGroup.getContext());
                kpc kpcVar3 = new kpc(xo4Var);
                viewGroup.setTag(2131296698, kpcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(xo4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(xo4Var, new ViewGroup.LayoutParams(1, 1));
                }
                kpcVar2 = kpcVar3;
            }
            mpcVar.b = kpcVar2;
            return kpcVar2;
        }
        zf6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
