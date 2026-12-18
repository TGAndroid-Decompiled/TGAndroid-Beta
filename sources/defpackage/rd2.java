package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class rd2 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public qd2 f;
    public final sd2 h;

    public rd2(sd2 sd2Var, Context context) {
        this.h = sd2Var;
        this.c = context;
    }

    @Override
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        sd2 sd2Var = this.h;
        if (!sd2Var.R) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (sd2Var.b.getAdapter() == sd2Var.e) {
            sd2Var.d.c();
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
        iu3 iu3Var = Utilities.g;
        qd2 qd2Var = new qd2(this, str, (byte) 0);
        this.f = qd2Var;
        iu3Var.c(qd2Var, 300L);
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
    public final void t(co9 co9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = dg2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ov6 ov6Var = (ov6) co9Var.a;
        ov6Var.setTag(Integer.valueOf(i));
        ov6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var = new ov6(this.c, 6, 2, false, null);
        m7c.h(j6c.X5, null, ov6Var);
        return new co9(ov6Var);
    }
}
