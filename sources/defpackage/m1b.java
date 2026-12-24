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
import org.telegram.tlgen.TLMethod_messages_search;
public final class m1b extends to9 {
    public int I;
    public final a2b K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public pm9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final fka J = new fka(this, (byte) 21);

    public m1b(a2b a2bVar, Context context) {
        this.K = a2bVar;
        this.c = context;
        this.d = a2bVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    public final void E(pm9 pm9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            pm9 pm9Var2 = this.y;
            if (pm9Var2 == null) {
                if (pm9Var == null) {
                    return;
                }
            } else if (pm9Var2.equals(pm9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = pm9Var;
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
            qba I1 = pq7.v1(i2).I1();
            int i4 = I1.a;
            ArrayList arrayList2 = I1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String M3 = cn.M3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    pba pbaVar = (pba) arrayList2.get(i5);
                    long j2 = pbaVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = xo6.M0(2131754205, null);
                    } else if (j2 == hwc.h(i4).e()) {
                        str2 = xo6.M0(2131747934, null);
                        str3 = xo6.M0(2131745460, null);
                    } else if (pbaVar.a >= 0) {
                        str2 = uwc.r(pq7.v1(i4).a2(Long.valueOf(pbaVar.a)));
                    } else {
                        TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-pbaVar.a));
                        if (N0 != null) {
                            str2 = N0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String M32 = cn.M3(str2.toLowerCase());
                        if (!M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                            if (str3 != null) {
                                String M33 = cn.M3(str3.toLowerCase());
                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                    arrayList3.add(pbaVar);
                                }
                            }
                        } else {
                            arrayList3.add(pbaVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            w0b[] w0bVarArr = this.K.b0;
            if (i3 >= w0bVarArr.length) {
                break;
            }
            w0b w0bVar = w0bVarArr[i3];
            if (w0bVar.y == 11) {
                w0bVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        fka fkaVar = this.J;
        cn.r(fkaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        cn.h3(fkaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        int i = this.d;
        tLMethod_messages_search.peer = pq7.v1(i).m1(hwc.h(i).e());
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.q = this.x;
        pm9 pm9Var = this.y;
        if (pm9Var != null) {
            tLMethod_messages_search.flags |= 8;
            tLMethod_messages_search.saved_reaction.add(pm9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList)).i1();
        }
        tLMethod_messages_search.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        s89 s89Var = new s89(this, i2, tLMethod_messages_search, (byte) 12);
        if (this.y != null) {
            et7 a0 = et7.a0(i);
            a0.a.b(new qs7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new he5(this, s89Var, (byte) 2)));
            return;
        }
        s89Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        w0b[] w0bVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList3.get(i);
            if (fi7Var != null && !hashSet.contains(Integer.valueOf(fi7Var.i1()))) {
                hashSet.add(Integer.valueOf(fi7Var.i1()));
                arrayList2.add(fi7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            fi7 fi7Var2 = (fi7) arrayList.get(i2);
            if (fi7Var2 != null && !hashSet.contains(Integer.valueOf(fi7Var2.i1()))) {
                hashSet.add(Integer.valueOf(fi7Var2.i1()));
                arrayList2.add(fi7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < w0bVarArr.length; i3++) {
                if (w0bVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    e9b e9bVar = w0bVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = xo6.M0(2131747730, null);
                        pm9 pm9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = w0bVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(pm9Var.f)) {
                            charSequence = pm9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new co(pm9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = cn.K2(M0, charSequence, "%s");
                    } else {
                        a0 = xo6.a0(null, null, 2131747732, this.x);
                    }
                    e9bVar.setText(a0);
                    w0bVarArr[i3].r.f.setVisibility(8);
                    w0bVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((pba) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((fi7) arrayList2.get(i)).W1()), Integer.valueOf(((fi7) arrayList2.get(i)).i1()));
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
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = vp9Var.a;
            if (view instanceof cm3) {
                cm3 cm3Var = (cm3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                cm3Var.v2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    pba pbaVar = (pba) arrayList.get(i);
                    cm3Var.b0(pbaVar.a, pbaVar.d, pbaVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    fi7 fi7Var = (fi7) arrayList2.get(size);
                    cm3Var.b0(fi7Var.W1(), fi7Var, fi7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        a2b a2bVar = this.K;
        yr3 yr3Var = new yr3(null, this.c, true, a2bVar.k1.getCurrentAccount(), a2bVar.u1);
        yr3Var.setDialogCellDelegate(a2bVar);
        yr3Var.u0 = true;
        n9c.h(l8c.X5, a2bVar.u1, yr3Var);
        return new vp9(yr3Var);
    }
}
