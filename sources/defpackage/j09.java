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
public abstract class j09 extends FrameLayout implements ss7 {
    public final hs0 a;
    public final trf b;
    public final h8b c;
    public final i09 d;
    public int e;
    public boolean f;
    public ArrayList h;
    public ValueAnimator n;
    public float r;
    public boolean s;
    public final Rect w;
    public final nv8 x;

    public j09(Context context, h8b h8bVar, final sca scaVar, wue wueVar) {
        super(context);
        this.w = new Rect();
        this.c = h8bVar;
        Objects.requireNonNull(h8bVar);
        this.x = new nv8(h8bVar, (byte) 8);
        final uja ujaVar = (uja) this;
        hs0 hs0Var = new hs0(ujaVar, context, wueVar, scaVar, (byte) 2);
        this.a = hs0Var;
        hs0Var.setAllowDisallowInterceptTouch(true);
        i09 i09Var = new i09(ujaVar);
        this.d = i09Var;
        i09Var.a = h8bVar.a();
        hs0Var.setAdapter(i09Var);
        hs0Var.setTranslationY(pm.M(42.0f));
        trf k = hs0Var.k(10, true);
        this.b = k;
        k.i(ave.pi, ave.A6, ave.ni, ave.qi, ave.m8);
        k.r = 12;
        k.setPreTabClick(new sjf() {
            @Override
            public final Object h(Integer num, Object obj) {
                t8b storiesController;
                byte b = r3;
                final sca scaVar2 = scaVar;
                uja ujaVar2 = ujaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ujaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            sk.P((Context) scaVar2.b, (e) scaVar2.c, (wue) scaVar2.d, new uv9(scaVar2, (byte) 10));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ujaVar2.f) {
                            tla tlaVar = (tla) scaVar2.e;
                            e eVar = tlaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = tlaVar.getStoriesController();
                            if (storiesController.h(tlaVar.c1)) {
                                wx5 K = wx5.K(eVar, view);
                                K.Z(new ry8(scaVar2));
                                K.b(2131231776, rf6.M0(2131744216, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                tlaVar.h(new g88(K, (byte) 26), eVar, tlaVar.c1, intValue);
                                K.b(2131232131, rf6.M0(2131744211, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, rf6.M0(2131744208, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, rf6.M0(2131744214, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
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
        k.setOnTabLongClick(new sjf() {
            @Override
            public final Object h(Integer num, Object obj) {
                t8b storiesController;
                byte b = r3;
                final sca scaVar2 = scaVar;
                uja ujaVar2 = ujaVar;
                switch (b) {
                    case 0:
                        Integer num2 = (Integer) obj;
                        if (ujaVar2.f) {
                            return Boolean.TRUE;
                        }
                        if (num.intValue() == -1) {
                            sk.P((Context) scaVar2.b, (e) scaVar2.c, (wue) scaVar2.d, new uv9(scaVar2, (byte) 10));
                            return Boolean.TRUE;
                        }
                        return Boolean.FALSE;
                    default:
                        View view = (View) obj;
                        if (num.intValue() != -1 && num.intValue() != 0 && !ujaVar2.f) {
                            tla tlaVar = (tla) scaVar2.e;
                            e eVar = tlaVar.k1;
                            final int intValue = num.intValue();
                            storiesController = tlaVar.getStoriesController();
                            if (storiesController.h(tlaVar.c1)) {
                                wx5 K = wx5.K(eVar, view);
                                K.Z(new ry8(scaVar2));
                                K.b(2131231776, rf6.M0(2131744216, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                tlaVar.h(new g88(K, (byte) 26), eVar, tlaVar.c1, intValue);
                                K.b(2131232131, rf6.M0(2131744211, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232813, rf6.M0(2131744208, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
                                                return;
                                        }
                                    }
                                }, false);
                                K.b(2131232123, rf6.M0(2131744214, null), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r3;
                                        int i = intValue;
                                        sca scaVar3 = scaVar2;
                                        switch (b2) {
                                            case 0:
                                                tla tlaVar2 = (tla) scaVar3.e;
                                                tlaVar2.b1(i, tlaVar2.c1, tlaVar2.k1);
                                                return;
                                            case 1:
                                                tla tlaVar3 = (tla) scaVar3.e;
                                                tlaVar3.d1(i, tlaVar3.c1, tlaVar3.k1);
                                                return;
                                            case 2:
                                                ((tla) scaVar3.e).v1(i);
                                                return;
                                            default:
                                                tla tlaVar4 = (tla) scaVar3.e;
                                                tlaVar4.c1(i, tlaVar4.c1, tlaVar4.k1);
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
        addView(k, g2i.e(-1, 42, 48));
        e(!h8bVar.h.isEmpty(), false, true);
    }

    private ArrayList<Integer> getAlbumIds() {
        ArrayList<Integer> arrayList = new ArrayList<>();
        ArrayList arrayList2 = this.c.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(Integer.valueOf(((m8b) obj).a));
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
        trf trfVar = this.b;
        if (trfVar != null) {
            i = trfVar.getCurrentTabId();
        } else {
            i = 0;
        }
        h8b h8bVar = this.c;
        boolean a = h8bVar.a();
        i09 i09Var = this.d;
        i09Var.a = a;
        this.a.l(true);
        e(!h8bVar.h.isEmpty(), true, false);
        int i2 = this.e;
        if (i2 > 0) {
            if (i09Var.i(i2) != -1) {
                pm.i3(new g09(this, this.e, (byte) 1), 500L);
                this.e = 0;
            }
        } else if (trfVar != null && i > 0 && h8bVar.b(i) == null) {
            trfVar.f(0, 0);
        }
    }

    public abstract void c();

    public final void d(boolean z, boolean z2) {
        boolean z3;
        if (this.f != z) {
            this.f = z;
            trf trfVar = this.b;
            trfVar.setReordering(z);
            if (z) {
                this.h = getAlbumIds();
            }
            boolean z4 = this.f;
            tla tlaVar = ((uja) this).y;
            tlaVar.setReorderSaveShown(z4);
            boolean z5 = true;
            tlaVar.M1(true);
            tlaVar.X0();
            if (!z) {
                pm.r(this.x);
                int currentPosition = trfVar.getCurrentPosition();
                i09 i09Var = this.d;
                int f = i09Var.f(currentPosition);
                ArrayList arrayList = this.h;
                if (arrayList != null && arrayList.equals(getAlbumIds())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                h8b h8bVar = this.c;
                if (!z2) {
                    if (z3) {
                        h8bVar.e(this.h);
                    }
                } else if (z3) {
                    h8bVar.f();
                    h8bVar.g(false);
                }
                this.h = null;
                if (!z2 && z3) {
                    z5 = false;
                }
                this.a.l(z5);
                int i = i09Var.i(f);
                trfVar.g(0.0f, i, i);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.p3 && ((Long) objArr[0]).longValue() == this.c.b) {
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
        this.n.setInterpolator(t43.h);
        this.n.addUpdateListener(new gv8(this, (byte) 4));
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
        h8b h8bVar = this.c;
        ws7.f(h8bVar.a).b(this, ws7.p3);
        if (this.s != h8bVar.h.isEmpty() && this.d.a == h8bVar.a()) {
            return;
        }
        b();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.c.a).n(this, ws7.p3);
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
            pm.i3(new g09(this, i, (byte) 0), 500L);
        } else {
            this.e = i;
        }
    }

    public void setReorderingAlbums(boolean z) {
        d(z, true);
    }
}
