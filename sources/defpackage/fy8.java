package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class fy8 extends tnc {
    public final int a;
    public final atb b;
    public final cla c;

    public fy8(cla claVar, int i, atb atbVar) {
        this.c = claVar;
        this.a = i;
        this.b = atbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        cla claVar = this.c;
        yx8 yx8Var = claVar.R;
        z1b z1bVar = claVar.e;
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
        z1bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = z1bVar.e;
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
        z1bVar.j();
        ty8 currentPage = claVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = z1bVar.f(currentPage.e.d) + 1;
            }
            claVar.n.f(0.0f, i, i);
        }
        gl.r(yx8Var);
        gl.e3(yx8Var, 1000L);
    }

    @Override
    public final void b(View view, int i, int i2) {
        a2b a2bVar;
        boolean z;
        ty8 ty8Var = (ty8) view;
        cla claVar = this.c;
        z1b z1bVar = claVar.e;
        int i3 = 0;
        if (i2 == 0) {
            a2bVar = claVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < z1bVar.d().size()) {
                    a2bVar = z1bVar.e(((TL_stars.TL_starGiftCollection) z1bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                z1bVar.getClass();
            }
            a2bVar = null;
            z = true;
        }
        ty8Var.d = z;
        ty8Var.e = a2bVar;
        if (a2bVar != null) {
            a2bVar.a();
        }
        ty8Var.f(false);
        LinearLayout linearLayout = ty8Var.E;
        if (linearLayout != null) {
            if (!ty8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        ty8Var.setVisibleHeight(claVar.U);
        ty8Var.setHasTabs(!z1bVar.d().isEmpty());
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
        atb atbVar = this.b;
        cla claVar = this.c;
        ty8 ty8Var = new ty8(claVar, i2, atbVar);
        j15 j15Var = claVar.O;
        if (j15Var != null) {
            j15Var.b(ty8Var.f);
        }
        return ty8Var;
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
