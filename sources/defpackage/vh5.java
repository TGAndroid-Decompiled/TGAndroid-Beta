package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class vh5 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public uh5 f;
    public String h;
    public int n;
    public final wh5 r;

    public vh5(wh5 wh5Var, Context context) {
        this.r = wh5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (d(ef9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        wh5 wh5Var = this.r;
        if (wh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ce9 ce9Var = wh5Var.d;
            if (!isEmpty) {
                qwb.h(svb.d6, wh5Var.getResourceProvider(), ce9Var);
            } else {
                ce9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            wh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        uh5 uh5Var = this.f;
        if (uh5Var != null) {
            ul.r(uh5Var);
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
        pab pabVar = wh5Var.b;
        if (isEmpty2) {
            pabVar.setVisibility(8);
            wh5Var.b.e(false, true);
            return;
        }
        int visibility = pabVar.getVisibility();
        pab pabVar2 = wh5Var.b;
        if (visibility != 0) {
            pabVar2.setVisibility(0);
            wh5Var.b.e(true, false);
        } else {
            pabVar2.e(true, true);
        }
        uh5 uh5Var2 = new uh5(this, str, (byte) 0);
        this.f = uh5Var2;
        ul.f3(uh5Var2, 300L);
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
    public final void t(ef9 ef9Var, int i) {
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
        gbb gbbVar = (gbb) ef9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        gbbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        wh5 wh5Var = this.r;
        nvb resourceProvider = wh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new lr4(svb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            gbbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new lr4(svb.q6, resourceProvider), length, str.length() + length, 0);
            gbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wh5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (wh5Var.d0(wh5Var.w) != null) {
            j = wh5Var.d0(wh5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        gbbVar.b(z3, false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        gbb gbbVar;
        int i2;
        if (i != 0) {
            int i3 = svb.B6;
            wh5 wh5Var = this.r;
            vj5 vj5Var = new vj5(this.c, i3, 21, 0, 0, false, false, wh5Var.getResourceProvider());
            if (wh5Var.O) {
                i2 = 2131752077;
            } else {
                i2 = 2131752076;
            }
            vj5Var.setText(fg6.M0(i2, null));
            gbbVar = vj5Var;
        } else {
            gbb gbbVar2 = new gbb(this.c, 3);
            qwb.h(svb.d6, null, gbbVar2);
            gbbVar = gbbVar2;
        }
        gbbVar.setLayoutParams(new qe9(-1, -2));
        return new ef9(gbbVar);
    }
}
