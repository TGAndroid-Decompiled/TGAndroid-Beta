package defpackage;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class vj1 extends FrameLayout implements c6c {
    public final vi8 a;
    public final uj1 b;
    public final t3b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final ck1 h;

    public vj1(ck1 ck1Var, Activity activity) {
        super(activity);
        f6c f6cVar;
        int i;
        f6c f6cVar2;
        float f;
        float f2;
        int i2;
        int i3;
        this.h = ck1Var;
        Context context = getContext();
        f6cVar = ((e) ck1Var).resourceProvider;
        vi8 vi8Var = new vi8(context, f6cVar);
        this.a = vi8Var;
        vi8Var.setProgressToGradient(1.0f);
        vi8Var.J = true;
        addView(vi8Var, zdf.e(-1, -1, 119));
        Context context2 = getContext();
        i = ((e) ck1Var).currentAccount;
        long j = ck1Var.a;
        f6cVar2 = ((e) ck1Var).resourceProvider;
        uj1 uj1Var = new uj1(this, context2, i, j, f6cVar2);
        this.b = uj1Var;
        boolean z = ck1Var.d;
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
        addView(uj1Var, zdf.d(-1, f3, 80, 0.0f, 0.0f, 0.0f, f2));
        if (ck1Var instanceof jn5) {
            t3b t3bVar = new t3b(getContext());
            this.c = t3bVar;
            t3bVar.setGravity(19);
            int i4 = j6c.u8;
            t3bVar.setTextColor(ck1Var.getThemedColor(i4));
            t3bVar.setTypeface(cm.o());
            t3bVar.l(on6.M0(2131752526, null), false);
            t3bVar.setAlpha(0.0f);
            a();
            addView(t3bVar, zdf.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(j6c.d0(j6c.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(uj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            if (ck1Var.d && ck1Var.s == -1) {
                i2 = ck1Var.getThemedColor(i4);
            } else {
                i2 = -1;
            }
            textView2.setTextColor(i2);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ck1Var.c;
            if (tL_premium_boostsStatus != null) {
                i3 = tL_premium_boostsStatus.boosts;
            } else {
                i3 = 0;
            }
            textView.setText(cm.V2(on6.G(i3, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(on6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, zdf.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, zdf.e(-1, -2, 80));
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
        if (!cm.R1() && z) {
            i = 18;
        } else {
            i = 20;
        }
        t3b t3bVar = this.c;
        t3bVar.setTextSize(i);
        if (cm.R1()) {
            f = -2.0f;
        } else {
            if (z) {
                i2 = 4;
            }
            f = i2;
        }
        t3bVar.setTranslationY(cm.M(f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.u8));
    }

    @Override
    public final void updateColors() {
        int themedColor;
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            ck1 ck1Var = this.h;
            int i = -1;
            if (ck1Var.d && ck1Var.s != -1) {
                themedColor = -1;
            } else {
                themedColor = ck1Var.getThemedColor(j6c.u8);
            }
            t3bVar.setTextColor(themedColor);
            if (ck1Var.d && ck1Var.s == -1) {
                i = ck1Var.getThemedColor(j6c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
