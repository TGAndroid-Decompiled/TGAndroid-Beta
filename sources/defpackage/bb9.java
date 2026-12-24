package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class bb9 extends r5d {
    public final int a;
    public final h8c b;
    public final dza c;

    public bb9(dza dzaVar, int i, h8c h8cVar) {
        this.c = dzaVar;
        this.a = i;
        this.b = h8cVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        dza dzaVar = this.c;
        ogb ogbVar = dzaVar.e;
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
        ogbVar.l(arrayList2);
        ob9 currentPage = dzaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = ogbVar.f(currentPage.e.d) + 1;
            }
            dzaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        pgb pgbVar;
        boolean z;
        ob9 ob9Var = (ob9) view;
        dza dzaVar = this.c;
        ogb ogbVar = dzaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            pgbVar = dzaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < ogbVar.d().size()) {
                    pgbVar = ogbVar.e(((TL_stars.TL_starGiftCollection) ogbVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                ogbVar.getClass();
            }
            pgbVar = null;
            z = true;
        }
        ob9Var.d = z;
        ob9Var.e = pgbVar;
        if (pgbVar != null) {
            pgbVar.a();
        }
        ob9Var.g(false);
        LinearLayout linearLayout = ob9Var.H;
        if (linearLayout != null) {
            if (!ob9Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        ob9Var.setVisibleHeight(dzaVar.c0);
        ob9Var.setHasTabs(!ogbVar.d().isEmpty());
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
        h8c h8cVar = this.b;
        dza dzaVar = this.c;
        ob9 ob9Var = new ob9(dzaVar, i2, h8cVar);
        ka5 ka5Var = dzaVar.S;
        if (ka5Var != null) {
            ka5Var.b(ob9Var.f);
        }
        return ob9Var;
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
            return xo6.M0(2131750127, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(cn.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new co(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
