package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class v29 extends zsc {
    public final int a;
    public final cyb b;
    public final opa c;

    public v29(opa opaVar, int i, cyb cybVar) {
        this.c = opaVar;
        this.a = i;
        this.b = cybVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        opa opaVar = this.c;
        w6b w6bVar = opaVar.e;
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
        w6bVar.l(arrayList2);
        i39 currentPage = opaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = w6bVar.f(currentPage.e.d) + 1;
            }
            opaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        x6b x6bVar;
        boolean z;
        i39 i39Var = (i39) view;
        opa opaVar = this.c;
        w6b w6bVar = opaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            x6bVar = opaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < w6bVar.d().size()) {
                    x6bVar = w6bVar.e(((TL_stars.TL_starGiftCollection) w6bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                w6bVar.getClass();
            }
            x6bVar = null;
            z = true;
        }
        i39Var.d = z;
        i39Var.e = x6bVar;
        if (x6bVar != null) {
            x6bVar.a();
        }
        i39Var.g(false);
        LinearLayout linearLayout = i39Var.E;
        if (linearLayout != null) {
            if (!i39Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        i39Var.setVisibleHeight(opaVar.W);
        i39Var.setHasTabs(!w6bVar.d().isEmpty());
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
        cyb cybVar = this.b;
        opa opaVar = this.c;
        i39 i39Var = new i39(opaVar, i2, cybVar);
        o45 o45Var = opaVar.P;
        if (o45Var != null) {
            o45Var.b(i39Var.f);
        }
        return i39Var;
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
            return ki6.M0(2131750197, null);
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
