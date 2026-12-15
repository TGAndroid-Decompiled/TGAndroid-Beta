package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class p29 extends nsc {
    public final int a;
    public final rxb b;
    public final ipa c;

    public p29(ipa ipaVar, int i, rxb rxbVar) {
        this.c = ipaVar;
        this.a = i;
        this.b = rxbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        ipa ipaVar = this.c;
        q6b q6bVar = ipaVar.e;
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
        q6bVar.l(arrayList2);
        c39 currentPage = ipaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = q6bVar.f(currentPage.e.d) + 1;
            }
            ipaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        r6b r6bVar;
        boolean z;
        c39 c39Var = (c39) view;
        ipa ipaVar = this.c;
        q6b q6bVar = ipaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            r6bVar = ipaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < q6bVar.d().size()) {
                    r6bVar = q6bVar.e(((TL_stars.TL_starGiftCollection) q6bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                q6bVar.getClass();
            }
            r6bVar = null;
            z = true;
        }
        c39Var.d = z;
        c39Var.e = r6bVar;
        if (r6bVar != null) {
            r6bVar.a();
        }
        c39Var.g(false);
        LinearLayout linearLayout = c39Var.E;
        if (linearLayout != null) {
            if (!c39Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        c39Var.setVisibleHeight(ipaVar.W);
        c39Var.setHasTabs(!q6bVar.d().isEmpty());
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
        rxb rxbVar = this.b;
        ipa ipaVar = this.c;
        c39 c39Var = new c39(ipaVar, i2, rxbVar);
        j45 j45Var = ipaVar.P;
        if (j45Var != null) {
            j45Var.b(c39Var.f);
        }
        return c39Var;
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
            return fi6.M0(2131750197, null);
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
