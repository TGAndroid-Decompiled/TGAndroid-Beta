package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class dqf {
    public static n3d a(View view, p3d p3dVar) {
        n3d n3dVar = p3dVar.b;
        if (n3dVar != null) {
            return n3dVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            n3d n3dVar2 = (n3d) viewGroup.getTag(2131296698);
            if (n3dVar2 == null) {
                dd ddVar = new dd(viewGroup.getContext());
                n3d n3dVar3 = new n3d(ddVar);
                viewGroup.setTag(2131296698, n3dVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
                }
                n3dVar2 = n3dVar3;
            }
            p3dVar.b = n3dVar2;
            return n3dVar2;
        }
        to6.k("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
