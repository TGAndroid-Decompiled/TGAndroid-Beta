package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class s29 extends vsc {
    public final int a;
    public final yxb b;
    public final lpa c;

    public s29(lpa lpaVar, int i, yxb yxbVar) {
        this.c = lpaVar;
        this.a = i;
        this.b = yxbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        lpa lpaVar = this.c;
        t6b t6bVar = lpaVar.e;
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
        t6bVar.l(arrayList2);
        f39 currentPage = lpaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = t6bVar.f(currentPage.e.d) + 1;
            }
            lpaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        u6b u6bVar;
        boolean z;
        f39 f39Var = (f39) view;
        lpa lpaVar = this.c;
        t6b t6bVar = lpaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            u6bVar = lpaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < t6bVar.d().size()) {
                    u6bVar = t6bVar.e(((TL_stars.TL_starGiftCollection) t6bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                t6bVar.getClass();
            }
            u6bVar = null;
            z = true;
        }
        f39Var.d = z;
        f39Var.e = u6bVar;
        if (u6bVar != null) {
            u6bVar.a();
        }
        f39Var.g(false);
        LinearLayout linearLayout = f39Var.E;
        if (linearLayout != null) {
            if (!f39Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        f39Var.setVisibleHeight(lpaVar.W);
        f39Var.setHasTabs(!t6bVar.d().isEmpty());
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
        yxb yxbVar = this.b;
        lpa lpaVar = this.c;
        f39 f39Var = new f39(lpaVar, i2, yxbVar);
        l45 l45Var = lpaVar.P;
        if (l45Var != null) {
            l45Var.b(f39Var.f);
        }
        return f39Var;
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
            return hi6.M0(2131750197, null);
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
