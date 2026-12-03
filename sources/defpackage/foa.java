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
public final class foa extends kc9 {
    public int F;
    public final toa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public ea9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final eoa G = new eoa(this, (byte) 0);

    public foa(toa toaVar, Context context) {
        this.H = toaVar;
        this.c = context;
        this.d = toaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    public final void E(ea9 ea9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            ea9 ea9Var2 = this.y;
            if (ea9Var2 == null) {
                if (ea9Var == null) {
                    return;
                }
            } else if (ea9Var2.equals(ea9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = ea9Var;
        int i = this.E;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.E, true);
            this.E = -1;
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
            wy9 F1 = yg7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String J3 = ol.J3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    vy9 vy9Var = (vy9) arrayList2.get(i5);
                    long j2 = vy9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = of6.M0(2131754237, null);
                    } else if (j2 == xgc.h(i4).e()) {
                        str2 = of6.M0(2131748046, null);
                        str3 = of6.M0(2131745616, null);
                    } else if (vy9Var.a >= 0) {
                        str2 = lhc.r(yg7.s1(i4).X1(Long.valueOf(vy9Var.a)));
                    } else {
                        TLRPC.Chat M0 = yg7.s1(i4).M0(Long.valueOf(-vy9Var.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String J32 = ol.J3(str2.toLowerCase());
                        if (!J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                            if (str3 != null) {
                                String J33 = ol.J3(str3.toLowerCase());
                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                    arrayList3.add(vy9Var);
                                }
                            }
                        } else {
                            arrayList3.add(vy9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            nna[] nnaVarArr = this.H.n0;
            if (i3 >= nnaVarArr.length) {
                break;
            }
            nna nnaVar = nnaVarArr[i3];
            if (nnaVar.F == 11) {
                nnaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        eoa eoaVar = this.G;
        ol.r(eoaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        ol.e3(eoaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = yg7.s1(i).j1(xgc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        ea9 ea9Var = this.y;
        if (ea9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(ea9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((s87) z00.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        p49 p49Var = new p49(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            oj7 a0 = oj7.a0(i);
            a0.a.c(new cj7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new v55(this, p49Var, (byte) 2)));
            return;
        }
        p49Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        nna[] nnaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            s87 s87Var = (s87) arrayList3.get(i);
            if (s87Var != null && !hashSet.contains(Integer.valueOf(s87Var.e1()))) {
                hashSet.add(Integer.valueOf(s87Var.e1()));
                arrayList2.add(s87Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            s87 s87Var2 = (s87) arrayList.get(i2);
            if (s87Var2 != null && !hashSet.contains(Integer.valueOf(s87Var2.e1()))) {
                hashSet.add(Integer.valueOf(s87Var2.e1()));
                arrayList2.add(s87Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < nnaVarArr.length; i3++) {
                if (nnaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    kva kvaVar = nnaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = of6.M0(2131747882, null);
                        ea9 ea9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = nnaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(ea9Var.f)) {
                            charSequence = ea9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new om(ea9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = ol.H2(M0, charSequence, "%s");
                    } else {
                        a0 = of6.a0(null, null, 2131747884, this.x);
                    }
                    kvaVar.setText(a0);
                    nnaVarArr[i3].w.f.setVisibility(8);
                    nnaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((vy9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((s87) arrayList2.get(i)).P1()), Integer.valueOf(((s87) arrayList2.get(i)).e1()));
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
    public final void t(od9 od9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = od9Var.a;
            if (view instanceof mh3) {
                mh3 mh3Var = (mh3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                mh3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    vy9 vy9Var = (vy9) arrayList.get(i);
                    mh3Var.f0(vy9Var.a, vy9Var.d, vy9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    s87 s87Var = (s87) arrayList2.get(size);
                    mh3Var.f0(s87Var.P1(), s87Var, s87Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var = new kn3((byte) 2, this.c, true);
        toa toaVar = this.H;
        kn3Var.setDialogCellDelegate(toaVar);
        kn3Var.s0 = true;
        uub.h(wtb.d6, toaVar.I1, kn3Var);
        return new od9(kn3Var);
    }
}
