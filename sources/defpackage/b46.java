package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class b46 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements xxb {
    public final gd6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final a46 c0;
    public int d0;
    public final i71 e0;
    public y36 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public b46(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232071, ii6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232074, ii6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232073, ii6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232072, ii6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, 2131232097, ii6.M0(2131753837, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232118, ii6.M0(2131751501, null), false, null);
        this.V = c6;
        int i = eyb.j7;
        c6.d(eyb.v0(null, i, false), eyb.v0(null, i, false));
        arrayList.add(new z36(c, 3));
        arrayList.add(new z36(c2, 6));
        arrayList.add(new z36(c3, 0));
        arrayList.add(new z36(c4, 1));
        arrayList.add(new z36(c5, 2));
        arrayList.add(new z36(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        gzb.h(eyb.B8, null, frameLayout);
        View view = new View(context);
        gzb.Z(view, context, 2131231235, eyb.V6);
        frameLayout.addView(view, j3f.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, j3f.o(-1, 8));
        a46 a46Var = new a46(this, context);
        this.c0 = a46Var;
        a(a46Var, j3f.o(-1, 48));
        a46Var.setOnClickListener(new fy5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((z36) this.b0.get(i2)).a.setOnClickListener(new lb(this, ((z36) this.b0.get(i2)).b, (byte) 3));
        }
        gd6 gd6Var = new gd6(context, null);
        this.U = gd6Var;
        gd6Var.setTag(2131296439, 1);
        gd6Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), bm.M(8.0f));
        gd6Var.setTextSize(1, 13.0f);
        gzb.X(gd6Var, eyb.y8, null);
        gd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        gzb.G(gd6Var, eyb.D6, null);
        gd6Var.setText(ii6.M0(2131748778, null));
        a(gd6Var, j3f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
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

    public void setCallback(y36 y36Var) {
        this.f0 = y36Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = eyb.j7;
                c8Var.d(eyb.v0(null, i, false), eyb.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
