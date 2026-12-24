package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class lrf {
    public static y4d a(View view, a5d a5dVar) {
        y4d y4dVar = a5dVar.b;
        if (y4dVar != null) {
            return y4dVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            y4d y4dVar2 = (y4d) viewGroup.getTag(2131296698);
            if (y4dVar2 == null) {
                dd ddVar = new dd(viewGroup.getContext());
                y4d y4dVar3 = new y4d(ddVar);
                viewGroup.setTag(2131296698, y4dVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(ddVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(ddVar, new ViewGroup.LayoutParams(1, 1));
                }
                y4dVar2 = y4dVar3;
            }
            a5dVar.b = y4dVar2;
            return y4dVar2;
        }
        wo6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
