package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
public final class rlf {
    public String a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h = new j63();
    public Serializable i = new ArrayList();
    public Serializable j = new ArrayList();
    public Object k = new u8f(this, (byte) 17);

    public rlf(ContextThemeWrapper contextThemeWrapper, no8 no8Var, kf8 kf8Var) {
        this.f = contextThemeWrapper;
        this.g = kf8Var;
        ox5 ox5Var = new ox5(this, contextThemeWrapper);
        this.b = ox5Var;
        ox5Var.setFitItems(true);
        c8 c = t7.c(false, false, ox5Var, 2131232072, rf6.M0(2131753710, null), false, null);
        c.setOnClickListener(new u80(no8Var, (byte) 4));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        FrameLayout frameLayout = new FrameLayout(contextThemeWrapper);
        frameLayout.setMinimumWidth(pm.M(196.0f));
        frameLayout.setBackgroundColor(-15198184);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(8.0f));
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        ox5Var.a(frameLayout, layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        ox5Var.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(contextThemeWrapper);
        this.d = linearLayout2;
        linearLayout2.setOrientation(1);
        mk3 mk3Var = new mk3(contextThemeWrapper, (byte) 7);
        this.e = mk3Var;
        mk3Var.setVerticalScrollBarEnabled(false);
        mk3Var.setNestedScrollingEnabled(true);
        mk3Var.addView(linearLayout2);
    }

    public static SpannableStringBuilder b(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString("s ");
        fn2 fn2Var = new fn2(2131232243, 0);
        fn2Var.w = 90.0f;
        fn2Var.r = 0.0f;
        fn2Var.s = pm.M(1.0f);
        fn2Var.K = 0.85f;
        spannableString.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilder.append(pm.j0(j, false, false));
        return spannableStringBuilder;
    }

    public final c8 a(LinearLayout linearLayout, String str) {
        c8 c8Var = new c8(2, (j63) this.h, (ContextThemeWrapper) this.f, false, false);
        c8Var.k(str, 0, null);
        c8Var.setMinimumWidth(pm.M(196.0f));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, pm.M(48.0f));
        if (rf6.a0) {
            layoutParams.gravity = 5;
        }
        linearLayout.addView(c8Var, layoutParams);
        return c8Var;
    }

    public final void c() {
        ArrayList arrayList = (ArrayList) this.i;
        if (this.a != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                c8 c8Var = (c8) arrayList.get(i);
                String[] o = cf6.o(this.a, (String) ((ArrayList) this.j).get(i));
                CharSequence charSequence = null;
                if (cf6.d(o)) {
                    long[] p = cf6.p(o);
                    long j = p[1];
                    if (j > 0) {
                        charSequence = rf6.a0(null, null, 2131744124, pm.j0(Math.min(p[0], j), false, false), pm.j0(p[1], false, false));
                    }
                } else if (!cf6.b(o)) {
                    long m = cf6.m(o);
                    if (m > 0) {
                        charSequence = b(m);
                    }
                }
                c8Var.setSubtext(charSequence);
                TextView textView = c8Var.b;
                if (textView != null) {
                    textView.setPadding(0, 0, 0, 0);
                    c8Var.setSubtextColor(-1711276033);
                }
            }
        }
    }
}
