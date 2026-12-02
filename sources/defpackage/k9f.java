package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class k9f {
    public static vnc a(View view, xnc xncVar) {
        vnc vncVar = xncVar.b;
        if (vncVar != null) {
            return vncVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            vnc vncVar2 = (vnc) viewGroup.getTag(2131296698);
            if (vncVar2 == null) {
                oo4 oo4Var = new oo4(viewGroup.getContext());
                vnc vncVar3 = new vnc(oo4Var);
                viewGroup.setTag(2131296698, vncVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(oo4Var, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(oo4Var, new ViewGroup.LayoutParams(1, 1));
                }
                vncVar2 = vncVar3;
            }
            xncVar.b = vncVar2;
            return vncVar2;
        }
        of6.i("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
