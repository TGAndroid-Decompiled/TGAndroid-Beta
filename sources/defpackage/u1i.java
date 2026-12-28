package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class u1i {
    public static sef a(View view, uef uefVar) {
        sef sefVar = uefVar.b;
        if (sefVar != null) {
            return sefVar;
        }
        View rootView = view.getRootView();
        if (view != rootView) {
            if (!(rootView instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            sef sefVar2 = (sef) viewGroup.getTag(2131296698);
            if (sefVar2 == null) {
                zc zcVar = new zc(viewGroup.getContext(), (byte) 9);
                sef sefVar3 = new sef(zcVar);
                viewGroup.setTag(2131296698, sefVar3);
                if (viewGroup instanceof FrameLayout) {
                    viewGroup.addView(zcVar, new FrameLayout.LayoutParams(1, 1, 17));
                } else {
                    viewGroup.addView(zcVar, new ViewGroup.LayoutParams(1, 1));
                }
                sefVar2 = sefVar3;
            }
            uefVar.b = sefVar2;
            return sefVar2;
        }
        ji6.l("Cannot add OnPostDrawListener to root view");
        return null;
    }
}
