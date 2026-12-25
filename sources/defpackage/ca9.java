package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class ca9 extends g4d {
    public final int a;
    public final z6c b;
    public final dya c;

    public ca9(dya dyaVar, int i, z6c z6cVar) {
        this.c = dyaVar;
        this.a = i;
        this.b = z6cVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        dya dyaVar = this.c;
        pfb pfbVar = dyaVar.e;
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
        pfbVar.l(arrayList2);
        pa9 currentPage = dyaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = pfbVar.f(currentPage.e.d) + 1;
            }
            dyaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        qfb qfbVar;
        boolean z;
        pa9 pa9Var = (pa9) view;
        dya dyaVar = this.c;
        pfb pfbVar = dyaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            qfbVar = dyaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < pfbVar.d().size()) {
                    qfbVar = pfbVar.e(((TL_stars.TL_starGiftCollection) pfbVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                pfbVar.getClass();
            }
            qfbVar = null;
            z = true;
        }
        pa9Var.d = z;
        pa9Var.e = qfbVar;
        if (qfbVar != null) {
            qfbVar.a();
        }
        pa9Var.g(false);
        LinearLayout linearLayout = pa9Var.H;
        if (linearLayout != null) {
            if (!pa9Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        pa9Var.setVisibleHeight(dyaVar.c0);
        pa9Var.setHasTabs(!pfbVar.d().isEmpty());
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
        z6c z6cVar = this.b;
        dya dyaVar = this.c;
        pa9 pa9Var = new pa9(dyaVar, i2, z6cVar);
        ia5 ia5Var = dyaVar.S;
        if (ia5Var != null) {
            ia5Var.b(pa9Var.f);
        }
        return pa9Var;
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
            return uo6.M0(2131750126, null);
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
