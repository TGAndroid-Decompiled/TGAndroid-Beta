package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
public final class o59 extends ijf {
    public boolean a;
    public final gqa b;

    public o59(gqa gqaVar) {
        this.b = gqaVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        gqa gqaVar = this.b;
        pjf pjfVar = gqaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(pjfVar.getCurrentPosition());
        gqaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            pjfVar.g(0.0f, i2, i2);
        }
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
        return ((qfb) this.b.c.h.get(i - 1)).a;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return fj6.M0(2131744206, null);
        }
        if (this.a && i == e() - 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
            spannableStringBuilder.append((CharSequence) fj6.M0(2131744227, null));
            to2 to2Var = new to2(2131232591, 0);
            to2Var.K = 0.8f;
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            return spannableStringBuilder;
        }
        return ((qfb) this.b.c.h.get(i - 1)).b;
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
}
