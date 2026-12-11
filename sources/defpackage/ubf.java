package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ubf {
    public static bqc a(View view, dqc dqcVar) {
        bqc bqcVar = dqcVar.b;
        if (bqcVar != null) {
            return bqcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            bqc bqcVar2 = (bqc) viewGroup.getTag(2131296698);
            if (bqcVar2 == null) {
                cp4 cp4Var = new cp4(viewGroup.getContext());
                bqc bqcVar3 = new bqc(cp4Var);
                viewGroup.setTag(2131296698, bqcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(cp4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(cp4Var, new ViewGroup.LayoutParams(1, 1));
                }
                bqcVar2 = bqcVar3;
            }
            dqcVar.b = bqcVar2;
            return bqcVar2;
        }
        ih6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
