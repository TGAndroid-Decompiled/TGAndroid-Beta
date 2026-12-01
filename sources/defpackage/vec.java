package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class vec extends ub9 {
    public a86 f3;
    public final qec g3;
    public nx5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public zc9 l3;
    public boolean m3;

    public vec(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar, int i3, int i4) {
        super(context, atbVar);
        this.m3 = true;
        if (i3 == -1) {
            rg2 rg2Var = new rg2(this, i4);
            this.f3 = rg2Var;
            setLayoutManager(rg2Var);
        } else {
            tec tecVar = new tec(this, i3, (byte) 0);
            tecVar.O = new zla(this, tecVar, (byte) 1);
            this.f3 = tecVar;
            setLayoutManager(tecVar);
        }
        qec qecVar = new qec(this, context, i, i2, z, ohcVar, atbVar);
        this.g3 = qecVar;
        setAdapter(qecVar);
        if (thcVar != null) {
            setOnItemClickListener(new u1a(this, thcVar, (byte) 18));
        }
        if (uhcVar != null) {
            setOnItemLongClickListener(new u1a(this, uhcVar, (byte) 19));
        }
        uec uecVar = new uec(this);
        uecVar.m = false;
        uecVar.C = false;
        uecVar.o(q53.h);
        uecVar.n(350L);
        setItemAnimator(uecVar);
    }

    public final void F1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        gl.e0(this, new lm9(this, (byte) 23));
    }

    public final int G1(int i) {
        int i2 = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i2 < qecVar.E.size()) {
                hdc G = qecVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View H1(int i) {
        int i2 = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i2 < qecVar.E.size()) {
                hdc G = qecVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return Y0(i2);
    }

    public final View I1(Object obj) {
        int i = 0;
        while (true) {
            qec qecVar = this.g3;
            if (i < qecVar.E.size()) {
                hdc G = qecVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return Y0(i);
    }

    public boolean J1() {
        return false;
    }

    public final void K1(ohc ohcVar, boolean z) {
        this.j3 = z;
        nx5 nx5Var = new nx5(new c20(this, (byte) 8));
        this.h3 = nx5Var;
        nx5Var.h(this);
        this.g3.N = ohcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            qec qecVar = this.g3;
            ArrayList arrayList = qecVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                nec necVar = (nec) arrayList.get(i2);
                int i3 = necVar.b;
                if (i3 >= 0) {
                    int i4 = necVar.a;
                    if (qecVar.n) {
                        i = etb.h5;
                    } else {
                        i = etb.d6;
                    }
                    int v0 = etb.v0(i, qecVar.x);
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
        a86 a86Var = this.f3;
        if (a86Var instanceof w84) {
            return ((w84) a86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        a86 a86Var = this.f3;
        if (a86Var instanceof w84) {
            ((w84) a86Var).x1(i);
        } else if (a86Var != null && i != -1) {
            getContext();
            tec tecVar = new tec(this, i, (byte) 1);
            tecVar.O = new zla(this, tecVar, (byte) 2);
            this.f3 = tecVar;
            setLayoutManager(tecVar);
        }
    }

    @Override
    public final void y1(int i, float f, boolean z) {
        z1(new l22(this, (byte) 11), new rb((byte) 13), i, f, z);
    }

    public void L1() {
    }

    public void M1() {
    }

    public void Q1() {
    }

    public void N1(zc9 zc9Var) {
    }

    public void O1(zc9 zc9Var) {
    }

    public void P1(zc9 zc9Var) {
    }

    public vec(Context context, int i, int i2, boolean z, ohc ohcVar, thc thcVar, uhc uhcVar, atb atbVar) {
        this(context, i, i2, z, ohcVar, thcVar, uhcVar, atbVar, -1, 1);
    }

    public vec(e eVar, ohc ohcVar, thc thcVar, uhc uhcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, ohcVar, thcVar, uhcVar, eVar.getResourceProvider());
    }
}
