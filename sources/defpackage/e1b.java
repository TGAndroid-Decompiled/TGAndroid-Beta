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
import org.telegram.tgnet.TLRPC;
public final class e1b extends no9 {
    public int I;
    public final s1b K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public jm9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final yja J = new yja(this, (byte) 21);

    public e1b(s1b s1bVar, Context context) {
        this.K = s1bVar;
        this.c = context;
        this.d = s1bVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E(jm9 jm9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            jm9 jm9Var2 = this.y;
            if (jm9Var2 == null) {
                if (jm9Var == null) {
                    return;
                }
            } else if (jm9Var2.equals(jm9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = jm9Var;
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
            iba J1 = kq7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String N3 = an.N3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    hba hbaVar = (hba) arrayList2.get(i5);
                    long j2 = hbaVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = qo6.M0(2131754205, null);
                    } else if (j2 == mfe.h(i4).e()) {
                        str2 = qo6.M0(2131747937, null);
                        str3 = qo6.M0(2131745463, null);
                    } else if (hbaVar.a >= 0) {
                        str2 = zfe.r(kq7.w1(i4).b2(Long.valueOf(hbaVar.a)));
                    } else {
                        TLRPC.Chat O0 = kq7.w1(i4).O0(Long.valueOf(-hbaVar.a));
                        if (O0 != null) {
                            str2 = O0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String N32 = an.N3(str2.toLowerCase());
                        if (!N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                            if (str3 != null) {
                                String N33 = an.N3(str3.toLowerCase());
                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                    arrayList3.add(hbaVar);
                                }
                            }
                        } else {
                            arrayList3.add(hbaVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            o0b[] o0bVarArr = this.K.b0;
            if (i3 >= o0bVarArr.length) {
                break;
            }
            o0b o0bVar = o0bVarArr[i3];
            if (o0bVar.y == 11) {
                o0bVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        yja yjaVar = this.J;
        an.r(yjaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        an.i3(yjaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        pad padVar = new pad();
        int i = this.d;
        padVar.peer = kq7.w1(i).n1(mfe.h(i).e());
        padVar.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        padVar.q = this.x;
        jm9 jm9Var = this.y;
        if (jm9Var != null) {
            padVar.flags |= 8;
            padVar.saved_reaction.add(jm9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            padVar.offset_id = ((vh7) w50.g(1, arrayList)).i1();
        }
        padVar.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        p89 p89Var = new p89(this, i2, padVar, (byte) 14);
        if (this.y != null) {
            at7 b0 = at7.b0(i);
            b0.a.b(new ls7(b0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new zd5(this, p89Var, (byte) 2)));
            return;
        }
        p89Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        o0b[] o0bVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList3.get(i);
            if (vh7Var != null && !hashSet.contains(Integer.valueOf(vh7Var.i1()))) {
                hashSet.add(Integer.valueOf(vh7Var.i1()));
                arrayList2.add(vh7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            vh7 vh7Var2 = (vh7) arrayList.get(i2);
            if (vh7Var2 != null && !hashSet.contains(Integer.valueOf(vh7Var2.i1()))) {
                hashSet.add(Integer.valueOf(vh7Var2.i1()));
                arrayList2.add(vh7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < o0bVarArr.length; i3++) {
                if (o0bVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    x8b x8bVar = o0bVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = qo6.M0(2131747733, null);
                        jm9 jm9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = o0bVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(jm9Var.f)) {
                            charSequence = jm9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new ao(jm9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = an.L2(M0, charSequence, "%s");
                    } else {
                        a0 = qo6.a0(null, null, 2131747735, this.x);
                    }
                    x8bVar.setText(a0);
                    o0bVarArr[i3].r.f.setVisibility(8);
                    o0bVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((hba) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((vh7) arrayList2.get(i)).W1()), Integer.valueOf(((vh7) arrayList2.get(i)).i1()));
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
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = pp9Var.a;
            if (view instanceof vl3) {
                vl3 vl3Var = (vl3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                vl3Var.w2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    hba hbaVar = (hba) arrayList.get(i);
                    vl3Var.b0(hbaVar.a, hbaVar.d, hbaVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    vh7 vh7Var = (vh7) arrayList2.get(size);
                    vl3Var.b0(vh7Var.W1(), vh7Var, vh7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        s1b s1bVar = this.K;
        sr3 sr3Var = new sr3(null, this.c, true, s1bVar.k1.getCurrentAccount(), s1bVar.u1);
        sr3Var.setDialogCellDelegate(s1bVar);
        sr3Var.u0 = true;
        qsd.h(ord.X5, s1bVar.u1, sr3Var);
        return new pp9(sr3Var);
    }
}
