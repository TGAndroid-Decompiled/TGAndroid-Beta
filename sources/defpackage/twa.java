package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class twa extends FrameLayout {
    public final pwa a;
    public final View b;

    public twa(Context context, yxb yxbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, h3f.o(-1, -1));
        ezb.h(cyb.b5, yxbVar, view);
        pwa pwaVar = new pwa(context, yxbVar);
        this.a = pwaVar;
        addView(pwaVar, h3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        ezb.Z(this, getContext(), 2131231237, cyb.V6);
    }

    public void setCallBack(owa owaVar) {
        this.a.setCallback(owaVar);
    }
}
