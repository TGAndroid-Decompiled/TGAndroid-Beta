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
public abstract class h69 extends FrameLayout implements tw7 {
    public final bs0 a;
    public final nwc b;
    public final nhb c;
    public final g69 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final zm8 x;

    public h69(Context context, nhb nhbVar, final ora oraVar, k0c k0cVar) {
        super(context);
        this.w = new Rect();
        this.c = nhbVar;
        Objects.requireNonNull(nhbVar);
        this.x = new zm8(nhbVar, (byte) 29);
        final pra praVar = (pra) this;
        bs0 bs0Var = new bs0(praVar, context, k0cVar, oraVar, (byte) 2);
        this.a = bs0Var;
        bs0Var.setAllowDisallowInterceptTouch(true);
        g69 g69Var = new g69(praVar);
        this.d = g69Var;
        g69Var.a = nhbVar.a();
        bs0Var.setAdapter(g69Var);
        bs0Var.setTranslationY(bm.M(42.0f));
        nwc n = bs0Var.n(10, true);
        this.b = n;
        n.i(p0c.pi, p0c.A6, p0c.ni, p0c.qi, p0c.m8);
        n.r = 12;
        n.setPreTabClick(new wpc() {
            @Override
            public final Object i(Integer num, Object obj) {
                yhb storiesController;
                byte b = r3;
                final ora oraVar2 = oraVar;
                pra praVar2 = praVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (praVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(oraVar2.a, oraVar2.b, oraVar2.c, new eea(oraVar2, (byte) 3));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !praVar2.f) {
                            final int intValue = num.intValue();
                            kua kuaVar = oraVar2.d;
                            e eVar = kuaVar.h1;
                            storiesController = kuaVar.getStoriesController();
                            if (storiesController.h(kuaVar.Z0)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new l49(oraVar2));
                                K.b(2131231775, wi6.M0(2131744279, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                kuaVar.h(new hm8(K, (byte) 18), eVar, kuaVar.Z0, intValue);
                                K.b(2131232130, wi6.M0(2131744274, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232812, wi6.M0(2131744271, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232122, wi6.M0(2131744277, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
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
        n.setOnTabLongClick(new wpc() {
            @Override
            public final Object i(Integer num, Object obj) {
                yhb storiesController;
                byte b = r3;
                final ora oraVar2 = oraVar;
                pra praVar2 = praVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (praVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(oraVar2.a, oraVar2.b, oraVar2.c, new eea(oraVar2, (byte) 3));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !praVar2.f) {
                            final int intValue = num.intValue();
                            kua kuaVar = oraVar2.d;
                            e eVar = kuaVar.h1;
                            storiesController = kuaVar.getStoriesController();
                            if (storiesController.h(kuaVar.Z0)) {
                                g16 K = g16.K(eVar, view);
                                K.Z(new l49(oraVar2));
                                K.b(2131231775, wi6.M0(2131744279, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                kuaVar.h(new hm8(K, (byte) 18), eVar, kuaVar.Z0, intValue);
                                K.b(2131232130, wi6.M0(2131744274, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232812, wi6.M0(2131744271, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232122, wi6.M0(2131744277, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ora oraVar3 = oraVar2;
                                        switch (b2) {
                                            case 0:
                                                kua kuaVar2 = oraVar3.d;
                                                kuaVar2.a1(i, kuaVar2.Z0, kuaVar2.h1);
                                                return;
                                            case 1:
                                                kua kuaVar3 = oraVar3.d;
                                                kuaVar3.c1(i, kuaVar3.Z0, kuaVar3.h1);
                                                return;
                                            case 2:
                                                oraVar3.d.u1(i);
                                                return;
                                            default:
                                                kua kuaVar4 = oraVar3.d;
                                                kuaVar4.b1(i, kuaVar4.Z0, kuaVar4.h1);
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
        addView(n, o6f.e(-1, 42, 48));
        e(!nhbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((shb) obj).a));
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
        nwc nwcVar = this.b;
        if (nwcVar != null) {
            i = nwcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        nhb nhbVar = this.c;
        boolean a = nhbVar.a();
        g69 g69Var = this.d;
        g69Var.a = a;
        this.a.o(true);
        e(!nhbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (g69Var.i(i2) != -1) {
                bm.h3(new e69(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (nwcVar != null && i > 0 && nhbVar.b(i) == null) {
            nwcVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            nwc nwcVar = this.b;
            nwcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            kua kuaVar = ((pra) this).y;
            kuaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            kuaVar.L1(true);
            kuaVar.W0();
            if (!z) {
                bm.r(this.x);
                int currentPosition = nwcVar.getCurrentPosition();
                g69 g69Var = this.d;
                int f = g69Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                nhb nhbVar = this.c;
                if (!z2) {
                    if (z3) {
                        nhbVar.e(this.h);
                    }
                } else if (z3) {
                    nhbVar.f();
                    nhbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.o(z5);
                int i = g69Var.i(f);
                nwcVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(a73.h);
        this.n.addUpdateListener(new s39(this, (byte) 1));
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
        nhb nhbVar = this.c;
        xw7.f(nhbVar.a).b(this, xw7.p3);
        if (this.s != nhbVar.h.isEmpty() && this.d.a == nhbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.c.a).n(this, xw7.p3);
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
            bm.h3(new e69(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
