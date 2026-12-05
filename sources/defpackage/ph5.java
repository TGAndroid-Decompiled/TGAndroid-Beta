package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ph5 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public oh5 f;
    public String h;
    public int n;
    public final qh5 r;

    public ph5(qh5 qh5Var, Context context) {
        this.r = qh5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (d(ue9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        qh5 qh5Var = this.r;
        if (qh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            td9 td9Var = qh5Var.d;
            if (!isEmpty) {
                jwb.h(lvb.d6, qh5Var.getResourceProvider(), td9Var);
            } else {
                td9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            qh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        oh5 oh5Var = this.f;
        if (oh5Var != null) {
            pl.r(oh5Var);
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
        gab gabVar = qh5Var.b;
        if (isEmpty2) {
            gabVar.setVisibility(8);
            qh5Var.b.e(false, true);
            return;
        }
        int visibility = gabVar.getVisibility();
        gab gabVar2 = qh5Var.b;
        if (visibility != 0) {
            gabVar2.setVisibility(0);
            qh5Var.b.e(true, false);
        } else {
            gabVar2.e(true, true);
        }
        oh5 oh5Var2 = new oh5(this, str, (byte) 0);
        this.f = oh5Var2;
        pl.f3(oh5Var2, 300L);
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
    public final void t(ue9 ue9Var, int i) {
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
        xab xabVar = (xab) ue9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        xabVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        qh5 qh5Var = this.r;
        hvb resourceProvider = qh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new jr4(lvb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            xabVar.b.setText(spannableString);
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
            spannableString2.setSpan(new jr4(lvb.q6, resourceProvider), length, str.length() + length, 0);
            xabVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = qh5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (qh5Var.d0(qh5Var.w) != null) {
            j = qh5Var.d0(qh5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        xabVar.b(z3, false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        xab xabVar;
        int i2;
        if (i != 0) {
            int i3 = lvb.B6;
            qh5 qh5Var = this.r;
            pj5 pj5Var = new pj5(this.c, i3, 21, 0, 0, false, false, qh5Var.getResourceProvider());
            if (qh5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            pj5Var.setText(ag6.M0(i2, null));
            xabVar = pj5Var;
        } else {
            xab xabVar2 = new xab(this.c, 3);
            jwb.h(lvb.d6, null, xabVar2);
            xabVar = xabVar2;
        }
        xabVar.setLayoutParams(new ge9(-1, -2));
        return new ue9(xabVar);
    }
}
