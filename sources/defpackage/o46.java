package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class o46 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements h0c {
    public final ud6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final n46 c0;
    public int d0;
    public final f71 e0;
    public l46 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public o46(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232075, wi6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232078, wi6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232077, wi6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232076, wi6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, 2131232101, wi6.M0(2131753837, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232122, wi6.M0(2131751498, null), false, null);
        this.V = c6;
        int i = p0c.j7;
        c6.d(p0c.v0(null, i, false), p0c.v0(null, i, false));
        arrayList.add(new m46(c, 3));
        arrayList.add(new m46(c2, 6));
        arrayList.add(new m46(c3, 0));
        arrayList.add(new m46(c4, 1));
        arrayList.add(new m46(c5, 2));
        arrayList.add(new m46(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        r1c.h(p0c.B8, null, frameLayout);
        View view = new View(context);
        r1c.Z(view, context, 2131231237, p0c.V6);
        frameLayout.addView(view, n6f.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, n6f.o(-1, 8));
        n46 n46Var = new n46(this, context);
        this.c0 = n46Var;
        a(n46Var, n6f.o(-1, 48));
        n46Var.setOnClickListener(new sy5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((m46) this.b0.get(i2)).a.setOnClickListener(new lb(this, ((m46) this.b0.get(i2)).b, (byte) 3));
        }
        ud6 ud6Var = new ud6(context, null);
        this.U = ud6Var;
        ud6Var.setTag(2131296439, 1);
        ud6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
        ud6Var.setTextSize(1, 13.0f);
        r1c.X(ud6Var, p0c.y8, null);
        ud6Var.setMovementMethod(LinkMovementMethod.getInstance());
        r1c.G(ud6Var, p0c.D6, null);
        ud6Var.setText(wi6.M0(2131748729, null));
        a(ud6Var, n6f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * bm.M(12.0f));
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

    public void setCallback(l46 l46Var) {
        this.f0 = l46Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = p0c.j7;
                c8Var.d(p0c.v0(null, i, false), p0c.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
