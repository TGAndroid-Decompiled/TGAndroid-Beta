package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class q06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements vsb {
    public final t96 U;
    public final a8 V;
    public final a8 W;
    public final a8 a0;
    public final ArrayList b0;
    public final p06 c0;
    public int d0;
    public final i61 e0;
    public n06 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public q06(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().i4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232069, ve6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232072, ve6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232071, ve6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232070, ve6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        a8 c5 = r7.c(false, false, this, 2131232095, ve6.M0(2131753836, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232116, ve6.M0(2131751499, null), false, null);
        this.V = c6;
        int i = ctb.p7;
        c6.d(ctb.w0(null, i, false), ctb.w0(null, i, false));
        arrayList.add(new o06(c, 3));
        arrayList.add(new o06(c2, 6));
        arrayList.add(new o06(c3, 0));
        arrayList.add(new o06(c4, 1));
        arrayList.add(new o06(c5, 2));
        arrayList.add(new o06(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        aub.h(ctb.H8, null, frameLayout);
        View view = new View(context);
        aub.Z(view, context, 2131231235, ctb.b7);
        frameLayout.addView(view, uxe.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, uxe.o(-1, 8));
        p06 p06Var = new p06(this, context);
        this.c0 = p06Var;
        a(p06Var, uxe.o(-1, 48));
        p06Var.setOnClickListener(new xy5(this, eVar, (byte) 1));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((o06) this.b0.get(i2)).a.setOnClickListener(new hb(this, ((o06) this.b0.get(i2)).b, (byte) 3));
        }
        t96 t96Var = new t96(context, null);
        this.U = t96Var;
        t96Var.setTag(2131296439, 1);
        t96Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), gl.M(8.0f));
        t96Var.setTextSize(1, 13.0f);
        aub.X(t96Var, ctb.E8, null);
        t96Var.setMovementMethod(LinkMovementMethod.getInstance());
        aub.G(t96Var, ctb.J6, null);
        t96Var.setText(ve6.M0(2131748803, null));
        a(t96Var, uxe.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * gl.M(12.0f));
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

    public void setCallback(n06 n06Var) {
        this.f0 = n06Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.V;
            if (a8Var != null) {
                int i = ctb.p7;
                a8Var.d(ctb.w0(null, i, false), ctb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
