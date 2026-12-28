package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class gva extends FrameLayout {
    public final cva a;
    public final View b;

    public gva(Context context, wie wieVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, nqh.o(-1, -1));
        cke.h(aje.b5, wieVar, view);
        cva cvaVar = new cva(context, wieVar);
        this.a = cvaVar;
        addView(cvaVar, nqh.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        cke.Z(this, getContext(), 2131231240, aje.V6);
    }

    public void setCallBack(bva bvaVar) {
        this.a.setCallback(bvaVar);
    }
}
