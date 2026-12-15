package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qwa extends FrameLayout {
    public final mwa a;
    public final View b;

    public qwa(Context context, rxb rxbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, x2f.o(-1, -1));
        xyb.h(vxb.b5, rxbVar, view);
        mwa mwaVar = new mwa(context, rxbVar);
        this.a = mwaVar;
        addView(mwaVar, x2f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        xyb.Z(this, getContext(), 2131231237, vxb.V6);
    }

    public void setCallBack(lwa lwaVar) {
        this.a.setCallback(lwaVar);
    }
}
