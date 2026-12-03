package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class hh5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ji4 f;
    public String h;
    public int n;
    public final ih5 r;

    public hh5(ih5 ih5Var, Context context) {
        this.r = ih5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (d(pd9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ih5 ih5Var = this.r;
        if (ih5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            mc9 mc9Var = ih5Var.d;
            if (!isEmpty) {
                uub.h(wtb.d6, ih5Var.getResourceProvider(), mc9Var);
            } else {
                mc9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ih5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ji4 ji4Var = this.f;
        if (ji4Var != null) {
            pl.r(ji4Var);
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
        t8b t8bVar = ih5Var.b;
        if (isEmpty2) {
            t8bVar.setVisibility(8);
            ih5Var.b.e(false, true);
            return;
        }
        int visibility = t8bVar.getVisibility();
        t8b t8bVar2 = ih5Var.b;
        if (visibility != 0) {
            t8bVar2.setVisibility(0);
            ih5Var.b.e(true, false);
        } else {
            t8bVar2.e(true, true);
        }
        ji4 ji4Var2 = new ji4(this, str, (byte) 28);
        this.f = ji4Var2;
        pl.f3(ji4Var2, 300L);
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
    public final void t(pd9 pd9Var, int i) {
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
        k9b k9bVar = (k9b) pd9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        k9bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        ih5 ih5Var = this.r;
        stb resourceProvider = ih5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new br4(wtb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            k9bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new br4(wtb.q6, resourceProvider), length, str.length() + length, 0);
            k9bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ih5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (ih5Var.d0(ih5Var.w) != null) {
            j = ih5Var.d0(ih5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        k9bVar.b(z3, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        k9b k9bVar;
        int i2;
        if (i != 0) {
            int i3 = wtb.B6;
            ih5 ih5Var = this.r;
            hj5 hj5Var = new hj5(this.c, i3, 21, 0, 0, false, false, ih5Var.getResourceProvider());
            if (ih5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            hj5Var.setText(qf6.M0(i2, null));
            k9bVar = hj5Var;
        } else {
            k9b k9bVar2 = new k9b(this.c, 3);
            uub.h(wtb.d6, null, k9bVar2);
            k9bVar = k9bVar2;
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new pd9(k9bVar);
    }
}
