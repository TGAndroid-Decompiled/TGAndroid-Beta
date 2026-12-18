package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class qo5 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public dg5 f;
    public String h;
    public int n;
    public final ro5 r;

    public qo5(ro5 ro5Var, Context context) {
        this.r = ro5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (d(co9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ro5 ro5Var = this.r;
        if (ro5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            bn9 bn9Var = ro5Var.d;
            if (!isEmpty) {
                m7c.h(j6c.X5, ro5Var.getResourceProvider(), bn9Var);
            } else {
                bn9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ro5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        dg5 dg5Var = this.f;
        if (dg5Var != null) {
            cm.r(dg5Var);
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
        rkb rkbVar = ro5Var.b;
        if (isEmpty2) {
            rkbVar.setVisibility(8);
            ro5Var.b.e(false, true);
            return;
        }
        int visibility = rkbVar.getVisibility();
        rkb rkbVar2 = ro5Var.b;
        if (visibility != 0) {
            rkbVar2.setVisibility(0);
            ro5Var.b.e(true, false);
        } else {
            rkbVar2.e(true, true);
        }
        dg5 dg5Var2 = new dg5(this, str, (byte) 9);
        this.f = dg5Var2;
        cm.g3(dg5Var2, 300L);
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
    public final void t(co9 co9Var, int i) {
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
        ilb ilbVar = (ilb) co9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ilbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        ro5 ro5Var = this.r;
        f6c resourceProvider = ro5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new bw4(j6c.k6, resourceProvider), indexOf, str.length() + indexOf, 0);
            ilbVar.b.setText(spannableString);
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
            spannableString2.setSpan(new bw4(j6c.k6, resourceProvider), length, str.length() + length, 0);
            ilbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ro5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (ro5Var.k0(ro5Var.w) != null) {
            j = ro5Var.k0(ro5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        ilbVar.b(z3, false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ilb ilbVar;
        int i2;
        if (i != 0) {
            int i3 = j6c.v6;
            ro5 ro5Var = this.r;
            qq5 qq5Var = new qq5(this.c, i3, 21, 0, 0, false, false, ro5Var.getResourceProvider());
            if (ro5Var.R) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            qq5Var.setText(on6.M0(i2, null));
            ilbVar = qq5Var;
        } else {
            ilb ilbVar2 = new ilb(this.c, 3);
            m7c.h(j6c.X5, null, ilbVar2);
            ilbVar = ilbVar2;
        }
        ilbVar.setLayoutParams(new on9(-1, -2));
        return new co9(ilbVar);
    }
}
