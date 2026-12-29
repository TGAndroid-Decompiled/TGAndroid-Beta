package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class bxa extends FrameLayout {
    public final xwa a;
    public final View b;

    public bxa(Context context, ule uleVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, euh.o(-1, -1));
        ane.h(yle.b5, uleVar, view);
        xwa xwaVar = new xwa(context, uleVar);
        this.a = xwaVar;
        addView(xwaVar, euh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        ane.Z(this, getContext(), 2131231240, yle.V6);
    }

    public void setCallBack(wwa wwaVar) {
        this.a.setCallback(wwaVar);
    }
}
