package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class dsa extends FrameLayout {
    public final zra a;
    public final View b;

    public dsa(Context context, atb atbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, vxe.o(-1, -1));
        cub.h(etb.h5, atbVar, view);
        zra zraVar = new zra(context, atbVar);
        this.a = zraVar;
        addView(zraVar, vxe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        cub.Z(this, getContext(), 2131231237, etb.b7);
    }

    public void setCallBack(yra yraVar) {
        this.a.setCallback(yraVar);
    }
}
