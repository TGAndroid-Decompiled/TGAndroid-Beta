package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class e36 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements fwb {
    public final ic6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final d36 c0;
    public int d0;
    public final f71 e0;
    public b36 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public e36(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232071, kh6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232074, kh6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232073, kh6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232072, kh6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, 2131232097, kh6.M0(2131753836, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232118, kh6.M0(2131751500, null), false, null);
        this.V = c6;
        int i = nwb.p7;
        c6.d(nwb.x0(null, i, false), nwb.x0(null, i, false));
        arrayList.add(new c36(c, 3));
        arrayList.add(new c36(c2, 6));
        arrayList.add(new c36(c3, 0));
        arrayList.add(new c36(c4, 1));
        arrayList.add(new c36(c5, 2));
        arrayList.add(new c36(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        lxb.h(nwb.H8, null, frameLayout);
        View view = new View(context);
        lxb.Z(view, context, 2131231235, nwb.b7);
        frameLayout.addView(view, k1f.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, k1f.o(-1, 8));
        d36 d36Var = new d36(this, context);
        this.c0 = d36Var;
        a(d36Var, k1f.o(-1, 48));
        d36Var.setOnClickListener(new ix5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((c36) this.b0.get(i2)).a.setOnClickListener(new lb(this, ((c36) this.b0.get(i2)).b, (byte) 3));
        }
        ic6 ic6Var = new ic6(context, null);
        this.U = ic6Var;
        ic6Var.setTag(2131296439, 1);
        ic6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
        ic6Var.setTextSize(1, 13.0f);
        lxb.X(ic6Var, nwb.E8, null);
        ic6Var.setMovementMethod(LinkMovementMethod.getInstance());
        lxb.G(ic6Var, nwb.J6, null);
        ic6Var.setText(kh6.M0(2131748795, null));
        a(ic6Var, k1f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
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

    public void setCallback(b36 b36Var) {
        this.f0 = b36Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = nwb.p7;
                c8Var.d(nwb.x0(null, i, false), nwb.x0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
