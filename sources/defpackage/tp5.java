package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class tp5 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public af5 f;
    public String h;
    public int n;
    public final up5 r;

    public tp5(up5 up5Var, Context context) {
        this.r = up5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (d(vo9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        up5 up5Var = this.r;
        if (up5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            un9 un9Var = up5Var.d;
            if (!isEmpty) {
                f8c.h(d7c.X5, up5Var.getResourceProvider(), un9Var);
            } else {
                un9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            up5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        af5 af5Var = this.f;
        if (af5Var != null) {
            cn.r(af5Var);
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
        plb plbVar = up5Var.b;
        if (isEmpty2) {
            plbVar.setVisibility(8);
            up5Var.b.e(false, true);
            return;
        }
        int visibility = plbVar.getVisibility();
        plb plbVar2 = up5Var.b;
        if (visibility != 0) {
            plbVar2.setVisibility(0);
            up5Var.b.e(true, false);
        } else {
            plbVar2.e(true, true);
        }
        af5 af5Var2 = new af5(this, str, (byte) 11);
        this.f = af5Var2;
        cn.h3(af5Var2, 300L);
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
    public final void t(vo9 vo9Var, int i) {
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
        hmb hmbVar = (hmb) vo9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hmbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        up5 up5Var = this.r;
        z6c resourceProvider = up5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new dx4(d7c.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            hmbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new dx4(d7c.k6, resourceProvider), length, str.length() + length, 0);
            hmbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = up5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (up5Var.k0(up5Var.w) != null) {
            j = up5Var.k0(up5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        hmbVar.b(z3, false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        hmb hmbVar;
        int i2;
        if (i != 0) {
            int i3 = d7c.v6;
            up5 up5Var = this.r;
            tr5 tr5Var = new tr5(this.c, i3, 21, 0, 0, false, false, up5Var.getResourceProvider());
            if (up5Var.R) {
                i2 = 2131752042;
            } else {
                i2 = 2131752041;
            }
            tr5Var.setText(uo6.M0(i2, null));
            hmbVar = tr5Var;
        } else {
            hmb hmbVar2 = new hmb(this.c, 3);
            f8c.h(d7c.X5, null, hmbVar2);
            hmbVar = hmbVar2;
        }
        hmbVar.setLayoutParams(new ho9(-1, -2));
        return new vo9(hmbVar);
    }
}
