package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class pa6 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements e8c {
    public final vj6 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final oa6 f0;
    public int g0;
    public final z81 h0;
    public ma6 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public pa6(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232076, xo6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232079, xo6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232078, xo6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232077, xo6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, 2131232102, xo6.M0(2131753805, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232123, xo6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = l8c.j7;
        c6.d(l8c.v0(null, i, false), l8c.v0(null, i, false));
        arrayList.add(new na6(c, 3));
        arrayList.add(new na6(c2, 6));
        arrayList.add(new na6(c3, 0));
        arrayList.add(new na6(c4, 1));
        arrayList.add(new na6(c5, 2));
        arrayList.add(new na6(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        n9c.h(l8c.B8, null, frameLayout);
        View view = new View(context);
        n9c.Z(view, context, 2131231238, l8c.V6);
        frameLayout.addView(view, mgf.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, mgf.o(-1, 8));
        oa6 oa6Var = new oa6(this, context);
        this.f0 = oa6Var;
        a(oa6Var, mgf.o(-1, 48));
        oa6Var.setOnClickListener(new r46(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((na6) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((na6) this.e0.get(i2)).b, (byte) 3));
        }
        vj6 vj6Var = new vj6(context, null);
        this.a0 = vj6Var;
        vj6Var.setTag(2131296439, 1);
        vj6Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), cn.M(8.0f));
        vj6Var.setTextSize(1, 13.0f);
        n9c.X(vj6Var, l8c.y8, null);
        vj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        n9c.G(vj6Var, l8c.D6, null);
        vj6Var.setText(xo6.M0(2131748696, null));
        a(vj6Var, mgf.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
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

    public void setCallback(ma6 ma6Var) {
        this.i0 = ma6Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = l8c.j7;
                c8Var.d(l8c.v0(null, i, false), l8c.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
