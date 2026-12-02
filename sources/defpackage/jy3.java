package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jy3 extends lc9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final ly3 s;
    public final xx3 c = new xx3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public jy3(ly3 ly3Var) {
        this.s = ly3Var;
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
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.n;
        ArrayList arrayList2 = ly3Var.h;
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
        ly3 ly3Var = this.s;
        cz3 cz3Var = ly3Var.r;
        if (!this.r) {
            this.r = true;
            ly3Var.d.c(true);
            if (this.d >= 0) {
                int i = cz3.y1;
                ConnectionsManager.getInstance(cz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = cz3.y1;
                TLObject c2 = zg7.s1(cz3Var.a).c2(zg7.s1(cz3Var.a).p3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = cz3.y1;
                    tL_contacts_resolveUsername.username = zg7.s1(cz3Var.a).p3;
                    this.d = ConnectionsManager.getInstance(cz3Var.a).sendRequest(tL_contacts_resolveUsername, new ff(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = cz3.y1;
            tL_messages_getInlineBotResults.bot = zg7.s1(cz3Var.a).q1(this.f);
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
            pj7.a0(cz3Var.a).N(str4, new tj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        ly3 ly3Var = this.s;
        vy3 vy3Var = ly3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                cz3 cz3Var = ly3Var.r;
                int i = cz3.y1;
                ConnectionsManager.getInstance(cz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        xx3 xx3Var = this.c;
        ol.r(xx3Var);
        if (TextUtils.isEmpty(str)) {
            ly3Var.n.clear();
            vy3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        vy3Var.c(true);
        ol.e3(xx3Var, 1500L);
    }

    public final void H(boolean z) {
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.h;
        arrayList.clear();
        cz3 cz3Var = ly3Var.r;
        int i = cz3.y1;
        arrayList.addAll(new ArrayList(hw6.d0(cz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.n;
        ArrayList arrayList2 = ly3Var.h;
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
        ly3 ly3Var = this.s;
        ArrayList arrayList = ly3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!ly3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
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
            sy2 sy2Var = (sy2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                sy2Var.getClass();
                sy2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                sy2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        ly3 ly3Var = this.s;
        if (i == 0) {
            view = new View(ly3Var.getContext());
        } else if (i == 1) {
            Context context = ly3Var.getContext();
            cz3 cz3Var = ly3Var.r;
            int i2 = cz3.y1;
            o9b o9bVar = new o9b(context, false, false, cz3Var.H0, false);
            o9bVar.a(0, pf6.M0(2131750791, null));
            bd9 bd9Var = new bd9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bd9Var).topMargin = ol.M(2.5f);
            ((ViewGroup.MarginLayoutParams) bd9Var).bottomMargin = ol.M(5.5f);
            o9bVar.setLayoutParams(bd9Var);
            view = o9bVar;
        } else {
            sy2 sy2Var = new sy2(ly3Var.getContext());
            sy2Var.getPhotoImage().m0(7);
            if (sy2Var.e0 == null) {
                t51 t51Var = new t51(sy2Var, 1.0f, 3.0f);
                t51Var.e = (byte) 120;
                sy2Var.e0 = t51Var;
            }
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new pd9(view);
    }
}
