package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class qy8 extends mrf {
    public final int a;
    public final wue b;
    public final sja c;

    public qy8(sja sjaVar, int i, wue wueVar) {
        this.c = sjaVar;
        this.a = i;
        this.b = wueVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        sja sjaVar = this.c;
        b0b b0bVar = sjaVar.e;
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
        b0bVar.l(arrayList2);
        cz8 currentPage = sjaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = b0bVar.f(currentPage.e.d) + 1;
            }
            sjaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        c0b c0bVar;
        boolean z;
        cz8 cz8Var = (cz8) view;
        sja sjaVar = this.c;
        b0b b0bVar = sjaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            c0bVar = sjaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < b0bVar.d().size()) {
                    c0bVar = b0bVar.e(((kxc) b0bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                b0bVar.getClass();
            }
            c0bVar = null;
            z = true;
        }
        cz8Var.d = z;
        cz8Var.e = c0bVar;
        if (c0bVar != null) {
            c0bVar.a();
        }
        cz8Var.g(false);
        LinearLayout linearLayout = cz8Var.H;
        if (linearLayout != null) {
            if (!cz8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        cz8Var.setVisibleHeight(sjaVar.c0);
        cz8Var.setHasTabs(!b0bVar.d().isEmpty());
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
        wue wueVar = this.b;
        sja sjaVar = this.c;
        cz8 cz8Var = new cz8(sjaVar, i2, wueVar);
        j35 j35Var = sjaVar.S;
        if (j35Var != null) {
            j35Var.b(cz8Var.f);
        }
        return cz8Var;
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
        return ((kxc) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return rf6.M0(2131750126, null);
        }
        kxc kxcVar = (kxc) this.c.e.d().get(i - 1);
        if (kxcVar == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kxcVar.title);
        if (kxcVar.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new pn(kxcVar.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
