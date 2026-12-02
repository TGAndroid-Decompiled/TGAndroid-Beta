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
public final class goa extends lc9 {
    public int F;
    public final uoa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public fa9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final foa G = new foa(this, (byte) 0);

    public goa(uoa uoaVar, Context context) {
        this.H = uoaVar;
        this.c = context;
        this.d = uoaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    public final void E(fa9 fa9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            fa9 fa9Var2 = this.y;
            if (fa9Var2 == null) {
                if (fa9Var == null) {
                    return;
                }
            } else if (fa9Var2.equals(fa9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = fa9Var;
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
            xy9 F1 = zg7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String J3 = ol.J3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    wy9 wy9Var = (wy9) arrayList2.get(i5);
                    long j2 = wy9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = pf6.M0(2131754237, null);
                    } else if (j2 == ygc.h(i4).e()) {
                        str2 = pf6.M0(2131748046, null);
                        str3 = pf6.M0(2131745616, null);
                    } else if (wy9Var.a >= 0) {
                        str2 = mhc.r(zg7.s1(i4).X1(Long.valueOf(wy9Var.a)));
                    } else {
                        TLRPC.Chat M0 = zg7.s1(i4).M0(Long.valueOf(-wy9Var.a));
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
                                    arrayList3.add(wy9Var);
                                }
                            }
                        } else {
                            arrayList3.add(wy9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            ona[] onaVarArr = this.H.n0;
            if (i3 >= onaVarArr.length) {
                break;
            }
            ona onaVar = onaVarArr[i3];
            if (onaVar.F == 11) {
                onaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        foa foaVar = this.G;
        ol.r(foaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        ol.e3(foaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = zg7.s1(i).j1(ygc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        fa9 fa9Var = this.y;
        if (fa9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(fa9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((t87) z00.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        q49 q49Var = new q49(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            pj7 a0 = pj7.a0(i);
            a0.a.c(new dj7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new w55(this, q49Var, (byte) 2)));
            return;
        }
        q49Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        ona[] onaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            t87 t87Var = (t87) arrayList3.get(i);
            if (t87Var != null && !hashSet.contains(Integer.valueOf(t87Var.e1()))) {
                hashSet.add(Integer.valueOf(t87Var.e1()));
                arrayList2.add(t87Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            t87 t87Var2 = (t87) arrayList.get(i2);
            if (t87Var2 != null && !hashSet.contains(Integer.valueOf(t87Var2.e1()))) {
                hashSet.add(Integer.valueOf(t87Var2.e1()));
                arrayList2.add(t87Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < onaVarArr.length; i3++) {
                if (onaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    lva lvaVar = onaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = pf6.M0(2131747882, null);
                        fa9 fa9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = onaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(fa9Var.f)) {
                            charSequence = fa9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new om(fa9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = ol.H2(M0, charSequence, "%s");
                    } else {
                        a0 = pf6.a0(null, null, 2131747884, this.x);
                    }
                    lvaVar.setText(a0);
                    onaVarArr[i3].w.f.setVisibility(8);
                    onaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((wy9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((t87) arrayList2.get(i)).P1()), Integer.valueOf(((t87) arrayList2.get(i)).e1()));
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
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = pd9Var.a;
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
                    wy9 wy9Var = (wy9) arrayList.get(i);
                    mh3Var.f0(wy9Var.a, wy9Var.d, wy9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    t87 t87Var = (t87) arrayList2.get(size);
                    mh3Var.f0(t87Var.P1(), t87Var, t87Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var = new kn3((byte) 2, this.c, true);
        uoa uoaVar = this.H;
        kn3Var.setDialogCellDelegate(uoaVar);
        kn3Var.s0 = true;
        vub.h(xtb.d6, uoaVar.I1, kn3Var);
        return new pd9(kn3Var);
    }
}
