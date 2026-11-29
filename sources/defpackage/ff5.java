package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ff5 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vf4 f;
    public String h;
    public int n;
    public final gf5 r;

    public ff5(gf5 gf5Var, Context context) {
        this.r = gf5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (d(xa9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        gf5 gf5Var = this.r;
        if (gf5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            u99 u99Var = gf5Var.d;
            if (!isEmpty) {
                asb.h(brb.d6, gf5Var.getResourceProvider(), u99Var);
            } else {
                u99Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            gf5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        vf4 vf4Var = this.f;
        if (vf4Var != null) {
            hm.r(vf4Var);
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
        v5b v5bVar = gf5Var.b;
        if (isEmpty2) {
            v5bVar.setVisibility(8);
            gf5Var.b.e(false, true);
            return;
        }
        int visibility = v5bVar.getVisibility();
        v5b v5bVar2 = gf5Var.b;
        if (visibility != 0) {
            v5bVar2.setVisibility(0);
            gf5Var.b.e(true, false);
        } else {
            v5bVar2.e(true, true);
        }
        vf4 vf4Var2 = new vf4(this, str, (byte) 29);
        this.f = vf4Var2;
        hm.d3(vf4Var2, 300L);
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
    public final void t(xa9 xa9Var, int i) {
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
        m6b m6bVar = (m6b) xa9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        m6bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        gf5 gf5Var = this.r;
        wqb resourceProvider = gf5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new kp4(brb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            m6bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new kp4(brb.q6, resourceProvider), length, str.length() + length, 0);
            m6bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gf5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (gf5Var.d0(gf5Var.w) != null) {
            j = gf5Var.d0(gf5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        m6bVar.b(z3, false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        m6b m6bVar;
        int i2;
        if (i != 0) {
            int i3 = brb.B6;
            gf5 gf5Var = this.r;
            fh5 fh5Var = new fh5(this.c, i3, 21, 0, 0, false, false, gf5Var.getResourceProvider());
            if (gf5Var.O) {
                i2 = 2131752052;
            } else {
                i2 = 2131752051;
            }
            fh5Var.setText(nd6.M0(i2, null));
            m6bVar = fh5Var;
        } else {
            m6b m6bVar2 = new m6b(this.c, 3);
            asb.h(brb.d6, null, m6bVar2);
            m6bVar = m6bVar2;
        }
        m6bVar.setLayoutParams(new ja9(-1, -2));
        return new xa9(m6bVar);
    }
}
