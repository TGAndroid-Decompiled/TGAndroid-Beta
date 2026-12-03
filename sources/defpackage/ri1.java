package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class ri1 extends FrameLayout implements ptb {
    public final l88 a;
    public final qi1 b;
    public final ura c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final yi1 h;

    public ri1(yi1 yi1Var, Activity activity) {
        super(activity);
        stb stbVar;
        int i;
        stb stbVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = yi1Var;
        Context context = getContext();
        stbVar = ((e) yi1Var).resourceProvider;
        l88 l88Var = new l88(context, stbVar);
        this.a = l88Var;
        l88Var.setProgressToGradient(1.0f);
        l88Var.G = true;
        addView(l88Var, sye.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) yi1Var).currentAccount;
        long j = yi1Var.a;
        stbVar2 = ((e) yi1Var).resourceProvider;
        qi1 qi1Var = new qi1(this, context2, i, j, stbVar2);
        this.b = qi1Var;
        boolean z = yi1Var.d;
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
        addView(qi1Var, sye.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (yi1Var instanceof zf5) {
            ura uraVar = new ura(getContext());
            this.c = uraVar;
            uraVar.setGravity(19);
            int i4 = wtb.A8;
            uraVar.setTextColor(yi1Var.getThemedColor(i4));
            uraVar.setTypeface(pl.o());
            uraVar.l(qf6.M0(2131752524, null), false);
            uraVar.setAlpha(0.0f);
            a();
            addView(uraVar, sye.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(wtb.g0(wtb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(qi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (yi1Var.d && yi1Var.s == -1) {
                i2 = yi1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yi1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(pl.U2(qf6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(qf6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, sye.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, sye.e(-1, -2, 80));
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
        if (!pl.Q1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        ura uraVar = this.c;
        uraVar.setTextSize(i);
        if (pl.Q1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        uraVar.setTranslationY(pl.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        ura uraVar = this.c;
        if (uraVar != null) {
            yi1 yi1Var = this.h;
            int i = -1;
            if (yi1Var.d && yi1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = yi1Var.getThemedColor(wtb.A8);
            }
            uraVar.setTextColor(themedColor);
            if (yi1Var.d && yi1Var.s == -1) {
                i = yi1Var.getThemedColor(wtb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
