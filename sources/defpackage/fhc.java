package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class fhc extends td9 {
    public g96 f3;
    public final ahc g3;
    public ty5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public ue9 l3;
    public boolean m3;

    public fhc(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar, int i3, int i4) {
        super(context, hvbVar);
        this.m3 = true;
        if (i3 == -1) {
            eh2 eh2Var = new eh2(this, i4);
            this.f3 = eh2Var;
            setLayoutManager(eh2Var);
        } else {
            dhc dhcVar = new dhc(this, i3, (byte) 0);
            dhcVar.O = new xna(this, dhcVar, (byte) 1);
            this.f3 = dhcVar;
            setLayoutManager(dhcVar);
        }
        ahc ahcVar = new ahc(this, context, i, i2, z, yjcVar, hvbVar);
        this.g3 = ahcVar;
        setAdapter(ahcVar);
        if (dkcVar != null) {
            setOnItemClickListener(new q3a(this, dkcVar, (byte) 18));
        }
        if (ekcVar != null) {
            setOnItemLongClickListener(new q3a(this, ekcVar, (byte) 19));
        }
        ehc ehcVar = new ehc(this);
        ehcVar.m = false;
        ehcVar.C = false;
        ehcVar.o(j63.h);
        ehcVar.n(350L);
        setItemAnimator(ehcVar);
    }

    public final void F1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        pl.e0(this, new pw9(this, (byte) 22));
    }

    public final int G1(int i) {
        int i2 = 0;
        while (true) {
            ahc ahcVar = this.g3;
            if (i2 < ahcVar.E.size()) {
                rfc G = ahcVar.G(i2);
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
            ahc ahcVar = this.g3;
            if (i2 < ahcVar.E.size()) {
                rfc G = ahcVar.G(i2);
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
            ahc ahcVar = this.g3;
            if (i < ahcVar.E.size()) {
                rfc G = ahcVar.G(i);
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

    public final void K1(yjc yjcVar, boolean z) {
        this.j3 = z;
        ty5 ty5Var = new ty5(new q20(this, (byte) 8));
        this.h3 = ty5Var;
        ty5Var.h(this);
        this.g3.N = yjcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!f1()) {
            ahc ahcVar = this.g3;
            ArrayList arrayList = ahcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xgc xgcVar = (xgc) arrayList.get(i2);
                int i3 = xgcVar.b;
                if (i3 >= 0) {
                    int i4 = xgcVar.a;
                    if (ahcVar.n) {
                        i = lvb.h5;
                    } else {
                        i = lvb.d6;
                    }
                    int v0 = lvb.v0(i, ahcVar.x);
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
        g96 g96Var = this.f3;
        if (g96Var instanceof r94) {
            return ((r94) g96Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        g96 g96Var = this.f3;
        if (g96Var instanceof r94) {
            ((r94) g96Var).x1(i);
        } else if (g96Var != null && i != -1) {
            getContext();
            dhc dhcVar = new dhc(this, i, (byte) 1);
            dhcVar.O = new xna(this, dhcVar, (byte) 2);
            this.f3 = dhcVar;
            setLayoutManager(dhcVar);
        }
    }

    @Override
    public final void y1(int i, float f, boolean z) {
        z1(new y22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void L1() {
    }

    public void M1() {
    }

    public void N1(ue9 ue9Var) {
    }

    public void O1(ue9 ue9Var) {
    }

    public void P1(ue9 ue9Var) {
    }

    public void Q1() {
    }

    public fhc(Context context, int i, int i2, boolean z, yjc yjcVar, dkc dkcVar, ekc ekcVar, hvb hvbVar) {
        this(context, i, i2, z, yjcVar, dkcVar, ekcVar, hvbVar, -1, 1);
    }

    public fhc(e eVar, yjc yjcVar, dkc dkcVar, ekc ekcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, yjcVar, dkcVar, ekcVar, eVar.getResourceProvider());
    }
}
