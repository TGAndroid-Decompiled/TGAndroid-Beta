package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class bc2 extends sd9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ac2 f;
    public final cc2 h;

    public bc2(cc2 cc2Var, Context context) {
        this.h = cc2Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        cc2 cc2Var = this.h;
        if (!cc2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (cc2Var.b.getAdapter() == cc2Var.e) {
            cc2Var.d.c();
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
        vq3 vq3Var = Utilities.g;
        ac2 ac2Var = new ac2(this, str, (byte) 0);
        this.f = ac2Var;
        vq3Var.c(ac2Var, 300L);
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
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = ne2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        wn6 wn6Var = (wn6) ue9Var.a;
        wn6Var.setTag(Integer.valueOf(i));
        wn6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        wn6 wn6Var = new wn6(this.c, 6, 2, false, null);
        jwb.h(lvb.d6, null, wn6Var);
        return new ue9(wn6Var);
    }
}
