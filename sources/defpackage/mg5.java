package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class mg5 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public oh4 f;
    public String h;
    public int n;
    public final ng5 r;

    public mg5(ng5 ng5Var, Context context) {
        this.r = ng5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (d(yc9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        ng5 ng5Var = this.r;
        if (ng5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            tb9 tb9Var = ng5Var.d;
            if (!isEmpty) {
                aub.h(ctb.d6, ng5Var.getResourceProvider(), tb9Var);
            } else {
                tb9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            ng5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        oh4 oh4Var = this.f;
        if (oh4Var != null) {
            gl.r(oh4Var);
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
        z7b z7bVar = ng5Var.b;
        if (isEmpty2) {
            z7bVar.setVisibility(8);
            ng5Var.b.e(false, true);
            return;
        }
        int visibility = z7bVar.getVisibility();
        z7b z7bVar2 = ng5Var.b;
        if (visibility != 0) {
            z7bVar2.setVisibility(0);
            ng5Var.b.e(true, false);
        } else {
            z7bVar2.e(true, true);
        }
        oh4 oh4Var2 = new oh4(this, str, (byte) 28);
        this.f = oh4Var2;
        gl.e3(oh4Var2, 300L);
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
    public final void t(yc9 yc9Var, int i) {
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
        q8b q8bVar = (q8b) yc9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        q8bVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        ng5 ng5Var = this.r;
        ysb resourceProvider = ng5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new hq4(ctb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            q8bVar.b.setText(spannableString);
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
            spannableString2.setSpan(new hq4(ctb.q6, resourceProvider), length, str.length() + length, 0);
            q8bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ng5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (ng5Var.c0(ng5Var.w) != null) {
            j = ng5Var.c0(ng5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        q8bVar.b(z3, false);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        q8b q8bVar;
        int i2;
        if (i != 0) {
            int i3 = ctb.B6;
            ng5 ng5Var = this.r;
            mi5 mi5Var = new mi5(this.c, i3, 21, 0, 0, false, false, ng5Var.getResourceProvider());
            if (ng5Var.O) {
                i2 = 2131752076;
            } else {
                i2 = 2131752075;
            }
            mi5Var.setText(ve6.M0(i2, null));
            q8bVar = mi5Var;
        } else {
            q8b q8bVar2 = new q8b(this.c, 3);
            aub.h(ctb.d6, null, q8bVar2);
            q8bVar = q8bVar2;
        }
        q8bVar.setLayoutParams(new kc9(-1, -2));
        return new yc9(q8bVar);
    }
}
