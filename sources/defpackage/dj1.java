package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class dj1 extends FrameLayout implements rle {
    public final rd8 a;
    public final cj1 b;
    public final bwa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final kj1 h;

    public dj1(kj1 kj1Var, Activity activity) {
        super(activity);
        ule uleVar;
        int i;
        ule uleVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = kj1Var;
        Context context = getContext();
        uleVar = ((e) kj1Var).resourceProvider;
        rd8 rd8Var = new rd8(context, uleVar);
        this.a = rd8Var;
        rd8Var.setProgressToGradient(1.0f);
        rd8Var.J = true;
        addView(rd8Var, euh.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) kj1Var).currentAccount;
        long j = kj1Var.a;
        uleVar2 = ((e) kj1Var).resourceProvider;
        cj1 cj1Var = new cj1(this, context2, i, j, uleVar2);
        this.b = cj1Var;
        boolean z = kj1Var.d;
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
        addView(cj1Var, euh.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (kj1Var instanceof yi5) {
            bwa bwaVar = new bwa(getContext());
            this.c = bwaVar;
            bwaVar.setGravity(19);
            int i4 = yle.u8;
            bwaVar.setTextColor(kj1Var.getThemedColor(i4));
            bwaVar.setTypeface(nm.o());
            bwaVar.l(fj6.M0(2131752494, null), false);
            bwaVar.setAlpha(0.0f);
            a();
            addView(bwaVar, euh.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(yle.e0(yle.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(cj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (kj1Var.d && kj1Var.s == -1) {
                i2 = kj1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            ujd ujdVar = kj1Var.c;
            if (ujdVar != null) {
                i3 = ujdVar.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(nm.X2(fj6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(fj6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, euh.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, euh.e(-1, -2, 80));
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
        bwa bwaVar = this.c;
        bwaVar.setTextSize(i);
        if (nm.S1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        bwaVar.setTranslationY(nm.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            kj1 kj1Var = this.h;
            int i = -1;
            if (kj1Var.d && kj1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = kj1Var.getThemedColor(yle.u8);
            }
            bwaVar.setTextColor(themedColor);
            if (kj1Var.d && kj1Var.s == -1) {
                i = kj1Var.getThemedColor(yle.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
