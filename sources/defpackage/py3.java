package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class py3 extends be9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final ry3 s;
    public final dy3 c = new dy3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public py3(ry3 ry3Var) {
        this.s = ry3Var;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        ry3 ry3Var = this.s;
        ArrayList arrayList = ry3Var.n;
        ArrayList arrayList2 = ry3Var.h;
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
        ry3 ry3Var = this.s;
        iz3 iz3Var = ry3Var.r;
        if (!this.r) {
            this.r = true;
            ry3Var.d.c(true);
            if (this.d >= 0) {
                int i = iz3.y1;
                ConnectionsManager.getInstance(iz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = iz3.y1;
                TLObject c2 = qh7.s1(iz3Var.a).c2(qh7.s1(iz3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = iz3.y1;
                    tL_contacts_resolveUsername.username = qh7.s1(iz3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(iz3Var.a).sendRequest(tL_contacts_resolveUsername, new nf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = iz3.y1;
            tL_messages_getInlineBotResults.bot = qh7.s1(iz3Var.a).q1(this.f);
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
            gk7.a0(iz3Var.a).N(str4, new zj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        ry3 ry3Var = this.s;
        bz3 bz3Var = ry3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                iz3 iz3Var = ry3Var.r;
                int i = iz3.y1;
                ConnectionsManager.getInstance(iz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        dy3 dy3Var = this.c;
        ul.r(dy3Var);
        if (TextUtils.isEmpty(str)) {
            ry3Var.n.clear();
            bz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        bz3Var.c(true);
        ul.f3(dy3Var, 1500L);
    }

    public final void H(boolean z) {
        ry3 ry3Var = this.s;
        ArrayList arrayList = ry3Var.h;
        arrayList.clear();
        iz3 iz3Var = ry3Var.r;
        int i = iz3.y1;
        arrayList.addAll(new ArrayList(yw6.d0(iz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        ry3 ry3Var = this.s;
        ArrayList arrayList = ry3Var.n;
        ArrayList arrayList2 = ry3Var.h;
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
        ry3 ry3Var = this.s;
        ArrayList arrayList = ry3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!ry3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new qe9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            xy2 xy2Var = (xy2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                xy2Var.getClass();
                xy2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                xy2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        ry3 ry3Var = this.s;
        if (i == 0) {
            view = new View(ry3Var.getContext());
        } else if (i == 1) {
            Context context = ry3Var.getContext();
            iz3 iz3Var = ry3Var.r;
            int i2 = iz3.y1;
            kbb kbbVar = new kbb(context, false, false, iz3Var.H0, false);
            kbbVar.a(0, fg6.M0(2131750792, null));
            qe9 qe9Var = new qe9(-1, -2);
            ((ViewGroup.MarginLayoutParams) qe9Var).topMargin = ul.M(2.5f);
            ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin = ul.M(5.5f);
            kbbVar.setLayoutParams(qe9Var);
            view = kbbVar;
        } else {
            xy2 xy2Var = new xy2(ry3Var.getContext());
            xy2Var.getPhotoImage().m0(7);
            if (xy2Var.e0 == null) {
                z51 z51Var = new z51(xy2Var, 1.0f, 3.0f);
                z51Var.e = (byte) 120;
                xy2Var.e0 = z51Var;
            }
            xy2Var.setIsKeyboard(true);
            xy2Var.setCanPreviewGif(true);
            view = xy2Var;
        }
        return new ef9(view);
    }
}
