package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class sz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements qrb {
    public final v86 U;
    public final a8 V;
    public final a8 W;
    public final a8 a0;
    public final ArrayList b0;
    public final rz5 c0;
    public int d0;
    public final x51 e0;
    public pz5 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public sz5(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().i4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232069, xd6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232072, xd6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232071, xd6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232070, xd6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        a8 c5 = r7.c(false, false, this, 2131232095, xd6.M0(2131753836, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232116, xd6.M0(2131751499, null), false, null);
        this.V = c6;
        int i = xrb.p7;
        c6.d(xrb.w0(null, i, false), xrb.w0(null, i, false));
        arrayList.add(new qz5(c, 3));
        arrayList.add(new qz5(c2, 6));
        arrayList.add(new qz5(c3, 0));
        arrayList.add(new qz5(c4, 1));
        arrayList.add(new qz5(c5, 2));
        arrayList.add(new qz5(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        vsb.h(xrb.H8, null, frameLayout);
        View view = new View(context);
        vsb.Z(view, context, 2131231235, xrb.b7);
        frameLayout.addView(view, rwe.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, rwe.o(-1, 8));
        rz5 rz5Var = new rz5(this, context);
        this.c0 = rz5Var;
        a(rz5Var, rwe.o(-1, 48));
        rz5Var.setOnClickListener(new yx5(this, eVar, (byte) 1));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((qz5) this.b0.get(i2)).a.setOnClickListener(new ib(this, ((qz5) this.b0.get(i2)).b, (byte) 3));
        }
        v86 v86Var = new v86(context, null);
        this.U = v86Var;
        v86Var.setTag(2131296439, 1);
        v86Var.setPadding(hl.M(13.0f), 0, hl.M(13.0f), hl.M(8.0f));
        v86Var.setTextSize(1, 13.0f);
        vsb.X(v86Var, xrb.E8, null);
        v86Var.setMovementMethod(LinkMovementMethod.getInstance());
        vsb.G(v86Var, xrb.J6, null);
        v86Var.setText(xd6.M0(2131748803, null));
        a(v86Var, rwe.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * hl.M(12.0f));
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

    public void setCallback(pz5 pz5Var) {
        this.f0 = pz5Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.V;
            if (a8Var != null) {
                int i = xrb.p7;
                a8Var.d(xrb.w0(null, i, false), xrb.w0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
