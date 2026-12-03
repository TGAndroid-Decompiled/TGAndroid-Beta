package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class fh5 extends kc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ii4 f;
    public String h;
    public int n;
    public final gh5 r;

    public fh5(gh5 gh5Var, Context context) {
        this.r = gh5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (d(od9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        gh5 gh5Var = this.r;
        if (gh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            lc9 lc9Var = gh5Var.d;
            if (!isEmpty) {
                uub.h(wtb.d6, gh5Var.getResourceProvider(), lc9Var);
            } else {
                lc9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            gh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ii4 ii4Var = this.f;
        if (ii4Var != null) {
            ol.r(ii4Var);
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
        s8b s8bVar = gh5Var.b;
        if (isEmpty2) {
            s8bVar.setVisibility(8);
            gh5Var.b.e(false, true);
            return;
        }
        int visibility = s8bVar.getVisibility();
        s8b s8bVar2 = gh5Var.b;
        if (visibility != 0) {
            s8bVar2.setVisibility(0);
            gh5Var.b.e(true, false);
        } else {
            s8bVar2.e(true, true);
        }
        ii4 ii4Var2 = new ii4(this, str, (byte) 28);
        this.f = ii4Var2;
        ol.e3(ii4Var2, 300L);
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
    public final void t(od9 od9Var, int i) {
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
        j9b j9bVar = (j9b) od9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        j9bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        gh5 gh5Var = this.r;
        rtb resourceProvider = gh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new zq4(wtb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            j9bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new zq4(wtb.q6, resourceProvider), length, str.length() + length, 0);
            j9bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gh5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (gh5Var.d0(gh5Var.w) != null) {
            j = gh5Var.d0(gh5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        j9bVar.b(z3, false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        j9b j9bVar;
        int i2;
        if (i != 0) {
            int i3 = wtb.B6;
            gh5 gh5Var = this.r;
            fj5 fj5Var = new fj5(this.c, i3, 21, 0, 0, false, false, gh5Var.getResourceProvider());
            if (gh5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            fj5Var.setText(of6.M0(i2, null));
            j9bVar = fj5Var;
        } else {
            j9b j9bVar2 = new j9b(this.c, 3);
            uub.h(wtb.d6, null, j9bVar2);
            j9bVar = j9bVar2;
        }
        j9bVar.setLayoutParams(new ad9(-1, -2));
        return new od9(j9bVar);
    }
}
