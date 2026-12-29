package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class v39 extends ijf {
    public final int a;
    public final ule b;
    public final eqa c;

    public v39(eqa eqaVar, int i, ule uleVar) {
        this.c = eqaVar;
        this.a = i;
        this.b = uleVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        eqa eqaVar = this.c;
        x6b x6bVar = eqaVar.e;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2) {
                arrayList2.add(num);
            }
        }
        x6bVar.l(arrayList2);
        i49 currentPage = eqaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = x6bVar.f(currentPage.e.d) + 1;
            }
            eqaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        y6b y6bVar;
        boolean z;
        i49 i49Var = (i49) view;
        eqa eqaVar = this.c;
        x6b x6bVar = eqaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            y6bVar = eqaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < x6bVar.d().size()) {
                    y6bVar = x6bVar.e(((atc) x6bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                x6bVar.getClass();
            }
            y6bVar = null;
            z = true;
        }
        i49Var.d = z;
        i49Var.e = y6bVar;
        if (y6bVar != null) {
            y6bVar.a();
        }
        i49Var.g(false);
        LinearLayout linearLayout = i49Var.H;
        if (linearLayout != null) {
            if (!i49Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        i49Var.setVisibleHeight(eqaVar.c0);
        i49Var.setHasTabs(!x6bVar.d().isEmpty());
    }

    @Override
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        ule uleVar = this.b;
        eqa eqaVar = this.c;
        i49 i49Var = new i49(eqaVar, i2, uleVar);
        d65 d65Var = eqaVar.S;
        if (d65Var != null) {
            d65Var.b(i49Var.f);
        }
        return i49Var;
    }

    @Override
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((atc) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return fj6.M0(2131750126, null);
        }
        atc atcVar = (atc) this.c.e.d().get(i - 1);
        if (atcVar == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(atcVar.title);
        if (atcVar.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new nn(atcVar.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override
    public final int h(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }
}
