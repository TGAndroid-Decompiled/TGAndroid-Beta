package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class pmc extends bi9 {
    public cc6 f3;
    public final jmc g3;
    public m16 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public cj9 l3;
    public boolean m3;

    public pmc(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar, int i3, int i4) {
        super(context, k0cVar);
        this.m3 = true;
        if (i3 == -1) {
            wh2 wh2Var = new wh2(this, i4);
            this.f3 = wh2Var;
            setLayoutManager(wh2Var);
        } else {
            mmc mmcVar = new mmc(this, i3, (byte) 0);
            mmcVar.O = new nmc(this, mmcVar, (byte) 0);
            this.f3 = mmcVar;
            setLayoutManager(mmcVar);
        }
        jmc jmcVar = new jmc(this, context, i, i2, z, vpcVar, k0cVar);
        this.g3 = jmcVar;
        setAdapter(jmcVar);
        if (aqcVar != null) {
            setOnItemClickListener(new n2a(this, aqcVar, (byte) 21));
        }
        if (bqcVar != null) {
            setOnItemLongClickListener(new n2a(this, bqcVar, (byte) 22));
        }
        omc omcVar = new omc(this);
        omcVar.m = false;
        omcVar.C = false;
        omcVar.o(a73.h);
        omcVar.n(350L);
        setItemAnimator(omcVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new w22(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void H1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        bm.e0(this, new gr9(this, (byte) 28));
    }

    public final int I1(int i) {
        int i2 = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i2 < jmcVar.E.size()) {
                ykc G = jmcVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View J1(int i) {
        int i2 = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i2 < jmcVar.E.size()) {
                ykc G = jmcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return b1(i2);
    }

    public final View K1(Object obj) {
        int i = 0;
        while (true) {
            jmc jmcVar = this.g3;
            if (i < jmcVar.E.size()) {
                ykc G = jmcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return b1(i);
    }

    public boolean L1() {
        return false;
    }

    public final void M1(vpc vpcVar, boolean z) {
        this.j3 = z;
        m16 m16Var = new m16(new z20(this, (byte) 8));
        this.h3 = m16Var;
        m16Var.h(this);
        this.g3.N = vpcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            jmc jmcVar = this.g3;
            ArrayList arrayList = jmcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gmc gmcVar = (gmc) arrayList.get(i2);
                int i3 = gmcVar.b;
                if (i3 >= 0) {
                    int i4 = gmcVar.a;
                    if (jmcVar.n) {
                        i = p0c.b5;
                    } else {
                        i = p0c.X5;
                    }
                    int u0 = p0c.u0(i, jmcVar.x);
                    if (i3 >= i4 && i4 >= 0 && i3 >= 0) {
                        int i5 = Integer.MAX_VALUE;
                        int i6 = Integer.MIN_VALUE;
                        for (int i7 = 0; i7 < getChildCount(); i7++) {
                            View childAt = getChildAt(i7);
                            if (childAt != null) {
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= i4 && U <= i3) {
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
        cc6 cc6Var = this.f3;
        if (cc6Var instanceof ma4) {
            return ((ma4) cc6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        cc6 cc6Var = this.f3;
        if (cc6Var instanceof ma4) {
            ((ma4) cc6Var).x1(i);
        } else if (cc6Var != null && i != -1) {
            getContext();
            mmc mmcVar = new mmc(this, i, (byte) 1);
            mmcVar.O = new nmc(this, mmcVar, (byte) 1);
            this.f3 = mmcVar;
            setLayoutManager(mmcVar);
        }
    }

    public void N1() {
    }

    public void O1() {
    }

    public void S1() {
    }

    public void P1(cj9 cj9Var) {
    }

    public void Q1(cj9 cj9Var) {
    }

    public void R1(cj9 cj9Var) {
    }

    public pmc(Context context, int i, int i2, boolean z, vpc vpcVar, aqc aqcVar, bqc bqcVar, k0c k0cVar) {
        this(context, i, i2, z, vpcVar, aqcVar, bqcVar, k0cVar, -1, 1);
    }

    public pmc(e eVar, vpc vpcVar, aqc aqcVar, bqc bqcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, vpcVar, aqcVar, bqcVar, eVar.getResourceProvider());
    }
}
