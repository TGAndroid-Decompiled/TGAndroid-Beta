package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class e09 extends dqc {
    public final int a;
    public final hvb b;
    public final ana c;

    public e09(ana anaVar, int i, hvb hvbVar) {
        this.c = anaVar;
        this.a = i;
        this.b = hvbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        ana anaVar = this.c;
        e4b e4bVar = anaVar.e;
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
        e4bVar.l(arrayList2);
        s09 currentPage = anaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = e4bVar.f(currentPage.e.d) + 1;
            }
            anaVar.n.f(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        f4b f4bVar;
        boolean z;
        s09 s09Var = (s09) view;
        ana anaVar = this.c;
        e4b e4bVar = anaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            f4bVar = anaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < e4bVar.d().size()) {
                    f4bVar = e4bVar.e(((TL_stars.TL_starGiftCollection) e4bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                e4bVar.getClass();
            }
            f4bVar = null;
            z = true;
        }
        s09Var.d = z;
        s09Var.e = f4bVar;
        if (f4bVar != null) {
            f4bVar.a();
        }
        s09Var.g(false);
        LinearLayout linearLayout = s09Var.E;
        if (linearLayout != null) {
            if (!s09Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        s09Var.setVisibleHeight(anaVar.V);
        s09Var.setHasTabs(!e4bVar.d().isEmpty());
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
        hvb hvbVar = this.b;
        ana anaVar = this.c;
        s09 s09Var = new s09(anaVar, i2, hvbVar);
        n25 n25Var = anaVar.O;
        if (n25Var != null) {
            n25Var.b(s09Var.f);
        }
        return s09Var;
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
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return ag6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new pm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
