package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class rua extends FrameLayout {
    public final nua a;
    public final View b;

    public rua(Context context, nvb nvbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, n0f.o(-1, -1));
        qwb.h(svb.h5, nvbVar, view);
        nua nuaVar = new nua(context, nvbVar);
        this.a = nuaVar;
        addView(nuaVar, n0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        qwb.Z(this, getContext(), 2131231237, svb.b7);
    }

    public void setCallBack(mua muaVar) {
        this.a.setCallback(muaVar);
    }
}
