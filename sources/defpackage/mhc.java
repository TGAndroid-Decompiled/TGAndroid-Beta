package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class mhc extends ce9 {
    public l96 g3;
    public final hhc h3;
    public yy5 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public ef9 m3;
    public boolean n3;

    public mhc(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar, int i3, int i4) {
        super(context, nvbVar);
        this.n3 = true;
        if (i3 == -1) {
            jh2 jh2Var = new jh2(this, i4);
            this.g3 = jh2Var;
            setLayoutManager(jh2Var);
        } else {
            khc khcVar = new khc(this, i3, (byte) 0);
            khcVar.O = new joa(this, khcVar, (byte) 1);
            this.g3 = khcVar;
            setLayoutManager(khcVar);
        }
        hhc hhcVar = new hhc(this, context, i, i2, z, fkcVar, nvbVar);
        this.h3 = hhcVar;
        setAdapter(hhcVar);
        if (kkcVar != null) {
            setOnItemClickListener(new b7a(this, kkcVar, (byte) 18));
        }
        if (lkcVar != null) {
            setOnItemLongClickListener(new b7a(this, lkcVar, (byte) 19));
        }
        lhc lhcVar = new lhc(this);
        lhcVar.m = false;
        lhcVar.C = false;
        lhcVar.o(n63.h);
        lhcVar.n(350L);
        setItemAnimator(lhcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        ul.e0(this, new ax9(this, (byte) 22));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            hhc hhcVar = this.h3;
            if (i2 < hhcVar.E.size()) {
                yfc G = hhcVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View I1(int i) {
        int i2 = 0;
        while (true) {
            hhc hhcVar = this.h3;
            if (i2 < hhcVar.E.size()) {
                yfc G = hhcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return Z0(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            hhc hhcVar = this.h3;
            if (i < hhcVar.E.size()) {
                yfc G = hhcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return Z0(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(fkc fkcVar, boolean z) {
        this.k3 = z;
        yy5 yy5Var = new yy5(new v20(this, (byte) 8));
        this.i3 = yy5Var;
        yy5Var.h(this);
        this.h3.N = fkcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            hhc hhcVar = this.h3;
            ArrayList arrayList = hhcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ehc ehcVar = (ehc) arrayList.get(i2);
                int i3 = ehcVar.b;
                if (i3 >= 0) {
                    int i4 = ehcVar.a;
                    if (hhcVar.n) {
                        i = svb.h5;
                    } else {
                        i = svb.d6;
                    }
                    int w0 = svb.w0(i, hhcVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= i4 && S <= i3) {
                                    i5 = Math.min(top, i5);
                                    i6 = Math.max((int) ((childAt.getAlpha() * childAt.getHeight()) + top), i6);
                                }
                            }
                        }
                        if (i5 < i6) {
                            Paint paint = this.t2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.t2 = paint;
                            }
                            paint.setColor(w0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        l96 l96Var = this.g3;
        if (l96Var instanceof v94) {
            return ((v94) l96Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        l96 l96Var = this.g3;
        if (l96Var instanceof v94) {
            ((v94) l96Var).x1(i);
        } else if (l96Var != null && i != -1) {
            getContext();
            khc khcVar = new khc(this, i, (byte) 1);
            khcVar.O = new joa(this, khcVar, (byte) 2);
            this.g3 = khcVar;
            setLayoutManager(khcVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 11), new ub((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(ef9 ef9Var) {
    }

    public void P1(ef9 ef9Var) {
    }

    public void Q1(ef9 ef9Var) {
    }

    public void R1() {
    }

    public mhc(Context context, int i, int i2, boolean z, fkc fkcVar, kkc kkcVar, lkc lkcVar, nvb nvbVar) {
        this(context, i, i2, z, fkcVar, kkcVar, lkcVar, nvbVar, -1, 1);
    }

    public mhc(e eVar, fkc fkcVar, kkc kkcVar, lkc lkcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, fkcVar, kkcVar, lkcVar, eVar.getResourceProvider());
    }
}
