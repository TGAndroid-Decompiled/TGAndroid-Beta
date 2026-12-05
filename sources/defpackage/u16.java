package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class u16 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements evb {
    public final ya6 U;
    public final b8 V;
    public final b8 W;
    public final b8 a0;
    public final ArrayList b0;
    public final t16 c0;
    public int d0;
    public final v61 e0;
    public r16 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public u16(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        b8 c = s7.c(false, false, this, 2131232069, ag6.G(1, "Days", new Object[0]), false, null);
        b8 c2 = s7.c(false, false, this, 2131232072, ag6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        b8 c3 = s7.c(false, false, this, 2131232071, ag6.G(1, "Weeks", new Object[0]), false, null);
        b8 c4 = s7.c(false, false, this, 2131232070, ag6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        b8 c5 = s7.c(false, false, this, 2131232095, ag6.M0(2131753836, null), false, null);
        b8 c6 = s7.c(false, false, this, 2131232116, ag6.M0(2131751499, null), false, null);
        this.V = c6;
        int i = lvb.p7;
        c6.d(lvb.w0(null, i, false), lvb.w0(null, i, false));
        arrayList.add(new s16(c, 3));
        arrayList.add(new s16(c2, 6));
        arrayList.add(new s16(c3, 0));
        arrayList.add(new s16(c4, 1));
        arrayList.add(new s16(c5, 2));
        arrayList.add(new s16(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        jwb.h(lvb.H8, null, frameLayout);
        View view = new View(context);
        jwb.Z(view, context, 2131231235, lvb.b7);
        frameLayout.addView(view, j0f.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, j0f.o(-1, 8));
        t16 t16Var = new t16(this, context);
        this.c0 = t16Var;
        a(t16Var, j0f.o(-1, 48));
        t16Var.setOnClickListener(new cy5(this, eVar, (byte) 2));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((s16) this.b0.get(i2)).a.setOnClickListener(new ib(this, ((s16) this.b0.get(i2)).b, (byte) 3));
        }
        ya6 ya6Var = new ya6(context, null);
        this.U = ya6Var;
        ya6Var.setTag(2131296439, 1);
        ya6Var.setPadding(pl.M(13.0f), 0, pl.M(13.0f), pl.M(8.0f));
        ya6Var.setTextSize(1, 13.0f);
        jwb.X(ya6Var, lvb.E8, null);
        ya6Var.setMovementMethod(LinkMovementMethod.getInstance());
        jwb.G(ya6Var, lvb.J6, null);
        ya6Var.setText(ag6.M0(2131748803, null));
        a(ya6Var, j0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * pl.M(12.0f));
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

    public void setCallback(r16 r16Var) {
        this.f0 = r16Var;
    }

    @Override
    public final void updateColors() {
        try {
            b8 b8Var = this.V;
            if (b8Var != null) {
                int i = lvb.p7;
                b8Var.d(lvb.w0(null, i, false), lvb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
