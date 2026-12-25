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
public final class m0b extends tn9 {
    public int I;
    public final a1b K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public pl9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final kia J = new kia(this, (byte) 23);

    public m0b(a1b a1bVar, Context context) {
        this.K = a1bVar;
        this.c = context;
        this.d = a1bVar.k1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E(pl9 pl9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            pl9 pl9Var2 = this.y;
            if (pl9Var2 == null) {
                if (pl9Var == null) {
                    return;
                }
            } else if (pl9Var2.equals(pl9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = pl9Var;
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
            qaa J1 = cq7.w1(i2).J1();
            int i4 = J1.a;
            ArrayList arrayList2 = J1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String M3 = cn.M3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    paa paaVar = (paa) arrayList2.get(i5);
                    long j2 = paaVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = uo6.M0(2131754205, null);
                    } else if (j2 == yuc.h(i4).e()) {
                        str2 = uo6.M0(2131747937, null);
                        str3 = uo6.M0(2131745463, null);
                    } else if (paaVar.a >= 0) {
                        str2 = lvc.r(cq7.w1(i4).b2(Long.valueOf(paaVar.a)));
                    } else {
                        TLRPC.Chat O0 = cq7.w1(i4).O0(Long.valueOf(-paaVar.a));
                        if (O0 != null) {
                            str2 = O0.title;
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
                                    arrayList3.add(paaVar);
                                }
                            }
                        } else {
                            arrayList3.add(paaVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            wza[] wzaVarArr = this.K.b0;
            if (i3 >= wzaVarArr.length) {
                break;
            }
            wza wzaVar = wzaVarArr[i3];
            if (wzaVar.y == 11) {
                wzaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        kia kiaVar = this.J;
        cn.r(kiaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        cn.h3(kiaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        int i = this.d;
        tLMethod_messages_search.peer = cq7.w1(i).n1(yuc.h(i).e());
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.q = this.x;
        pl9 pl9Var = this.y;
        if (pl9Var != null) {
            tLMethod_messages_search.flags |= 8;
            tLMethod_messages_search.saved_reaction.add(pl9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList)).i1();
        }
        tLMethod_messages_search.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        v79 v79Var = new v79(this, i2, tLMethod_messages_search, (byte) 12);
        if (this.y != null) {
            qs7 a0 = qs7.a0(i);
            a0.a.b(new cs7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new de5(this, v79Var, (byte) 2)));
            return;
        }
        v79Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        wza[] wzaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            qh7 qh7Var = (qh7) arrayList3.get(i);
            if (qh7Var != null && !hashSet.contains(Integer.valueOf(qh7Var.i1()))) {
                hashSet.add(Integer.valueOf(qh7Var.i1()));
                arrayList2.add(qh7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            qh7 qh7Var2 = (qh7) arrayList.get(i2);
            if (qh7Var2 != null && !hashSet.contains(Integer.valueOf(qh7Var2.i1()))) {
                hashSet.add(Integer.valueOf(qh7Var2.i1()));
                arrayList2.add(qh7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < wzaVarArr.length; i3++) {
                if (wzaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    f8b f8bVar = wzaVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = uo6.M0(2131747733, null);
                        pl9 pl9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = wzaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(pl9Var.f)) {
                            charSequence = pl9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new co(pl9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = cn.K2(M0, charSequence, "%s");
                    } else {
                        a0 = uo6.a0(null, null, 2131747735, this.x);
                    }
                    f8bVar.setText(a0);
                    wzaVarArr[i3].r.f.setVisibility(8);
                    wzaVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((paa) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((qh7) arrayList2.get(i)).W1()), Integer.valueOf(((qh7) arrayList2.get(i)).i1()));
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
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = vo9Var.a;
            if (view instanceof am3) {
                am3 am3Var = (am3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                am3Var.v2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    paa paaVar = (paa) arrayList.get(i);
                    am3Var.b0(paaVar.a, paaVar.d, paaVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    qh7 qh7Var = (qh7) arrayList2.get(size);
                    am3Var.b0(qh7Var.W1(), qh7Var, qh7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        a1b a1bVar = this.K;
        wr3 wr3Var = new wr3(null, this.c, true, a1bVar.k1.getCurrentAccount(), a1bVar.u1);
        wr3Var.setDialogCellDelegate(a1bVar);
        wr3Var.u0 = true;
        f8c.h(d7c.X5, a1bVar.u1, wr3Var);
        return new vo9(wr3Var);
    }
}
