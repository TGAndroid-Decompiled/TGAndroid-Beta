package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class hbf {
    public static rpc a(View view, tpc tpcVar) {
        rpc rpcVar = tpcVar.b;
        if (rpcVar != null) {
            return rpcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            rpc rpcVar2 = (rpc) viewGroup.getTag(2131296698);
            if (rpcVar2 == null) {
                yo4 yo4Var = new yo4(viewGroup.getContext());
                rpc rpcVar3 = new rpc(yo4Var);
                viewGroup.setTag(2131296698, rpcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(yo4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(yo4Var, new ViewGroup.LayoutParams(1, 1));
                }
                rpcVar2 = rpcVar3;
            }
            tpcVar.b = rpcVar2;
            return rpcVar2;
        }
        eg6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
