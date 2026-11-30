package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class qpa extends FrameLayout {
    public final mpa a;
    public final View b;

    public qpa(Context context, kqb kqbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, que.o(-1, -1));
        nrb.h(pqb.h5, kqbVar, view);
        mpa mpaVar = new mpa(context, kqbVar);
        this.a = mpaVar;
        addView(mpaVar, que.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        nrb.Z(this, getContext(), 2131231237, pqb.b7);
    }

    public void setCallBack(lpa lpaVar) {
        this.a.setCallback(lpaVar);
    }
}
