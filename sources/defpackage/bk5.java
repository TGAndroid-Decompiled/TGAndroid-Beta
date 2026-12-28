package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class bk5 extends jf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public va5 f;
    public String h;
    public int n;
    public final ck5 r;

    public bk5(ck5 ck5Var, Context context) {
        this.r = ck5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (d(kg9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ck5 ck5Var = this.r;
        if (ck5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            kf9 kf9Var = ck5Var.d;
            if (!isEmpty) {
                cke.h(aje.X5, ck5Var.getResourceProvider(), kf9Var);
            } else {
                kf9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ck5Var.getConnectionsManager().cancelRequest(this.n, true);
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
        zab zabVar = ck5Var.b;
        if (isEmpty2) {
            zabVar.setVisibility(8);
            ck5Var.b.e(false, true);
            return;
        }
        int visibility = zabVar.getVisibility();
        zab zabVar2 = ck5Var.b;
        if (visibility != 0) {
            zabVar2.setVisibility(0);
            ck5Var.b.e(true, false);
        } else {
            zabVar2.e(true, true);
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
    public final void t(kg9 kg9Var, int i) {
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
        rbb rbbVar = (rbb) kg9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        rbbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        ck5 ck5Var = this.r;
        wie resourceProvider = ck5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new at4(aje.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            rbbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new at4(aje.k6, resourceProvider), length, str.length() + length, 0);
            rbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ck5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (ck5Var.l0(ck5Var.w) != null) {
            j = ck5Var.l0(ck5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        rbbVar.b(z3, false);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        rbb rbbVar;
        int i2;
        if (i != 0) {
            int i3 = aje.v6;
            ck5 ck5Var = this.r;
            zl5 zl5Var = new zl5(this.c, i3, 21, 0, 0, false, false, ck5Var.getResourceProvider());
            if (ck5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            zl5Var.setText(ki6.M0(i2, null));
            rbbVar = zl5Var;
        } else {
            rbb rbbVar2 = new rbb(this.c, 3);
            cke.h(aje.X5, null, rbbVar2);
            rbbVar = rbbVar2;
        }
        rbbVar.setLayoutParams(new wf9(-1, -2));
        return new kg9(rbbVar);
    }
}
