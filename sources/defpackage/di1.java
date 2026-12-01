package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class di1 extends FrameLayout implements vsb {
    public final u78 a;
    public final ci1 b;
    public final dra c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final ki1 h;

    public di1(ki1 ki1Var, Activity activity) {
        super(activity);
        ysb ysbVar;
        int i;
        ysb ysbVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = ki1Var;
        Context context = getContext();
        ysbVar = ((e) ki1Var).resourceProvider;
        u78 u78Var = new u78(context, ysbVar);
        this.a = u78Var;
        u78Var.setProgressToGradient(1.0f);
        u78Var.G = true;
        addView(u78Var, uxe.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) ki1Var).currentAccount;
        long j = ki1Var.a;
        ysbVar2 = ((e) ki1Var).resourceProvider;
        ci1 ci1Var = new ci1(this, context2, i, j, ysbVar2);
        this.b = ci1Var;
        boolean z = ki1Var.d;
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
        addView(ci1Var, uxe.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (ki1Var instanceof ef5) {
            dra draVar = new dra(getContext());
            this.c = draVar;
            draVar.setGravity(19);
            int i4 = ctb.A8;
            draVar.setTextColor(ki1Var.getThemedColor(i4));
            draVar.setTypeface(gl.o());
            draVar.l(ve6.M0(2131752524, null), false);
            draVar.setAlpha(0.0f);
            a();
            addView(draVar, uxe.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(ctb.g0(ctb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(ci1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (ki1Var.d && ki1Var.s == -1) {
                i2 = ki1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ki1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(gl.T2(ve6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ve6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, uxe.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, uxe.e(-1, -2, 80));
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
        dra draVar = this.c;
        draVar.setTextSize(i);
        if (gl.P1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        draVar.setTranslationY(gl.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.A8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        dra draVar = this.c;
        if (draVar != null) {
            ki1 ki1Var = this.h;
            int i = -1;
            if (ki1Var.d && ki1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = ki1Var.getThemedColor(ctb.A8);
            }
            draVar.setTextColor(themedColor);
            if (ki1Var.d && ki1Var.s == -1) {
                i = ki1Var.getThemedColor(ctb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
