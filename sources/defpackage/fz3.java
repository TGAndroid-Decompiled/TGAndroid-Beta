package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fz3 extends zf9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final hz3 s;
    public final ty3 c = new ty3(this, (byte) 1);
    public int d = -1;
    public boolean r = false;

    public fz3(hz3 hz3Var) {
        this.s = hz3Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        hz3 hz3Var = this.s;
        ArrayList arrayList = hz3Var.n;
        ArrayList arrayList2 = hz3Var.h;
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
        hz3 hz3Var = this.s;
        yz3 yz3Var = hz3Var.r;
        if (!this.r) {
            this.r = true;
            hz3Var.d.c(true);
            if (this.d >= 0) {
                int i = yz3.y1;
                ConnectionsManager.getInstance(yz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = yz3.y1;
                TLObject c2 = ij7.s1(yz3Var.a).c2(ij7.s1(yz3Var.a).r3);
                if (c2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) c2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    int i3 = yz3.y1;
                    tL_contacts_resolveUsername.username = ij7.s1(yz3Var.a).r3;
                    this.d = ConnectionsManager.getInstance(yz3Var.a).sendRequest(tL_contacts_resolveUsername, new tf(this, (byte) 22));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            int i4 = yz3.y1;
            tL_messages_getInlineBotResults.bot = ij7.s1(yz3Var.a).q1(this.f);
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
            wl7.a0(yz3Var.a).N(str4, new ek1(this, isEmpty, tL_messages_getInlineBotResults, str4));
        }
    }

    public final void G(String str) {
        hz3 hz3Var = this.s;
        rz3 rz3Var = hz3Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                yz3 yz3Var = hz3Var.r;
                int i = yz3.y1;
                ConnectionsManager.getInstance(yz3Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        ty3 ty3Var = this.c;
        bm.r(ty3Var);
        if (TextUtils.isEmpty(str)) {
            hz3Var.n.clear();
            rz3Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        rz3Var.c(true);
        bm.g3(ty3Var, 1500L);
    }

    public final void H(boolean z) {
        hz3 hz3Var = this.s;
        ArrayList arrayList = hz3Var.h;
        arrayList.clear();
        yz3 yz3Var = hz3Var.r;
        int i = yz3.y1;
        arrayList.addAll(new ArrayList(my6.d0(yz3Var.a).j0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        hz3 hz3Var = this.s;
        ArrayList arrayList = hz3Var.n;
        ArrayList arrayList2 = hz3Var.h;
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
        hz3 hz3Var = this.s;
        ArrayList arrayList = hz3Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!hz3Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new ng9(-1, (int) this.s.r.n1));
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
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        hz3 hz3Var = this.s;
        if (i == 0) {
            view = new View(hz3Var.getContext());
        } else if (i == 1) {
            Context context = hz3Var.getContext();
            yz3 yz3Var = hz3Var.r;
            int i2 = yz3.y1;
            odb odbVar = new odb(context, false, false, yz3Var.H0, false);
            odbVar.a(0, fi6.M0(2131750793, null));
            ng9 ng9Var = new ng9(-1, -2);
            ((ViewGroup.MarginLayoutParams) ng9Var).topMargin = bm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) ng9Var).bottomMargin = bm.M(5.5f);
            odbVar.setLayoutParams(ng9Var);
            view = odbVar;
        } else {
            mz2 mz2Var = new mz2(hz3Var.getContext());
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
        return new bh9(view);
    }
}
