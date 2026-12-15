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
public abstract class i49 extends FrameLayout implements kv7 {
    public final ds0 a;
    public final usc b;
    public final nfb c;
    public final h49 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final f49 x;

    public i49(Context context, nfb nfbVar, final lpa lpaVar, rxb rxbVar) {
        super(context);
        this.w = new Rect();
        this.c = nfbVar;
        Objects.requireNonNull(nfbVar);
        this.x = new f49(nfbVar, (byte) 0);
        final mpa mpaVar = (mpa) this;
        ds0 ds0Var = new ds0(mpaVar, context, rxbVar, lpaVar, (byte) 2);
        this.a = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        h49 h49Var = new h49(mpaVar);
        this.d = h49Var;
        h49Var.a = nfbVar.a();
        ds0Var.setAdapter(h49Var);
        ds0Var.setTranslationY(bm.M(42.0f));
        usc l = ds0Var.l(10, true);
        this.b = l;
        l.i(vxb.pi, vxb.A6, vxb.ni, vxb.qi, vxb.m8);
        l.r = 12;
        l.setPreTabClick(new kmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                yfb storiesController;
                byte b = r3;
                final lpa lpaVar2 = lpaVar;
                mpa mpaVar2 = mpaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (mpaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(lpaVar2.a, lpaVar2.b, lpaVar2.c, new jpa(lpaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !mpaVar2.f) {
                            final int intValue = num.intValue();
                            nsa nsaVar = lpaVar2.d;
                            e eVar = nsaVar.y1;
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.m1)) {
                                q06 K = q06.K(eVar, view);
                                K.Z(new q29(lpaVar2));
                                K.b(2131231771, fi6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new fv8(K, (byte) 15), eVar, nsaVar.m1, intValue);
                                K.b(2131232126, fi6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, fi6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, fi6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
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
        l.setOnTabLongClick(new kmc() {
            @Override
            public final Object f(Integer num, Object obj) {
                yfb storiesController;
                byte b = r3;
                final lpa lpaVar2 = lpaVar;
                mpa mpaVar2 = mpaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (mpaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(lpaVar2.a, lpaVar2.b, lpaVar2.c, new jpa(lpaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !mpaVar2.f) {
                            final int intValue = num.intValue();
                            nsa nsaVar = lpaVar2.d;
                            e eVar = nsaVar.y1;
                            storiesController = nsaVar.getStoriesController();
                            if (storiesController.h(nsaVar.m1)) {
                                q06 K = q06.K(eVar, view);
                                K.Z(new q29(lpaVar2));
                                K.b(2131231771, fi6.M0(2131744358, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                nsaVar.h(new fv8(K, (byte) 15), eVar, nsaVar.m1, intValue);
                                K.b(2131232126, fi6.M0(2131744353, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, fi6.M0(2131744350, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, fi6.M0(2131744356, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        lpa lpaVar3 = lpaVar2;
                                        switch (b2) {
                                            case 0:
                                                nsa nsaVar2 = lpaVar3.d;
                                                nsaVar2.Y0(i, nsaVar2.m1, nsaVar2.y1);
                                                return;
                                            case 1:
                                                nsa nsaVar3 = lpaVar3.d;
                                                nsaVar3.a1(i, nsaVar3.m1, nsaVar3.y1);
                                                return;
                                            case 2:
                                                lpaVar3.d.s1(i);
                                                return;
                                            default:
                                                nsa nsaVar4 = lpaVar3.d;
                                                nsaVar4.Z0(i, nsaVar4.m1, nsaVar4.y1);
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
        addView(l, x2f.e(-1, 42, 48));
        e(!nfbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((sfb) obj).a));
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
        usc uscVar = this.b;
        if (uscVar != null) {
            i = uscVar.getCurrentTabId();
        } else {
            i = 0;
        }
        nfb nfbVar = this.c;
        boolean a = nfbVar.a();
        h49 h49Var = this.d;
        h49Var.a = a;
        this.a.m(true);
        e(!nfbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (h49Var.i(i2) != -1) {
                bm.g3(new e49(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (uscVar != null && i > 0 && nfbVar.b(i) == null) {
            uscVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            usc uscVar = this.b;
            uscVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            nsa nsaVar = ((mpa) this).y;
            nsaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            nsaVar.L1(true);
            nsaVar.U0();
            if (!z) {
                bm.r(this.x);
                int currentPosition = uscVar.getCurrentPosition();
                h49 h49Var = this.d;
                int f = h49Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                nfb nfbVar = this.c;
                if (!z2) {
                    if (z3) {
                        nfbVar.e(this.h);
                    }
                } else if (z3) {
                    nfbVar.f();
                    nfbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.m(z5);
                int i = h49Var.i(f);
                uscVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(f73.h);
        this.n.addUpdateListener(new b29(this, (byte) 1));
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
        nfb nfbVar = this.c;
        ov7.f(nfbVar.a).b(this, ov7.m3);
        if (this.s != nfbVar.h.isEmpty() && this.d.a == nfbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.c.a).n(this, ov7.m3);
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
            bm.g3(new e49(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
