package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class oei {
    public static tqf a(View view, vqf vqfVar) {
        tqf tqfVar = vqfVar.b;
        if (tqfVar != null) {
            return tqfVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            tqf tqfVar2 = (tqf) viewGroup.getTag(2131296698);
            if (tqfVar2 == null) {
                bd bdVar = new bd(viewGroup.getContext(), (byte) 11);
                tqf tqfVar3 = new tqf(bdVar);
                viewGroup.setTag(2131296698, tqfVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(bdVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(bdVar, new ViewGroup.LayoutParams(1, 1));
                }
                tqfVar2 = tqfVar3;
            }
            vqfVar.b = tqfVar2;
            return tqfVar2;
        }
        qf6.j("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
