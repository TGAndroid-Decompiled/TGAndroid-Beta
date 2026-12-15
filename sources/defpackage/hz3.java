package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hz3 extends cg9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final jz3 s;
    public final vy3 c = new vy3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public hz3(jz3 jz3Var) {
        this.s = jz3Var;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.n;
        ArrayList arrayList2 = jz3Var.h;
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
        jz3 jz3Var = this.s;
        a04 a04Var = jz3Var.r;
        if (!this.r) {
            this.r = true;
            jz3Var.d.c(true);
            if (this.d >= 0) {
                int i = a04.y1;
                ConnectionsManager.getInstance(a04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = a04.y1;
                TLObject c2 = lj7.s1(a04Var.a).c2(lj7.s1(a04Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = a04.y1;
                    tL_contacts_resolveUsername.username = lj7.s1(a04Var.a).r3;
                    this.d = ConnectionsManager.getInstance(a04Var.a).sendRequest(tL_contacts_resolveUsername, new tf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = a04.y1;
            tL_messages_getInlineBotResults.bot = lj7.s1(a04Var.a).q1(this.f);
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
            zl7.a0(a04Var.a).N(str4, new ek1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        jz3 jz3Var = this.s;
        tz3 tz3Var = jz3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                a04 a04Var = jz3Var.r;
                int i = a04.y1;
                ConnectionsManager.getInstance(a04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        vy3 vy3Var = this.c;
        bm.r(vy3Var);
        if (TextUtils.isEmpty(str)) {
            jz3Var.n.clear();
            tz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        tz3Var.c(true);
        bm.g3(vy3Var, 1500L);
    }

    public final void H(boolean z) {
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.h;
        arrayList.clear();
        a04 a04Var = jz3Var.r;
        int i = a04.y1;
        arrayList.addAll(new ArrayList(py6.d0(a04Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.n;
        ArrayList arrayList2 = jz3Var.h;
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
        jz3 jz3Var = this.s;
        ArrayList arrayList = jz3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!jz3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new qg9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            mz2 mz2Var = (mz2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                mz2Var.getClass();
                mz2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                mz2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        jz3 jz3Var = this.s;
        if (i == 0) {
            view = new View(jz3Var.getContext());
        } else if (i == 1) {
            Context context = jz3Var.getContext();
            a04 a04Var = jz3Var.r;
            int i2 = a04.y1;
            rdb rdbVar = new rdb(context, false, false, a04Var.H0, false);
            rdbVar.a(0, hi6.M0(2131750793, null));
            qg9 qg9Var = new qg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) qg9Var).topMargin = bm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) qg9Var).bottomMargin = bm.M(5.5f);
            rdbVar.setLayoutParams(qg9Var);
            view = rdbVar;
        } else {
            mz2 mz2Var = new mz2(jz3Var.getContext());
            mz2Var.getPhotoImage().m0(7);
            if (mz2Var.e0 == null) {
                e61 e61Var = new e61(mz2Var, 1.0f, 3.0f);
                e61Var.e = (byte) 120;
                mz2Var.e0 = e61Var;
            }
            mz2Var.setIsKeyboard(true);
            mz2Var.setCanPreviewGif(true);
            view = mz2Var;
        }
        return new eh9(view);
    }
}
