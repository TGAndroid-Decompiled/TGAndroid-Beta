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
public final class hqa extends jf9 {
    public int I;
    public final uqa K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public id9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final i7a J = new i7a(this, (byte) 24);

    public hqa(uqa uqaVar, Context context) {
        this.K = uqaVar;
        this.c = context;
        this.d = uqaVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E(id9 id9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            id9 id9Var2 = this.y;
            if (id9Var2 == null) {
                if (id9Var == null) {
                    return;
                }
            } else if (id9Var2.equals(id9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = id9Var;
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
            s1a J1 = gj7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = nm.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    r1a r1aVar = (r1a) arrayList2.get(i5);
                    long j2 = r1aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = ki6.M0(2131754205, null);
                    } else if (j2 == b6f.h(i4).e()) {
                        str2 = ki6.M0(2131747937, null);
                        str3 = ki6.M0(2131745463, null);
                    } else if (r1aVar.a >= 0) {
                        str2 = n6f.r(gj7.w1(i4).b2(Long.valueOf(r1aVar.a)));
                    } else {
                        tub O0 = gj7.w1(i4).O0(Long.valueOf(-r1aVar.a));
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
                                    arrayList3.add(r1aVar);
                                }
                            }
                        } else {
                            arrayList3.add(r1aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            spa[] spaVarArr = this.K.b0;
            if (i3 >= spaVarArr.length) {
                break;
            }
            spa spaVar = spaVarArr[i3];
            if (spaVar.y == 11) {
                spaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        i7a i7aVar = this.J;
        nm.r(i7aVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        nm.i3(i7aVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        n2e n2eVar = new n2e();
        int i = this.d;
        n2eVar.peer = gj7.w1(i).n1(b6f.h(i).e());
        n2eVar.filter = new bgc((byte) 2);
        n2eVar.q = this.x;
        id9 id9Var = this.y;
        if (id9Var != null) {
            n2eVar.flags |= 8;
            n2eVar.saved_reaction.add(id9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            n2eVar.offset_id = ((xa7) h50.g(1, arrayList)).j1();
        }
        n2eVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        wz8 wz8Var = new wz8(this, i2, n2eVar, (byte) 14);
        if (this.y != null) {
            xl7 b0 = xl7.b0(i);
            b0.a.b(new hl7(b0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new w95(this, wz8Var, (byte) 2)));
            return;
        }
        wz8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        spa[] spaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList3.get(i);
            if (xa7Var != null && !hashSet.contains(Integer.valueOf(xa7Var.j1()))) {
                hashSet.add(Integer.valueOf(xa7Var.j1()));
                arrayList2.add(xa7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            if (xa7Var2 != null && !hashSet.contains(Integer.valueOf(xa7Var2.j1()))) {
                hashSet.add(Integer.valueOf(xa7Var2.j1()));
                arrayList2.add(xa7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < spaVarArr.length; i3++) {
                if (spaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    vxa vxaVar = spaVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = ki6.M0(2131747733, null);
                        id9 id9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = spaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(id9Var.f)) {
                            charSequence = id9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new nn(id9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = nm.L2(M0, charSequence, "%s");
                    } else {
                        a0 = ki6.a0(null, null, 2131747735, this.x);
                    }
                    vxaVar.setText(a0);
                    spaVarArr[i3].r.f.setVisibility(8);
                    spaVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((r1a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((xa7) arrayList2.get(i)).X1()), Integer.valueOf(((xa7) arrayList2.get(i)).j1()));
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
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = kg9Var.a;
            if (view instanceof xi3) {
                xi3 xi3Var = (xi3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                xi3Var.w2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    r1a r1aVar = (r1a) arrayList.get(i);
                    xi3Var.d0(r1aVar.a, r1aVar.d, r1aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    xa7 xa7Var = (xa7) arrayList2.get(size);
                    xi3Var.d0(xa7Var.X1(), xa7Var, xa7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        uqa uqaVar = this.K;
        ro3 ro3Var = new ro3(null, this.c, true, uqaVar.k1.getCurrentAccount(), uqaVar.u1);
        ro3Var.setDialogCellDelegate(uqaVar);
        ro3Var.u0 = true;
        cke.h(aje.X5, uqaVar.u1, ro3Var);
        return new kg9(ro3Var);
    }
}
