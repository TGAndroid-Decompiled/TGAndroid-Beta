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
public final class npa extends sd9 {
    public int F;
    public final bqa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public nb9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final yma G = new yma(this, (byte) 5);

    public npa(bqa bqaVar, Context context) {
        this.H = bqaVar;
        this.c = context;
        this.d = bqaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    public final void E(nb9 nb9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            nb9 nb9Var2 = this.y;
            if (nb9Var2 == null) {
                if (nb9Var == null) {
                    return;
                }
            } else if (nb9Var2.equals(nb9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = nb9Var;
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
            e0a F1 = kh7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String K3 = pl.K3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    d0a d0aVar = (d0a) arrayList2.get(i5);
                    long j2 = d0aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = ag6.M0(2131754237, null);
                    } else if (j2 == nic.h(i4).e()) {
                        str2 = ag6.M0(2131748046, null);
                        str3 = ag6.M0(2131745573, null);
                    } else if (d0aVar.a >= 0) {
                        str2 = bjc.r(kh7.s1(i4).X1(Long.valueOf(d0aVar.a)));
                    } else {
                        TLRPC.Chat M0 = kh7.s1(i4).M0(Long.valueOf(-d0aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String K32 = pl.K3(str2.toLowerCase());
                        if (!K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                            if (str3 != null) {
                                String K33 = pl.K3(str3.toLowerCase());
                                if (K33.startsWith(K3) || K33.contains(" ".concat(K3))) {
                                    arrayList3.add(d0aVar);
                                }
                            }
                        } else {
                            arrayList3.add(d0aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            xoa[] xoaVarArr = this.H.n0;
            if (i3 >= xoaVarArr.length) {
                break;
            }
            xoa xoaVar = xoaVarArr[i3];
            if (xoaVar.F == 11) {
                xoaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        yma ymaVar = this.G;
        pl.r(ymaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        pl.f3(ymaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = kh7.s1(i).j1(nic.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        nb9 nb9Var = this.y;
        if (nb9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(nb9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((e97) a10.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        a69 a69Var = new a69(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            ak7 a0 = ak7.a0(i);
            a0.a.b(new nj7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new f65(this, a69Var, (byte) 2)));
            return;
        }
        a69Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        xoa[] xoaVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            e97 e97Var = (e97) arrayList3.get(i);
            if (e97Var != null && !hashSet.contains(Integer.valueOf(e97Var.f1()))) {
                hashSet.add(Integer.valueOf(e97Var.f1()));
                arrayList2.add(e97Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            e97 e97Var2 = (e97) arrayList.get(i2);
            if (e97Var2 != null && !hashSet.contains(Integer.valueOf(e97Var2.f1()))) {
                hashSet.add(Integer.valueOf(e97Var2.f1()));
                arrayList2.add(e97Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < xoaVarArr.length; i3++) {
                if (xoaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    ywa ywaVar = xoaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = ag6.M0(2131747842, null);
                        nb9 nb9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = xoaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(nb9Var.f)) {
                            charSequence = nb9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new pm(nb9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = pl.I2(M0, charSequence, "%s");
                    } else {
                        a0 = ag6.a0(null, null, 2131747844, this.x);
                    }
                    ywaVar.setText(a0);
                    xoaVarArr[i3].w.f.setVisibility(8);
                    xoaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((d0a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((e97) arrayList2.get(i)).Q1()), Integer.valueOf(((e97) arrayList2.get(i)).f1()));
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
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = ue9Var.a;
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
                    d0a d0aVar = (d0a) arrayList.get(i);
                    mh3Var.e0(d0aVar.a, d0aVar.d, d0aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    e97 e97Var = (e97) arrayList2.get(size);
                    mh3Var.e0(e97Var.Q1(), e97Var, e97Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        kn3 kn3Var = new kn3((byte) 2, this.c, true);
        bqa bqaVar = this.H;
        kn3Var.setDialogCellDelegate(bqaVar);
        kn3Var.s0 = true;
        jwb.h(lvb.d6, bqaVar.I1, kn3Var);
        return new ue9(kn3Var);
    }
}
