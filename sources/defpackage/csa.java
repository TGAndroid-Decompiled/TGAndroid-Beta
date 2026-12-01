package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class csa extends FrameLayout {
    public final yra a;
    public final View b;

    public csa(Context context, ysb ysbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, uxe.o(-1, -1));
        aub.h(ctb.h5, ysbVar, view);
        yra yraVar = new yra(context, ysbVar);
        this.a = yraVar;
        addView(yraVar, uxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        aub.Z(this, getContext(), 2131231237, ctb.b7);
    }

    public void setCallBack(xra xraVar) {
        this.a.setCallback(xraVar);
    }
}
