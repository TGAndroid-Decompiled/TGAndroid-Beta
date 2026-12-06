package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class gc2 extends be9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public fc2 f;
    public final hc2 h;

    public gc2(hc2 hc2Var, Context context) {
        this.h = hc2Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        hc2 hc2Var = this.h;
        if (!hc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (hc2Var.b.getAdapter() == hc2Var.e) {
            hc2Var.d.c();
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
        ar3 ar3Var = Utilities.g;
        fc2 fc2Var = new fc2(this, str, (byte) 0);
        this.f = fc2Var;
        ar3Var.c(fc2Var, 300L);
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
    public final void t(ef9 ef9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = se2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        co6 co6Var = (co6) ef9Var.a;
        co6Var.setTag(Integer.valueOf(i));
        co6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        co6 co6Var = new co6(this.c, 6, 2, false, null);
        qwb.h(svb.d6, null, co6Var);
        return new ef9(co6Var);
    }
}
