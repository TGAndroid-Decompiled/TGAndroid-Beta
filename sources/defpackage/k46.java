package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class k46 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements tie {
    public final kd6 a0;
    public final a8 b0;
    public final a8 c0;
    public final a8 d0;
    public final ArrayList e0;
    public final j46 f0;
    public int g0;
    public final p71 h0;
    public h46 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public k46(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232076, ki6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232079, ki6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232078, ki6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232077, ki6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        a8 c5 = r7.c(false, false, this, 2131232102, ki6.M0(2131753805, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232123, ki6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = aje.j7;
        c6.d(aje.v0(null, i, false), aje.v0(null, i, false));
        arrayList.add(new i46(c, 3));
        arrayList.add(new i46(c2, 6));
        arrayList.add(new i46(c3, 0));
        arrayList.add(new i46(c4, 1));
        arrayList.add(new i46(c5, 2));
        arrayList.add(new i46(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        cke.h(aje.B8, null, frameLayout);
        View view = new View(context);
        cke.Z(view, context, 2131231238, aje.V6);
        frameLayout.addView(view, nqh.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, nqh.o(-1, 8));
        j46 j46Var = new j46(this, context);
        this.f0 = j46Var;
        a(j46Var, nqh.o(-1, 48));
        j46Var.setOnClickListener(new vy5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((i46) this.e0.get(i2)).a.setOnClickListener(new jb(this, ((i46) this.e0.get(i2)).b, (byte) 3));
        }
        kd6 kd6Var = new kd6(context, null);
        this.a0 = kd6Var;
        kd6Var.setTag(2131296439, 1);
        kd6Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), nm.M(8.0f));
        kd6Var.setTextSize(1, 13.0f);
        cke.X(kd6Var, aje.y8, null);
        kd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        cke.G(kd6Var, aje.D6, null);
        kd6Var.setText(ki6.M0(2131748699, null));
        a(kd6Var, nqh.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.j0 != null) {
            this.f0.b.setTranslationX((3 - Math.min(3, this.j0.size())) * nm.M(12.0f));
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

    public void setCallback(h46 h46Var) {
        this.i0 = h46Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.b0;
            if (a8Var != null) {
                int i = aje.j7;
                a8Var.d(aje.v0(null, i, false), aje.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
