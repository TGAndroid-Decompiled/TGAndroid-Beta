package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class of5 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vf4 f;
    public String h;
    public int n;
    public final pf5 r;

    public of5(pf5 pf5Var, Context context) {
        this.r = pf5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (d(ub9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        pf5 pf5Var = this.r;
        if (pf5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ra9 ra9Var = pf5Var.d;
            if (!isEmpty) {
                vsb.h(xrb.d6, pf5Var.getResourceProvider(), ra9Var);
            } else {
                ra9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            pf5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        vf4 vf4Var = this.f;
        if (vf4Var != null) {
            hl.r(vf4Var);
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
        u6b u6bVar = pf5Var.b;
        if (isEmpty2) {
            u6bVar.setVisibility(8);
            pf5Var.b.e(false, true);
            return;
        }
        int visibility = u6bVar.getVisibility();
        u6b u6bVar2 = pf5Var.b;
        if (visibility != 0) {
            u6bVar2.setVisibility(0);
            pf5Var.b.e(true, false);
        } else {
            u6bVar2.e(true, true);
        }
        vf4 vf4Var2 = new vf4(this, str, (byte) 29);
        this.f = vf4Var2;
        hl.e3(vf4Var2, 300L);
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
    public final void t(ub9 ub9Var, int i) {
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
        l7b l7bVar = (l7b) ub9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        l7bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        pf5 pf5Var = this.r;
        trb resourceProvider = pf5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new kp4(xrb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            l7bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new kp4(xrb.q6, resourceProvider), length, str.length() + length, 0);
            l7bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pf5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (pf5Var.c0(pf5Var.w) != null) {
            j = pf5Var.c0(pf5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        l7bVar.b(z3, false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        l7b l7bVar;
        int i2;
        if (i != 0) {
            int i3 = xrb.B6;
            pf5 pf5Var = this.r;
            oh5 oh5Var = new oh5(this.c, i3, 21, 0, 0, false, false, pf5Var.getResourceProvider());
            if (pf5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            oh5Var.setText(xd6.M0(i2, null));
            l7bVar = oh5Var;
        } else {
            l7b l7bVar2 = new l7b(this.c, 3);
            vsb.h(xrb.d6, null, l7bVar2);
            l7bVar = l7bVar2;
        }
        l7bVar.setLayoutParams(new gb9(-1, -2));
        return new ub9(l7bVar);
    }
}
