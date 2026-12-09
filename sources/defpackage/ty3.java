package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ty3 extends gf9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final vy3 s;
    public final ux3 c = new ux3(this, (byte) 3);
    public int d = -1;
    public boolean r = false;

    public ty3(vy3 vy3Var) {
        this.s = vy3Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        vy3 vy3Var = this.s;
        ArrayList arrayList = vy3Var.n;
        ArrayList arrayList2 = vy3Var.h;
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
        vy3 vy3Var = this.s;
        mz3 mz3Var = vy3Var.r;
        if (!this.r) {
            this.r = true;
            vy3Var.d.c(true);
            if (this.d >= 0) {
                int i = mz3.y1;
                ConnectionsManager.getInstance(mz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = mz3.y1;
                TLObject c2 = xi7.s1(mz3Var.a).c2(xi7.s1(mz3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = mz3.y1;
                    tL_contacts_resolveUsername.username = xi7.s1(mz3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(mz3Var.a).sendRequest(tL_contacts_resolveUsername, new tf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = mz3.y1;
            tL_messages_getInlineBotResults.bot = xi7.s1(mz3Var.a).q1(this.f);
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
            ml7.a0(mz3Var.a).N(str4, new ek1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        vy3 vy3Var = this.s;
        fz3 fz3Var = vy3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                mz3 mz3Var = vy3Var.r;
                int i = mz3.y1;
                ConnectionsManager.getInstance(mz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        ux3 ux3Var = this.c;
        bm.r(ux3Var);
        if (TextUtils.isEmpty(str)) {
            vy3Var.n.clear();
            fz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        fz3Var.c(true);
        bm.g3(ux3Var, 1500L);
    }

    public final void H(boolean z) {
        vy3 vy3Var = this.s;
        ArrayList arrayList = vy3Var.h;
        arrayList.clear();
        mz3 mz3Var = vy3Var.r;
        int i = mz3.y1;
        arrayList.addAll(new ArrayList(dy6.d0(mz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        vy3 vy3Var = this.s;
        ArrayList arrayList = vy3Var.n;
        ArrayList arrayList2 = vy3Var.h;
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
        vy3 vy3Var = this.s;
        ArrayList arrayList = vy3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!vy3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new uf9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            cz2 cz2Var = (cz2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                cz2Var.getClass();
                cz2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                cz2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        vy3 vy3Var = this.s;
        if (i == 0) {
            view = new View(vy3Var.getContext());
        } else if (i == 1) {
            Context context = vy3Var.getContext();
            mz3 mz3Var = vy3Var.r;
            int i2 = mz3.y1;
            fcb fcbVar = new fcb(context, false, false, mz3Var.H0, false);
            fcbVar.a(0, kh6.M0(2131750792, null));
            uf9 uf9Var = new uf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) uf9Var).topMargin = bm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) uf9Var).bottomMargin = bm.M(5.5f);
            fcbVar.setLayoutParams(uf9Var);
            view = fcbVar;
        } else {
            cz2 cz2Var = new cz2(vy3Var.getContext());
            cz2Var.getPhotoImage().m0(7);
            if (cz2Var.e0 == null) {
                e61 e61Var = new e61(cz2Var, 1.0f, 3.0f);
                e61Var.e = (byte) 120;
                cz2Var.e0 = e61Var;
            }
            cz2Var.setIsKeyboard(true);
            cz2Var.setCanPreviewGif(true);
            view = cz2Var;
        }
        return new ig9(view);
    }
}
