package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class pgf extends rb9 {
    public l86 i3;
    public final kgf j3;
    public cy5 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public rc9 o3;
    public boolean p3;

    public pgf(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar, int i3, int i4) {
        super(context, wueVar);
        this.p3 = true;
        if (i3 == -1) {
            wf2 wf2Var = new wf2(this, i4);
            this.i3 = wf2Var;
            setLayoutManager(wf2Var);
        } else {
            ngf ngfVar = new ngf(this, i3, (byte) 0);
            ngfVar.O = new xja(this, ngfVar, (byte) 1);
            this.i3 = ngfVar;
            setLayoutManager(ngfVar);
        }
        kgf kgfVar = new kgf(this, context, i, i2, z, rjfVar, wueVar);
        this.j3 = kgfVar;
        setAdapter(kgfVar);
        if (wjfVar != null) {
            setOnItemClickListener(new zs9(this, wjfVar, (byte) 24));
        }
        if (xjfVar != null) {
            setOnItemLongClickListener(new zs9(this, xjfVar, (byte) 25));
        }
        ogf ogfVar = new ogf(this);
        ogfVar.m = false;
        ogfVar.C = false;
        ogfVar.o(t43.h);
        ogfVar.n(350L);
        setItemAnimator(ogfVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new u12(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        pm.e0(this, new pk9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            kgf kgfVar = this.j3;
            if (i2 < kgfVar.H.size()) {
                aff G = kgfVar.G(i2);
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
            kgf kgfVar = this.j3;
            if (i2 < kgfVar.H.size()) {
                aff G = kgfVar.G(i2);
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
            kgf kgfVar = this.j3;
            if (i < kgfVar.H.size()) {
                aff G = kgfVar.G(i);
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

    public final void N1(rjf rjfVar, boolean z) {
        this.m3 = z;
        cy5 cy5Var = new cy5(new o30(this, (byte) 8));
        this.k3 = cy5Var;
        cy5Var.h(this);
        this.j3.Q = rjfVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            kgf kgfVar = this.j3;
            ArrayList arrayList = kgfVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hgf hgfVar = (hgf) arrayList.get(i2);
                int i3 = hgfVar.b;
                if (i3 >= 0) {
                    int i4 = hgfVar.a;
                    if (kgfVar.n) {
                        i = ave.b5;
                    } else {
                        i = ave.X5;
                    }
                    int u0 = ave.u0(i, kgfVar.x);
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
        l86 l86Var = this.i3;
        if (l86Var instanceof h94) {
            return ((h94) l86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        l86 l86Var = this.i3;
        if (l86Var instanceof h94) {
            ((h94) l86Var).x1(i);
        } else if (l86Var != null && i != -1) {
            getContext();
            ngf ngfVar = new ngf(this, i, (byte) 1);
            ngfVar.O = new xja(this, ngfVar, (byte) 2);
            this.i3 = ngfVar;
            setLayoutManager(ngfVar);
        }
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(rc9 rc9Var) {
    }

    public void R1(rc9 rc9Var) {
    }

    public void S1(rc9 rc9Var) {
    }

    public pgf(Context context, int i, int i2, boolean z, rjf rjfVar, wjf wjfVar, xjf xjfVar, wue wueVar) {
        this(context, i, i2, z, rjfVar, wjfVar, xjfVar, wueVar, -1, 1);
    }

    public pgf(e eVar, rjf rjfVar, wjf wjfVar, xjf xjfVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, rjfVar, wjfVar, xjfVar, eVar.getResourceProvider());
    }
}
