package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class os0 extends of9 {
    public final Context c;
    public rfb e;
    public os0 f;
    public it2 h;
    public boolean r;
    public final ps0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public os0(ps0 ps0Var, Context context) {
        this.s = ps0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        db7 db7Var;
        TL_stories.StoryItem storyItem;
        rfb rfbVar = this.e;
        if (rfbVar != null && i >= 0 && i < rfbVar.i.size() && (db7Var = (db7) this.e.i.get(i)) != null && (storyItem = db7Var.l) != null) {
            return ki6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        if (this == os0Var) {
            i = ps0Var.e;
        } else {
            i = ps0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / measuredHeight)) * i;
        iArr[1] = ((int) f2) % measuredHeight;
    }

    public final boolean L(int i) {
        TLRPC.User X1;
        npa npaVar = this.s.a0;
        if (this.e != null && (X1 = oj7.s1(npaVar.b).X1(Long.valueOf(npaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            ps0 ps0Var = this.s;
            if ((!ps0Var.J || (ps0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    ps0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    ps0Var.I = z;
                } else if (ps0Var.I || (max = ps0Var.d) == 1) {
                    ps0Var.I = false;
                    max = Math.max(2, joa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
            }
        }
    }

    @Override
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override
    public final int d(int i) {
        return 19;
    }

    @Override
    public final int e() {
        return b();
    }

    @Override
    public void f() {
        rfb rfbVar = this.e;
        boolean B = ft8.B(rfbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = oj7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    dgb dgbVar = (dgb) E.get(i);
                    iib iibVar = dgbVar.c;
                    if (iibVar != null && !iibVar.g && TextUtils.equals(iibVar.K0, rfbVar.E)) {
                        arrayList.add(dgbVar);
                    }
                }
            }
        }
        super.f();
        os0 os0Var = this.f;
        if (os0Var != null) {
            os0Var.f();
        }
        if (this != ps0Var.x) {
            M();
            ps0Var.c();
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = hh9Var.a;
            if (!(view instanceof wsa)) {
                return;
            }
            wsa wsaVar = (wsa) view;
            wsaVar.e0 = true;
            ps0 ps0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                dgb dgbVar = (dgb) arrayList.get(i);
                wsaVar.g0 = false;
                db7 db7Var = dgbVar.L;
                if (db7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = dgbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = dgbVar.f;
                    db7 db7Var2 = new db7(this.e.c, tL_storyItem);
                    dgbVar.L = db7Var2;
                    db7Var2.m = dgbVar;
                    db7Var = db7Var2;
                }
                if (this == this.f) {
                    i4 = ps0Var.e;
                } else {
                    i4 = ps0Var.d;
                }
                wsaVar.k(i4, db7Var, false);
                wsaVar.e0 = true;
                wsaVar.setReorder(false);
                wsaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                db7 db7Var3 = (db7) this.e.i.get(size);
                if (db7Var3 != null && this.e.m(db7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                wsaVar.g0 = z;
                wsaVar.setReorder(true);
                if (this == this.f) {
                    i3 = ps0Var.e;
                } else {
                    i3 = ps0Var.d;
                }
                wsaVar.k(i3, db7Var3, false);
                npa npaVar = ps0Var.a0;
                if (npaVar.H.F1 && db7Var3 != null) {
                    wsaVar.i(npaVar.c(db7Var3), true);
                    return;
                } else {
                    wsaVar.i(false, false);
                    return;
                }
            }
            wsaVar.g0 = false;
            if (this == this.f) {
                i2 = ps0Var.e;
            } else {
                i2 = ps0Var.d;
            }
            wsaVar.k(i2, null, false);
            wsaVar.e0 = true;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        npa npaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), npaVar.c);
        }
        wsa wsaVar = new wsa(this.c, this.h, npaVar.b);
        wsaVar.x0 = true;
        wsaVar.setGradientView(null);
        wsaVar.e0 = true;
        return new hh9(wsaVar);
    }

    @Override
    public final void I() {
    }
}
