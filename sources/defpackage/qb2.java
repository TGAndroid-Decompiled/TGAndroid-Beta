package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class qb2 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pb2 f;
    public final rb2 h;

    public qb2(rb2 rb2Var, Context context) {
        this.h = rb2Var;
        this.c = context;
    }

    @Override
    public final void A(xa9 xa9Var) {
        View view = xa9Var.a;
        if (view instanceof ll6) {
            ((ll6) view).a();
        }
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E(ArrayList arrayList, ArrayList arrayList2) {
        rb2 rb2Var = this.h;
        if (!rb2Var.O) {
            return;
        }
        this.d = arrayList;
        this.e = arrayList2;
        if (rb2Var.b.getAdapter() == rb2Var.e) {
            rb2Var.d.c();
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
        aq3 aq3Var = Utilities.g;
        pb2 pb2Var = new pb2(this, str, (byte) 0);
        this.f = pb2Var;
        aq3Var.d(pb2Var, 300L);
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
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Chat chat = (TLRPC.Chat) this.d.get(i);
        String K = de2.K(chat, false);
        CharSequence charSequence = (CharSequence) this.e.get(i);
        CharSequence charSequence2 = null;
        if (charSequence != null && !TextUtils.isEmpty(K)) {
            if (charSequence.toString().startsWith("@" + K)) {
                charSequence2 = charSequence;
                charSequence = null;
            }
        }
        ll6 ll6Var = (ll6) xa9Var.a;
        ll6Var.setTag(Integer.valueOf(i));
        ll6Var.c(chat, charSequence, charSequence2, false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ll6 ll6Var = new ll6(this.c, 6, 2, false, null);
        asb.h(brb.d6, null, ll6Var);
        return new xa9(ll6Var);
    }
}
