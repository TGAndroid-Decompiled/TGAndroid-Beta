package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f34 extends no9 {
    public String e;
    public TLRPC.User f;
    public String h;
    public boolean n;
    public final h34 s;
    public final g24 c = new g24(this, (byte) 3);
    public int d = -1;
    public boolean r = false;

    public f34(h34 h34Var) {
        this.s = h34Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.n;
        ArrayList arrayList2 = h34Var.h;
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
        h34 h34Var = this.s;
        y34 y34Var = h34Var.r;
        if (!this.r) {
            this.r = true;
            h34Var.d.c(true);
            if (this.d >= 0) {
                int i = y34.B1;
                ConnectionsManager.getInstance(y34Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = y34.B1;
                TLObject g2 = kq7.w1(y34Var.a).g2(kq7.w1(y34Var.a).u3);
                if (g2 instanceof TLRPC.User) {
                    this.f = (TLRPC.User) g2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    ?? tLMethod = new TLMethod();
                    int i3 = y34.B1;
                    tLMethod.username = kq7.w1(y34Var.a).u3;
                    this.d = ConnectionsManager.getInstance(y34Var.a).sendRequest(tLMethod, new sg(this, (byte) 22));
                    return;
                }
                return;
            }
            ?? tLMethod2 = new TLMethod();
            int i4 = y34.B1;
            tLMethod2.bot = kq7.w1(y34Var.a).u1(this.f);
            String str = this.e;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            tLMethod2.query = str;
            boolean isEmpty = TextUtils.isEmpty(this.h);
            String str3 = this.h;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod2.offset = str2;
            tLMethod2.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = "gif_search_" + tLMethod2.query + "_" + tLMethod2.offset;
            at7.b0(y34Var.a).O(str4, new tl1(this, isEmpty, (v6d) tLMethod2, str4));
        }
    }

    public final void G(String str) {
        h34 h34Var = this.s;
        r34 r34Var = h34Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                y34 y34Var = h34Var.r;
                int i = y34.B1;
                ConnectionsManager.getInstance(y34Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        g24 g24Var = this.c;
        an.r(g24Var);
        if (TextUtils.isEmpty(str)) {
            h34Var.n.clear();
            r34Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        r34Var.c(true);
        an.i3(g24Var, 1500L);
    }

    public final void H(boolean z) {
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.h;
        arrayList.clear();
        y34 y34Var = h34Var.r;
        int i = y34.B1;
        arrayList.addAll(new ArrayList(q57.e0(y34Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.n;
        ArrayList arrayList2 = h34Var.h;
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
        h34 h34Var = this.s;
        ArrayList arrayList = h34Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!h34Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new bp9(-1, (int) this.s.r.q1));
        } else if (i2 == 2) {
            l13 l13Var = (l13) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                l13Var.getClass();
                l13Var.d(0, "gif" + document, document);
            } else if (E instanceof TLRPC.BotInlineResult) {
                l13Var.e((TLRPC.BotInlineResult) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        h34 h34Var = this.s;
        if (i == 0) {
            view = new View(h34Var.getContext());
        } else if (i == 1) {
            Context context = h34Var.getContext();
            y34 y34Var = h34Var.r;
            int i2 = y34.B1;
            dnb dnbVar = new dnb(context, false, false, y34Var.K0, false);
            dnbVar.a(0, qo6.M0(2131750757, null));
            bp9 bp9Var = new bp9(-1, -2);
            ((ViewGroup.MarginLayoutParams) bp9Var).topMargin = an.M(2.5f);
            ((ViewGroup.MarginLayoutParams) bp9Var).bottomMargin = an.M(5.5f);
            dnbVar.setLayoutParams(bp9Var);
            view = dnbVar;
        } else {
            l13 l13Var = new l13(h34Var.getContext());
            l13Var.getPhotoImage().l0(7);
            if (l13Var.h0 == null) {
                p71 p71Var = new p71(l13Var, 1.0f, 3.0f);
                p71Var.e = (byte) 120;
                l13Var.h0 = p71Var;
            }
            l13Var.setIsKeyboard(true);
            l13Var.setCanPreviewGif(true);
            view = l13Var;
        }
        return new pp9(view);
    }
}
