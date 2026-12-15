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
public final class dsa extends dg9 {
    public int F;
    public final rsa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public yd9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final afa G = new afa(this, (byte) 12);

    public dsa(rsa rsaVar, Context context) {
        this.H = rsaVar;
        this.c = context;
        this.d = rsaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    public final void E(yd9 yd9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            yd9 yd9Var2 = this.y;
            if (yd9Var2 == null) {
                if (yd9Var == null) {
                    return;
                }
            } else if (yd9Var2.equals(yd9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = yd9Var;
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
            l2a F1 = mj7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = bm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    k2a k2aVar = (k2a) arrayList2.get(i5);
                    long j2 = k2aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = ii6.M0(2131754237, null);
                    } else if (j2 == glc.h(i4).e()) {
                        str2 = ii6.M0(2131748014, null);
                        str3 = ii6.M0(2131745541, null);
                    } else if (k2aVar.a >= 0) {
                        str2 = tlc.r(mj7.s1(i4).X1(Long.valueOf(k2aVar.a)));
                    } else {
                        TLRPC.Chat M0 = mj7.s1(i4).M0(Long.valueOf(-k2aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String L32 = bm.L3(str2.toLowerCase());
                        if (!L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                            if (str3 != null) {
                                String L33 = bm.L3(str3.toLowerCase());
                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                    arrayList3.add(k2aVar);
                                }
                            }
                        } else {
                            arrayList3.add(k2aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            lra[] lraVarArr = this.H.n0;
            if (i3 >= lraVarArr.length) {
                break;
            }
            lra lraVar = lraVarArr[i3];
            if (lraVar.F == 11) {
                lraVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        afa afaVar = this.G;
        bm.r(afaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.g3(afaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = mj7.s1(i).j1(glc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        yd9 yd9Var = this.y;
        if (yd9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(yd9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((bb7) o40.h(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        jy8 jy8Var = new jy8(this, i2, tL_messages_search, (byte) 13);
        if (this.y != null) {
            am7 a0 = am7.a0(i);
            a0.a.b(new ml7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new i85(this, jy8Var, (byte) 2)));
            return;
        }
        jy8Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        lra[] lraVarArr = this.H.n0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            bb7 bb7Var = (bb7) arrayList3.get(i);
            if (bb7Var != null && !hashSet.contains(Integer.valueOf(bb7Var.f1()))) {
                hashSet.add(Integer.valueOf(bb7Var.f1()));
                arrayList2.add(bb7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            bb7 bb7Var2 = (bb7) arrayList.get(i2);
            if (bb7Var2 != null && !hashSet.contains(Integer.valueOf(bb7Var2.f1()))) {
                hashSet.add(Integer.valueOf(bb7Var2.f1()));
                arrayList2.add(bb7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < lraVarArr.length; i3++) {
                if (lraVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    lza lzaVar = lraVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = ii6.M0(2131747810, null);
                        yd9 yd9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = lraVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(yd9Var.f)) {
                            charSequence = yd9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(yd9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = ii6.a0(null, null, 2131747812, this.x);
                    }
                    lzaVar.setText(a0);
                    lraVarArr[i3].w.f.setVisibility(8);
                    lraVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((k2a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((bb7) arrayList2.get(i)).Q1()), Integer.valueOf(((bb7) arrayList2.get(i)).f1()));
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
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = fh9Var.a;
            if (view instanceof ki3) {
                ki3 ki3Var = (ki3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                ki3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    k2a k2aVar = (k2a) arrayList.get(i);
                    ki3Var.d0(k2aVar.a, k2aVar.d, k2aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    bb7 bb7Var = (bb7) arrayList2.get(size);
                    ki3Var.d0(bb7Var.Q1(), bb7Var, bb7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        rsa rsaVar = this.H;
        fo3 fo3Var = new fo3(null, this.c, true, rsaVar.y1.getCurrentAccount(), rsaVar.I1);
        fo3Var.setDialogCellDelegate(rsaVar);
        fo3Var.r0 = true;
        gzb.h(eyb.X5, rsaVar.I1, fo3Var);
        return new fh9(fo3Var);
    }
}
