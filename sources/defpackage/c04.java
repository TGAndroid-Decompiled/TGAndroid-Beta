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
public final class c04 extends jf9 {
    public String e;
    public qzc f;
    public String h;
    public boolean n;
    public final e04 s;
    public final wy3 c = new wy3(this, (byte) 5);
    public int d = -1;
    public boolean r = false;

    public c04(e04 e04Var) {
        this.s = e04Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 2) {
            return true;
        }
        return false;
    }

    public final Object E(int i) {
        int i2 = i - 1;
        e04 e04Var = this.s;
        ArrayList arrayList = e04Var.n;
        ArrayList arrayList2 = e04Var.h;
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
        e04 e04Var = this.s;
        v04 v04Var = e04Var.r;
        if (!this.r) {
            this.r = true;
            e04Var.d.c(true);
            if (this.d >= 0) {
                int i = v04.B1;
                ConnectionsManager.getInstance(v04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            if (this.f == null) {
                int i2 = v04.B1;
                TLObject g2 = gj7.w1(v04Var.a).g2(gj7.w1(v04Var.a).u3);
                if (g2 instanceof qzc) {
                    this.f = (qzc) g2;
                }
            }
            if (this.f == null) {
                if (!this.n) {
                    ?? tLMethod = new TLMethod();
                    int i3 = v04.B1;
                    tLMethod.username = gj7.w1(v04Var.a).u3;
                    this.d = ConnectionsManager.getInstance(v04Var.a).sendRequest(tLMethod, new fg(this, (byte) 22));
                    return;
                }
                return;
            }
            ?? tLMethod2 = new TLMethod();
            int i4 = v04.B1;
            tLMethod2.bot = gj7.w1(v04Var.a).u1(this.f);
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
            xl7.b0(v04Var.a).O(str4, new ik1(this, isEmpty, (wyd) tLMethod2, str4));
        }
    }

    public final void G(String str) {
        e04 e04Var = this.s;
        o04 o04Var = e04Var.d;
        if (!TextUtils.equals(this.e, str)) {
            if (this.d != -1) {
                v04 v04Var = e04Var.r;
                int i = v04.B1;
                ConnectionsManager.getInstance(v04Var.a).cancelRequest(this.d, true);
                this.d = -1;
            }
            this.r = false;
            this.h = "";
        }
        boolean isEmpty = TextUtils.isEmpty(this.e);
        this.e = str;
        wy3 wy3Var = this.c;
        nm.r(wy3Var);
        if (TextUtils.isEmpty(str)) {
            e04Var.n.clear();
            o04Var.c(false);
            f();
            return;
        }
        if (isEmpty) {
            f();
        }
        o04Var.c(true);
        nm.i3(wy3Var, 1500L);
    }

    public final void H(boolean z) {
        e04 e04Var = this.s;
        ArrayList arrayList = e04Var.h;
        arrayList.clear();
        v04 v04Var = e04Var.r;
        int i = v04.B1;
        arrayList.addAll(new ArrayList(sy6.e0(v04Var.a).m0));
        if (z) {
            f();
        }
    }

    @Override
    public final int b() {
        int i;
        e04 e04Var = this.s;
        ArrayList arrayList = e04Var.n;
        ArrayList arrayList2 = e04Var.h;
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
        e04 e04Var = this.s;
        ArrayList arrayList = e04Var.h;
        if (i == 0) {
            return 0;
        }
        int i2 = i - 1;
        if (!arrayList.isEmpty() && TextUtils.isEmpty(this.e)) {
            i2 -= arrayList.size();
        }
        if (!e04Var.n.isEmpty() && !arrayList.isEmpty() && TextUtils.isEmpty(this.e) && i2 == 0) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new wf9(-1, (int) this.s.r.q1));
        } else if (i2 == 2) {
            qy2 qy2Var = (qy2) view;
            Object E = E(i);
            if (E instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) E;
                qy2Var.getClass();
                qy2Var.d(0, "gif" + document, document);
            } else if (E instanceof frb) {
                qy2Var.e((frb) E, this.f, true, false, false, true);
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        e04 e04Var = this.s;
        if (i == 0) {
            view = new View(e04Var.getContext());
        } else if (i == 1) {
            Context context = e04Var.getContext();
            v04 v04Var = e04Var.r;
            int i2 = v04.B1;
            vbb vbbVar = new vbb(context, false, false, v04Var.K0, false);
            vbbVar.a(0, ki6.M0(2131750757, null));
            wf9 wf9Var = new wf9(-1, -2);
            ((ViewGroup.MarginLayoutParams) wf9Var).topMargin = nm.M(2.5f);
            ((ViewGroup.MarginLayoutParams) wf9Var).bottomMargin = nm.M(5.5f);
            vbbVar.setLayoutParams(wf9Var);
            view = vbbVar;
        } else {
            qy2 qy2Var = new qy2(e04Var.getContext());
            qy2Var.getPhotoImage().k0(7);
            if (qy2Var.h0 == null) {
                l61 l61Var = new l61(qy2Var, 1.0f, 3.0f);
                l61Var.e = (byte) 120;
                qy2Var.h0 = l61Var;
            }
            qy2Var.setIsKeyboard(true);
            qy2Var.setCanPreviewGif(true);
            view = qy2Var;
        }
        return new kg9(view);
    }
}
