package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class k16 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements ptb {
    public final na6 U;
    public final a8 V;
    public final a8 W;
    public final a8 a0;
    public final ArrayList b0;
    public final j16 c0;
    public int d0;
    public final u61 e0;
    public h16 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public k16(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().i4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232069, pf6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232072, pf6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232071, pf6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232070, pf6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        a8 c5 = r7.c(false, false, this, 2131232095, pf6.M0(2131753836, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232116, pf6.M0(2131751499, null), false, null);
        this.V = c6;
        int i = xtb.p7;
        c6.d(xtb.w0(null, i, false), xtb.w0(null, i, false));
        arrayList.add(new i16(c, 3));
        arrayList.add(new i16(c2, 6));
        arrayList.add(new i16(c3, 0));
        arrayList.add(new i16(c4, 1));
        arrayList.add(new i16(c5, 2));
        arrayList.add(new i16(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        vub.h(xtb.H8, null, frameLayout);
        View view = new View(context);
        vub.Z(view, context, 2131231235, xtb.b7);
        frameLayout.addView(view, tye.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, tye.o(-1, 8));
        j16 j16Var = new j16(this, context);
        this.c0 = j16Var;
        a(j16Var, tye.o(-1, 48));
        j16Var.setOnClickListener(new rz5(this, eVar, (byte) 1));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((i16) this.b0.get(i2)).a.setOnClickListener(new ib(this, ((i16) this.b0.get(i2)).b, (byte) 3));
        }
        na6 na6Var = new na6(context, null);
        this.U = na6Var;
        na6Var.setTag(2131296439, 1);
        na6Var.setPadding(ol.M(13.0f), 0, ol.M(13.0f), ol.M(8.0f));
        na6Var.setTextSize(1, 13.0f);
        vub.X(na6Var, xtb.E8, null);
        na6Var.setMovementMethod(LinkMovementMethod.getInstance());
        vub.G(na6Var, xtb.J6, null);
        na6Var.setText(pf6.M0(2131748803, null));
        a(na6Var, tye.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * ol.M(12.0f));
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

    public void setCallback(h16 h16Var) {
        this.f0 = h16Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.V;
            if (a8Var != null) {
                int i = xtb.p7;
                a8Var.d(xtb.w0(null, i, false), xtb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
