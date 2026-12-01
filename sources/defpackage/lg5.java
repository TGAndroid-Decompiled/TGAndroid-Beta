package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class lg5 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public nh4 f;
    public String h;
    public int n;
    public final mg5 r;

    public lg5(mg5 mg5Var, Context context) {
        this.r = mg5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (d(zc9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        mg5 mg5Var = this.r;
        if (mg5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ub9 ub9Var = mg5Var.d;
            if (!isEmpty) {
                cub.h(etb.d6, mg5Var.getResourceProvider(), ub9Var);
            } else {
                ub9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            mg5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        nh4 nh4Var = this.f;
        if (nh4Var != null) {
            gl.r(nh4Var);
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
        a8b a8bVar = mg5Var.b;
        if (isEmpty2) {
            a8bVar.setVisibility(8);
            mg5Var.b.e(false, true);
            return;
        }
        int visibility = a8bVar.getVisibility();
        a8b a8bVar2 = mg5Var.b;
        if (visibility != 0) {
            a8bVar2.setVisibility(0);
            mg5Var.b.e(true, false);
        } else {
            a8bVar2.e(true, true);
        }
        nh4 nh4Var2 = new nh4(this, str, (byte) 28);
        this.f = nh4Var2;
        gl.e3(nh4Var2, 300L);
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
    public final void t(zc9 zc9Var, int i) {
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
        r8b r8bVar = (r8b) zc9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        r8bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        mg5 mg5Var = this.r;
        atb resourceProvider = mg5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new gq4(etb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            r8bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new gq4(etb.q6, resourceProvider), length, str.length() + length, 0);
            r8bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mg5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (mg5Var.d0(mg5Var.w) != null) {
            j = mg5Var.d0(mg5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        r8bVar.b(z3, false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        r8b r8bVar;
        int i2;
        if (i != 0) {
            int i3 = etb.B6;
            mg5 mg5Var = this.r;
            li5 li5Var = new li5(this.c, i3, 21, 0, 0, false, false, mg5Var.getResourceProvider());
            if (mg5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            li5Var.setText(ue6.M0(i2, null));
            r8bVar = li5Var;
        } else {
            r8b r8bVar2 = new r8b(this.c, 3);
            cub.h(etb.d6, null, r8bVar2);
            r8bVar = r8bVar2;
        }
        r8bVar.setLayoutParams(new lc9(-1, -2));
        return new zc9(r8bVar);
    }
}
