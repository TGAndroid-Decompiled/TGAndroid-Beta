package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
public abstract class oqb extends j5d {
    public long A0;
    public ArrayList B0;
    public int C0;
    public final mqb D0;
    public ArrayList E0;
    public fn8 F0;
    public boolean G0;
    public boolean H0;
    public int I0;
    public int J0;
    public Runnable K0;
    public final hn8 L0;
    public int M0;
    public int N0;
    public float O0;
    public boolean P0;
    public final l3b Q0;
    public final lwb R0;
    public int S0;
    public final ArrayList T0;
    public float U0;

    public oqb(int i, Context context, lwb lwbVar, cb3 cb3Var) {
        super(context);
        boolean z;
        this.E0 = new ArrayList();
        this.H0 = true;
        bwb bwbVar = (bwb) this;
        this.Q0 = new l3b(bwbVar, (byte) 5);
        this.S0 = -1;
        this.T0 = new ArrayList();
        this.C0 = i;
        this.L0 = new hn8(context);
        this.R0 = lwbVar;
        mqb mqbVar = new mqb(bwbVar, context, lwbVar, cb3Var);
        this.D0 = mqbVar;
        setAdapter(mqbVar);
        wka wkaVar = new wka(bwbVar, (byte) 25);
        if (this.q0 != null) {
            z = false;
        } else {
            z = true;
        }
        this.q0 = wkaVar;
        setChildrenDrawingOrderEnabled(true);
        this.s0 = (byte) 1;
        this.r0 = (byte) 2;
        if (z) {
            s();
        }
        setOffscreenPageLimit(0);
        b(new w19(bwbVar, lwbVar, (byte) 1));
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
                nqb nqbVar = (nqb) getChildAt(i);
                if (nqbVar.d && !nqbVar.a.s1.a()) {
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        this.R0.c(z);
    }

    public final void B() {
        if (this.S0 >= 0) {
            for (int i = 0; i < getChildCount(); i++) {
                if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && getCurrentItem() == this.S0) {
                    nqb nqbVar = (nqb) getChildAt(i);
                    if (!nqbVar.d) {
                        this.S0 = -1;
                        nqbVar.a(true);
                        ArrayList arrayList = this.B0;
                        jn8 jn8Var = nqbVar.a;
                        long j = nqbVar.b;
                        if (arrayList != null) {
                            ArrayList arrayList2 = nqbVar.c;
                            jn8Var.f1 = j;
                            jn8Var.d1 = arrayList2;
                            jn8Var.Y(0);
                        } else {
                            jn8Var.J0(0, j);
                        }
                    }
                }
            }
        }
    }

    public final void D(int r7, long r8, java.util.ArrayList r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oqb.D(int, long, java.util.ArrayList):void");
    }

    public final boolean E(boolean z) {
        lwb lwbVar = this.R0;
        boolean z2 = false;
        if (z) {
            int currentItem = getCurrentItem();
            ArrayList arrayList = this.B0;
            if (arrayList == null) {
                arrayList = this.E0;
            }
            if (currentItem < arrayList.size() - 1) {
                int currentItem2 = getCurrentItem() + 1;
                if (lwbVar.a && Build.VERSION.SDK_INT < 33) {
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
        if (lwbVar.a && Build.VERSION.SDK_INT < 33) {
            z2 = true;
        }
        x(currentItem3, !z2);
        return true;
    }

    public final void F() {
        boolean z;
        for (int i = 0; i < getChildCount(); i++) {
            jn8 jn8Var = (jn8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem() && !jn8Var.x3) {
                z = true;
            } else {
                z = false;
            }
            jn8Var.setActive(z);
        }
    }

    public long getCurrentDialogId() {
        if (this.B0 != null) {
            return this.A0;
        }
        if (getCurrentItem() < this.E0.size()) {
            return ((Long) this.E0.get(getCurrentItem())).longValue();
        }
        return 0L;
    }

    public jn8 getCurrentPeerView() {
        for (int i = 0; i < getChildCount(); i++) {
            if (((Integer) getChildAt(i).getTag()).intValue() == getCurrentItem()) {
                return (jn8) ((FrameLayout) getChildAt(i)).getChildAt(0);
            }
        }
        return null;
    }

    public ArrayList<Long> getDialogIds() {
        return this.E0;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G0) {
            this.G0 = false;
            jn8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                fn8 fn8Var = this.F0;
                cwb cwbVar = (cwb) fn8Var;
                cwbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
            }
        }
        B();
        F();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.H0 && !this.P0) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.P0) {
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setDelegate(fn8 fn8Var) {
        this.F0 = fn8Var;
    }

    public void setHorizontalProgressToDismiss(float f) {
        if (Math.abs(f) <= 1.0f && this.U0 != f) {
            this.U0 = f;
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
        if (this.I0 != i) {
            this.I0 = i;
            jn8 currentPeerView = getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.requestLayout();
            }
        }
    }

    public void setPaused(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            ((jn8) ((FrameLayout) getChildAt(i)).getChildAt(0)).setPaused(z);
        }
    }
}
