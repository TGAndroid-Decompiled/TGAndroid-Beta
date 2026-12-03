package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class vsa extends FrameLayout {
    public final rsa a;
    public final View b;

    public vsa(Context context, rtb rtbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, rtbVar, view);
        rsa rsaVar = new rsa(context, rtbVar);
        this.a = rsaVar;
        addView(rsaVar, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        uub.Z(this, getContext(), 2131231237, wtb.b7);
    }

    public void setCallBack(qsa qsaVar) {
        this.a.setCallback(qsaVar);
    }
}
