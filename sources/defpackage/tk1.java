package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class tk1 extends FrameLayout implements e8c {
    public final ik8 a;
    public final sk1 b;
    public final p5b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final al1 h;

    public tk1(al1 al1Var, Activity activity) {
        super(activity);
        h8c h8cVar;
        int i;
        h8c h8cVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = al1Var;
        Context context = getContext();
        h8cVar = ((e) al1Var).resourceProvider;
        ik8 ik8Var = new ik8(context, h8cVar);
        this.a = ik8Var;
        ik8Var.setProgressToGradient(1.0f);
        ik8Var.J = true;
        addView(ik8Var, mgf.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) al1Var).currentAccount;
        long j = al1Var.a;
        h8cVar2 = ((e) al1Var).resourceProvider;
        sk1 sk1Var = new sk1(this, context2, i, j, h8cVar2);
        this.b = sk1Var;
        boolean z = al1Var.d;
        if (z) {
            f = 230.0f;
        } else {
            f = 190.0f;
        }
        float f3 = f;
        if (z) {
            f2 = 24.0f;
        } else {
            f2 = 0.0f;
        }
        addView(sk1Var, mgf.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (al1Var instanceof qo5) {
            p5b p5bVar = new p5b(getContext());
            this.c = p5bVar;
            p5bVar.setGravity(19);
            int i4 = l8c.u8;
            p5bVar.setTextColor(al1Var.getThemedColor(i4));
            p5bVar.setTypeface(cn.o());
            p5bVar.l(xo6.M0(2131752494, null), false);
            p5bVar.setAlpha(0.0f);
            a();
            addView(p5bVar, mgf.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(l8c.e0(l8c.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(sk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (al1Var.d && al1Var.s == -1) {
                i2 = al1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = al1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(cn.W2(xo6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(xo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, mgf.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, mgf.e(-1, -2, 80));
        }
    }

    public final void a() {
        boolean z;
        int i;
        float f;
        int i2 = 0;
        if (getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!cn.S1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        p5b p5bVar = this.c;
        p5bVar.setTextSize(i);
        if (cn.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        p5bVar.setTranslationY(cn.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        p5b p5bVar = this.c;
        if (p5bVar != null) {
            al1 al1Var = this.h;
            int i = -1;
            if (al1Var.d && al1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = al1Var.getThemedColor(l8c.u8);
            }
            p5bVar.setTextColor(themedColor);
            if (al1Var.d && al1Var.s == -1) {
                i = al1Var.getThemedColor(l8c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
