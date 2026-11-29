package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class kz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements tqb {
    public final n86 U;
    public final a8 V;
    public final a8 W;
    public final a8 a0;
    public final ArrayList b0;
    public final jz5 c0;
    public int d0;
    public final w61 e0;
    public hz5 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public kz5(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().i4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232067, nd6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232070, nd6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232069, nd6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232068, nd6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        a8 c5 = r7.c(false, false, this, 2131232093, nd6.M0(2131753812, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232114, nd6.M0(2131751475, null), false, null);
        this.V = c6;
        int i = brb.p7;
        c6.d(brb.w0(null, i, false), brb.w0(null, i, false));
        arrayList.add(new iz5(c, 3));
        arrayList.add(new iz5(c2, 6));
        arrayList.add(new iz5(c3, 0));
        arrayList.add(new iz5(c4, 1));
        arrayList.add(new iz5(c5, 2));
        arrayList.add(new iz5(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        asb.h(brb.H8, null, frameLayout);
        View view = new View(context);
        asb.Z(view, context, 2131231233, brb.b7);
        frameLayout.addView(view, dve.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, dve.o(-1, 8));
        jz5 jz5Var = new jz5(this, context);
        this.c0 = jz5Var;
        a(jz5Var, dve.o(-1, 48));
        jz5Var.setOnClickListener(new qx5(this, eVar, (byte) 1));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((iz5) this.b0.get(i2)).a.setOnClickListener(new ib(this, ((iz5) this.b0.get(i2)).b, (byte) 3));
        }
        n86 n86Var = new n86(context, null);
        this.U = n86Var;
        n86Var.setTag(2131296439, 1);
        n86Var.setPadding(hm.L(13.0f), 0, hm.L(13.0f), hm.L(8.0f));
        n86Var.setTextSize(1, 13.0f);
        asb.X(n86Var, brb.E8, null);
        n86Var.setMovementMethod(LinkMovementMethod.getInstance());
        asb.G(n86Var, brb.J6, null);
        n86Var.setText(nd6.M0(2131748779, null));
        a(n86Var, dve.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * hm.L(12.0f));
        }
    }

    public final void h(boolean z) {
        int i;
        this.d0 = -1;
        this.i0.setVisibility(0);
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.V.setVisibility(i);
        this.U.setVisibility(0);
        this.c0.setVisibility(8);
    }

    public void setCallback(hz5 hz5Var) {
        this.f0 = hz5Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.V;
            if (a8Var != null) {
                int i = brb.p7;
                a8Var.d(brb.w0(null, i, false), brb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
