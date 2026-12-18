package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class h96 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements c6c {
    public final mi6 a0;
    public final c8 b0;
    public final c8 c0;
    public final c8 d0;
    public final ArrayList e0;
    public final g96 f0;
    public int g0;
    public final z71 h0;
    public e96 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public h96(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232075, on6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232078, on6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232077, on6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232076, on6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        c8 c5 = t7.c(false, false, this, 2131232101, on6.M0(2131753837, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232122, on6.M0(2131751501, null), false, null);
        this.b0 = c6;
        int i = j6c.j7;
        c6.d(j6c.v0(null, i, false), j6c.v0(null, i, false));
        arrayList.add(new f96(c, 3));
        arrayList.add(new f96(c2, 6));
        arrayList.add(new f96(c3, 0));
        arrayList.add(new f96(c4, 1));
        arrayList.add(new f96(c5, 2));
        arrayList.add(new f96(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        m7c.h(j6c.B8, null, frameLayout);
        View view = new View(context);
        m7c.Z(view, context, 2131231237, j6c.V6);
        frameLayout.addView(view, zdf.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, zdf.o(-1, 8));
        g96 g96Var = new g96(this, context);
        this.f0 = g96Var;
        a(g96Var, zdf.o(-1, 48));
        g96Var.setOnClickListener(new k36(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((f96) this.e0.get(i2)).a.setOnClickListener(new lb(this, ((f96) this.e0.get(i2)).b, (byte) 3));
        }
        mi6 mi6Var = new mi6(context, null);
        this.a0 = mi6Var;
        mi6Var.setTag(2131296439, 1);
        mi6Var.setPadding(cm.M(13.0f), 0, cm.M(13.0f), cm.M(8.0f));
        mi6Var.setTextSize(1, 13.0f);
        m7c.X(mi6Var, j6c.y8, null);
        mi6Var.setMovementMethod(LinkMovementMethod.getInstance());
        m7c.G(mi6Var, j6c.D6, null);
        mi6Var.setText(on6.M0(2131748742, null));
        a(mi6Var, zdf.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * cm.M(12.0f));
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

    public void setCallback(e96 e96Var) {
        this.i0 = e96Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.b0;
            if (c8Var != null) {
                int i = j6c.j7;
                c8Var.d(j6c.v0(null, i, false), j6c.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
