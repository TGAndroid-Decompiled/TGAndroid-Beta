package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class ptc extends un9 {
    public bi6 i3;
    public final jtc j3;
    public j76 k3;
    public boolean l3;
    public boolean m3;
    public boolean n3;
    public vo9 o3;
    public boolean p3;

    public ptc(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar, int i3, int i4) {
        super(context, z6cVar);
        this.p3 = true;
        if (i3 == -1) {
            bk2 bk2Var = new bk2(this, i4);
            this.i3 = bk2Var;
            setLayoutManager(bk2Var);
        } else {
            mtc mtcVar = new mtc(this, i3, (byte) 0);
            mtcVar.O = new ntc(this, mtcVar, (byte) 0);
            this.i3 = mtcVar;
            setLayoutManager(mtcVar);
        }
        jtc jtcVar = new jtc(this, context, i, i2, z, vwcVar, z6cVar);
        this.j3 = jtcVar;
        setAdapter(jtcVar);
        if (axcVar != null) {
            setOnItemClickListener(new l8a(this, axcVar, (byte) 23));
        }
        if (bxcVar != null) {
            setOnItemLongClickListener(new l8a(this, bxcVar, (byte) 24));
        }
        otc otcVar = new otc(this);
        otcVar.m = false;
        otcVar.C = false;
        otcVar.o(k93.h);
        otcVar.n(350L);
        setItemAnimator(otcVar);
    }

    @Override
    public final void A1(int i, float f, boolean z) {
        B1(new a52(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public final void I1(boolean z) {
        if (this.n3 == z) {
            return;
        }
        this.n3 = z;
        this.j3.R = z;
        cn.e0(this, new yw9(this, (byte) 27));
    }

    public final int J1(int i) {
        int i2 = 0;
        while (true) {
            jtc jtcVar = this.j3;
            if (i2 < jtcVar.H.size()) {
                yrc G = jtcVar.G(i2);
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
            jtc jtcVar = this.j3;
            if (i2 < jtcVar.H.size()) {
                yrc G = jtcVar.G(i2);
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
            jtc jtcVar = this.j3;
            if (i < jtcVar.H.size()) {
                yrc G = jtcVar.G(i);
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

    public final void N1(vwc vwcVar, boolean z) {
        this.m3 = z;
        j76 j76Var = new j76(new k40(this, (byte) 8));
        this.k3 = j76Var;
        j76Var.h(this);
        this.j3.Q = vwcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!h1()) {
            jtc jtcVar = this.j3;
            ArrayList arrayList = jtcVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                gtc gtcVar = (gtc) arrayList.get(i2);
                int i3 = gtcVar.b;
                if (i3 >= 0) {
                    int i4 = gtcVar.a;
                    if (jtcVar.n) {
                        i = d7c.b5;
                    } else {
                        i = d7c.X5;
                    }
                    int u0 = d7c.u0(i, jtcVar.x);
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
        bi6 bi6Var = this.i3;
        if (bi6Var instanceof bf4) {
            return ((bf4) bi6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.p3 = z;
    }

    public void setSpanCount(int i) {
        bi6 bi6Var = this.i3;
        if (bi6Var instanceof bf4) {
            ((bf4) bi6Var).x1(i);
        } else if (bi6Var != null && i != -1) {
            getContext();
            mtc mtcVar = new mtc(this, i, (byte) 1);
            mtcVar.O = new ntc(this, mtcVar, (byte) 1);
            this.i3 = mtcVar;
            setLayoutManager(mtcVar);
        }
    }

    public void O1() {
    }

    public void P1() {
    }

    public void T1() {
    }

    public void Q1(vo9 vo9Var) {
    }

    public void R1(vo9 vo9Var) {
    }

    public void S1(vo9 vo9Var) {
    }

    public ptc(Context context, int i, int i2, boolean z, vwc vwcVar, axc axcVar, bxc bxcVar, z6c z6cVar) {
        this(context, i, i2, z, vwcVar, axcVar, bxcVar, z6cVar, -1, 1);
    }

    public ptc(e eVar, vwc vwcVar, axc axcVar, bxc bxcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, vwcVar, axcVar, bxcVar, eVar.getResourceProvider());
    }
}
