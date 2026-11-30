package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ow3 extends k99 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final qw3 s;
    public final ih3 c = new ih3(this, (byte) 29);
    public int d = -1;
    public boolean r = false;

    public ow3(qw3 qw3Var) {
        this.s = qw3Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        qw3 qw3Var = this.s;
        ArrayList arrayList = qw3Var.n;
        ArrayList arrayList2 = qw3Var.h;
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
        qw3 qw3Var = this.s;
        ix3 ix3Var = qw3Var.r;
        if (!this.r) {
            this.r = true;
            qw3Var.d.c(true);
            if (this.d >= 0) {
                int i = ix3.C1;
                ConnectionsManager.getInstance(ix3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = ix3.C1;
                TLObject c2 = ce7.s1(ix3Var.a).c2(ce7.s1(ix3Var.a).p3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = ix3.C1;
                    tL_contacts_resolveUsername.username = ce7.s1(ix3Var.a).p3;
                    this.d = ConnectionsManager.getInstance(ix3Var.a).sendRequest(tL_contacts_resolveUsername, new xe(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = ix3.C1;
            tL_messages_getInlineBotResults.bot = ce7.s1(ix3Var.a).q1(this.f);
            String str = this.e;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            tL_messages_getInlineBotResults.query = str;
            boolean isEmpty = TextUtils.isEmpty(this.h);
            String str3 = this.h;
            if (str3 != null) {
                str2 = str3;
            }
            tL_messages_getInlineBotResults.offset = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = "gif_search_" + tL_messages_getInlineBotResults.query + "_" + tL_messages_getInlineBotResults.offset;
            rg7.a0(ix3Var.a).N(str4, new ui1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        qw3 qw3Var = this.s;
        bx3 bx3Var = qw3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                ix3 ix3Var = qw3Var.r;
                int i = ix3.C1;
                ConnectionsManager.getInstance(ix3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        ih3 ih3Var = this.c;
        gl.r(ih3Var);
        if (TextUtils.isEmpty(str)) {
            qw3Var.n.clear();
            bx3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        bx3Var.c(true);
        gl.e3(ih3Var, 1500L);
    }

    public final void H(boolean z) {
        qw3 qw3Var = this.s;
        ArrayList arrayList = qw3Var.h;
        arrayList.clear();
        ix3 ix3Var = qw3Var.r;
        int i = ix3.C1;
        arrayList.addAll(new ArrayList(ot6.d0(ix3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        qw3 qw3Var = this.s;
        ArrayList arrayList = qw3Var.n;
        ArrayList arrayList2 = qw3Var.h;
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
        qw3 qw3Var = this.s;
        ArrayList arrayList = qw3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!qw3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new z99(-1, (int) this.s.r.r1));
        } else if (i2 == 2) {
            ex2 ex2Var = (ex2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                ex2Var.getClass();
                ex2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                ex2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        qw3 qw3Var = this.s;
        if (i == 0) {
            view = new View(qw3Var.getContext());
        } else if (i == 1) {
            Context context = qw3Var.getContext();
            ix3 ix3Var = qw3Var.r;
            int i2 = ix3.C1;
            j6b j6bVar = new j6b(context, false, false, ix3Var.J0, false);
            j6bVar.a(0, sc6.M0(2131750791, null));
            z99 z99Var = new z99(-1, -2);
            ((ViewGroup.MarginLayoutParams) z99Var).topMargin = gl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) z99Var).bottomMargin = gl.M(5.5f);
            j6bVar.setLayoutParams(z99Var);
            view = j6bVar;
        } else {
            ex2 ex2Var = new ex2(qw3Var.getContext());
            ex2Var.getPhotoImage().m0(7);
            if (ex2Var.e0 == null) {
                w41 w41Var = new w41(ex2Var, 1.0f, 3.0f);
                w41Var.e = (byte) 120;
                ex2Var.e0 = w41Var;
            }
            ex2Var.setIsKeyboard(true);
            ex2Var.setCanPreviewGif(true);
            view = ex2Var;
        }
        return new na9(view);
    }
}
