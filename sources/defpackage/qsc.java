package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class qsc extends bn9 {
    public ug6 j3;
    public final ksc k3;
    public e66 l3;
    public boolean m3;
    public boolean n3;
    public boolean o3;
    public co9 p3;
    public boolean q3;

    public qsc(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, int i3, int i4) {
        super(context, f6cVar);
        this.q3 = true;
        if (i3 == -1) {
            zi2 zi2Var = new zi2(this, i4);
            this.j3 = zi2Var;
            setLayoutManager(zi2Var);
        } else {
            nsc nscVar = new nsc(this, i3, (byte) 0);
            nscVar.O = new osc(this, nscVar, (byte) 0);
            this.j3 = nscVar;
            setLayoutManager(nscVar);
        }
        ksc kscVar = new ksc(this, context, i, i2, z, rvcVar, f6cVar);
        this.k3 = kscVar;
        setAdapter(kscVar);
        if (wvcVar != null) {
            setOnItemClickListener(new g8a(this, wvcVar, (byte) 23));
        }
        if (xvcVar != null) {
            setOnItemLongClickListener(new g8a(this, xvcVar, (byte) 24));
        }
        psc pscVar = new psc(this);
        pscVar.m = false;
        pscVar.C = false;
        pscVar.o(i83.h);
        pscVar.n(350L);
        setItemAnimator(pscVar);
    }

    public final void G1(boolean z) {
        if (this.o3 == z) {
            return;
        }
        this.o3 = z;
        this.k3.R = z;
        cm.e0(this, new nx9(this, (byte) 24));
    }

    public final int H1(int i) {
        int i2 = 0;
        while (true) {
            ksc kscVar = this.k3;
            if (i2 < kscVar.H.size()) {
                zqc G = kscVar.G(i2);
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
            ksc kscVar = this.k3;
            if (i2 < kscVar.H.size()) {
                zqc G = kscVar.G(i2);
                if (G != null && G.d == i) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        return a1(i2);
    }

    public final View J1(Object obj) {
        int i = 0;
        while (true) {
            ksc kscVar = this.k3;
            if (i < kscVar.H.size()) {
                zqc G = kscVar.G(i);
                if (G != null && G.H == obj) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return a1(i);
    }

    public boolean K1() {
        return false;
    }

    public final void L1(rvc rvcVar, boolean z) {
        this.n3 = z;
        e66 e66Var = new e66(new j30(this, (byte) 8));
        this.l3 = e66Var;
        e66Var.h(this);
        this.k3.Q = rvcVar;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        int i;
        if (!g1()) {
            ksc kscVar = this.k3;
            ArrayList arrayList = kscVar.K;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                hsc hscVar = (hsc) arrayList.get(i2);
                int i3 = hscVar.b;
                if (i3 >= 0) {
                    int i4 = hscVar.a;
                    if (kscVar.n) {
                        i = j6c.b5;
                    } else {
                        i = j6c.X5;
                    }
                    int u0 = j6c.u0(i, kscVar.x);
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
        ug6 ug6Var = this.j3;
        if (ug6Var instanceof zd4) {
            return ((zd4) ug6Var).J;
        }
        return -1;
    }

    public void setReorderLongPressEnabled(boolean z) {
        this.q3 = z;
    }

    public void setSpanCount(int i) {
        ug6 ug6Var = this.j3;
        if (ug6Var instanceof zd4) {
            ((zd4) ug6Var).x1(i);
        } else if (ug6Var != null && i != -1) {
            getContext();
            nsc nscVar = new nsc(this, i, (byte) 1);
            nscVar.O = new osc(this, nscVar, (byte) 1);
            this.j3 = nscVar;
            setLayoutManager(nscVar);
        }
    }

    @Override
    public final void z1(int i, float f, boolean z) {
        A1(new f42(this, (byte) 12), new vb((byte) 13), i, f, z);
    }

    public void M1() {
    }

    public void N1() {
    }

    public void R1() {
    }

    public void O1(co9 co9Var) {
    }

    public void P1(co9 co9Var) {
    }

    public void Q1(co9 co9Var) {
    }

    public qsc(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar) {
        this(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar, -1, 1);
    }

    public qsc(e eVar, rvc rvcVar, wvc wvcVar, xvc xvcVar) {
        this(eVar.getContext(), eVar.getCurrentAccount(), eVar.getClassGuid(), false, rvcVar, wvcVar, xvcVar, eVar.getResourceProvider());
    }
}
