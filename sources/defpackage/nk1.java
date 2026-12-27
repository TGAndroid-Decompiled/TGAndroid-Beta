package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class nk1 extends FrameLayout implements hrd {
    public final dk8 a;
    public final mk1 b;
    public final i5b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final uk1 h;

    public nk1(uk1 uk1Var, Activity activity) {
        super(activity);
        krd krdVar;
        int i;
        krd krdVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = uk1Var;
        Context context = getContext();
        krdVar = ((e) uk1Var).resourceProvider;
        dk8 dk8Var = new dk8(context, krdVar);
        this.a = dk8Var;
        dk8Var.setProgressToGradient(1.0f);
        dk8Var.J = true;
        addView(dk8Var, tzg.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) uk1Var).currentAccount;
        long j = uk1Var.a;
        krdVar2 = ((e) uk1Var).resourceProvider;
        mk1 mk1Var = new mk1(this, context2, i, j, krdVar2);
        this.b = mk1Var;
        boolean z = uk1Var.d;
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
        addView(mk1Var, tzg.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (uk1Var instanceof ho5) {
            i5b i5bVar = new i5b(getContext());
            this.c = i5bVar;
            i5bVar.setGravity(19);
            int i4 = ord.u8;
            i5bVar.setTextColor(uk1Var.getThemedColor(i4));
            i5bVar.setTypeface(an.o());
            i5bVar.l(qo6.M0(2131752494, null), false);
            i5bVar.setAlpha(0.0f);
            a();
            addView(i5bVar, tzg.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(ord.e0(ord.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(mk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (uk1Var.d && uk1Var.s == -1) {
                i2 = uk1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            opc opcVar = uk1Var.c;
            if (opcVar != null) {
                i3 = opcVar.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(an.X2(qo6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(qo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, tzg.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, tzg.e(-1, -2, 80));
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
        if (!an.S1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        i5b i5bVar = this.c;
        i5bVar.setTextSize(i);
        if (an.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        i5bVar.setTranslationY(an.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            uk1 uk1Var = this.h;
            int i = -1;
            if (uk1Var.d && uk1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = uk1Var.getThemedColor(ord.u8);
            }
            i5bVar.setTextColor(themedColor);
            if (uk1Var.d && uk1Var.s == -1) {
                i = uk1Var.getThemedColor(ord.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
