package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class hcc extends l99 {
    public a66 f3;
    public final ccc g3;
    public mv5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public na9 l3;
    public boolean m3;

    public hcc(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar, int i3, int i4) {
        super(context, kqbVar);
        this.m3 = true;
        if (i3 == -1) {
            xf2 xf2Var = new xf2(this, i4);
            this.f3 = xf2Var;
            setLayoutManager(xf2Var);
        } else {
            fcc fccVar = new fcc(this, i3, (byte) 0);
            fccVar.O = new nja(this, fccVar, (byte) 1);
            this.f3 = fccVar;
            setLayoutManager(fccVar);
        }
        ccc cccVar = new ccc(this, context, i, i2, z, zecVar, kqbVar);
        this.g3 = cccVar;
        setAdapter(cccVar);
        if (efcVar != null) {
            setOnItemClickListener(new kz9(this, efcVar, (byte) 18));
        }
        if (ffcVar != null) {
            setOnItemLongClickListener(new kz9(this, ffcVar, (byte) 19));
        }
        gcc gccVar = new gcc(this);
        gccVar.m = false;
        gccVar.C = false;
        gccVar.o(t43.h);
        gccVar.n(350L);
        setItemAnimator(gccVar);
    }

    public final void C1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        gl.e0(this, new ak9(this, (byte) 23));
    }

    public final int D1(int i) {
        int i2 = 0;
        while (true) {
            ccc cccVar = this.g3;
            if (i2 < cccVar.E.size()) {
                tac G = cccVar.G(i2);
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
            ccc cccVar = this.g3;
            if (i2 < cccVar.E.size()) {
                tac G = cccVar.G(i2);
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
            ccc cccVar = this.g3;
            if (i < cccVar.E.size()) {
                tac G = cccVar.G(i);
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

    public final void H1(zec zecVar, boolean z) {
        this.j3 = z;
        mv5 mv5Var = new mv5(new r10(this, (byte) 8));
        this.h3 = mv5Var;
        mv5Var.h(this);
        this.g3.N = zecVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!f1()) {
            ccc cccVar = this.g3;
            ArrayList arrayList = cccVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zbc zbcVar = (zbc) arrayList.get(i2);
                int i3 = zbcVar.b;
                if (i3 >= 0) {
                    int i4 = zbcVar.a;
                    if (cccVar.n) {
                        i = pqb.h5;
                    } else {
                        i = pqb.d6;
                    }
                    int v0 = pqb.v0(i, cccVar.x);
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
        a66 a66Var = this.f3;
        if (a66Var instanceof z74) {
            return ((z74) a66Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        a66 a66Var = this.f3;
        if (a66Var instanceof z74) {
            ((z74) a66Var).x1(i);
        } else if (a66Var != null && i != -1) {
            getContext();
            fcc fccVar = new fcc(this, i, (byte) 1);
            fccVar.O = new nja(this, fccVar, (byte) 2);
            this.f3 = fccVar;
            setLayoutManager(fccVar);
        }
    }

    @Override
    public final void v1(int i, float f, boolean z) {
        w1(new u12(this, (byte) 11), new rb((byte) 13), i, f, z);
    }

    public void I1() {
    }

    public void J1() {
    }

    public void N1() {
    }

    public void K1(na9 na9Var) {
    }

    public void L1(na9 na9Var) {
    }

    public void M1(na9 na9Var) {
    }

    public hcc(Context context, int i, int i2, boolean z, zec zecVar, efc efcVar, ffc ffcVar, kqb kqbVar) {
        this(context, i, i2, z, zecVar, efcVar, ffcVar, kqbVar, -1, 1);
    }

    public hcc(e eVar, zec zecVar, efc efcVar, ffc ffcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, zecVar, efcVar, ffcVar, eVar.getResourceProvider());
    }
}
