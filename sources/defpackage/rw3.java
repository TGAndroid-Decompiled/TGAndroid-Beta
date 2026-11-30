package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rw3 extends qa9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final tw3 s;
    public final lh3 c = new lh3(this, (byte) 29);
    public int d = -1;
    public boolean r = false;

    public rw3(tw3 tw3Var) {
        this.s = tw3Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        tw3 tw3Var = this.s;
        ArrayList arrayList = tw3Var.n;
        ArrayList arrayList2 = tw3Var.h;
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
        tw3 tw3Var = this.s;
        lx3 lx3Var = tw3Var.r;
        if (!this.r) {
            this.r = true;
            tw3Var.d.c(true);
            if (this.d >= 0) {
                int i = lx3.C1;
                ConnectionsManager.getInstance(lx3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = lx3.C1;
                TLObject c2 = ef7.s1(lx3Var.a).c2(ef7.s1(lx3Var.a).p3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = lx3.C1;
                    tL_contacts_resolveUsername.username = ef7.s1(lx3Var.a).p3;
                    this.d = ConnectionsManager.getInstance(lx3Var.a).sendRequest(tL_contacts_resolveUsername, new ye(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = lx3.C1;
            tL_messages_getInlineBotResults.bot = ef7.s1(lx3Var.a).q1(this.f);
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
            uh7.a0(lx3Var.a).N(str4, new ui1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        tw3 tw3Var = this.s;
        ex3 ex3Var = tw3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                lx3 lx3Var = tw3Var.r;
                int i = lx3.C1;
                ConnectionsManager.getInstance(lx3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        lh3 lh3Var = this.c;
        hl.r(lh3Var);
        if (TextUtils.isEmpty(str)) {
            tw3Var.n.clear();
            ex3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        ex3Var.c(true);
        hl.e3(lh3Var, 1500L);
    }

    public final void H(boolean z) {
        tw3 tw3Var = this.s;
        ArrayList arrayList = tw3Var.h;
        arrayList.clear();
        lx3 lx3Var = tw3Var.r;
        int i = lx3.C1;
        arrayList.addAll(new ArrayList(qu6.d0(lx3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        tw3 tw3Var = this.s;
        ArrayList arrayList = tw3Var.n;
        ArrayList arrayList2 = tw3Var.h;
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
        tw3 tw3Var = this.s;
        ArrayList arrayList = tw3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!tw3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new gb9(-1, (int) this.s.r.r1));
        } else if (i2 == 2) {
            gx2 gx2Var = (gx2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                gx2Var.getClass();
                gx2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                gx2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        tw3 tw3Var = this.s;
        if (i == 0) {
            view = new View(tw3Var.getContext());
        } else if (i == 1) {
            Context context = tw3Var.getContext();
            lx3 lx3Var = tw3Var.r;
            int i2 = lx3.C1;
            p7b p7bVar = new p7b(context, false, false, lx3Var.J0, false);
            p7bVar.a(0, xd6.M0(2131750791, null));
            gb9 gb9Var = new gb9(-1, -2);
            ((ViewGroup.MarginLayoutParams) gb9Var).topMargin = hl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) gb9Var).bottomMargin = hl.M(5.5f);
            p7bVar.setLayoutParams(gb9Var);
            view = p7bVar;
        } else {
            gx2 gx2Var = new gx2(tw3Var.getContext());
            gx2Var.getPhotoImage().m0(7);
            if (gx2Var.e0 == null) {
                w41 w41Var = new w41(gx2Var, 1.0f, 3.0f);
                w41Var.e = (byte) 120;
                gx2Var.e0 = w41Var;
            }
            gx2Var.setIsKeyboard(true);
            gx2Var.setCanPreviewGif(true);
            view = gx2Var;
        }
        return new ub9(view);
    }
}
