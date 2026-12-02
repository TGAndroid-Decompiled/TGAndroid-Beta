package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class qfc extends mc9 {
    public v86 f3;
    public final lfc g3;
    public iy5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public pd9 l3;
    public boolean m3;

    public qfc(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar, int i3, int i4) {
        super(context, stbVar);
        this.m3 = true;
        if (i3 == -1) {
            eh2 eh2Var = new eh2(this, i4);
            this.f3 = eh2Var;
            setLayoutManager(eh2Var);
        } else {
            ofc ofcVar = new ofc(this, i3, (byte) 0);
            ofcVar.O = new oma(this, ofcVar, (byte) 1);
            this.f3 = ofcVar;
            setLayoutManager(ofcVar);
        }
        lfc lfcVar = new lfc(this, context, i, i2, z, jicVar, stbVar);
        this.g3 = lfcVar;
        setAdapter(lfcVar);
        if (oicVar != null) {
            setOnItemClickListener(new k2a(this, oicVar, (byte) 18));
        }
        if (picVar != null) {
            setOnItemLongClickListener(new k2a(this, picVar, (byte) 19));
        }
        pfc pfcVar = new pfc(this);
        pfcVar.m = false;
        pfcVar.C = false;
        pfcVar.o(j63.h);
        pfcVar.n(350L);
        setItemAnimator(pfcVar);
    }

    public final void G1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        ol.e0(this, new bn9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            lfc lfcVar = this.g3;
            if (i2 < lfcVar.E.size()) {
                cec G = lfcVar.G(i2);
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
            lfc lfcVar = this.g3;
            if (i2 < lfcVar.E.size()) {
                cec G = lfcVar.G(i2);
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

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            lfc lfcVar = this.g3;
            if (i < lfcVar.E.size()) {
                cec G = lfcVar.G(i);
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

    public boolean K1() {
        return false;
    }

    public final void L1(jic jicVar, boolean z) {
        this.j3 = z;
        iy5 iy5Var = new iy5(new p20(this, (byte) 8));
        this.h3 = iy5Var;
        iy5Var.h(this);
        this.g3.N = jicVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            lfc lfcVar = this.g3;
            ArrayList arrayList = lfcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ifc ifcVar = (ifc) arrayList.get(i2);
                int i3 = ifcVar.b;
                if (i3 >= 0) {
                    int i4 = ifcVar.a;
                    if (lfcVar.n) {
                        i = xtb.h5;
                    } else {
                        i = xtb.d6;
                    }
                    int v0 = xtb.v0(i, lfcVar.x);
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
        v86 v86Var = this.f3;
        if (v86Var instanceof r94) {
            return ((r94) v86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        v86 v86Var = this.f3;
        if (v86Var instanceof r94) {
            ((r94) v86Var).x1(i);
        } else if (v86Var != null && i != -1) {
            getContext();
            ofc ofcVar = new ofc(this, i, (byte) 1);
            ofcVar.O = new oma(this, ofcVar, (byte) 2);
            this.f3 = ofcVar;
            setLayoutManager(ofcVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new y22(this, (byte) 11), new sb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void O1(pd9 pd9Var) {
    }

    public void P1(pd9 pd9Var) {
    }

    public void Q1(pd9 pd9Var) {
    }

    public void R1() {
    }

    public qfc(Context context, int i, int i2, boolean z, jic jicVar, oic oicVar, pic picVar, stb stbVar) {
        this(context, i, i2, z, jicVar, oicVar, picVar, stbVar, -1, 1);
    }

    public qfc(e eVar, jic jicVar, oic oicVar, pic picVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, jicVar, oicVar, picVar, eVar.getResourceProvider());
    }
}
