package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class m5i {
    public static pif a(View view, rif rifVar) {
        pif pifVar = rifVar.b;
        if (pifVar != null) {
            return pifVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            pif pifVar2 = (pif) viewGroup.getTag(2131296698);
            if (pifVar2 == null) {
                zc zcVar = new zc(viewGroup.getContext(), (byte) 9);
                pif pifVar3 = new pif(zcVar);
                viewGroup.setTag(2131296698, pifVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
                }
                pifVar2 = pifVar3;
            }
            rifVar.b = pifVar2;
            return pifVar2;
        }
        ej6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
