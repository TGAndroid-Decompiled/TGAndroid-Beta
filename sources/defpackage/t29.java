package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class t29 extends xsc {
    public final int a;
    public final ayb b;
    public final mpa c;

    public t29(mpa mpaVar, int i, ayb aybVar) {
        this.c = mpaVar;
        this.a = i;
        this.b = aybVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        mpa mpaVar = this.c;
        u6b u6bVar = mpaVar.e;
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
        u6bVar.l(arrayList2);
        g39 currentPage = mpaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = u6bVar.f(currentPage.e.d) + 1;
            }
            mpaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        v6b v6bVar;
        boolean z;
        g39 g39Var = (g39) view;
        mpa mpaVar = this.c;
        u6b u6bVar = mpaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            v6bVar = mpaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < u6bVar.d().size()) {
                    v6bVar = u6bVar.e(((TL_stars.TL_starGiftCollection) u6bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                u6bVar.getClass();
            }
            v6bVar = null;
            z = true;
        }
        g39Var.d = z;
        g39Var.e = v6bVar;
        if (v6bVar != null) {
            v6bVar.a();
        }
        g39Var.g(false);
        LinearLayout linearLayout = g39Var.E;
        if (linearLayout != null) {
            if (!g39Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        g39Var.setVisibleHeight(mpaVar.W);
        g39Var.setHasTabs(!u6bVar.d().isEmpty());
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
        ayb aybVar = this.b;
        mpa mpaVar = this.c;
        g39 g39Var = new g39(mpaVar, i2, aybVar);
        m45 m45Var = mpaVar.P;
        if (m45Var != null) {
            m45Var.b(g39Var.f);
        }
        return g39Var;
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
            return ii6.M0(2131750197, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new bn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
