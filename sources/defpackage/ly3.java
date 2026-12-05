package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ly3 extends sd9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final ny3 s;
    public final zx3 c = new zx3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public ly3(ny3 ny3Var) {
        this.s = ny3Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        ny3 ny3Var = this.s;
        ArrayList arrayList = ny3Var.n;
        ArrayList arrayList2 = ny3Var.h;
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
        ny3 ny3Var = this.s;
        ez3 ez3Var = ny3Var.r;
        if (!this.r) {
            this.r = true;
            ny3Var.d.c(true);
            if (this.d >= 0) {
                int i = ez3.y1;
                ConnectionsManager.getInstance(ez3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = ez3.y1;
                TLObject c2 = kh7.s1(ez3Var.a).c2(kh7.s1(ez3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = ez3.y1;
                    tL_contacts_resolveUsername.username = kh7.s1(ez3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(ez3Var.a).sendRequest(tL_contacts_resolveUsername, new gf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = ez3.y1;
            tL_messages_getInlineBotResults.bot = kh7.s1(ez3Var.a).q1(this.f);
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
            ak7.a0(ez3Var.a).N(str4, new tj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        ny3 ny3Var = this.s;
        xy3 xy3Var = ny3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                ez3 ez3Var = ny3Var.r;
                int i = ez3.y1;
                ConnectionsManager.getInstance(ez3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        zx3 zx3Var = this.c;
        pl.r(zx3Var);
        if (TextUtils.isEmpty(str)) {
            ny3Var.n.clear();
            xy3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        xy3Var.c(true);
        pl.f3(zx3Var, 1500L);
    }

    public final void H(boolean z) {
        ny3 ny3Var = this.s;
        ArrayList arrayList = ny3Var.h;
        arrayList.clear();
        ez3 ez3Var = ny3Var.r;
        int i = ez3.y1;
        arrayList.addAll(new ArrayList(sw6.d0(ez3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        ny3 ny3Var = this.s;
        ArrayList arrayList = ny3Var.n;
        ArrayList arrayList2 = ny3Var.h;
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
        ny3 ny3Var = this.s;
        ArrayList arrayList = ny3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!ny3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ge9(-1, (int) this.s.r.n1));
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
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        ny3 ny3Var = this.s;
        if (i == 0) {
            view = new View(ny3Var.getContext());
        } else if (i == 1) {
            Context context = ny3Var.getContext();
            ez3 ez3Var = ny3Var.r;
            int i2 = ez3.y1;
            bbb bbbVar = new bbb(context, false, false, ez3Var.H0, false);
            bbbVar.a(0, ag6.M0(2131750791, null));
            ge9 ge9Var = new ge9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ge9Var).topMargin = pl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) ge9Var).bottomMargin = pl.M(5.5f);
            bbbVar.setLayoutParams(ge9Var);
            view = bbbVar;
        } else {
            sy2 sy2Var = new sy2(ny3Var.getContext());
            sy2Var.getPhotoImage().m0(7);
            if (sy2Var.e0 == null) {
                u51 u51Var = new u51(sy2Var, 1.0f, 3.0f);
                u51Var.e = (byte) 120;
                sy2Var.e0 = u51Var;
            }
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new ue9(view);
    }
}
