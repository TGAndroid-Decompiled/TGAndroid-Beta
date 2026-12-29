package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class dk5 extends bh9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public va5 f;
    public String h;
    public int n;
    public final ek5 r;

    public dk5(ek5 ek5Var, Context context) {
        this.r = ek5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (d(ci9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ek5 ek5Var = this.r;
        if (ek5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ch9 ch9Var = ek5Var.d;
            if (!isEmpty) {
                ane.h(yle.X5, ek5Var.getResourceProvider(), ch9Var);
            } else {
                ch9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ek5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        va5 va5Var = this.f;
        if (va5Var != null) {
            nm.r(va5Var);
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
        scb scbVar = ek5Var.b;
        if (isEmpty2) {
            scbVar.setVisibility(8);
            ek5Var.b.e(false, true);
            return;
        }
        int visibility = scbVar.getVisibility();
        scb scbVar2 = ek5Var.b;
        if (visibility != 0) {
            scbVar2.setVisibility(0);
            ek5Var.b.e(true, false);
        } else {
            scbVar2.e(true, true);
        }
        va5 va5Var2 = new va5(this, str, (byte) 11);
        this.f = va5Var2;
        nm.i3(va5Var2, 300L);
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
    public final void t(ci9 ci9Var, int i) {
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
        kdb kdbVar = (kdb) ci9Var.a;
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
        ek5 ek5Var = this.r;
        ule resourceProvider = ek5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new bt4(yle.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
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
            spannableString2.setSpan(new bt4(yle.k6, resourceProvider), length, str.length() + length, 0);
            kdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ek5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (ek5Var.l0(ek5Var.w) != null) {
            j = ek5Var.l0(ek5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        kdbVar.b(z3, false);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        kdb kdbVar;
        int i2;
        if (i != 0) {
            int i3 = yle.v6;
            ek5 ek5Var = this.r;
            bm5 bm5Var = new bm5(this.c, i3, 21, 0, 0, false, false, ek5Var.getResourceProvider());
            if (ek5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            bm5Var.setText(fj6.M0(i2, null));
            kdbVar = bm5Var;
        } else {
            kdb kdbVar2 = new kdb(this.c, 3);
            ane.h(yle.X5, null, kdbVar2);
            kdbVar = kdbVar2;
        }
        kdbVar.setLayoutParams(new oh9(-1, -2));
        return new ci9(kdbVar);
    }
}
