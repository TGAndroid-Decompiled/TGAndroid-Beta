package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
public final class o09 extends noc {
    public boolean a;
    public final tla b;

    public o09(tla tlaVar) {
        this.b = tlaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        tla tlaVar = this.b;
        qj8 qj8Var = tlaVar.w;
        uoc uocVar = tlaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(uocVar.getCurrentPosition());
        lbb lbbVar = tlaVar.c;
        lbbVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = lbbVar.h;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            qbb qbbVar = (qbb) obj2;
            hashMap.put(Integer.valueOf(qbbVar.a), qbbVar);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        while (i < size3) {
            Object obj3 = arrayList2.get(i);
            i++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            qbb qbbVar2 = (qbb) hashMap.get(num2);
            if (qbbVar2 != null) {
                arrayList4.add(qbbVar2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        if (f >= 0) {
            int i4 = i(f);
            uocVar.f(0.0f, i4, i4);
        }
        ol.r(qj8Var);
        ol.e3(qj8Var, 1000L);
    }

    @Override
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        if (this.a && i == e() - 1) {
            return false;
        }
        return true;
    }

    @Override
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((qbb) this.b.c.h.get(i - 1)).a;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return of6.M0(2131744429, null);
        }
        if (this.a && i == e() - 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) of6.M0(2131744450, null));
            mo2 mo2Var = new mo2(2131232580, 0);
            mo2Var.H = 0.8f;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            return spannableStringBuilder;
        }
        return ((qbb) this.b.c.h.get(i - 1)).b;
    }

    @Override
    public final int h(int i) {
        if (this.a && i == e() - 1) {
            return -1;
        }
        return i;
    }

    public final int i(int i) {
        if (i == 0) {
            return 0;
        }
        int c = this.b.c.c(i);
        if (c == -1) {
            return -1;
        }
        return c + 1;
    }

    @Override
    public final void b(View view, int i, int i2) {
    }
}
