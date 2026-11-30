package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class rh1 extends FrameLayout implements hqb {
    public final k58 a;
    public final qh1 b;
    public final qoa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final yh1 h;

    public rh1(yh1 yh1Var, Activity activity) {
        super(activity);
        kqb kqbVar;
        int i;
        kqb kqbVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = yh1Var;
        Context context = getContext();
        kqbVar = ((e) yh1Var).resourceProvider;
        k58 k58Var = new k58(context, kqbVar);
        this.a = k58Var;
        k58Var.setProgressToGradient(1.0f);
        k58Var.G = true;
        addView(k58Var, que.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) yh1Var).currentAccount;
        long j = yh1Var.a;
        kqbVar2 = ((e) yh1Var).resourceProvider;
        qh1 qh1Var = new qh1(this, context2, i, j, kqbVar2);
        this.b = qh1Var;
        boolean z = yh1Var.d;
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
        addView(qh1Var, que.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (yh1Var instanceof bd5) {
            qoa qoaVar = new qoa(getContext());
            this.c = qoaVar;
            qoaVar.setGravity(19);
            int i4 = pqb.A8;
            qoaVar.setTextColor(yh1Var.getThemedColor(i4));
            qoaVar.setTypeface(gl.o());
            qoaVar.l(sc6.M0(2131752524, null), false);
            qoaVar.setAlpha(0.0f);
            a();
            addView(qoaVar, que.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(pqb.g0(pqb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(qh1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (yh1Var.d && yh1Var.s == -1) {
                i2 = yh1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yh1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(gl.T2(sc6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(sc6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, que.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, que.e(-1, -2, 80));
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
        if (!gl.P1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        qoa qoaVar = this.c;
        qoaVar.setTextSize(i);
        if (gl.P1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        qoaVar.setTranslationY(gl.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.A8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        qoa qoaVar = this.c;
        if (qoaVar != null) {
            yh1 yh1Var = this.h;
            int i = -1;
            if (yh1Var.d && yh1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = yh1Var.getThemedColor(pqb.A8);
            }
            qoaVar.setTextColor(themedColor);
            if (yh1Var.d && yh1Var.s == -1) {
                i = yh1Var.getThemedColor(pqb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
