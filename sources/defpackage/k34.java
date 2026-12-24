package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public final class k34 extends to9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final m34 s;
    public final j24 c = new j24(this, (byte) 4);
    public int d = -1;
    public boolean r = false;

    public k34(m34 m34Var) {
        this.s = m34Var;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        m34 m34Var = this.s;
        ArrayList arrayList = m34Var.n;
        ArrayList arrayList2 = m34Var.h;
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            i2 -= arrayList2.size();
        }
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
                i2--;
            }
            if (i2 >= 0 && i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
            return null;
        }
        return null;
    }

    public final void F() {
        m34 m34Var = this.s;
        d44 d44Var = m34Var.r;
        if (!this.r) {
            this.r = true;
            m34Var.d.c(true);
            if (this.d >= 0) {
                int i = d44.B1;
                ConnectionsManager.getInstance(d44Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = d44.B1;
                TLObject f2 = pq7.v1(d44Var.a).f2(pq7.v1(d44Var.a).u3);
                if (f2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) f2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    int i3 = d44.B1;
                    tLMethod_contacts_resolveUsername.username = pq7.v1(d44Var.a).u3;
                    this.d = ConnectionsManager.getInstance(d44Var.a).sendRequest(tLMethod_contacts_resolveUsername, new ug(this, (byte) 22));
                    return;
                }
                return;
            }
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            int i4 = d44.B1;
            tLMethod_messages_getInlineBotResults.bot = pq7.v1(d44Var.a).t1(this.f);
            String str = this.e;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            tLMethod_messages_getInlineBotResults.query = str;
            boolean isEmpty = TextUtils.isEmpty(this.h);
            String str3 = this.h;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod_messages_getInlineBotResults.offset = str2;
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = "gif_search_" + tLMethod_messages_getInlineBotResults.query + "_" + tLMethod_messages_getInlineBotResults.offset;
            et7.a0(d44Var.a).N(str4, new zl1(this, isEmpty, tLMethod_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        m34 m34Var = this.s;
        w34 w34Var = m34Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                d44 d44Var = m34Var.r;
                int i = d44.B1;
                ConnectionsManager.getInstance(d44Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        j24 j24Var = this.c;
        cn.r(j24Var);
        if (TextUtils.isEmpty(str)) {
            m34Var.n.clear();
            w34Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        w34Var.c(true);
        cn.h3(j24Var, 1500L);
    }

    public final void H(boolean z) {
        m34 m34Var = this.s;
        ArrayList arrayList = m34Var.h;
        arrayList.clear();
        d44 d44Var = m34Var.r;
        int i = d44.B1;
        arrayList.addAll(new ArrayList(x57.e0(d44Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        m34 m34Var = this.s;
        ArrayList arrayList = m34Var.n;
        ArrayList arrayList2 = m34Var.h;
        int i2 = 0;
        if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
            i = arrayList2.size();
        } else {
            i = 0;
        }
        int i3 = i + 1;
        if (!arrayList.isEmpty()) {
            if (!arrayList2.isEmpty() && TextUtils.isEmpty(this.e)) {
                i2 = 1;
            }
            i2 += arrayList.size();
        }
        return i3 + i2;
    }

    @Override
    public final int d(int i) {
        m34 m34Var = this.s;
        ArrayList arrayList = m34Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!m34Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new hp9(-1, (int) this.s.r.q1));
        } else if (i2 == 2) {
            t13 t13Var = (t13) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                t13Var.getClass();
                t13Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                t13Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        m34 m34Var = this.s;
        if (i == 0) {
            view = new View(m34Var.getContext());
        } else if (i == 1) {
            Context context = m34Var.getContext();
            d44 d44Var = m34Var.r;
            int i2 = d44.B1;
            knb knbVar = new knb(context, false, false, d44Var.K0, false);
            knbVar.a(0, xo6.M0(2131750757, null));
            hp9 hp9Var = new hp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) hp9Var).topMargin = cn.M(2.5f);
            ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin = cn.M(5.5f);
            knbVar.setLayoutParams(hp9Var);
            view = knbVar;
        } else {
            t13 t13Var = new t13(m34Var.getContext());
            t13Var.getPhotoImage().l0(7);
            if (t13Var.h0 == null) {
                v71 v71Var = new v71(t13Var, 1.0f, 3.0f);
                v71Var.e = (byte) 120;
                t13Var.h0 = v71Var;
            }
            t13Var.setIsKeyboard(true);
            t13Var.setCanPreviewGif(true);
            view = t13Var;
        }
        return new vp9(view);
    }
}
