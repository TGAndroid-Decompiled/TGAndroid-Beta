package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
public final class bh5 extends qb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public b85 f;
    public String h;
    public int n;
    public final ch5 r;

    public bh5(ch5 ch5Var, Context context) {
        this.r = ch5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (d(rc9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ch5 ch5Var = this.r;
        if (ch5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            rb9 rb9Var = ch5Var.d;
            if (!isEmpty) {
                bwe.h(ave.X5, ch5Var.getResourceProvider(), rb9Var);
            } else {
                rb9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ch5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        b85 b85Var = this.f;
        if (b85Var != null) {
            pm.r(b85Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        r5b r5bVar = ch5Var.b;
        if (isEmpty2) {
            r5bVar.setVisibility(8);
            ch5Var.b.e(false, true);
            return;
        }
        int visibility = r5bVar.getVisibility();
        r5b r5bVar2 = ch5Var.b;
        if (visibility != 0) {
            r5bVar2.setVisibility(0);
            ch5Var.b.e(true, false);
        } else {
            r5bVar2.e(true, true);
        }
        b85 b85Var2 = new b85(this, str, (byte) 11);
        this.f = b85Var2;
        pm.i3(b85Var2, 300L);
    }

    @Override
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty());
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        if (d(i) == 0) {
            if (i > this.d.size()) {
                arrayList = this.e;
            } else {
                arrayList = this.d;
            }
            if (i > this.d.size()) {
                i = (i - this.d.size()) - 1;
            }
            return ((dpd) arrayList.get(i)).set.id;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        if (this.d.size() == i) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        String str;
        long j;
        String str2;
        if (d(i) != 0) {
            return;
        }
        boolean z3 = true;
        if (i > this.d.size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        j6b j6bVar = (j6b) rc9Var.a;
        dpd dpdVar = (dpd) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        j6bVar.d(dpdVar, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        ch5 ch5Var = this.r;
        wue resourceProvider = ch5Var.getResourceProvider();
        rzc rzcVar = dpdVar.set;
        String str4 = rzcVar.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(rzcVar.title);
            spannableString.setSpan(new nq4(ave.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            j6bVar.b.setText(spannableString);
        }
        int indexOf2 = rzcVar.short_name.toLowerCase(locale).indexOf(str);
        if (indexOf2 != -1) {
            if (rzcVar.emojis) {
                str2 = "t.me/addemoji/";
            } else {
                str2 = "t.me/addstickers/";
            }
            int length = str2.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str2 + rzcVar.short_name);
            spannableString2.setSpan(new nq4(ave.k6, resourceProvider), length, str.length() + length, 0);
            j6bVar.c.setText(spannableString2);
        }
        dpd dpdVar2 = ch5Var.r;
        if (dpdVar2 != null) {
            j = dpdVar2.set.id;
        } else if (ch5Var.k0(ch5Var.w) != null) {
            j = ch5Var.k0(ch5Var.w).id;
        } else {
            j = 0;
        }
        if (dpdVar.set.id != j) {
            z3 = false;
        }
        j6bVar.b(z3, false);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        j6b j6bVar;
        int i2;
        if (i != 0) {
            int i3 = ave.v6;
            ch5 ch5Var = this.r;
            xi5 xi5Var = new xi5(this.c, i3, 21, 0, 0, false, false, ch5Var.getResourceProvider());
            if (ch5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            xi5Var.setText(rf6.M0(i2, null));
            j6bVar = xi5Var;
        } else {
            j6b j6bVar2 = new j6b(this.c, 3);
            bwe.h(ave.X5, null, j6bVar2);
            j6bVar = j6bVar2;
        }
        j6bVar.setLayoutParams(new dc9(-1, -2));
        return new rc9(j6bVar);
    }
}
