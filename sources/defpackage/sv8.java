package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;
public final class sv8 extends elc {
    public final int a;
    public final kqb b;
    public final pia c;

    public sv8(pia piaVar, int i, kqb kqbVar) {
        this.c = piaVar;
        this.a = i;
        this.b = kqbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        pia piaVar = this.c;
        lv8 lv8Var = piaVar.R;
        mza mzaVar = piaVar.e;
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
        mzaVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = mzaVar.e;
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
        mzaVar.j();
        gw8 currentPage = piaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = mzaVar.f(currentPage.e.d) + 1;
            }
            piaVar.n.f(0.0f, i, i);
        }
        gl.r(lv8Var);
        gl.e3(lv8Var, 1000L);
    }

    @Override
    public final void b(View view, int i, int i2) {
        nza nzaVar;
        boolean z;
        gw8 gw8Var = (gw8) view;
        pia piaVar = this.c;
        mza mzaVar = piaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            nzaVar = piaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < mzaVar.d().size()) {
                    nzaVar = mzaVar.e(((TL_stars.TL_starGiftCollection) mzaVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                mzaVar.getClass();
            }
            nzaVar = null;
            z = true;
        }
        gw8Var.d = z;
        gw8Var.e = nzaVar;
        if (nzaVar != null) {
            nzaVar.a();
        }
        gw8Var.f(false);
        LinearLayout linearLayout = gw8Var.E;
        if (linearLayout != null) {
            if (!gw8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        gw8Var.setVisibleHeight(piaVar.U);
        gw8Var.setHasTabs(!mzaVar.d().isEmpty());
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
        kqb kqbVar = this.b;
        pia piaVar = this.c;
        gw8 gw8Var = new gw8(piaVar, i2, kqbVar);
        sz4 sz4Var = piaVar.O;
        if (sz4Var != null) {
            sz4Var.b(gw8Var.f);
        }
        return gw8Var;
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
            return sc6.M0(2131750199, null);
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
