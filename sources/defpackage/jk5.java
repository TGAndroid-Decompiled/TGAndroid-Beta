package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class jk5 extends ai9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ek5 f;
    public String h;
    public int n;
    public final kk5 r;

    public jk5(kk5 kk5Var, Context context) {
        this.r = kk5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (d(cj9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        kk5 kk5Var = this.r;
        if (kk5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            bi9 bi9Var = kk5Var.d;
            if (!isEmpty) {
                r1c.h(p0c.X5, kk5Var.getResourceProvider(), bi9Var);
            } else {
                bi9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            kk5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ek5 ek5Var = this.f;
        if (ek5Var != null) {
            bm.r(ek5Var);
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
        teb tebVar = kk5Var.b;
        if (isEmpty2) {
            tebVar.setVisibility(8);
            kk5Var.b.e(false, true);
            return;
        }
        int visibility = tebVar.getVisibility();
        teb tebVar2 = kk5Var.b;
        if (visibility != 0) {
            tebVar2.setVisibility(0);
            kk5Var.b.e(true, false);
        } else {
            tebVar2.e(true, true);
        }
        ek5 ek5Var2 = new ek5(this, str, (byte) 3);
        this.f = ek5Var2;
        bm.h3(ek5Var2, 300L);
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
    public final void t(cj9 cj9Var, int i) {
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
        lfb lfbVar = (lfb) cj9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        lfbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        kk5 kk5Var = this.r;
        k0c resourceProvider = kk5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fs4(p0c.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            lfbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new fs4(p0c.k6, resourceProvider), length, str.length() + length, 0);
            lfbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = kk5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (kk5Var.d0(kk5Var.w) != null) {
            j = kk5Var.d0(kk5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        lfbVar.b(z3, false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        lfb lfbVar;
        int i2;
        if (i != 0) {
            int i3 = p0c.v6;
            kk5 kk5Var = this.r;
            jm5 jm5Var = new jm5(this.c, i3, 21, 0, 0, false, false, kk5Var.getResourceProvider());
            if (kk5Var.O) {
                i2 = 2131752075;
            } else {
                i2 = 2131752074;
            }
            jm5Var.setText(wi6.M0(i2, null));
            lfbVar = jm5Var;
        } else {
            lfb lfbVar2 = new lfb(this.c, 3);
            r1c.h(p0c.X5, null, lfbVar2);
            lfbVar = lfbVar2;
        }
        lfbVar.setLayoutParams(new oi9(-1, -2));
        return new cj9(lfbVar);
    }
}
