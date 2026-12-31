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
public final class b8a extends FrameLayout {
    public long H;
    public final w7a I;
    public final ArrayList J;
    public final ArrayList K;
    public final j7a L;
    public float M;
    public final y7a a;
    public float b;
    public float c;
    public float d;
    public final z7a e;
    public float f;
    public final v7a h;
    public float n;
    public final efb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public b8a(efb efbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new j7a();
        j63 j63Var = efbVar.H;
        this.r = efbVar;
        v7a v7aVar = new v7a(this, efbVar, getContext());
        this.h = v7aVar;
        Drawable e = c50.e(context, 2131232760);
        this.s = e;
        bwe.x(this, e, ave.b5, j63Var, PorterDuff.Mode.MULTIPLY);
        z7a z7aVar = new z7a(this, context);
        this.e = z7aVar;
        w7a w7aVar = new w7a(this, context);
        this.I = w7aVar;
        w7aVar.b(new sw(this, (byte) 6));
        y7a y7aVar = new y7a(this, efbVar, context);
        this.a = y7aVar;
        w7aVar.setAdapter(y7aVar);
        z7aVar.addView(w7aVar, g2i.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(v7aVar, g2i.c(-1.0f, -1));
        addView(z7aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        u7a currentPage = getCurrentPage();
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
            obj.a = (e0d) arrayList.get(i2);
            arrayList2.add(obj);
        }
        ArrayList E = gg7.w1(this.r.h).j0.E(zhf.h(zhf.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (s8b) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        v7a v7aVar = this.h;
        ArrayList arrayList3 = v7aVar.K;
        ArrayList arrayList4 = v7aVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        v7aVar.d();
        if (v7aVar.getMeasuredHeight() > 0) {
            v7aVar.c(i, false, false);
        } else {
            v7aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((d7a) arrayList3.get(i4)).a(((d7a) arrayList3.get(i4)).b);
        }
        w7a w7aVar = this.I;
        w7aVar.setAdapter(null);
        y7a y7aVar = this.a;
        w7aVar.setAdapter(y7aVar);
        y7aVar.g();
        w7aVar.setCurrentItem(i);
    }

    public d7a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public u7a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((u7a) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (u7a) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public e0d getSelectedStory() {
        int closestPosition = this.h.getClosestPosition();
        if (closestPosition >= 0) {
            ArrayList arrayList = this.J;
            if (closestPosition < arrayList.size()) {
                return ((a8a) arrayList.get(closestPosition)).a;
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
            i3 = pm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        v7a v7aVar = this.h;
        ((FrameLayout.LayoutParams) v7aVar.getLayoutParams()).topMargin = i3;
        this.n = v7aVar.getFinalHeight();
        this.b = pm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = pm.m;
        float M = (((pm.M(20.0f) + i3) + this.n) + pm.M(24.0f)) - pm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((u7a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        u7a currentPage;
        float f;
        if (this.y >= pm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= pm.M(20.0f)) {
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
            ofFloat.addUpdateListener(new f2a(this, (byte) 6));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(pm.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.C((int) frameLayout.getTranslationY(), 250L, kb.w);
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
            efb efbVar = this.r;
            xb8 x = efbVar.x();
            bfb bfbVar = efbVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            v7a v7aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (efbVar.R0 != null) {
                    z77 z77Var = (z77) efbVar.R0.i.get(Utilities.j(v7aVar.getClosestPosition(), efbVar.R0.i.size() - 1, 0));
                    long b = l8b.b(z77Var);
                    ImageReceiver imageReceiver = bfbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        bfbVar.c = null;
                    }
                    veb vebVar = efbVar.r0;
                    int i4 = z77Var.l.id;
                    efb efbVar2 = vebVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= vebVar.B0.size()) {
                            break;
                        } else if (b == l8b.b(efbVar2.R0.f(((Integer) ((ArrayList) vebVar.B0.get(i5)).get(0)).intValue()))) {
                            if (efbVar2.U0) {
                                i2 = (vebVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) vebVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) vebVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (vebVar.getCurrentPeerView() != null && vebVar.getCurrentItem() == i2) {
                                xb8 currentPeerView = vebVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                vebVar.x(i2, false);
                                xb8 currentPeerView2 = vebVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    l9b l9bVar = (l9b) currentPeerView2.getParent();
                                    l9bVar.a(true);
                                    ArrayList arrayList = vebVar.B0;
                                    xb8 xb8Var = l9bVar.a;
                                    long j = l9bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = l9bVar.c;
                                        xb8Var.f1 = j;
                                        xb8Var.d1 = arrayList2;
                                        xb8Var.Y(i6);
                                    } else {
                                        xb8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = v7aVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                v7aVar.d.abortAnimation();
                ValueAnimator valueAnimator = v7aVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    v7aVar.Q = null;
                }
                v7aVar.c(v7aVar.O, false, true);
            }
            if (x != null) {
                eb8 eb8Var = x.G0;
                v7aVar.a = eb8Var.getTop();
                v7aVar.b = eb8Var.getMeasuredWidth();
                v7aVar.c = eb8Var.getMeasuredHeight();
            }
            v7aVar.setProgressToOpen(this.f);
            w7a w7aVar = this.I;
            if (w7aVar.A0 && this.f != 1.0f) {
                w7aVar.onTouchEvent(pm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                w7aVar.A0 = false;
            }
        }
    }
}
