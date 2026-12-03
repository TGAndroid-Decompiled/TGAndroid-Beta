package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class pfc extends lc9 {
    public u86 f3;
    public final kfc g3;
    public hy5 h3;
    public boolean i3;
    public boolean j3;
    public boolean k3;
    public od9 l3;
    public boolean m3;

    public pfc(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar, int i3, int i4) {
        super(context, rtbVar);
        this.m3 = true;
        if (i3 == -1) {
            eh2 eh2Var = new eh2(this, i4);
            this.f3 = eh2Var;
            setLayoutManager(eh2Var);
        } else {
            nfc nfcVar = new nfc(this, i3, (byte) 0);
            nfcVar.O = new nma(this, nfcVar, (byte) 1);
            this.f3 = nfcVar;
            setLayoutManager(nfcVar);
        }
        kfc kfcVar = new kfc(this, context, i, i2, z, iicVar, rtbVar);
        this.g3 = kfcVar;
        setAdapter(kfcVar);
        if (nicVar != null) {
            setOnItemClickListener(new j2a(this, nicVar, (byte) 18));
        }
        if (oicVar != null) {
            setOnItemLongClickListener(new j2a(this, oicVar, (byte) 19));
        }
        ofc ofcVar = new ofc(this);
        ofcVar.m = false;
        ofcVar.C = false;
        ofcVar.o(j63.h);
        ofcVar.n(350L);
        setItemAnimator(ofcVar);
    }

    public final void G1(boolean z) {
        if (this.k3 == z) {
            return;
        }
        this.k3 = z;
        this.g3.O = z;
        ol.e0(this, new an9(this, (byte) 23));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            kfc kfcVar = this.g3;
            if (i2 < kfcVar.E.size()) {
                bec G = kfcVar.G(i2);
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
            kfc kfcVar = this.g3;
            if (i2 < kfcVar.E.size()) {
                bec G = kfcVar.G(i2);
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
            kfc kfcVar = this.g3;
            if (i < kfcVar.E.size()) {
                bec G = kfcVar.G(i);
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

    public final void L1(iic iicVar, boolean z) {
        this.j3 = z;
        hy5 hy5Var = new hy5(new p20(this, (byte) 8));
        this.h3 = hy5Var;
        hy5Var.h(this);
        this.g3.N = iicVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            kfc kfcVar = this.g3;
            ArrayList arrayList = kfcVar.H;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hfc hfcVar = (hfc) arrayList.get(i2);
                int i3 = hfcVar.b;
                if (i3 >= 0) {
                    int i4 = hfcVar.a;
                    if (kfcVar.n) {
                        i = wtb.h5;
                    } else {
                        i = wtb.d6;
                    }
                    int v0 = wtb.v0(i, kfcVar.x);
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
        u86 u86Var = this.f3;
        if (u86Var instanceof r94) {
            return ((r94) u86Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.m3 = z;
    }

    public void setSpanCount(int i) {
        u86 u86Var = this.f3;
        if (u86Var instanceof r94) {
            ((r94) u86Var).x1(i);
        } else if (u86Var != null && i != -1) {
            getContext();
            nfc nfcVar = new nfc(this, i, (byte) 1);
            nfcVar.O = new nma(this, nfcVar, (byte) 2);
            this.f3 = nfcVar;
            setLayoutManager(nfcVar);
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

    public void O1(od9 od9Var) {
    }

    public void P1(od9 od9Var) {
    }

    public void Q1(od9 od9Var) {
    }

    public void R1() {
    }

    public pfc(Context context, int i, int i2, boolean z, iic iicVar, nic nicVar, oic oicVar, rtb rtbVar) {
        this(context, i, i2, z, iicVar, nicVar, oicVar, rtbVar, -1, 1);
    }

    public pfc(e eVar, iic iicVar, nic nicVar, oic oicVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, iicVar, nicVar, oicVar, eVar.getResourceProvider());
    }
}
