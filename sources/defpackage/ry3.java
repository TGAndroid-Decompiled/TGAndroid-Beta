package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ry3 extends xe9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final ty3 s;
    public final fy3 c = new fy3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public ry3(ty3 ty3Var) {
        this.s = ty3Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        ty3 ty3Var = this.s;
        ArrayList arrayList = ty3Var.n;
        ArrayList arrayList2 = ty3Var.h;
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
        ty3 ty3Var = this.s;
        kz3 kz3Var = ty3Var.r;
        if (!this.r) {
            this.r = true;
            ty3Var.d.c(true);
            if (this.d >= 0) {
                int i = kz3.y1;
                ConnectionsManager.getInstance(kz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = kz3.y1;
                TLObject c2 = li7.s1(kz3Var.a).c2(li7.s1(kz3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = kz3.y1;
                    tL_contacts_resolveUsername.username = li7.s1(kz3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(kz3Var.a).sendRequest(tL_contacts_resolveUsername, new sf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = kz3.y1;
            tL_messages_getInlineBotResults.bot = li7.s1(kz3Var.a).q1(this.f);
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
            zk7.a0(kz3Var.a).N(str4, new bk1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        ty3 ty3Var = this.s;
        dz3 dz3Var = ty3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                kz3 kz3Var = ty3Var.r;
                int i = kz3.y1;
                ConnectionsManager.getInstance(kz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        fy3 fy3Var = this.c;
        am.r(fy3Var);
        if (TextUtils.isEmpty(str)) {
            ty3Var.n.clear();
            dz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        dz3Var.c(true);
        am.g3(fy3Var, 1500L);
    }

    public final void H(boolean z) {
        ty3 ty3Var = this.s;
        ArrayList arrayList = ty3Var.h;
        arrayList.clear();
        kz3 kz3Var = ty3Var.r;
        int i = kz3.y1;
        arrayList.addAll(new ArrayList(rx6.d0(kz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        ty3 ty3Var = this.s;
        ArrayList arrayList = ty3Var.n;
        ArrayList arrayList2 = ty3Var.h;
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
        ty3 ty3Var = this.s;
        ArrayList arrayList = ty3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!ty3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new lf9(-1, (int) this.s.r.n1));
        } else if (i2 == 2) {
            zy2 zy2Var = (zy2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                zy2Var.getClass();
                zy2Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                zy2Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        ty3 ty3Var = this.s;
        if (i == 0) {
            view = new View(ty3Var.getContext());
        } else if (i == 1) {
            Context context = ty3Var.getContext();
            kz3 kz3Var = ty3Var.r;
            int i2 = kz3.y1;
            bcb bcbVar = new bcb(context, false, false, kz3Var.H0, false);
            bcbVar.a(0, jh6.M0(2131750793, null));
            lf9 lf9Var = new lf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) lf9Var).topMargin = am.M(2.5f);
            ((ViewGroup.MarginLayoutParams) lf9Var).bottomMargin = am.M(5.5f);
            bcbVar.setLayoutParams(lf9Var);
            view = bcbVar;
        } else {
            zy2 zy2Var = new zy2(ty3Var.getContext());
            zy2Var.getPhotoImage().m0(7);
            if (zy2Var.e0 == null) {
                e61 e61Var = new e61(zy2Var, 1.0f, 3.0f);
                e61Var.e = (byte) 120;
                zy2Var.e0 = e61Var;
            }
            zy2Var.setIsKeyboard(true);
            zy2Var.setCanPreviewGif(true);
            view = zy2Var;
        }
        return new zf9(view);
    }
}
