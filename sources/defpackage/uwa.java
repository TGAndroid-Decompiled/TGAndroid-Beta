package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class uwa extends FrameLayout {
    public final qwa a;
    public final View b;

    public uwa(Context context, ayb aybVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, j3f.o(-1, -1));
        gzb.h(eyb.b5, aybVar, view);
        qwa qwaVar = new qwa(context, aybVar);
        this.a = qwaVar;
        addView(qwaVar, j3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        gzb.Z(this, getContext(), 2131231237, eyb.V6);
    }

    public void setCallBack(pwa pwaVar) {
        this.a.setCallback(pwaVar);
    }
}
