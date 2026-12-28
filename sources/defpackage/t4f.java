package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class t4f extends kf9 {
    public tb6 i3;
    public final o4f j3;
    public m16 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public kg9 o3;
    public boolean p3;

    public t4f(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar, int i3, int i4) {
        super(context, wieVar);
        this.p3 = true;
        if (i3 == -1) {
            ih2 ih2Var = new ih2(this, i4);
            this.i3 = ih2Var;
            setLayoutManager(ih2Var);
        } else {
            r4f r4fVar = new r4f(this, i3, (byte) 0);
            r4fVar.O = new qoa(this, r4fVar, (byte) 1);
            this.i3 = r4fVar;
            setLayoutManager(r4fVar);
        }
        o4f o4fVar = new o4f(this, context, i, i2, z, w7fVar, wieVar);
        this.j3 = o4fVar;
        setAdapter(o4fVar);
        if (b8fVar != null) {
            setOnItemClickListener(new dx9(this, b8fVar, (byte) 24));
        }
        if (c8fVar != null) {
            setOnItemLongClickListener(new dx9(this, c8fVar, (byte) 25));
        }
        s4f s4fVar = new s4f(this);
        s4fVar.m = false;
        s4fVar.C = false;
        s4fVar.o(h63.h);
        s4fVar.n(350L);
        setItemAnimator(s4fVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new x22(this, (byte) 12), new tb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        nm.e0(this, new mo9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i2 < o4fVar.H.size()) {
                d3f G = o4fVar.G(i2);
                if (G != null && G.d == i) {
                    return i2;
                }
                i2++;
            } else {
                return -1;
            }
        }
    }

    public final View K1(int i) {
        int i2 = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i2 < o4fVar.H.size()) {
                d3f G = o4fVar.G(i2);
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

    public final View L1(Object obj) {
        int i = 0;
        while (true) {
            o4f o4fVar = this.j3;
            if (i < o4fVar.H.size()) {
                d3f G = o4fVar.G(i);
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

    public boolean M1() {
        return false;
    }

    public final void N1(w7f w7fVar, boolean z) {
        this.m3 = z;
        m16 m16Var = new m16(new t30(this, (byte) 8));
        this.k3 = m16Var;
        m16Var.h(this);
        this.j3.Q = w7fVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            o4f o4fVar = this.j3;
            ArrayList arrayList = o4fVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                l4f l4fVar = (l4f) arrayList.get(i2);
                int i3 = l4fVar.b;
                if (i3 >= 0) {
                    int i4 = l4fVar.a;
                    if (o4fVar.n) {
                        i = aje.b5;
                    } else {
                        i = aje.X5;
                    }
                    int u0 = aje.u0(i, o4fVar.x);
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
                            Paint paint = this.w2;
                            if (paint == null) {
                                paint = new Paint(1);
                                this.w2 = paint;
                            }
                            paint.setColor(u0);
                            canvas.drawRect(0.0f, i5, getWidth(), i6, this.w2);
                        }
                    }
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public int getSpanCount() {
        tb6 tb6Var = this.i3;
        if (tb6Var instanceof hb4) {
            return ((hb4) tb6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        tb6 tb6Var = this.i3;
        if (tb6Var instanceof hb4) {
            ((hb4) tb6Var).x1(i);
        } else if (tb6Var != null && i != -1) {
            getContext();
            r4f r4fVar = new r4f(this, i, (byte) 1);
            r4fVar.O = new qoa(this, r4fVar, (byte) 2);
            this.i3 = r4fVar;
            setLayoutManager(r4fVar);
        }
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(kg9 kg9Var) {
    }

    public void R1(kg9 kg9Var) {
    }

    public void S1(kg9 kg9Var) {
    }

    public t4f(Context context, int i, int i2, boolean z, w7f w7fVar, b8f b8fVar, c8f c8fVar, wie wieVar) {
        this(context, i, i2, z, w7fVar, b8fVar, c8fVar, wieVar, -1, 1);
    }

    public t4f(e eVar, w7f w7fVar, b8f b8fVar, c8f c8fVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, w7fVar, b8fVar, c8fVar, eVar.getResourceProvider());
    }
}
