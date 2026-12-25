package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class ma6 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements w6c {
    public final tj6 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final la6 f0;
    public int g0;
    public final x81 h0;
    public ja6 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public ma6(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232076, uo6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232079, uo6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232078, uo6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232077, uo6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, 2131232102, uo6.M0(2131753805, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232123, uo6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = d7c.j7;
        c6.d(d7c.v0(null, i, false), d7c.v0(null, i, false));
        arrayList.add(new ka6(c, 3));
        arrayList.add(new ka6(c2, 6));
        arrayList.add(new ka6(c3, 0));
        arrayList.add(new ka6(c4, 1));
        arrayList.add(new ka6(c5, 2));
        arrayList.add(new ka6(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        f8c.h(d7c.B8, null, frameLayout);
        View view = new View(context);
        f8c.Z(view, context, 2131231238, d7c.V6);
        frameLayout.addView(view, eff.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, eff.o(-1, 8));
        la6 la6Var = new la6(this, context);
        this.f0 = la6Var;
        a(la6Var, eff.o(-1, 48));
        la6Var.setOnClickListener(new o46(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((ka6) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((ka6) this.e0.get(i2)).b, (byte) 3));
        }
        tj6 tj6Var = new tj6(context, null);
        this.a0 = tj6Var;
        tj6Var.setTag(2131296439, 1);
        tj6Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), cn.M(8.0f));
        tj6Var.setTextSize(1, 13.0f);
        f8c.X(tj6Var, d7c.y8, null);
        tj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        f8c.G(tj6Var, d7c.D6, null);
        tj6Var.setText(uo6.M0(2131748699, null));
        a(tj6Var, eff.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * cn.M(12.0f));
        }
    }

    public final void h(boolean z) {
        int i;
        this.g0 = -1;
        this.l0.setVisibility(0);
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.b0.setVisibility(i);
        this.a0.setVisibility(0);
        this.f0.setVisibility(8);
    }

    public void setCallback(ja6 ja6Var) {
        this.i0 = ja6Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = d7c.j7;
                c8Var.d(d7c.v0(null, i, false), d7c.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
