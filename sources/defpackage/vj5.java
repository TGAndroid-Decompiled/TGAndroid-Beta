package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class vj5 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public rj5 f;
    public String h;
    public int n;
    public final wj5 r;

    public vj5(wj5 wj5Var, Context context) {
        this.r = wj5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (d(eh9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        wj5 wj5Var = this.r;
        if (wj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            dg9 dg9Var = wj5Var.d;
            if (!isEmpty) {
                ezb.h(cyb.X5, wj5Var.getResourceProvider(), dg9Var);
            } else {
                dg9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            wj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        rj5 rj5Var = this.f;
        if (rj5Var != null) {
            bm.r(rj5Var);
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
        wcb wcbVar = wj5Var.b;
        if (isEmpty2) {
            wcbVar.setVisibility(8);
            wj5Var.b.e(false, true);
            return;
        }
        int visibility = wcbVar.getVisibility();
        wcb wcbVar2 = wj5Var.b;
        if (visibility != 0) {
            wcbVar2.setVisibility(0);
            wj5Var.b.e(true, false);
        } else {
            wcbVar2.e(true, true);
        }
        rj5 rj5Var2 = new rj5(this, str, (byte) 2);
        this.f = rj5Var2;
        bm.g3(rj5Var2, 300L);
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
    public final void t(eh9 eh9Var, int i) {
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
        ndb ndbVar = (ndb) eh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ndbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        wj5 wj5Var = this.r;
        yxb resourceProvider = wj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new es4(cyb.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            ndbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new es4(cyb.k6, resourceProvider), length, str.length() + length, 0);
            ndbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wj5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (wj5Var.e0(wj5Var.w) != null) {
            j = wj5Var.e0(wj5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        ndbVar.b(z3, false);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        ndb ndbVar;
        int i2;
        if (i != 0) {
            int i3 = cyb.v6;
            wj5 wj5Var = this.r;
            vl5 vl5Var = new vl5(this.c, i3, 21, 0, 0, false, false, wj5Var.getResourceProvider());
            if (wj5Var.O) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            vl5Var.setText(hi6.M0(i2, null));
            ndbVar = vl5Var;
        } else {
            ndb ndbVar2 = new ndb(this.c, 3);
            ezb.h(cyb.X5, null, ndbVar2);
            ndbVar = ndbVar2;
        }
        ndbVar.setLayoutParams(new qg9(-1, -2));
        return new eh9(ndbVar);
    }
}
