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
public final class rna extends tb9 {
    public int F;
    public final foa H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public o99 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final ona G = new ona(this, (byte) 1);

    public rna(foa foaVar, Context context) {
        this.H = foaVar;
        this.c = context;
        this.d = foaVar.y1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    public final void E(o99 o99Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            o99 o99Var2 = this.y;
            if (o99Var2 == null) {
                if (o99Var == null) {
                    return;
                }
            } else if (o99Var2.equals(o99Var)) {
                return;
            }
        }
        this.x = str;
        this.y = o99Var;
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
            hy9 F1 = fg7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String J3 = gl.J3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    gy9 gy9Var = (gy9) arrayList2.get(i5);
                    long j2 = gy9Var.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = ue6.M0(2131754237, null);
                    } else if (j2 == dgc.h(i4).e()) {
                        str2 = ue6.M0(2131748046, null);
                        str3 = ue6.M0(2131745616, null);
                    } else if (gy9Var.a >= 0) {
                        str2 = rgc.r(fg7.s1(i4).X1(Long.valueOf(gy9Var.a)));
                    } else {
                        TLRPC.Chat M0 = fg7.s1(i4).M0(Long.valueOf(-gy9Var.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String J32 = gl.J3(str2.toLowerCase());
                        if (!J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                            if (str3 != null) {
                                String J33 = gl.J3(str3.toLowerCase());
                                if (J33.startsWith(J3) || J33.contains(" ".concat(J3))) {
                                    arrayList3.add(gy9Var);
                                }
                            }
                        } else {
                            arrayList3.add(gy9Var);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            zma[] zmaVarArr = this.H.n0;
            if (i3 >= zmaVarArr.length) {
                break;
            }
            zma zmaVar = zmaVarArr[i3];
            if (zmaVar.F == 11) {
                zmaVar.w.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        ona onaVar = this.G;
        gl.r(onaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        gl.e3(onaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = fg7.s1(i).j1(dgc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        o99 o99Var = this.y;
        if (o99Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(o99Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((z77) m00.g(1, arrayList)).e1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        z39 z39Var = new z39(this, i2, tL_messages_search, (byte) 10);
        if (this.y != null) {
            vi7 a0 = vi7.a0(i);
            a0.a.c(new ji7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new b55(this, z39Var, (byte) 2)));
            return;
        }
        z39Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        zma[] zmaVarArr = this.H.n0;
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
            if (z77Var != null && !hashSet.contains(Integer.valueOf(z77Var.e1()))) {
                hashSet.add(Integer.valueOf(z77Var.e1()));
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
            if (z77Var2 != null && !hashSet.contains(Integer.valueOf(z77Var2.e1()))) {
                hashSet.add(Integer.valueOf(z77Var2.e1()));
                arrayList2.add(z77Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < zmaVarArr.length; i3++) {
                if (zmaVarArr[i3].F == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    sua suaVar = zmaVarArr[i3].w.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = ue6.M0(2131747882, null);
                        o99 o99Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = zmaVarArr[i3].w.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(o99Var.f)) {
                            charSequence = o99Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new gm(o99Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = gl.H2(M0, charSequence, "%s");
                    } else {
                        a0 = ue6.a0(null, null, 2131747884, this.x);
                    }
                    suaVar.setText(a0);
                    zmaVarArr[i3].w.f.setVisibility(8);
                    zmaVarArr[i3].w.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((gy9) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((z77) arrayList2.get(i)).P1()), Integer.valueOf(((z77) arrayList2.get(i)).e1()));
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
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = zc9Var.a;
            if (view instanceof tg3) {
                tg3 tg3Var = (tg3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                tg3Var.t2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    gy9 gy9Var = (gy9) arrayList.get(i);
                    tg3Var.e0(gy9Var.a, gy9Var.d, gy9Var.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    z77 z77Var = (z77) arrayList2.get(size);
                    tg3Var.e0(z77Var.P1(), z77Var, z77Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm3 rm3Var = new rm3((byte) 2, this.c, true);
        foa foaVar = this.H;
        rm3Var.setDialogCellDelegate(foaVar);
        rm3Var.s0 = true;
        cub.h(etb.d6, foaVar.I1, rm3Var);
        return new zc9(rm3Var);
    }
}
