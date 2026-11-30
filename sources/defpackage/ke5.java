package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ke5 extends k99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pf4 f;
    public String h;
    public int n;
    public final le5 r;

    public ke5(le5 le5Var, Context context) {
        this.r = le5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (d(na9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        le5 le5Var = this.r;
        if (le5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            l99 l99Var = le5Var.d;
            if (!isEmpty) {
                nrb.h(pqb.d6, le5Var.getResourceProvider(), l99Var);
            } else {
                l99Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            le5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        pf4 pf4Var = this.f;
        if (pf4Var != null) {
            gl.r(pf4Var);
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
        o5b o5bVar = le5Var.b;
        if (isEmpty2) {
            o5bVar.setVisibility(8);
            le5Var.b.e(false, true);
            return;
        }
        int visibility = o5bVar.getVisibility();
        o5b o5bVar2 = le5Var.b;
        if (visibility != 0) {
            o5bVar2.setVisibility(0);
            le5Var.b.e(true, false);
        } else {
            o5bVar2.e(true, true);
        }
        pf4 pf4Var2 = new pf4(this, str, (byte) 28);
        this.f = pf4Var2;
        gl.e3(pf4Var2, 300L);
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
    public final void t(na9 na9Var, int i) {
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
        f6b f6bVar = (f6b) na9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        f6bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        le5 le5Var = this.r;
        kqb resourceProvider = le5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fp4(pqb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            f6bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new fp4(pqb.q6, resourceProvider), length, str.length() + length, 0);
            f6bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = le5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (le5Var.b0(le5Var.w) != null) {
            j = le5Var.b0(le5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        f6bVar.b(z3, false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        f6b f6bVar;
        int i2;
        if (i != 0) {
            int i3 = pqb.B6;
            le5 le5Var = this.r;
            kg5 kg5Var = new kg5(this.c, i3, 21, 0, 0, false, false, le5Var.getResourceProvider());
            if (le5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            kg5Var.setText(sc6.M0(i2, null));
            f6bVar = kg5Var;
        } else {
            f6b f6bVar2 = new f6b(this.c, 3);
            nrb.h(pqb.d6, null, f6bVar2);
            f6bVar = f6bVar2;
        }
        f6bVar.setLayoutParams(new z99(-1, -2));
        return new na9(f6bVar);
    }
}
