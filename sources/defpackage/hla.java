package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
public final class hla extends qb9 {
    public int I;
    public final tla K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public p99 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final d5a J = new d5a(this, (byte) 23);

    public hla(tla tlaVar, Context context) {
        this.K = tlaVar;
        this.c = context;
        this.d = tlaVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E(p99 p99Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            p99 p99Var2 = this.y;
            if (p99Var2 == null) {
                if (p99Var == null) {
                    return;
                }
            } else if (p99Var2.equals(p99Var)) {
                return;
            }
        }
        this.x = str;
        this.y = p99Var;
        int i = this.H;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.H, true);
            this.H = -1;
        }
        this.n.clear();
        this.h.clear();
        this.f.clear();
        int i3 = 0;
        this.w = 0;
        this.s = false;
        this.r = true;
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (this.y == null) {
            px9 J1 = gg7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = pm.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    ox9 ox9Var = (ox9) arrayList2.get(i5);
                    long j2 = ox9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = rf6.M0(2131754205, null);
                    } else if (j2 == zhf.h(i4).e()) {
                        str2 = rf6.M0(2131747904, null);
                        str3 = rf6.M0(2131745430, null);
                    } else if (ox9Var.a >= 0) {
                        str2 = iif.r(gg7.w1(i4).b2(Long.valueOf(ox9Var.a)));
                    } else {
                        iqb O0 = gg7.w1(i4).O0(Long.valueOf(-ox9Var.a));
                        if (O0 != null) {
                            str2 = O0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String N32 = pm.N3(str2.toLowerCase());
                        if (!N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                            if (str3 != null) {
                                String N33 = pm.N3(str3.toLowerCase());
                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                    arrayList3.add(ox9Var);
                                }
                            }
                        } else {
                            arrayList3.add(ox9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            wka[] wkaVarArr = this.K.b0;
            if (i3 >= wkaVarArr.length) {
                break;
            }
            wka wkaVar = wkaVarArr[i3];
            if (wkaVar.y == 11) {
                wkaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        d5a d5aVar = this.J;
        pm.r(d5aVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        pm.i3(d5aVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        lee leeVar = new lee();
        int i = this.d;
        leeVar.peer = gg7.w1(i).n1(zhf.h(i).e());
        leeVar.filter = new ric((byte) 2);
        leeVar.q = this.x;
        p99 p99Var = this.y;
        if (p99Var != null) {
            leeVar.flags |= 8;
            leeVar.saved_reaction.add(p99Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            leeVar.offset_id = ((z77) c50.g(1, arrayList)).j1();
        }
        leeVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        lw8 lw8Var = new lw8(this, i2, leeVar, (byte) 12);
        if (this.y != null) {
            wi7 c0 = wi7.c0(i);
            c0.a.b(new ji7(c0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new b75(this, lw8Var, (byte) 2)));
            return;
        }
        lw8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        wka[] wkaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            z77 z77Var = (z77) arrayList3.get(i);
            if (z77Var != null && !hashSet.contains(Integer.valueOf(z77Var.j1()))) {
                hashSet.add(Integer.valueOf(z77Var.j1()));
                arrayList2.add(z77Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            z77 z77Var2 = (z77) arrayList.get(i2);
            if (z77Var2 != null && !hashSet.contains(Integer.valueOf(z77Var2.j1()))) {
                hashSet.add(Integer.valueOf(z77Var2.j1()));
                arrayList2.add(z77Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < wkaVarArr.length; i3++) {
                if (wkaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    ysa ysaVar = wkaVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = rf6.M0(2131747700, null);
                        p99 p99Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = wkaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(p99Var.f)) {
                            charSequence = p99Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new pn(p99Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = pm.L2(M0, charSequence, "%s");
                    } else {
                        a0 = rf6.a0(null, null, 2131747702, this.x);
                    }
                    ysaVar.setText(a0);
                    wkaVarArr[i3].r.f.setVisibility(8);
                    wkaVarArr[i3].r.e(false, true);
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((ox9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((z77) arrayList2.get(i)).X1()), Integer.valueOf(((z77) arrayList2.get(i)).j1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 23;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = rc9Var.a;
            if (view instanceof hh3) {
                hh3 hh3Var = (hh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                hh3Var.w2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    ox9 ox9Var = (ox9) arrayList.get(i);
                    hh3Var.b0(ox9Var.a, ox9Var.d, ox9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    z77 z77Var = (z77) arrayList2.get(size);
                    hh3Var.b0(z77Var.X1(), z77Var, z77Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        tla tlaVar = this.K;
        cn3 cn3Var = new cn3(null, this.c, true, tlaVar.k1.getCurrentAccount(), tlaVar.u1);
        cn3Var.setDialogCellDelegate(tlaVar);
        cn3Var.u0 = true;
        bwe.h(ave.X5, tlaVar.u1, cn3Var);
        return new rc9(cn3Var);
    }
}
