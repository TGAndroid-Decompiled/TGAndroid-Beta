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
public final class asa extends bh9 {
    public int I;
    public final nsa K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public af9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final l8a J = new l8a(this, (byte) 26);

    public asa(nsa nsaVar, Context context) {
        this.K = nsaVar;
        this.c = context;
        this.d = nsaVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E(af9 af9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            af9 af9Var2 = this.y;
            if (af9Var2 == null) {
                if (af9Var == null) {
                    return;
                }
            } else if (af9Var2.equals(af9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = af9Var;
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
            n3a J1 = mk7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = nm.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    m3a m3aVar = (m3a) arrayList2.get(i5);
                    long j2 = m3aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = fj6.M0(2131754205, null);
                    } else if (j2 == t9f.h(i4).e()) {
                        str2 = fj6.M0(2131747904, null);
                        str3 = fj6.M0(2131745430, null);
                    } else if (m3aVar.a >= 0) {
                        str2 = faf.r(mk7.w1(i4).b2(Long.valueOf(m3aVar.a)));
                    } else {
                        bxb O0 = mk7.w1(i4).O0(Long.valueOf(-m3aVar.a));
                        if (O0 != null) {
                            str2 = O0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String N32 = nm.N3(str2.toLowerCase());
                        if (!N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                            if (str3 != null) {
                                String N33 = nm.N3(str3.toLowerCase());
                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                    arrayList3.add(m3aVar);
                                }
                            }
                        } else {
                            arrayList3.add(m3aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            lra[] lraVarArr = this.K.b0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar.y == 11) {
                lraVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        l8a l8aVar = this.J;
        nm.r(l8aVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        nm.i3(l8aVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        k5e k5eVar = new k5e();
        int i = this.d;
        k5eVar.peer = mk7.w1(i).n1(t9f.h(i).e());
        k5eVar.filter = new tic((byte) 2);
        k5eVar.q = this.x;
        af9 af9Var = this.y;
        if (af9Var != null) {
            k5eVar.flags |= 8;
            k5eVar.saved_reaction.add(af9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            k5eVar.offset_id = ((dc7) h50.g(1, arrayList)).j1();
        }
        k5eVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        n19 n19Var = new n19(this, i2, k5eVar, (byte) 12);
        if (this.y != null) {
            cn7 c0 = cn7.c0(i);
            c0.a.b(new mm7(c0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new x95(this, n19Var, (byte) 2)));
            return;
        }
        n19Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        lra[] lraVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList3.get(i);
            if (dc7Var != null && !hashSet.contains(Integer.valueOf(dc7Var.j1()))) {
                hashSet.add(Integer.valueOf(dc7Var.j1()));
                arrayList2.add(dc7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            dc7 dc7Var2 = (dc7) arrayList.get(i2);
            if (dc7Var2 != null && !hashSet.contains(Integer.valueOf(dc7Var2.j1()))) {
                hashSet.add(Integer.valueOf(dc7Var2.j1()));
                arrayList2.add(dc7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                if (lraVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    qza qzaVar = lraVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = fj6.M0(2131747700, null);
                        af9 af9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = lraVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(af9Var.f)) {
                            charSequence = af9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new nn(af9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = nm.L2(M0, charSequence, "%s");
                    } else {
                        a0 = fj6.a0(null, null, 2131747702, this.x);
                    }
                    qzaVar.setText(a0);
                    lraVarArr[i3].r.f.setVisibility(8);
                    lraVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((m3a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((dc7) arrayList2.get(i)).X1()), Integer.valueOf(((dc7) arrayList2.get(i)).j1()));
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
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = ci9Var.a;
            if (view instanceof yi3) {
                yi3 yi3Var = (yi3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                yi3Var.w2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    m3a m3aVar = (m3a) arrayList.get(i);
                    yi3Var.d0(m3aVar.a, m3aVar.d, m3aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    dc7 dc7Var = (dc7) arrayList2.get(size);
                    yi3Var.d0(dc7Var.X1(), dc7Var, dc7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        nsa nsaVar = this.K;
        so3 so3Var = new so3(null, this.c, true, nsaVar.k1.getCurrentAccount(), nsaVar.u1);
        so3Var.setDialogCellDelegate(nsaVar);
        so3Var.u0 = true;
        ane.h(yle.X5, nsaVar.u1, so3Var);
        return new ci9(so3Var);
    }
}
