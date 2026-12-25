package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class rk1 extends FrameLayout implements w6c {
    public final gj8 a;
    public final qk1 b;
    public final q4b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final yk1 h;

    public rk1(yk1 yk1Var, Activity activity) {
        super(activity);
        z6c z6cVar;
        int i;
        z6c z6cVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = yk1Var;
        Context context = getContext();
        z6cVar = ((e) yk1Var).resourceProvider;
        gj8 gj8Var = new gj8(context, z6cVar);
        this.a = gj8Var;
        gj8Var.setProgressToGradient(1.0f);
        gj8Var.J = true;
        addView(gj8Var, eff.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) yk1Var).currentAccount;
        long j = yk1Var.a;
        z6cVar2 = ((e) yk1Var).resourceProvider;
        qk1 qk1Var = new qk1(this, context2, i, j, z6cVar2);
        this.b = qk1Var;
        boolean z = yk1Var.d;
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
        addView(qk1Var, eff.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (yk1Var instanceof mo5) {
            q4b q4bVar = new q4b(getContext());
            this.c = q4bVar;
            q4bVar.setGravity(19);
            int i4 = d7c.u8;
            q4bVar.setTextColor(yk1Var.getThemedColor(i4));
            q4bVar.setTypeface(cn.o());
            q4bVar.l(uo6.M0(2131752494, null), false);
            q4bVar.setAlpha(0.0f);
            a();
            addView(q4bVar, eff.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(d7c.e0(d7c.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(qk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (yk1Var.d && yk1Var.s == -1) {
                i2 = yk1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yk1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(cn.W2(uo6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(uo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, eff.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, eff.e(-1, -2, 80));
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
        q4b q4bVar = this.c;
        q4bVar.setTextSize(i);
        if (cn.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        q4bVar.setTranslationY(cn.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            yk1 yk1Var = this.h;
            int i = -1;
            if (yk1Var.d && yk1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = yk1Var.getThemedColor(d7c.u8);
            }
            q4bVar.setTextColor(themedColor);
            if (yk1Var.d && yk1Var.s == -1) {
                i = yk1Var.getThemedColor(d7c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
