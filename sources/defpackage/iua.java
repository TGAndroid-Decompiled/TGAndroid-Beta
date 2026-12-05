package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class iua extends FrameLayout {
    public final eua a;
    public final View b;

    public iua(Context context, hvb hvbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, j0f.o(-1, -1));
        jwb.h(lvb.h5, hvbVar, view);
        eua euaVar = new eua(context, hvbVar);
        this.a = euaVar;
        addView(euaVar, j0f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        jwb.Z(this, getContext(), 2131231237, lvb.b7);
    }

    public void setCallBack(dua duaVar) {
        this.a.setCallback(duaVar);
    }
}
