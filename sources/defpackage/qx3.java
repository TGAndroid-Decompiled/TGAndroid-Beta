package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qx3 extends sb9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final sx3 s;
    public final px3 c = new px3(this, (byte) 0);
    public int d = -1;
    public boolean r = false;

    public qx3(sx3 sx3Var) {
        this.s = sx3Var;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        sx3 sx3Var = this.s;
        ArrayList arrayList = sx3Var.n;
        ArrayList arrayList2 = sx3Var.h;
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
        sx3 sx3Var = this.s;
        jy3 jy3Var = sx3Var.r;
        if (!this.r) {
            this.r = true;
            sx3Var.d.c(true);
            if (this.d >= 0) {
                int i = jy3.y1;
                ConnectionsManager.getInstance(jy3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = jy3.y1;
                TLObject c2 = fg7.s1(jy3Var.a).c2(fg7.s1(jy3Var.a).p3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = jy3.y1;
                    tL_contacts_resolveUsername.username = fg7.s1(jy3Var.a).p3;
                    this.d = ConnectionsManager.getInstance(jy3Var.a).sendRequest(tL_contacts_resolveUsername, new xe(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = jy3.y1;
            tL_messages_getInlineBotResults.bot = fg7.s1(jy3Var.a).q1(this.f);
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
            vi7.a0(jy3Var.a).N(str4, new gj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        sx3 sx3Var = this.s;
        cy3 cy3Var = sx3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                jy3 jy3Var = sx3Var.r;
                int i = jy3.y1;
                ConnectionsManager.getInstance(jy3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        px3 px3Var = this.c;
        gl.r(px3Var);
        if (TextUtils.isEmpty(str)) {
            sx3Var.n.clear();
            cy3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        cy3Var.c(true);
        gl.e3(px3Var, 1500L);
    }

    public final void H(boolean z) {
        sx3 sx3Var = this.s;
        ArrayList arrayList = sx3Var.h;
        arrayList.clear();
        jy3 jy3Var = sx3Var.r;
        int i = jy3.y1;
        arrayList.addAll(new ArrayList(ov6.d0(jy3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        sx3 sx3Var = this.s;
        ArrayList arrayList = sx3Var.n;
        ArrayList arrayList2 = sx3Var.h;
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
        sx3 sx3Var = this.s;
        ArrayList arrayList = sx3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!sx3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new kc9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            zx2 zx2Var = (zx2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                zx2Var.getClass();
                zx2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                zx2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        sx3 sx3Var = this.s;
        if (i == 0) {
            view = new View(sx3Var.getContext());
        } else if (i == 1) {
            Context context = sx3Var.getContext();
            jy3 jy3Var = sx3Var.r;
            int i2 = jy3.y1;
            u8b u8bVar = new u8b(context, false, false, jy3Var.H0, false);
            u8bVar.a(0, ve6.M0(2131750791, null));
            kc9 kc9Var = new kc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) kc9Var).topMargin = gl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) kc9Var).bottomMargin = gl.M(5.5f);
            u8bVar.setLayoutParams(kc9Var);
            view = u8bVar;
        } else {
            zx2 zx2Var = new zx2(sx3Var.getContext());
            zx2Var.getPhotoImage().m0(7);
            if (zx2Var.e0 == null) {
                h51 h51Var = new h51(zx2Var, 1.0f, 3.0f);
                h51Var.e = (byte) 120;
                zx2Var.e0 = h51Var;
            }
            zx2Var.setIsKeyboard(true);
            zx2Var.setCanPreviewGif(true);
            view = zx2Var;
        }
        return new yc9(view);
    }
}
