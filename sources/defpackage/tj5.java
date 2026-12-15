package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class tj5 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pj5 f;
    public String h;
    public int n;
    public final uj5 r;

    public tj5(uj5 uj5Var, Context context) {
        this.r = uj5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (d(bh9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        uj5 uj5Var = this.r;
        if (uj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ag9 ag9Var = uj5Var.d;
            if (!isEmpty) {
                xyb.h(vxb.X5, uj5Var.getResourceProvider(), ag9Var);
            } else {
                ag9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            uj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        pj5 pj5Var = this.f;
        if (pj5Var != null) {
            bm.r(pj5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        tcb tcbVar = uj5Var.b;
        if (isEmpty2) {
            tcbVar.setVisibility(8);
            uj5Var.b.e(false, true);
            return;
        }
        int visibility = tcbVar.getVisibility();
        tcb tcbVar2 = uj5Var.b;
        if (visibility != 0) {
            tcbVar2.setVisibility(0);
            uj5Var.b.e(true, false);
        } else {
            tcbVar2.e(true, true);
        }
        pj5 pj5Var2 = new pj5(this, str, (byte) 2);
        this.f = pj5Var2;
        bm.g3(pj5Var2, 300L);
    }

    @Override
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty());
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        if (d(i) == 0) {
            if (i > this.d.size()) {
                arrayList = this.e;
            } else {
                arrayList = this.d;
            }
            if (i > this.d.size()) {
                i = (i - this.d.size()) - 1;
            }
            return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        if (this.d.size() == i) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        String str;
        long j;
        String str2;
        if (d(i) != 0) {
            return;
        }
        boolean z3 = true;
        if (i > this.d.size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        kdb kdbVar = (kdb) bh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        kdbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        uj5 uj5Var = this.r;
        rxb resourceProvider = uj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new cs4(vxb.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            kdbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(str);
        if (indexOf2 != -1) {
            if (stickerSet.emojis) {
                str2 = "t.me/addemoji/";
            } else {
                str2 = "t.me/addstickers/";
            }
            int length = str2.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str2 + stickerSet.short_name);
            spannableString2.setSpan(new cs4(vxb.k6, resourceProvider), length, str.length() + length, 0);
            kdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = uj5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (uj5Var.e0(uj5Var.w) != null) {
            j = uj5Var.e0(uj5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        kdbVar.b(z3, false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        kdb kdbVar;
        int i2;
        if (i != 0) {
            int i3 = vxb.v6;
            uj5 uj5Var = this.r;
            tl5 tl5Var = new tl5(this.c, i3, 21, 0, 0, false, false, uj5Var.getResourceProvider());
            if (uj5Var.O) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            tl5Var.setText(fi6.M0(i2, null));
            kdbVar = tl5Var;
        } else {
            kdb kdbVar2 = new kdb(this.c, 3);
            xyb.h(vxb.X5, null, kdbVar2);
            kdbVar = kdbVar2;
        }
        kdbVar.setLayoutParams(new ng9(-1, -2));
        return new bh9(kdbVar);
    }
}
