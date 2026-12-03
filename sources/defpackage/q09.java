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
public abstract class q09 extends FrameLayout implements as7 {
    public final sr0 a;
    public final voc b;
    public final mbb c;
    public final p09 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final rj8 x;

    public q09(Context context, mbb mbbVar, final ula ulaVar) {
        super(context);
        this.w = new Rect();
        this.c = mbbVar;
        Objects.requireNonNull(mbbVar);
        this.x = new rj8(mbbVar, (byte) 21);
        final vla vlaVar = (vla) this;
        sr0 sr0Var = new sr0(vlaVar, context, ulaVar, (byte) 2);
        this.a = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        p09 p09Var = new p09(vlaVar);
        this.d = p09Var;
        p09Var.a = mbbVar.a();
        sr0Var.setAdapter(p09Var);
        sr0Var.setTranslationY(pl.M(42.0f));
        voc k = sr0Var.k(10, true);
        this.b = k;
        k.h(wtb.xi, wtb.G6, wtb.vi, wtb.yi, wtb.s8);
        k.r = 12;
        k.setPreTabClick(new kic() {
            @Override
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b = r3;
                final ula ulaVar2 = ulaVar;
                vla vlaVar2 = vlaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (vlaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            rj.P(ulaVar2.a, ulaVar2.b, ulaVar2.c, new jk9(ulaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !vlaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = ulaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                dy5 K = dy5.K(eVar, view);
                                K.Z(new yy8(ulaVar2));
                                K.b(2131231770, qf6.M0(2131744438, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                uoaVar.h(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                K.b(2131232124, qf6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, qf6.M0(2131744430, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, qf6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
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
        k.setOnTabLongClick(new kic() {
            @Override
            public final Object g(Integer num, Object obj) {
                xbb storiesController;
                byte b = r3;
                final ula ulaVar2 = ulaVar;
                vla vlaVar2 = vlaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (vlaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            rj.P(ulaVar2.a, ulaVar2.b, ulaVar2.c, new jk9(ulaVar2, (byte) 29));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !vlaVar2.f) {
                            final int intValue = num.intValue();
                            uoa uoaVar = ulaVar2.d;
                            e eVar = uoaVar.y1;
                            storiesController = uoaVar.getStoriesController();
                            if (storiesController.h(uoaVar.m1)) {
                                dy5 K = dy5.K(eVar, view);
                                K.Z(new yy8(ulaVar2));
                                K.b(2131231770, qf6.M0(2131744438, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                uoaVar.h(new yt8(K, (byte) 16), eVar, uoaVar.m1, intValue);
                                K.b(2131232124, qf6.M0(2131744433, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232801, qf6.M0(2131744430, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232116, qf6.M0(2131744436, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        ula ulaVar3 = ulaVar2;
                                        switch (b2) {
                                            case 0:
                                                uoa uoaVar2 = ulaVar3.d;
                                                uoaVar2.Y0(i, uoaVar2.m1, uoaVar2.y1);
                                                return;
                                            case 1:
                                                uoa uoaVar3 = ulaVar3.d;
                                                uoaVar3.a1(i, uoaVar3.m1, uoaVar3.y1);
                                                return;
                                            case 2:
                                                ulaVar3.d.s1(i);
                                                return;
                                            default:
                                                uoa uoaVar4 = ulaVar3.d;
                                                uoaVar4.Z0(i, uoaVar4.m1, uoaVar4.y1);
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
        addView(k, sye.e(-1, 42, 48));
        e(!mbbVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((rbb) obj).a));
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
        voc vocVar = this.b;
        if (vocVar != null) {
            i = vocVar.getCurrentTabId();
        } else {
            i = 0;
        }
        mbb mbbVar = this.c;
        boolean a = mbbVar.a();
        p09 p09Var = this.d;
        p09Var.a = a;
        this.a.l(true);
        e(!mbbVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (p09Var.i(i2) != -1) {
                pl.f3(new o09(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (vocVar != null && i > 0 && mbbVar.b(i) == null) {
            vocVar.e(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            voc vocVar = this.b;
            vocVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            uoa uoaVar = ((vla) this).y;
            uoaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            uoaVar.L1(true);
            uoaVar.U0();
            if (!z) {
                pl.r(this.x);
                int currentPosition = vocVar.getCurrentPosition();
                p09 p09Var = this.d;
                int f = p09Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                mbb mbbVar = this.c;
                if (!z2) {
                    if (z3) {
                        mbbVar.e(this.h);
                    }
                } else if (z3) {
                    mbbVar.f();
                    mbbVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = p09Var.i(f);
                vocVar.f(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.k3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(k63.h);
        this.n.addUpdateListener(new mt7(this, (byte) 24));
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
        mbb mbbVar = this.c;
        es7.f(mbbVar.a).b(this, es7.k3);
        if (this.s != mbbVar.h.isEmpty() && this.d.a == mbbVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c.a).n(this, es7.k3);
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
            pl.f3(new o09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
