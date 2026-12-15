package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class bj1 extends FrameLayout implements zxb {
    public final ec8 a;
    public final aj1 b;
    public final yva c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final ij1 h;

    public bj1(ij1 ij1Var, Activity activity) {
        super(activity);
        cyb cybVar;
        int i;
        cyb cybVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = ij1Var;
        Context context = getContext();
        cybVar = ((e) ij1Var).resourceProvider;
        ec8 ec8Var = new ec8(context, cybVar);
        this.a = ec8Var;
        ec8Var.setProgressToGradient(1.0f);
        ec8Var.G = true;
        addView(ec8Var, l3f.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) ij1Var).currentAccount;
        long j = ij1Var.a;
        cybVar2 = ((e) ij1Var).resourceProvider;
        aj1 aj1Var = new aj1(this, context2, i, j, cybVar2);
        this.b = aj1Var;
        boolean z = ij1Var.d;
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
        addView(aj1Var, l3f.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (ij1Var instanceof qi5) {
            yva yvaVar = new yva(getContext());
            this.c = yvaVar;
            yvaVar.setGravity(19);
            int i4 = gyb.u8;
            yvaVar.setTextColor(ij1Var.getThemedColor(i4));
            yvaVar.setTypeface(bm.o());
            yvaVar.l(ki6.M0(2131752526, null), false);
            yvaVar.setAlpha(0.0f);
            a();
            addView(yvaVar, l3f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(gyb.d0(gyb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(aj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (ij1Var.d && ij1Var.s == -1) {
                i2 = ij1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ij1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(bm.V2(ki6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ki6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, l3f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, l3f.e(-1, -2, 80));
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
        if (!bm.R1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        yva yvaVar = this.c;
        yvaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        yvaVar.setTranslationY(bm.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        yva yvaVar = this.c;
        if (yvaVar != null) {
            ij1 ij1Var = this.h;
            int i = -1;
            if (ij1Var.d && ij1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = ij1Var.getThemedColor(gyb.u8);
            }
            yvaVar.setTextColor(themedColor);
            if (ij1Var.d && ij1Var.s == -1) {
                i = ij1Var.getThemedColor(gyb.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
