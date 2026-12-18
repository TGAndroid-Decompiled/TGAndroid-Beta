package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class s4b extends FrameLayout {
    public final o4b a;
    public final View b;

    public s4b(Context context, f6c f6cVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, zdf.o(-1, -1));
        m7c.h(j6c.b5, f6cVar, view);
        o4b o4bVar = new o4b(context, f6cVar);
        this.a = o4bVar;
        addView(o4bVar, zdf.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        m7c.Z(this, getContext(), 2131231239, j6c.V6);
    }

    public void setCallBack(n4b n4bVar) {
        this.a.setCallback(n4bVar);
    }
}
