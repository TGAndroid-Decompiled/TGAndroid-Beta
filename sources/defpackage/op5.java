package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class op5 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public xe5 f;
    public String h;
    public int n;
    public final pp5 r;

    public op5(pp5 pp5Var, Context context) {
        this.r = pp5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (d(pp9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        pp5 pp5Var = this.r;
        if (pp5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            oo9 oo9Var = pp5Var.d;
            if (!isEmpty) {
                qsd.h(ord.X5, pp5Var.getResourceProvider(), oo9Var);
            } else {
                oo9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            pp5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        xe5 xe5Var = this.f;
        if (xe5Var != null) {
            an.r(xe5Var);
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
        hmb hmbVar = pp5Var.b;
        if (isEmpty2) {
            hmbVar.setVisibility(8);
            pp5Var.b.e(false, true);
            return;
        }
        int visibility = hmbVar.getVisibility();
        hmb hmbVar2 = pp5Var.b;
        if (visibility != 0) {
            hmbVar2.setVisibility(0);
            pp5Var.b.e(true, false);
        } else {
            hmbVar2.e(true, true);
        }
        xe5 xe5Var2 = new xe5(this, str, (byte) 11);
        this.f = xe5Var2;
        an.i3(xe5Var2, 300L);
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
    public final void t(pp9 pp9Var, int i) {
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
        zmb zmbVar = (zmb) pp9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        zmbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        pp5 pp5Var = this.r;
        krd resourceProvider = pp5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new zw4(ord.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            zmbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new zw4(ord.k6, resourceProvider), length, str.length() + length, 0);
            zmbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pp5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (pp5Var.l0(pp5Var.w) != null) {
            j = pp5Var.l0(pp5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        zmbVar.b(z3, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        zmb zmbVar;
        int i2;
        if (i != 0) {
            int i3 = ord.v6;
            pp5 pp5Var = this.r;
            or5 or5Var = new or5(this.c, i3, 21, 0, 0, false, false, pp5Var.getResourceProvider());
            if (pp5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            or5Var.setText(qo6.M0(i2, null));
            zmbVar = or5Var;
        } else {
            zmb zmbVar2 = new zmb(this.c, 3);
            qsd.h(ord.X5, null, zmbVar2);
            zmbVar = zmbVar2;
        }
        zmbVar.setLayoutParams(new bp9(-1, -2));
        return new pp9(zmbVar);
    }
}
