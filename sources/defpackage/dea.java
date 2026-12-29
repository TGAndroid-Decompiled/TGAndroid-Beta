package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
public final class dea extends FrameLayout {
    public long H;
    public final yda I;
    public final ArrayList J;
    public final ArrayList K;
    public final kda L;
    public float M;
    public final aea a;
    public float b;
    public float c;
    public float d;
    public final bea e;
    public float f;
    public final xda h;
    public float n;
    public final lmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public dea(lmb lmbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new kda();
        y73 y73Var = lmbVar.H;
        this.r = lmbVar;
        xda xdaVar = new xda(this, lmbVar, getContext());
        this.h = xdaVar;
        Drawable e = h50.e(context, 2131232760);
        this.s = e;
        ane.x(this, e, yle.b5, y73Var, PorterDuff.Mode.MULTIPLY);
        bea beaVar = new bea(this, context);
        this.e = beaVar;
        yda ydaVar = new yda(this, context);
        this.I = ydaVar;
        ydaVar.b(new uw(this, (byte) 6));
        aea aeaVar = new aea(this, lmbVar, context);
        this.a = aeaVar;
        ydaVar.setAdapter(aeaVar);
        beaVar.addView(ydaVar, euh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(xdaVar, euh.c(-1.0f, -1));
        addView(beaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        wda currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.getTopOffset();
        }
        return f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        this.H = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ?? obj = new Object();
            obj.a = (TL_stories.StoryItem) arrayList.get(i2);
            arrayList2.add(obj);
        }
        ArrayList E = mk7.w1(this.r.h).j0.E(t9f.h(t9f.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (wfb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        xda xdaVar = this.h;
        ArrayList arrayList3 = xdaVar.K;
        ArrayList arrayList4 = xdaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        xdaVar.d();
        if (xdaVar.getMeasuredHeight() > 0) {
            xdaVar.c(i, false, false);
        } else {
            xdaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((dda) arrayList3.get(i4)).a(((dda) arrayList3.get(i4)).b);
        }
        yda ydaVar = this.I;
        ydaVar.setAdapter(null);
        aea aeaVar = this.a;
        ydaVar.setAdapter(aeaVar);
        aeaVar.g();
        ydaVar.setCurrentItem(i);
    }

    public dda getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public wda getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((wda) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (wda) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public TL_stories.StoryItem getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition >= 0) {
            ArrayList arrayList = this.J;
            if (closestPosition < arrayList.size()) {
                return ((cea) arrayList.get(closestPosition)).a;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4 = 0;
        if (this.r.b) {
            i3 = nm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        xda xdaVar = this.h;
        ((FrameLayout.LayoutParams) xdaVar.getLayoutParams()).topMargin = i3;
        this.n = xdaVar.getFinalHeight();
        this.b = nm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = nm.m;
        float M = (((nm.M(20.0f) + i3) + this.n) + nm.M(24.0f)) - nm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((wda) arrayList.get(i4)).setListBottomPadding(this.d);
                i4++;
            } else {
                super.onMeasure(i, i2);
                return;
            }
        }
    }

    public void setKeyboardHeight(int i) {
        boolean z;
        boolean z2;
        wda currentPage;
        float f;
        if (this.y >= nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= nm.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            float f2 = this.M;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new f8a(this, (byte) 6));
            ofFloat.setInterpolator(ib.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(nm.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, ib.w);
            }
        }
    }

    public void setOffset(float f) {
        int i;
        int closestPosition;
        int i2;
        if (this.w != f) {
            this.w = f;
            this.e.setTranslationY(((-this.d) + getMeasuredHeight()) - this.w);
            float f2 = this.f;
            this.f = Utilities.i(f / this.c, 1.0f, 0.0f);
            lmb lmbVar = this.r;
            tg8 x = lmbVar.x();
            imb imbVar = lmbVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            xda xdaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (lmbVar.R0 != null) {
                    dc7 dc7Var = (dc7) lmbVar.R0.i.get(Utilities.j(xdaVar.getClosestPosition(), lmbVar.R0.i.size() - 1, 0));
                    long b = pfb.b(dc7Var);
                    ImageReceiver imageReceiver = imbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        imbVar.c = null;
                    }
                    bmb bmbVar = lmbVar.r0;
                    int i4 = dc7Var.l.id;
                    lmb lmbVar2 = bmbVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= bmbVar.B0.size()) {
                            break;
                        } else if (b == pfb.b(lmbVar2.R0.f(((Integer) ((ArrayList) bmbVar.B0.get(i5)).get(0)).intValue()))) {
                            if (lmbVar2.U0) {
                                i2 = (bmbVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) bmbVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) bmbVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (bmbVar.getCurrentPeerView() != null && bmbVar.getCurrentItem() == i2) {
                                tg8 currentPeerView = bmbVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                bmbVar.x(i2, false);
                                tg8 currentPeerView2 = bmbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    pgb pgbVar = (pgb) currentPeerView2.getParent();
                                    pgbVar.a(true);
                                    ArrayList arrayList = bmbVar.B0;
                                    tg8 tg8Var = pgbVar.a;
                                    long j = pgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pgbVar.c;
                                        tg8Var.f1 = j;
                                        tg8Var.d1 = arrayList2;
                                        tg8Var.Y(i6);
                                    } else {
                                        tg8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = xdaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                xdaVar.d.abortAnimation();
                ValueAnimator valueAnimator = xdaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xdaVar.Q = null;
                }
                xdaVar.c(xdaVar.O, false, true);
            }
            if (x != null) {
                ag8 ag8Var = x.G0;
                xdaVar.a = ag8Var.getTop();
                xdaVar.b = ag8Var.getMeasuredWidth();
                xdaVar.c = ag8Var.getMeasuredHeight();
            }
            xdaVar.setProgressToOpen(this.f);
            yda ydaVar = this.I;
            if (ydaVar.A0 && this.f != 1.0f) {
                ydaVar.onTouchEvent(nm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                ydaVar.A0 = false;
            }
        }
    }
}
