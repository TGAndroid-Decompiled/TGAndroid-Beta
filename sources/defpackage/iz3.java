package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iz3 extends dg9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final kz3 s;
    public final wy3 c = new wy3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public iz3(kz3 kz3Var) {
        this.s = kz3Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        kz3 kz3Var = this.s;
        ArrayList arrayList = kz3Var.n;
        ArrayList arrayList2 = kz3Var.h;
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
        kz3 kz3Var = this.s;
        b04 b04Var = kz3Var.r;
        if (!this.r) {
            this.r = true;
            kz3Var.d.c(true);
            if (this.d >= 0) {
                int i = b04.y1;
                ConnectionsManager.getInstance(b04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = b04.y1;
                TLObject c2 = mj7.s1(b04Var.a).c2(mj7.s1(b04Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = b04.y1;
                    tL_contacts_resolveUsername.username = mj7.s1(b04Var.a).r3;
                    this.d = ConnectionsManager.getInstance(b04Var.a).sendRequest(tL_contacts_resolveUsername, new tf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = b04.y1;
            tL_messages_getInlineBotResults.bot = mj7.s1(b04Var.a).q1(this.f);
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
            am7.a0(b04Var.a).N(str4, new ek1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        kz3 kz3Var = this.s;
        uz3 uz3Var = kz3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                b04 b04Var = kz3Var.r;
                int i = b04.y1;
                ConnectionsManager.getInstance(b04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        wy3 wy3Var = this.c;
        bm.r(wy3Var);
        if (TextUtils.isEmpty(str)) {
            kz3Var.n.clear();
            uz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        uz3Var.c(true);
        bm.g3(wy3Var, 1500L);
    }

    public final void H(boolean z) {
        kz3 kz3Var = this.s;
        ArrayList arrayList = kz3Var.h;
        arrayList.clear();
        b04 b04Var = kz3Var.r;
        int i = b04.y1;
        arrayList.addAll(new ArrayList(qy6.d0(b04Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        kz3 kz3Var = this.s;
        ArrayList arrayList = kz3Var.n;
        ArrayList arrayList2 = kz3Var.h;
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
        kz3 kz3Var = this.s;
        ArrayList arrayList = kz3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!kz3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new rg9(-1, (int) this.s.r.n1));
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
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        kz3 kz3Var = this.s;
        if (i == 0) {
            view = new View(kz3Var.getContext());
        } else if (i == 1) {
            Context context = kz3Var.getContext();
            b04 b04Var = kz3Var.r;
            int i2 = b04.y1;
            sdb sdbVar = new sdb(context, false, false, b04Var.H0, false);
            sdbVar.a(0, ii6.M0(2131750793, null));
            rg9 rg9Var = new rg9(-1, -2);
            ((ViewGroup.MarginLayoutParams) rg9Var).topMargin = bm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) rg9Var).bottomMargin = bm.M(5.5f);
            sdbVar.setLayoutParams(rg9Var);
            view = sdbVar;
        } else {
            mz2 mz2Var = new mz2(kz3Var.getContext());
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
        return new fh9(view);
    }
}
