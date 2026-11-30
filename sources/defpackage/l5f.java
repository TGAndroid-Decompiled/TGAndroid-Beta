package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class l5f {
    public static kkc a(View view, mkc mkcVar) {
        kkc kkcVar = mkcVar.b;
        if (kkcVar != null) {
            return kkcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            kkc kkcVar2 = (kkc) viewGroup.getTag(2131296698);
            if (kkcVar2 == null) {
                sm4 sm4Var = new sm4(viewGroup.getContext());
                kkc kkcVar3 = new kkc(sm4Var);
                viewGroup.setTag(2131296698, kkcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(sm4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(sm4Var, new ViewGroup.LayoutParams(1, 1));
                }
                kkcVar2 = kkcVar3;
            }
            mkcVar.b = kkcVar2;
            return kkcVar2;
        }
        kr5.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
