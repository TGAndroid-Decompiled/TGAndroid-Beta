package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class akc extends gg9 {
    public qb6 g3;
    public final vjc h3;
    public b16 i3;
    public boolean j3;
    public boolean k3;
    public boolean l3;
    public hh9 m3;
    public boolean n3;

    public akc(Context context, int i, int i2, boolean z, vmc vmcVar, anc ancVar, bnc bncVar, cyb cybVar, int i3, int i4) {
        super(context, cybVar);
        this.n3 = true;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.g3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            yjc yjcVar = new yjc(this, i3, (byte) 0);
            yjcVar.O = new mqa(this, yjcVar, (byte) 1);
            this.g3 = yjcVar;
            setLayoutManager(yjcVar);
        }
        vjc vjcVar = new vjc(this, context, i, i2, z, vmcVar, cybVar);
        this.h3 = vjcVar;
        setAdapter(vjcVar);
        if (ancVar != null) {
            setOnItemClickListener(new a1a(this, ancVar, (byte) 21));
        }
        if (bncVar != null) {
            setOnItemLongClickListener(new a1a(this, bncVar, (byte) 22));
        }
        zjc zjcVar = new zjc(this);
        zjcVar.m = false;
        zjcVar.C = false;
        zjcVar.o(f73.h);
        zjcVar.n(350L);
        setItemAnimator(zjcVar);
    }

    public final void G1(boolean z) {
        if (this.l3 == z) {
            return;
        }
        this.l3 = z;
        this.h3.O = z;
        bm.e0(this, new kp9(this, (byte) 25));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            vjc vjcVar = this.h3;
            if (i2 < vjcVar.E.size()) {
                kic G = vjcVar.G(i2);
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
            vjc vjcVar = this.h3;
            if (i2 < vjcVar.E.size()) {
                kic G = vjcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return a1(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            vjc vjcVar = this.h3;
            if (i < vjcVar.E.size()) {
                kic G = vjcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return a1(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(vmc vmcVar, boolean z) {
        this.k3 = z;
        b16 b16Var = new b16(new z20(this, (byte) 8));
        this.i3 = b16Var;
        b16Var.h(this);
        this.h3.N = vmcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            vjc vjcVar = this.h3;
            ArrayList arrayList = vjcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                sjc sjcVar = (sjc) arrayList.get(i2);
                int i3 = sjcVar.b;
                if (i3 >= 0) {
                    int i4 = sjcVar.a;
                    if (vjcVar.n) {
                        i = gyb.b5;
                    } else {
                        i = gyb.X5;
                    }
                    int u0 = gyb.u0(i, vjcVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int T = RecyclerView.T(childAt);
                                int top = childAt.getTop();
                                if (T >= i4 && T <= i3) {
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
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        qb6 qb6Var = this.g3;
        if (qb6Var instanceof pa4) {
            return ((pa4) qb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.n3 = z;
    }

    public void setSpanCount(int i) {
        qb6 qb6Var = this.g3;
        if (qb6Var instanceof pa4) {
            ((pa4) qb6Var).x1(i);
        } else if (qb6Var != null && i != -1) {
            getContext();
            yjc yjcVar = new yjc(this, i, (byte) 1);
            yjcVar.O = new mqa(this, yjcVar, (byte) 2);
            this.g3 = yjcVar;
            setLayoutManager(yjcVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new d32(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(hh9 hh9Var) {
    }

    public void P1(hh9 hh9Var) {
    }

    public void Q1(hh9 hh9Var) {
    }

    public void R1() {
    }

    public akc(Context context, int i, int i2, boolean z, vmc vmcVar, anc ancVar, bnc bncVar, cyb cybVar) {
        this(context, i, i2, z, vmcVar, ancVar, bncVar, cybVar, -1, 1);
    }

    public akc(e eVar, vmc vmcVar, anc ancVar, bnc bncVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, vmcVar, ancVar, bncVar, eVar.getResourceProvider());
    }
}
