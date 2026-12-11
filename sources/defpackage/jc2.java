package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class jc2 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ic2 f;
    public final kc2 h;

    public jc2(kc2 kc2Var, Context context) {
        this.h = kc2Var;
        this.c = context;
    }

    @Override
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        kc2 kc2Var = this.h;
        if (!kc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (kc2Var.b.getAdapter() == kc2Var.e) {
            kc2Var.d.c();
        }
        super.f();
    }

    public final void F(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (TextUtils.isEmpty(str)) {
            this.d.clear();
            this.e.clear();
            super.f();
            return;
        }
        cr3 cr3Var = Utilities.g;
        ic2 ic2Var = new ic2(this, str, (byte) 0);
        this.f = ic2Var;
        cr3Var.c(ic2Var, 300L);
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = ve2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ip6 ip6Var = (ip6) zf9Var.a;
        ip6Var.setTag(Integer.valueOf(i));
        ip6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        ip6 ip6Var = new ip6(this.c, 6, 2, false, null);
        hxb.h(jwb.d6, null, ip6Var);
        return new zf9(ip6Var);
    }
}
