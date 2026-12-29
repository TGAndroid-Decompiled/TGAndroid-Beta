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
public final class d04 extends bh9 {
    public String e;
    public k2d f;
    public String h;
    public boolean n;
    public final f04 s;
    public final xy3 c = new xy3(this, (byte) 5);
    public int d = -1;
    public boolean r = false;

    public d04(f04 f04Var) {
        this.s = f04Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        f04 f04Var = this.s;
        ArrayList arrayList = f04Var.n;
        ArrayList arrayList2 = f04Var.h;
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
        f04 f04Var = this.s;
        w04 w04Var = f04Var.r;
        if (!this.r) {
            this.r = true;
            f04Var.d.c(true);
            if (this.d >= 0) {
                int i = w04.B1;
                ConnectionsManager.getInstance(w04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = w04.B1;
                TLObject g2 = mk7.w1(w04Var.a).g2(mk7.w1(w04Var.a).u3);
                if (g2 instanceof k2d) {
                    this.f = (k2d) g2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    ?? tLMethod = new TLMethod();
                    int i3 = w04.B1;
                    tLMethod.username = mk7.w1(w04Var.a).u3;
                    this.d = ConnectionsManager.getInstance(w04Var.a).sendRequest(tLMethod, new fg(this, (byte) 22));
                    return;
                }
                return;
            }
            ?? tLMethod2 = new TLMethod();
            int i4 = w04.B1;
            tLMethod2.bot = mk7.w1(w04Var.a).u1(this.f);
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
            tLMethod2.peer = new TLObject();
            String str4 = "gif_search_" + tLMethod2.query + "_" + tLMethod2.offset;
            cn7.c0(w04Var.a).P(str4, new jk1(this, isEmpty, (r1e) tLMethod2, str4));
        }
    }

    public final void G(String str) {
        f04 f04Var = this.s;
        p04 p04Var = f04Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                w04 w04Var = f04Var.r;
                int i = w04.B1;
                ConnectionsManager.getInstance(w04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        xy3 xy3Var = this.c;
        nm.r(xy3Var);
        if (TextUtils.isEmpty(str)) {
            f04Var.n.clear();
            p04Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        p04Var.c(true);
        nm.i3(xy3Var, 1500L);
    }

    public final void H(boolean z) {
        f04 f04Var = this.s;
        ArrayList arrayList = f04Var.h;
        arrayList.clear();
        w04 w04Var = f04Var.r;
        int i = w04.B1;
        arrayList.addAll(new ArrayList(zz6.e0(w04Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        f04 f04Var = this.s;
        ArrayList arrayList = f04Var.n;
        ArrayList arrayList2 = f04Var.h;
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
        f04 f04Var = this.s;
        ArrayList arrayList = f04Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!f04Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new oh9(-1, (int) this.s.r.q1));
        } else if (i2 == 2) {
            sy2 sy2Var = (sy2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                sy2Var.getClass();
                sy2Var.d(0, "gif" + document, document);
            } else if (E instanceof ntb) {
                sy2Var.e((ntb) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        f04 f04Var = this.s;
        if (i == 0) {
            view = new View(f04Var.getContext());
        } else if (i == 1) {
            Context context = f04Var.getContext();
            w04 w04Var = f04Var.r;
            int i2 = w04.B1;
            odb odbVar = new odb(context, false, false, w04Var.K0, false);
            odbVar.a(0, fj6.M0(2131750757, null));
            oh9 oh9Var = new oh9(-1, -2);
            ((ViewGroup.MarginLayoutParams) oh9Var).topMargin = nm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) oh9Var).bottomMargin = nm.M(5.5f);
            odbVar.setLayoutParams(oh9Var);
            view = odbVar;
        } else {
            sy2 sy2Var = new sy2(f04Var.getContext());
            sy2Var.getPhotoImage().k0(7);
            if (sy2Var.h0 == null) {
                m61 m61Var = new m61(sy2Var, 1.0f, 3.0f);
                m61Var.e = (byte) 120;
                sy2Var.h0 = m61Var;
            }
            sy2Var.setIsKeyboard(true);
            sy2Var.setCanPreviewGif(true);
            view = sy2Var;
        }
        return new ci9(view);
    }
}
