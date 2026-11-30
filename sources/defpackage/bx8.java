package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class bx8 extends mmc {
    public final int a;
    public final trb b;
    public final wja c;

    public bx8(wja wjaVar, int i, trb trbVar) {
        this.c = wjaVar;
        this.a = i;
        this.b = trbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        wja wjaVar = this.c;
        uw8 uw8Var = wjaVar.R;
        t0b t0bVar = wjaVar.e;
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
        t0bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = t0bVar.e;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
            hashMap.put(Integer.valueOf(tL_starGiftCollection.collection_id), tL_starGiftCollection);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) hashMap.get(num2);
            if (tL_starGiftCollection2 != null) {
                arrayList4.add(tL_starGiftCollection2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        t0bVar.j();
        px8 currentPage = wjaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = t0bVar.f(currentPage.e.d) + 1;
            }
            wjaVar.n.f(0.0f, i, i);
        }
        hl.r(uw8Var);
        hl.e3(uw8Var, 1000L);
    }

    @Override
    public final void b(View view, int i, int i2) {
        v0b v0bVar;
        boolean z;
        px8 px8Var = (px8) view;
        wja wjaVar = this.c;
        t0b t0bVar = wjaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            v0bVar = wjaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < t0bVar.d().size()) {
                    v0bVar = t0bVar.e(((TL_stars.TL_starGiftCollection) t0bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                t0bVar.getClass();
            }
            v0bVar = null;
            z = true;
        }
        px8Var.d = z;
        px8Var.e = v0bVar;
        if (v0bVar != null) {
            v0bVar.a();
        }
        px8Var.f(false);
        LinearLayout linearLayout = px8Var.E;
        if (linearLayout != null) {
            if (!px8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        px8Var.setVisibleHeight(wjaVar.U);
        px8Var.setHasTabs(!t0bVar.d().isEmpty());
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
        trb trbVar = this.b;
        wja wjaVar = this.c;
        px8 px8Var = new px8(wjaVar, i2, trbVar);
        n05 n05Var = wjaVar.O;
        if (n05Var != null) {
            n05Var.b(px8Var.f);
        }
        return px8Var;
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
            return xd6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(hl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new hm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
