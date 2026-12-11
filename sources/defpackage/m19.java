package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class m19 extends uqc {
    public final int a;
    public final ewb b;
    public final aoa c;

    public m19(aoa aoaVar, int i, ewb ewbVar) {
        this.c = aoaVar;
        this.a = i;
        this.b = ewbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        aoa aoaVar = this.c;
        e5b e5bVar = aoaVar.e;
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
        z19 currentPage = aoaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = e5bVar.f(currentPage.e.d) + 1;
            }
            aoaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        f5b f5bVar;
        boolean z;
        z19 z19Var = (z19) view;
        aoa aoaVar = this.c;
        e5b e5bVar = aoaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            f5bVar = aoaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < e5bVar.d().size()) {
                    f5bVar = e5bVar.e(((TL_stars.TL_starGiftCollection) e5bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                e5bVar.getClass();
            }
            f5bVar = null;
            z = true;
        }
        z19Var.d = z;
        z19Var.e = f5bVar;
        if (f5bVar != null) {
            f5bVar.a();
        }
        z19Var.g(false);
        LinearLayout linearLayout = z19Var.E;
        if (linearLayout != null) {
            if (!z19Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        z19Var.setVisibleHeight(aoaVar.W);
        z19Var.setHasTabs(!e5bVar.d().isEmpty());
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
        ewb ewbVar = this.b;
        aoa aoaVar = this.c;
        z19 z19Var = new z19(aoaVar, i2, ewbVar);
        y35 y35Var = aoaVar.P;
        if (y35Var != null) {
            y35Var.b(z19Var.f);
        }
        return z19Var;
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
            return jh6.M0(2131750201, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(am.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new an(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
