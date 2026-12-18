package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public abstract class gb9 extends FrameLayout implements r18 {
    public final ts0 a;
    public final o3d b;
    public final knb c;
    public final fb9 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final bb9 x;

    public gb9(Context context, knb knbVar, final oxa oxaVar, f6c f6cVar) {
        super(context);
        this.w = new Rect();
        this.c = knbVar;
        Objects.requireNonNull(knbVar);
        this.x = new bb9(knbVar, (byte) 1);
        final pxa pxaVar = (pxa) this;
        ts0 ts0Var = new ts0(pxaVar, context, f6cVar, oxaVar, (byte) 2);
        this.a = ts0Var;
        ts0Var.setAllowDisallowInterceptTouch(true);
        fb9 fb9Var = new fb9(pxaVar);
        this.d = fb9Var;
        fb9Var.a = knbVar.a();
        ts0Var.setAdapter(fb9Var);
        ts0Var.setTranslationY(cm.M(42.0f));
        o3d n = ts0Var.n(10, true);
        this.b = n;
        n.i(j6c.pi, j6c.A6, j6c.ni, j6c.qi, j6c.m8);
        n.r = 12;
        n.setPreTabClick(new svc() {
            @Override
            public final Object i(Integer num, Object obj) {
                vnb storiesController;
                byte b = r3;
                final oxa oxaVar2 = oxaVar;
                pxa pxaVar2 = pxaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (pxaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ek.P(oxaVar2.a, oxaVar2.b, oxaVar2.c, new uva(oxaVar2, (byte) 2));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pxaVar2.f) {
                            final int intValue = num.intValue();
                            m0b m0bVar = oxaVar2.d;
                            e eVar = m0bVar.i1;
                            storiesController = m0bVar.getStoriesController();
                            if (storiesController.h(m0bVar.a1)) {
                                y56 K = y56.K(eVar, view);
                                K.Z(new o99(oxaVar2));
                                K.b(2131231775, on6.M0(2131744322, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                m0bVar.h(new it8(K, (byte) 17), eVar, m0bVar.a1, intValue);
                                K.b(2131232130, on6.M0(2131744317, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232812, on6.M0(2131744314, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232122, on6.M0(2131744320, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        n.setOnTabLongClick(new svc() {
            @Override
            public final Object i(Integer num, Object obj) {
                vnb storiesController;
                byte b = r3;
                final oxa oxaVar2 = oxaVar;
                pxa pxaVar2 = pxaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (pxaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            ek.P(oxaVar2.a, oxaVar2.b, oxaVar2.c, new uva(oxaVar2, (byte) 2));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !pxaVar2.f) {
                            final int intValue = num.intValue();
                            m0b m0bVar = oxaVar2.d;
                            e eVar = m0bVar.i1;
                            storiesController = m0bVar.getStoriesController();
                            if (storiesController.h(m0bVar.a1)) {
                                y56 K = y56.K(eVar, view);
                                K.Z(new o99(oxaVar2));
                                K.b(2131231775, on6.M0(2131744322, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                m0bVar.h(new it8(K, (byte) 17), eVar, m0bVar.a1, intValue);
                                K.b(2131232130, on6.M0(2131744317, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232812, on6.M0(2131744314, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232122, on6.M0(2131744320, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        oxa oxaVar3 = oxaVar2;
                                        switch (b2) {
                                            case 0:
                                                m0b m0bVar2 = oxaVar3.d;
                                                m0bVar2.Z0(i, m0bVar2.a1, m0bVar2.i1);
                                                return;
                                            case 1:
                                                m0b m0bVar3 = oxaVar3.d;
                                                m0bVar3.b1(i, m0bVar3.a1, m0bVar3.i1);
                                                return;
                                            case 2:
                                                oxaVar3.d.t1(i);
                                                return;
                                            default:
                                                m0b m0bVar4 = oxaVar3.d;
                                                m0bVar4.a1(i, m0bVar4.a1, m0bVar4.i1);
                                                return;
                                        }
                                    }
                                }, true);
                                K.c0();
                            }
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                }
            }
        });
        addView(n, zdf.e(-1, 42, 48));
        e(!knbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((pnb) obj).a));
        }
        return arrayList;
    }

    public final boolean a() {
        ArrayList arrayList;
        if (this.f && (arrayList = this.h) != null && !arrayList.equals(getAlbumIds())) {
            return true;
        }
        return false;
    }

    public final void b() {
        int i;
        o3d o3dVar = this.b;
        if (o3dVar != null) {
            i = o3dVar.getCurrentTabId();
        } else {
            i = 0;
        }
        knb knbVar = this.c;
        boolean a = knbVar.a();
        fb9 fb9Var = this.d;
        fb9Var.a = a;
        this.a.o(true);
        e(!knbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (fb9Var.i(i2) != -1) {
                cm.g3(new db9(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (o3dVar != null && i > 0 && knbVar.b(i) == null) {
            o3dVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            o3d o3dVar = this.b;
            o3dVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            m0b m0bVar = ((pxa) this).y;
            m0bVar.setReorderSaveShown(z4);
            boolean z5 = true;
            m0bVar.K1(true);
            m0bVar.V0();
            if (!z) {
                cm.r(this.x);
                int currentPosition = o3dVar.getCurrentPosition();
                fb9 fb9Var = this.d;
                int f = fb9Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                knb knbVar = this.c;
                if (!z2) {
                    if (z3) {
                        knbVar.e(this.h);
                    }
                } else if (z3) {
                    knbVar.f();
                    knbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.o(z5);
                int i = fb9Var.i(f);
                o3dVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
            b();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.s && super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public final void e(boolean z, boolean z2, boolean z3) {
        if (this.s == z && !z3) {
            return;
        }
        this.s = z;
        setEnabled(z);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.r = f;
            c();
            return;
        }
        float f2 = this.r;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.n = ofFloat;
        ofFloat.setDuration(480L);
        this.n.setInterpolator(i83.h);
        this.n.addUpdateListener(new v79(this, (byte) 2));
        this.n.start();
    }

    public int getCurrentAlbumId() {
        return this.d.f(this.b.getCurrentPosition());
    }

    public float getVisibilityFactor() {
        return this.r;
    }

    public float getVisualHeight() {
        return getMeasuredHeight() * this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        knb knbVar = this.c;
        v18.f(knbVar.a).b(this, v18.m3);
        if (this.s != knbVar.h.isEmpty() && this.d.a == knbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.c.a).n(this, v18.m3);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Rect rect = this.w;
        rect.set(0, 0, getMeasuredWidth(), (int) getVisualHeight());
        setClipBounds(rect);
    }

    public void setInitialTabId(int i) {
        if (this.d.i(i) != -1) {
            cm.g3(new db9(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
