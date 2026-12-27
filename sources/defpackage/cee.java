package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class cee extends oo9 {
    public xh6 i3;
    public final wde j3;
    public e76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public pp9 o3;
    public boolean p3;

    public cee(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, int i3, int i4) {
        super(context, krdVar);
        this.p3 = true;
        if (i3 == -1) {
            uj2 uj2Var = new uj2(this, i4);
            this.i3 = uj2Var;
            setLayoutManager(uj2Var);
        } else {
            zde zdeVar = new zde(this, i3, (byte) 0);
            zdeVar.O = new aee(this, zdeVar, (byte) 0);
            this.i3 = zdeVar;
            setLayoutManager(zdeVar);
        }
        wde wdeVar = new wde(this, context, i, i2, z, jheVar, krdVar);
        this.j3 = wdeVar;
        setAdapter(wdeVar);
        if (oheVar != null) {
            setOnItemClickListener(new m6a(this, oheVar, (byte) 24));
        }
        if (pheVar != null) {
            setOnItemLongClickListener(new m6a(this, pheVar, (byte) 25));
        }
        bee beeVar = new bee(this);
        beeVar.m = false;
        beeVar.C = false;
        beeVar.o(d93.h);
        beeVar.n(350L);
        setItemAnimator(beeVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new v42(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        an.e0(this, new rx9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            wde wdeVar = this.j3;
            if (i2 < wdeVar.H.size()) {
                lce G = wdeVar.G(i2);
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
            wde wdeVar = this.j3;
            if (i2 < wdeVar.H.size()) {
                lce G = wdeVar.G(i2);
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
            wde wdeVar = this.j3;
            if (i < wdeVar.H.size()) {
                lce G = wdeVar.G(i);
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

    public final void N1(jhe jheVar, boolean z) {
        this.m3 = z;
        e76 e76Var = new e76(new i40(this, (byte) 8));
        this.k3 = e76Var;
        e76Var.h(this);
        this.j3.Q = jheVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            wde wdeVar = this.j3;
            ArrayList arrayList = wdeVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tde tdeVar = (tde) arrayList.get(i2);
                int i3 = tdeVar.b;
                if (i3 >= 0) {
                    int i4 = tdeVar.a;
                    if (wdeVar.n) {
                        i = ord.b5;
                    } else {
                        i = ord.X5;
                    }
                    int u0 = ord.u0(i, wdeVar.x);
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
        xh6 xh6Var = this.i3;
        if (xh6Var instanceof we4) {
            return ((we4) xh6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        xh6 xh6Var = this.i3;
        if (xh6Var instanceof we4) {
            ((we4) xh6Var).x1(i);
        } else if (xh6Var != null && i != -1) {
            getContext();
            zde zdeVar = new zde(this, i, (byte) 1);
            zdeVar.O = new aee(this, zdeVar, (byte) 1);
            this.i3 = zdeVar;
            setLayoutManager(zdeVar);
        }
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(pp9 pp9Var) {
    }

    public void R1(pp9 pp9Var) {
    }

    public void S1(pp9 pp9Var) {
    }

    public cee(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar) {
        this(context, i, i2, z, jheVar, oheVar, pheVar, krdVar, -1, 1);
    }

    public cee(e eVar, jhe jheVar, ohe oheVar, phe pheVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, jheVar, oheVar, pheVar, eVar.getResourceProvider());
    }
}
