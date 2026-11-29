package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class scc extends u99 {
    public v66 f3;
    public final ncc g3;
    public hw5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public xa9 l3;
    public boolean m3;

    public scc(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar, int i3, int i4) {
        super(context, wqbVar);
        this.m3 = true;
        if (i3 == -1) {
            ug2 ug2Var = new ug2(this, i4);
            this.f3 = ug2Var;
            setLayoutManager(ug2Var);
        } else {
            qcc qccVar = new qcc(this, i3, (byte) 0);
            qccVar.O = new uja(this, qccVar, (byte) 1);
            this.f3 = qccVar;
            setLayoutManager(qccVar);
        }
        ncc nccVar = new ncc(this, context, i, i2, z, kfcVar, wqbVar);
        this.g3 = nccVar;
        setAdapter(nccVar);
        if (pfcVar != null) {
            setOnItemClickListener(new sz9(this, pfcVar, (byte) 18));
        }
        if (qfcVar != null) {
            setOnItemLongClickListener(new sz9(this, qfcVar, (byte) 19));
        }
        rcc rccVar = new rcc(this);
        rccVar.m = false;
        rccVar.C = false;
        rccVar.o(r53.h);
        rccVar.n(350L);
        setItemAnimator(rccVar);
    }

    public final void B1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        hm.d0(this, new kk9(this, (byte) 23));
    }

    public final int C1(int i) {
        int i2 = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i2 < nccVar.E.size()) {
                ebc G = nccVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View D1(int i) {
        int i2 = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i2 < nccVar.E.size()) {
                ebc G = nccVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return W0(i2);
    }

    public final View E1(Object obj) {
        int i = 0;
        while (true) {
            ncc nccVar = this.g3;
            if (i < nccVar.E.size()) {
                ebc G = nccVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return W0(i);
    }

    public boolean F1() {
        return false;
    }

    public final void G1(kfc kfcVar, boolean z) {
        this.j3 = z;
        hw5 hw5Var = new hw5(new r20(this, (byte) 8));
        this.h3 = hw5Var;
        hw5Var.h(this);
        this.g3.N = kfcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!e1()) {
            ncc nccVar = this.g3;
            ArrayList arrayList = nccVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kcc kccVar = (kcc) arrayList.get(i2);
                int i3 = kccVar.b;
                if (i3 >= 0) {
                    int i4 = kccVar.a;
                    if (nccVar.n) {
                        i = brb.h5;
                    } else {
                        i = brb.d6;
                    }
                    int v0 = brb.v0(i, nccVar.x);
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
                            paint.setColor(v0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.t2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        v66 v66Var = this.f3;
        if (v66Var instanceof t84) {
            return ((t84) v66Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        v66 v66Var = this.f3;
        if (v66Var instanceof t84) {
            ((t84) v66Var).x1(i);
        } else if (v66Var != null && i != -1) {
            getContext();
            qcc qccVar = new qcc(this, i, (byte) 1);
            qccVar.O = new uja(this, qccVar, (byte) 2);
            this.f3 = qccVar;
            setLayoutManager(qccVar);
        }
    }

    @Override
    public final void u1(int i, float f, boolean z) {
        v1(new q22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void H1() {
    }

    public void I1() {
    }

    public void M1() {
    }

    public void J1(xa9 xa9Var) {
    }

    public void K1(xa9 xa9Var) {
    }

    public void L1(xa9 xa9Var) {
    }

    public scc(Context context, int i, int i2, boolean z, kfc kfcVar, pfc pfcVar, qfc qfcVar, wqb wqbVar) {
        this(context, i, i2, z, kfcVar, pfcVar, qfcVar, wqbVar, -1, 1);
    }

    public scc(e eVar, kfc kfcVar, pfc pfcVar, qfc qfcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, kfcVar, pfcVar, qfcVar, eVar.getResourceProvider());
    }
}
