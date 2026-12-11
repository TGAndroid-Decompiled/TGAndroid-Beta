package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class iva extends FrameLayout {
    public final eva a;
    public final View b;

    public iva(Context context, ewb ewbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, b1f.o(-1, -1));
        hxb.h(jwb.h5, ewbVar, view);
        eva evaVar = new eva(context, ewbVar);
        this.a = evaVar;
        addView(evaVar, b1f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        hxb.Z(this, getContext(), 2131231237, jwb.b7);
    }

    public void setCallBack(dva dvaVar) {
        this.a.setCallback(dvaVar);
    }
}
