package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class jqa extends FrameLayout {
    public final fqa a;
    public final View b;

    public jqa(Context context, wue wueVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, g2i.o(-1, -1));
        bwe.h(ave.b5, wueVar, view);
        fqa fqaVar = new fqa(context, wueVar);
        this.a = fqaVar;
        addView(fqaVar, g2i.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        bwe.Z(this, getContext(), 2131231240, ave.V6);
    }

    public void setCallBack(eqa eqaVar) {
        this.a.setCallback(eqaVar);
    }
}
