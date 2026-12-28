package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class e29 extends lff {
    public final int a;
    public final wie b;
    public final loa c;

    public e29(loa loaVar, int i, wie wieVar) {
        this.c = loaVar;
        this.a = i;
        this.b = wieVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        loa loaVar = this.c;
        e5b e5bVar = loaVar.e;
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
        e5bVar.l(arrayList2);
        q29 currentPage = loaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = e5bVar.f(currentPage.e.d) + 1;
            }
            loaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        f5b f5bVar;
        boolean z;
        q29 q29Var = (q29) view;
        loa loaVar = this.c;
        e5b e5bVar = loaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            f5bVar = loaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < e5bVar.d().size()) {
                    f5bVar = e5bVar.e(((iqc) e5bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                e5bVar.getClass();
            }
            f5bVar = null;
            z = true;
        }
        q29Var.d = z;
        q29Var.e = f5bVar;
        if (f5bVar != null) {
            f5bVar.a();
        }
        q29Var.g(false);
        LinearLayout linearLayout = q29Var.H;
        if (linearLayout != null) {
            if (!q29Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        q29Var.setVisibleHeight(loaVar.c0);
        q29Var.setHasTabs(!e5bVar.d().isEmpty());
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
        wie wieVar = this.b;
        loa loaVar = this.c;
        q29 q29Var = new q29(loaVar, i2, wieVar);
        c65 c65Var = loaVar.S;
        if (c65Var != null) {
            c65Var.b(q29Var.f);
        }
        return q29Var;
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
        return ((iqc) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return ki6.M0(2131750126, null);
        }
        iqc iqcVar = (iqc) this.c.e.d().get(i - 1);
        if (iqcVar == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(iqcVar.title);
        if (iqcVar.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(nm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new nn(iqcVar.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
