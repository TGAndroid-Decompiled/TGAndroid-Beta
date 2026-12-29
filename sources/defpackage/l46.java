package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class l46 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements rle {
    public final od6 a0;
    public final a8 b0;
    public final a8 c0;
    public final a8 d0;
    public final ArrayList e0;
    public final k46 f0;
    public int g0;
    public final q71 h0;
    public i46 i0;
    public ArrayList j0;
    public final e k0;
    public final FrameLayout l0;

    public l46(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.e0 = arrayList;
        this.k0 = eVar;
        this.h0 = eVar.getMessagesController().n4;
        setFitItems(true);
        a8 c = r7.c(false, false, this, 2131232076, fj6.G(1, "Days", new Object[0]), false, null);
        a8 c2 = r7.c(false, false, this, 2131232079, fj6.G(2, "Days", new Object[0]), false, null);
        this.d0 = c2;
        a8 c3 = r7.c(false, false, this, 2131232078, fj6.G(1, "Weeks", new Object[0]), false, null);
        a8 c4 = r7.c(false, false, this, 2131232077, fj6.G(1, "Months", new Object[0]), false, null);
        this.c0 = c4;
        a8 c5 = r7.c(false, false, this, 2131232102, fj6.M0(2131753805, null), false, null);
        a8 c6 = r7.c(false, false, this, 2131232123, fj6.M0(2131751465, null), false, null);
        this.b0 = c6;
        int i = yle.j7;
        c6.d(yle.v0(null, i, false), yle.v0(null, i, false));
        arrayList.add(new j46(c, 3));
        arrayList.add(new j46(c2, 6));
        arrayList.add(new j46(c3, 0));
        arrayList.add(new j46(c4, 1));
        arrayList.add(new j46(c5, 2));
        arrayList.add(new j46(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.l0 = frameLayout;
        ane.h(yle.B8, null, frameLayout);
        View view = new View(context);
        ane.Z(view, context, 2131231238, yle.V6);
        frameLayout.addView(view, euh.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, euh.o(-1, 8));
        k46 k46Var = new k46(this, context);
        this.f0 = k46Var;
        a(k46Var, euh.o(-1, 48));
        k46Var.setOnClickListener(new wy5(this, eVar, (byte) 4));
        for (int i2 = 0; i2 < this.e0.size(); i2++) {
            ((j46) this.e0.get(i2)).a.setOnClickListener(new jb(this, ((j46) this.e0.get(i2)).b, (byte) 3));
        }
        od6 od6Var = new od6(context, null);
        this.a0 = od6Var;
        od6Var.setTag(2131296439, 1);
        od6Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), nm.M(8.0f));
        od6Var.setTextSize(1, 13.0f);
        ane.X(od6Var, yle.y8, null);
        od6Var.setMovementMethod(LinkMovementMethod.getInstance());
        ane.G(od6Var, yle.D6, null);
        od6Var.setText(fj6.M0(2131748699, null));
        a(od6Var, euh.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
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

    public void setCallback(i46 i46Var) {
        this.i0 = i46Var;
    }

    @Override
    public final void updateColors() {
        try {
            a8 a8Var = this.b0;
            if (a8Var != null) {
                int i = yle.j7;
                a8Var.d(yle.v0(null, i, false), yle.v0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
