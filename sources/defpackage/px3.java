package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class px3 extends tb9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final rx3 s;
    public final zw3 c = new zw3(this, (byte) 2);
    public int d = -1;
    public boolean r = false;

    public px3(rx3 rx3Var) {
        this.s = rx3Var;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (zc9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        rx3 rx3Var = this.s;
        ArrayList arrayList = rx3Var.n;
        ArrayList arrayList2 = rx3Var.h;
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
        rx3 rx3Var = this.s;
        iy3 iy3Var = rx3Var.r;
        if (!this.r) {
            this.r = true;
            rx3Var.d.c(true);
            if (this.d >= 0) {
                int i = iy3.y1;
                ConnectionsManager.getInstance(iy3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = iy3.y1;
                TLObject c2 = fg7.s1(iy3Var.a).c2(fg7.s1(iy3Var.a).p3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = iy3.y1;
                    tL_contacts_resolveUsername.username = fg7.s1(iy3Var.a).p3;
                    this.d = ConnectionsManager.getInstance(iy3Var.a).sendRequest(tL_contacts_resolveUsername, new xe(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = iy3.y1;
            tL_messages_getInlineBotResults.bot = fg7.s1(iy3Var.a).q1(this.f);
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
            vi7.a0(iy3Var.a).N(str4, new gj1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        rx3 rx3Var = this.s;
        by3 by3Var = rx3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                iy3 iy3Var = rx3Var.r;
                int i = iy3.y1;
                ConnectionsManager.getInstance(iy3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        zw3 zw3Var = this.c;
        gl.r(zw3Var);
        if (TextUtils.isEmpty(str)) {
            rx3Var.n.clear();
            by3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        by3Var.c(true);
        gl.e3(zw3Var, 1500L);
    }

    public final void H(boolean z) {
        rx3 rx3Var = this.s;
        ArrayList arrayList = rx3Var.h;
        arrayList.clear();
        iy3 iy3Var = rx3Var.r;
        int i = iy3.y1;
        arrayList.addAll(new ArrayList(nv6.d0(iy3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        rx3 rx3Var = this.s;
        ArrayList arrayList = rx3Var.n;
        ArrayList arrayList2 = rx3Var.h;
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
        rx3 rx3Var = this.s;
        ArrayList arrayList = rx3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!rx3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new lc9(-1, (int) this.s.r.n1));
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
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        rx3 rx3Var = this.s;
        if (i == 0) {
            view = new View(rx3Var.getContext());
        } else if (i == 1) {
            Context context = rx3Var.getContext();
            iy3 iy3Var = rx3Var.r;
            int i2 = iy3.y1;
            v8b v8bVar = new v8b(context, false, false, iy3Var.H0, false);
            v8bVar.a(0, ue6.M0(2131750791, null));
            lc9 lc9Var = new lc9(-1, -2);
            ((ViewGroup.MarginLayoutParams) lc9Var).topMargin = gl.M(2.5f);
            ((ViewGroup.MarginLayoutParams) lc9Var).bottomMargin = gl.M(5.5f);
            v8bVar.setLayoutParams(lc9Var);
            view = v8bVar;
        } else {
            zx2 zx2Var = new zx2(rx3Var.getContext());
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
        return new zc9(view);
    }
}
