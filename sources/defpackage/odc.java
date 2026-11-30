package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class odc extends ra9 {
    public e76 f3;
    public final jdc g3;
    public pw5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public ub9 l3;
    public boolean m3;

    public odc(Context context, int i, int i2, boolean z, ggc ggcVar, lgc lgcVar, mgc mgcVar, trb trbVar, int i3, int i4) {
        super(context, trbVar);
        this.m3 = true;
        if (i3 == -1) {
            yf2 yf2Var = new yf2(this, i4);
            this.f3 = yf2Var;
            setLayoutManager(yf2Var);
        } else {
            mdc mdcVar = new mdc(this, i3, (byte) 0);
            mdcVar.O = new tka(this, mdcVar, (byte) 1);
            this.f3 = mdcVar;
            setLayoutManager(mdcVar);
        }
        jdc jdcVar = new jdc(this, context, i, i2, z, ggcVar, trbVar);
        this.g3 = jdcVar;
        setAdapter(jdcVar);
        if (lgcVar != null) {
            setOnItemClickListener(new r0a(this, lgcVar, (byte) 18));
        }
        if (mgcVar != null) {
            setOnItemLongClickListener(new r0a(this, mgcVar, (byte) 19));
        }
        ndc ndcVar = new ndc(this);
        ndcVar.m = false;
        ndcVar.C = false;
        ndcVar.o(v43.h);
        ndcVar.n(350L);
        setItemAnimator(ndcVar);
    }

    public final void C1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        hl.e0(this, new hl9(this, (byte) 23));
    }

    public final int D1(int i) {
        int i2 = 0;
        while (true) {
            jdc jdcVar = this.g3;
            if (i2 < jdcVar.E.size()) {
                acc G = jdcVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View E1(int i) {
        int i2 = 0;
        while (true) {
            jdc jdcVar = this.g3;
            if (i2 < jdcVar.E.size()) {
                acc G = jdcVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return X0(i2);
    }

    public final View F1(Object obj) {
        int i = 0;
        while (true) {
            jdc jdcVar = this.g3;
            if (i < jdcVar.E.size()) {
                acc G = jdcVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return X0(i);
    }

    public boolean G1() {
        return false;
    }

    public final void H1(ggc ggcVar, boolean z) {
        this.j3 = z;
        pw5 pw5Var = new pw5(new r10(this, (byte) 8));
        this.h3 = pw5Var;
        pw5Var.h(this);
        this.g3.N = ggcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!f1()) {
            jdc jdcVar = this.g3;
            ArrayList arrayList = jdcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gdc gdcVar = (gdc) arrayList.get(i2);
                int i3 = gdcVar.b;
                if (i3 >= 0) {
                    int i4 = gdcVar.a;
                    if (jdcVar.n) {
                        i = xrb.h5;
                    } else {
                        i = xrb.d6;
                    }
                    int v0 = xrb.v0(i, jdcVar.x);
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
        e76 e76Var = this.f3;
        if (e76Var instanceof b84) {
            return ((b84) e76Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        e76 e76Var = this.f3;
        if (e76Var instanceof b84) {
            ((b84) e76Var).x1(i);
        } else if (e76Var != null && i != -1) {
            getContext();
            mdc mdcVar = new mdc(this, i, (byte) 1);
            mdcVar.O = new tka(this, mdcVar, (byte) 2);
            this.f3 = mdcVar;
            setLayoutManager(mdcVar);
        }
    }

    @Override
    public final void v1(int i, float f, boolean z) {
        w1(new u12(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void I1() {
    }

    public void J1() {
    }

    public void K1(ub9 ub9Var) {
    }

    public void L1(ub9 ub9Var) {
    }

    public void M1(ub9 ub9Var) {
    }

    public void N1() {
    }

    public odc(Context context, int i, int i2, boolean z, ggc ggcVar, lgc lgcVar, mgc mgcVar, trb trbVar) {
        this(context, i, i2, z, ggcVar, lgcVar, mgcVar, trbVar, -1, 1);
    }

    public odc(e eVar, ggc ggcVar, lgc lgcVar, mgc mgcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, ggcVar, lgcVar, mgcVar, eVar.getResourceProvider());
    }
}
