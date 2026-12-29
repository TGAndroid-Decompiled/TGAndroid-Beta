package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
public final class odf {
    public String a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h = new y73();
    public Serializable i = new ArrayList();
    public Serializable j = new ArrayList();
    public Object k = new axe(this, (byte) 20);

    public odf(ContextThemeWrapper contextThemeWrapper, lt8 lt8Var, fk8 fk8Var) {
        this.f = contextThemeWrapper;
        this.g = fk8Var;
        z06 z06Var = new z06(this, contextThemeWrapper);
        this.b = z06Var;
        z06Var.setFitItems(true);
        a8 c = r7.c(false, false, z06Var, 2131232072, fj6.M0(2131753710, null), false, null);
        c.setOnClickListener(new z80(lt8Var, (byte) 4));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        FrameLayout frameLayout = new FrameLayout(contextThemeWrapper);
        frameLayout.setMinimumWidth(nm.M(196.0f));
        frameLayout.setBackgroundColor(-15198184);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, nm.M(8.0f));
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        z06Var.a(frameLayout, layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        z06Var.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(contextThemeWrapper);
        this.d = linearLayout2;
        linearLayout2.setOrientation(1);
        cm3 cm3Var = new cm3(contextThemeWrapper, (byte) 7);
        this.e = cm3Var;
        cm3Var.setVerticalScrollBarEnabled(false);
        cm3Var.setNestedScrollingEnabled(true);
        cm3Var.addView(linearLayout2);
    }

    public static SpannableStringBuilder b(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("s ");
        to2 to2Var = new to2(2131232243, 0);
        to2Var.w = 90.0f;
        to2Var.r = 0.0f;
        to2Var.s = nm.M(1.0f);
        to2Var.K = 0.85f;
        spannableString.setSpan(to2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append(nm.j0(j, false, false));
        return spannableStringBuilder;
    }

    public final a8 a(LinearLayout linearLayout, String str) {
        a8 a8Var = new a8(2, (y73) this.h, (ContextThemeWrapper) this.f, false, false);
        a8Var.k(str, 0, null);
        a8Var.setMinimumWidth(nm.M(196.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, nm.M(48.0f));
        if (fj6.a0) {
            layoutParams.gravity = 5;
        }
        linearLayout.addView(a8Var, layoutParams);
        return a8Var;
    }

    public final void c() {
        ArrayList arrayList = (ArrayList) this.i;
        if (this.a != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                a8 a8Var = (a8) arrayList.get(i);
                String[] o = qi6.o(this.a, (String) ((ArrayList) this.j).get(i));
                CharSequence charSequence = null;
                if (qi6.d(o)) {
                    long[] p = qi6.p(o);
                    long j = p[1];
                    if (j > 0) {
                        charSequence = fj6.a0(null, null, 2131744126, nm.j0(Math.min(p[0], j), false, false), nm.j0(p[1], false, false));
                    }
                } else if (!qi6.b(o)) {
                    long m = qi6.m(o);
                    if (m > 0) {
                        charSequence = b(m);
                    }
                }
                a8Var.setSubtext(charSequence);
                TextView textView = a8Var.b;
                if (textView != null) {
                    textView.setPadding(0, 0, 0, 0);
                    a8Var.setSubtextColor(-1711276033);
                }
            }
        }
    }
}
