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
public abstract class r39 extends FrameLayout implements zu7 {
    public final cs0 a;
    public final lrc b;
    public final geb c;
    public final q39 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final o39 x;

    public r39(Context context, geb gebVar, final joa joaVar, iwb iwbVar) {
        super(context);
        this.w = new Rect();
        this.c = gebVar;
        Objects.requireNonNull(gebVar);
        this.x = new o39(gebVar, (byte) 0);
        final koa koaVar = (koa) this;
        cs0 cs0Var = new cs0(koaVar, context, iwbVar, joaVar, (byte) 2);
        this.a = cs0Var;
        cs0Var.setAllowDisallowInterceptTouch(true);
        q39 q39Var = new q39(koaVar);
        this.d = q39Var;
        q39Var.a = gebVar.a();
        cs0Var.setAdapter(q39Var);
        cs0Var.setTranslationY(bm.M(42.0f));
        lrc k = cs0Var.k(10, true);
        this.b = k;
        k.h(nwb.vi, nwb.G6, nwb.ti, nwb.wi, nwb.s8);
        k.r = 12;
        k.setPreTabClick(new alc() {
            @Override
            public final Object g(Integer num, Object obj) {
                reb storiesController;
                byte b = r3;
                final joa joaVar2 = joaVar;
                koa koaVar2 = koaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (koaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(joaVar2.a, joaVar2.b, joaVar2.c, new hoa(joaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !koaVar2.f) {
                            final int intValue = num.intValue();
                            kra kraVar = joaVar2.d;
                            e eVar = kraVar.y1;
                            storiesController = kraVar.getStoriesController();
                            if (storiesController.h(kraVar.m1)) {
                                wz5 K = wz5.K(eVar, view);
                                K.Z(new y19(joaVar2));
                                K.b(2131231771, kh6.M0(2131744388, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                kraVar.h(new sm9(K, (byte) 9), eVar, kraVar.m1, intValue);
                                K.b(2131232126, kh6.M0(2131744383, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, kh6.M0(2131744380, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, kh6.M0(2131744386, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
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
        k.setOnTabLongClick(new alc() {
            @Override
            public final Object g(Integer num, Object obj) {
                reb storiesController;
                byte b = r3;
                final joa joaVar2 = joaVar;
                koa koaVar2 = koaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (koaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            dk.P(joaVar2.a, joaVar2.b, joaVar2.c, new hoa(joaVar2, (byte) 0));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !koaVar2.f) {
                            final int intValue = num.intValue();
                            kra kraVar = joaVar2.d;
                            e eVar = kraVar.y1;
                            storiesController = kraVar.getStoriesController();
                            if (storiesController.h(kraVar.m1)) {
                                wz5 K = wz5.K(eVar, view);
                                K.Z(new y19(joaVar2));
                                K.b(2131231771, kh6.M0(2131744388, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                kraVar.h(new sm9(K, (byte) 9), eVar, kraVar.m1, intValue);
                                K.b(2131232126, kh6.M0(2131744383, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232808, kh6.M0(2131744380, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232118, kh6.M0(2131744386, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        joa joaVar3 = joaVar2;
                                        switch (b2) {
                                            case 0:
                                                kra kraVar2 = joaVar3.d;
                                                kraVar2.Y0(i, kraVar2.m1, kraVar2.y1);
                                                return;
                                            case 1:
                                                kra kraVar3 = joaVar3.d;
                                                kraVar3.a1(i, kraVar3.m1, kraVar3.y1);
                                                return;
                                            case 2:
                                                joaVar3.d.s1(i);
                                                return;
                                            default:
                                                kra kraVar4 = joaVar3.d;
                                                kraVar4.Z0(i, kraVar4.m1, kraVar4.y1);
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
        addView(k, k1f.e(-1, 42, 48));
        e(!gebVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((leb) obj).a));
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
        lrc lrcVar = this.b;
        if (lrcVar != null) {
            i = lrcVar.getCurrentTabId();
        } else {
            i = 0;
        }
        geb gebVar = this.c;
        boolean a = gebVar.a();
        q39 q39Var = this.d;
        q39Var.a = a;
        this.a.l(true);
        e(!gebVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (q39Var.i(i2) != -1) {
                bm.g3(new n39(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (lrcVar != null && i > 0 && gebVar.b(i) == null) {
            lrcVar.e(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            lrc lrcVar = this.b;
            lrcVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            kra kraVar = ((koa) this).y;
            kraVar.setReorderSaveShown(z4);
            boolean z5 = true;
            kraVar.L1(true);
            kraVar.U0();
            if (!z) {
                bm.r(this.x);
                int currentPosition = lrcVar.getCurrentPosition();
                q39 q39Var = this.d;
                int f = q39Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                geb gebVar = this.c;
                if (!z2) {
                    if (z3) {
                        gebVar.e(this.h);
                    }
                } else if (z3) {
                    gebVar.f();
                    gebVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = q39Var.i(f);
                lrcVar.f(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.m3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(t63.h);
        this.n.addUpdateListener(new f09(this, (byte) 2));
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
        geb gebVar = this.c;
        dv7.f(gebVar.a).b(this, dv7.m3);
        if (this.s != gebVar.h.isEmpty() && this.d.a == gebVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.c.a).n(this, dv7.m3);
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
            bm.g3(new n39(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
