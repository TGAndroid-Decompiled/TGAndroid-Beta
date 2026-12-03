package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ky3 extends lc9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final my3 s;
    public final yx3 c = new yx3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public ky3(my3 my3Var) {
        this.s = my3Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        my3 my3Var = this.s;
        ArrayList arrayList = my3Var.n;
        ArrayList arrayList2 = my3Var.h;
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
        my3 my3Var = this.s;
        dz3 dz3Var = my3Var.r;
        if (!this.r) {
            this.r = true;
            my3Var.d.c(true);
            if (this.d >= 0) {
                int i = dz3.y1;
                ConnectionsManager.getInstance(dz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = dz3.y1;
                TLObject c2 = ah7.s1(dz3Var.a).c2(ah7.s1(dz3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = dz3.y1;
                    tL_contacts_resolveUsername.username = ah7.s1(dz3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(dz3Var.a).sendRequest(tL_contacts_resolveUsername, new gf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = dz3.y1;
            tL_messages_getInlineBotResults.bot = ah7.s1(dz3Var.a).q1(this.f);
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
            pj7.a0(dz3Var.a).N(str4, new uj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        my3 my3Var = this.s;
        wy3 wy3Var = my3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                dz3 dz3Var = my3Var.r;
                int i = dz3.y1;
                ConnectionsManager.getInstance(dz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        yx3 yx3Var = this.c;
        pl.r(yx3Var);
        if (TextUtils.isEmpty(str)) {
            my3Var.n.clear();
            wy3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        wy3Var.c(true);
        pl.f3(yx3Var, 1500L);
    }

    public final void H(boolean z) {
        my3 my3Var = this.s;
        ArrayList arrayList = my3Var.h;
        arrayList.clear();
        dz3 dz3Var = my3Var.r;
        int i = dz3.y1;
        arrayList.addAll(new ArrayList(iw6.d0(dz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        my3 my3Var = this.s;
        ArrayList arrayList = my3Var.n;
        ArrayList arrayList2 = my3Var.h;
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
        my3 my3Var = this.s;
        ArrayList arrayList = my3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!my3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bd9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            ty2 ty2Var = (ty2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                ty2Var.getClass();
                ty2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                ty2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        my3 my3Var = this.s;
        if (i == 0) {
            view = new View(my3Var.getContext());
        } else if (i == 1) {
            Context context = my3Var.getContext();
            dz3 dz3Var = my3Var.r;
            int i2 = dz3.y1;
            o9b o9bVar = new o9b(context, false, false, dz3Var.H0, false);
            o9bVar.a(0, qf6.M0(2131750791, null));
            bd9 bd9Var = new bd9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = pl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin = pl.M(5.5f);
            o9bVar.setLayoutParams(bd9Var);
            view = o9bVar;
        } else {
            ty2 ty2Var = new ty2(my3Var.getContext());
            ty2Var.getPhotoImage().m0(7);
            if (ty2Var.e0 == null) {
                u51 u51Var = new u51(ty2Var, 1.0f, 3.0f);
                u51Var.e = (byte) 120;
                ty2Var.e0 = u51Var;
            }
            ty2Var.setIsKeyboard(true);
            ty2Var.setCanPreviewGif(true);
            view = ty2Var;
        }
        return new pd9(view);
    }
}
