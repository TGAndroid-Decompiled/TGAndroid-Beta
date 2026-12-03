package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class rcb extends foc {
    public final pcb A0;
    public ArrayList B0;
    public ib8 C0;
    public boolean D0;
    public boolean E0;
    public int F0;
    public int G0;
    public Runnable H0;
    public final lb8 I0;
    public int J0;
    public int K0;
    public float L0;
    public boolean M0;
    public final opa N0;
    public final gib O0;
    public int P0;
    public final ArrayList Q0;
    public float R0;
    public long x0;
    public ArrayList y0;
    public int z0;

    public rcb(int i, Context context, gib gibVar, w73 w73Var) {
        super(context);
        boolean z;
        this.B0 = new ArrayList();
        this.E0 = true;
        whb whbVar = (whb) this;
        this.N0 = new opa(whbVar, (byte) 7);
        this.P0 = -1;
        this.Q0 = new ArrayList();
        this.z0 = i;
        this.I0 = new lb8(context);
        this.O0 = gibVar;
        pcb pcbVar = new pcb(whbVar, context, gibVar, w73Var);
        this.A0 = pcbVar;
        setAdapter(pcbVar);
        woa woaVar = new woa(whbVar, (byte) 18);
        if (this.n0 != null) {
            z = false;
        } else {
            z = true;
        }
        this.n0 = woaVar;
        setChildrenDrawingOrderEnabled(true);
        this.p0 = (byte) 1;
        this.o0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new zp8(whbVar, gibVar, (byte) 1));
        setOverScrollMode(2);
    }

    public static boolean C(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            if (arrayList2 == null) {
                return true;
            }
        } else if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
            return false;
        } else {
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != arrayList2.get(i)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final void A() {
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < getChildCount()) {
                qcb qcbVar = (qcb) getChildAt(i);
                if (qcbVar.d && !qcbVar.a.I1.a()) {
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        this.O0.c(z);
    }

    public final void B() {
        if (this.P0 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && getCurrentItem() == this.P0) {
                    qcb qcbVar = (qcb) getChildAt(i);
                    if (!qcbVar.d) {
                        this.P0 = -1;
                        qcbVar.a(true);
                        ArrayList arrayList = this.y0;
                        nb8 nb8Var = qcbVar.a;
                        long j = qcbVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = qcbVar.c;
                            nb8Var.v1 = j;
                            nb8Var.t1 = arrayList2;
                            nb8Var.g0(0);
                        } else {
                            nb8Var.R0(0, j);
                        }
                    }
                }
            }
        }
    }

    public final void D(int r7, long r8, java.util.ArrayList r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rcb.D(int, long, java.util.ArrayList):void");
    }

    public final boolean E(boolean z) {
        gib gibVar = this.O0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.y0;
            if (arrayList == null) {
                arrayList = this.B0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (gibVar.a && Build.VERSION.SDK_INT < 33) {
                    z2 = true;
                }
                x(currentItem2, !z2);
                return true;
            }
        }
        if (z || getCurrentItem() <= 0) {
            return false;
        }
        int currentItem3 = getCurrentItem() - 1;
        if (gibVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        boolean z;
        for (int i = 0; i < getChildCount(); i++) {
            nb8 nb8Var = (nb8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !nb8Var.N3) {
                z = true;
            } else {
                z = false;
            }
            nb8Var.setActive(z);
        }
    }

    public long getCurrentDialogId() {
        if (this.y0 != null) {
            return this.x0;
        }
        if (getCurrentItem() < this.B0.size()) {
            return ((Long) this.B0.get(getCurrentItem())).longValue();
        }
        return 0L;
    }

    public nb8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (nb8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.B0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.E0 && !this.M0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.D0) {
            this.D0 = false;
            nb8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                ib8 ib8Var = this.C0;
                xhb xhbVar = (xhb) ib8Var;
                xhbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.E0 && !this.M0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.M0) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setDelegate(ib8 ib8Var) {
        this.C0 = ib8Var;
    }

    public void setHorizontalProgressToDismiss(float f) {
        if (Math.abs(f) <= 1.0f && this.R0 != f) {
            this.R0 = f;
            setCameraDistance(getWidth() * 15);
            float f2 = 0.0f;
            if (f < 0.0f) {
                f2 = getWidth();
            }
            setPivotX(f2);
            setPivotY(getHeight() * 0.5f);
            setRotationY(f * 90.0f);
        }
    }

    public void setKeyboardHeight(int i) {
        if (this.F0 != i) {
            this.F0 = i;
            nb8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((nb8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
