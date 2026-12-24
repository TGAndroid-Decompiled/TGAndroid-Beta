package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ghf {
    public static nvc a(View view, pvc pvcVar) {
        nvc nvcVar = pvcVar.b;
        if (nvcVar != null) {
            return nvcVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            nvc nvcVar2 = (nvc) viewGroup.getTag(2131296698);
            if (nvcVar2 == null) {
                es1 es1Var = new es1(viewGroup.getContext());
                nvc nvcVar3 = new nvc(es1Var);
                viewGroup.setTag(2131296698, nvcVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(es1Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(es1Var, new ViewGroup.LayoutParams(1, 1));
                }
                nvcVar2 = nvcVar3;
            }
            pvcVar.b = nvcVar2;
            return nvcVar2;
        }
        vi6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
