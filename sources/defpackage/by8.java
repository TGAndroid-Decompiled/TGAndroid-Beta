package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class by8 extends mnc {
    public final int a;
    public final vsb b;
    public final yka c;

    public by8(yka ykaVar, int i, vsb vsbVar) {
        this.c = ykaVar;
        this.a = i;
        this.b = vsbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yka ykaVar = this.c;
        ux8 ux8Var = ykaVar.R;
        u1b u1bVar = ykaVar.e;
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
        u1bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = u1bVar.e;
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
        u1bVar.j();
        py8 currentPage = ykaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = u1bVar.f(currentPage.e.d) + 1;
            }
            ykaVar.n.f(0.0f, i, i);
        }
        gl.r(ux8Var);
        gl.e3(ux8Var, 1000L);
    }

    @Override
    public final void b(View view, int i, int i2) {
        w1b w1bVar;
        boolean z;
        py8 py8Var = (py8) view;
        yka ykaVar = this.c;
        u1b u1bVar = ykaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            w1bVar = ykaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < u1bVar.d().size()) {
                    w1bVar = u1bVar.e(((TL_stars.TL_starGiftCollection) u1bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                u1bVar.getClass();
            }
            w1bVar = null;
            z = true;
        }
        py8Var.d = z;
        py8Var.e = w1bVar;
        if (w1bVar != null) {
            w1bVar.a();
        }
        py8Var.f(false);
        LinearLayout linearLayout = py8Var.E;
        if (linearLayout != null) {
            if (!py8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        py8Var.setVisibleHeight(ykaVar.U);
        py8Var.setHasTabs(!u1bVar.d().isEmpty());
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
        vsb vsbVar = this.b;
        yka ykaVar = this.c;
        py8 py8Var = new py8(ykaVar, i2, vsbVar);
        j15 j15Var = ykaVar.O;
        if (j15Var != null) {
            j15Var.b(py8Var.f);
        }
        return py8Var;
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
            return ue6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(gl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new gm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
