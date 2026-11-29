package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class fs0 extends c99 {
    public final Context c;
    public m8b e;
    public fs0 f;
    public je4 h;
    public boolean r;
    public final gs0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public fs0(gs0 gs0Var, Context context) {
        this.s = gs0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        s67 s67Var;
        TL_stories.StoryItem storyItem;
        m8b m8bVar = this.e;
        if (m8bVar != null && i >= 0 && i < m8bVar.i.size() && (s67Var = (s67) this.e.i.get(i)) != null && (storyItem = s67Var.l) != null) {
            return nd6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(u99 u99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = u99Var.getChildAt(0).getMeasuredHeight();
        fs0 fs0Var = this.f;
        gs0 gs0Var = this.s;
        if (this == fs0Var) {
            i = gs0Var.e;
        } else {
            i = gs0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = u99Var.getMeasuredHeight() - u99Var.getPaddingTop();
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
        TLRPC.User Y1;
        wia wiaVar = this.s.a0;
        if (this.e != null && (Y1 = ye7.t1(wiaVar.b).Y1(Long.valueOf(wiaVar.d))) != null && Y1.bot && Y1.bot_has_main_app && Y1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            gs0 gs0Var = this.s;
            if ((!gs0Var.J || (gs0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    gs0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    gs0Var.I = z;
                } else if (gs0Var.I || (max = gs0Var.d) == 1) {
                    gs0Var.I = false;
                    max = Math.max(2, rha.q1);
                    gs0Var.d = max;
                }
                gs0Var.h.x1(max);
                gs0Var.J = true;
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
        m8b m8bVar = this.e;
        boolean A = um8.A(m8bVar);
        gs0 gs0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ye7.t1(this.e.c).P1().E(gs0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    y8b y8bVar = (y8b) E.get(i);
                    zab zabVar = y8bVar.c;
                    if (zabVar != null && !zabVar.g && TextUtils.equals(zabVar.K0, m8bVar.E)) {
                        arrayList.add(y8bVar);
                    }
                }
            }
        }
        super.f();
        fs0 fs0Var = this.f;
        if (fs0Var != null) {
            fs0Var.f();
        }
        if (this != gs0Var.x) {
            M();
            gs0Var.c();
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = xa9Var.a;
            if (!(view instanceof dma)) {
                return;
            }
            dma dmaVar = (dma) view;
            dmaVar.e0 = true;
            gs0 gs0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                y8b y8bVar = (y8b) arrayList.get(i);
                dmaVar.g0 = false;
                s67 s67Var = y8bVar.L;
                if (s67Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = y8bVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = y8bVar.f;
                    s67 s67Var2 = new s67(this.e.c, tL_storyItem);
                    y8bVar.L = s67Var2;
                    s67Var2.m = y8bVar;
                    s67Var = s67Var2;
                }
                if (this == this.f) {
                    i4 = gs0Var.e;
                } else {
                    i4 = gs0Var.d;
                }
                dmaVar.k(i4, s67Var, false);
                dmaVar.e0 = true;
                dmaVar.setReorder(false);
                dmaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                s67 s67Var3 = (s67) this.e.i.get(size);
                if (s67Var3 != null && this.e.m(s67Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                dmaVar.g0 = z;
                dmaVar.setReorder(true);
                if (this == this.f) {
                    i3 = gs0Var.e;
                } else {
                    i3 = gs0Var.d;
                }
                dmaVar.k(i3, s67Var3, false);
                wia wiaVar = gs0Var.a0;
                if (wiaVar.H.F1 && s67Var3 != null) {
                    dmaVar.i(wiaVar.c(s67Var3), true);
                    return;
                } else {
                    dmaVar.i(false, false);
                    return;
                }
            }
            dmaVar.g0 = false;
            if (this == this.f) {
                i2 = gs0Var.e;
            } else {
                i2 = gs0Var.d;
            }
            dmaVar.k(i2, null, false);
            dmaVar.e0 = true;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wia wiaVar = this.s.a0;
        if (this.h == null) {
            this.h = new je4(viewGroup.getContext(), wiaVar.c);
        }
        dma dmaVar = new dma(this.c, this.h, wiaVar.b);
        dmaVar.x0 = true;
        dmaVar.setGradientView(null);
        dmaVar.e0 = true;
        return new xa9(dmaVar);
    }

    @Override
    public final void I() {
    }
}
