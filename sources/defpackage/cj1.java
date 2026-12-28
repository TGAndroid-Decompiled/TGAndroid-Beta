package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class cj1 extends FrameLayout implements tie {
    public final xb8 a;
    public final bj1 b;
    public final hua c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final jj1 h;

    public cj1(jj1 jj1Var, Activity activity) {
        super(activity);
        wie wieVar;
        int i;
        wie wieVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = jj1Var;
        Context context = getContext();
        wieVar = ((e) jj1Var).resourceProvider;
        xb8 xb8Var = new xb8(context, wieVar);
        this.a = xb8Var;
        xb8Var.setProgressToGradient(1.0f);
        xb8Var.J = true;
        addView(xb8Var, nqh.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) jj1Var).currentAccount;
        long j = jj1Var.a;
        wieVar2 = ((e) jj1Var).resourceProvider;
        bj1 bj1Var = new bj1(this, context2, i, j, wieVar2);
        this.b = bj1Var;
        boolean z = jj1Var.d;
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
        addView(bj1Var, nqh.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (jj1Var instanceof wi5) {
            hua huaVar = new hua(getContext());
            this.c = huaVar;
            huaVar.setGravity(19);
            int i4 = aje.u8;
            huaVar.setTextColor(jj1Var.getThemedColor(i4));
            huaVar.setTypeface(nm.o());
            huaVar.l(ki6.M0(2131752494, null), false);
            huaVar.setAlpha(0.0f);
            a();
            addView(huaVar, nqh.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(aje.e0(aje.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(bj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (jj1Var.d && jj1Var.s == -1) {
                i2 = jj1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            ahd ahdVar = jj1Var.c;
            if (ahdVar != null) {
                i3 = ahdVar.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(nm.X2(ki6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ki6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, nqh.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, nqh.e(-1, -2, 80));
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
        if (!nm.S1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        hua huaVar = this.c;
        huaVar.setTextSize(i);
        if (nm.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        huaVar.setTranslationY(nm.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        hua huaVar = this.c;
        if (huaVar != null) {
            jj1 jj1Var = this.h;
            int i = -1;
            if (jj1Var.d && jj1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = jj1Var.getThemedColor(aje.u8);
            }
            huaVar.setTextColor(themedColor);
            if (jj1Var.d && jj1Var.s == -1) {
                i = jj1Var.getThemedColor(aje.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
