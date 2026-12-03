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
public final class q9a extends FrameLayout {
    public long E;
    public final l9a F;
    public final ArrayList G;
    public final ArrayList H;
    public final x8a I;
    public float J;
    public final n9a a;
    public float b;
    public float c;
    public float d;
    public final o9a e;
    public float f;
    public final k9a h;
    public float n;
    public final gib r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public q9a(gib gibVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new x8a();
        w73 w73Var = gibVar.E;
        this.r = gibVar;
        k9a k9aVar = new k9a(this, gibVar, getContext());
        this.h = k9aVar;
        Drawable e = z00.e(context, 2131232748);
        this.s = e;
        uub.x(this, e, wtb.h5, w73Var, PorterDuff.Mode.MULTIPLY);
        o9a o9aVar = new o9a(this, context);
        this.e = o9aVar;
        l9a l9aVar = new l9a(this, context);
        this.F = l9aVar;
        l9aVar.b(new xv(this, (byte) 4));
        n9a n9aVar = new n9a(this, gibVar, context);
        this.a = n9aVar;
        l9aVar.setAdapter(n9aVar);
        o9aVar.addView(l9aVar, sye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(k9aVar, sye.c(-1.0f, -1));
        addView(o9aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        j9a currentPage = getCurrentPage();
        if (currentPage != null) {
            return currentPage.getTopOffset();
        }
        return f;
    }

    public final void b(int i, long j, ArrayList arrayList) {
        ArrayList arrayList2 = this.G;
        arrayList2.clear();
        this.E = j;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ?? obj = new Object();
            obj.a = (TL_stories.StoryItem) arrayList.get(i2);
            arrayList2.add(obj);
        }
        ArrayList E = yg7.s1(this.r.h).e0.E(xgc.h(xgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (vbb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        k9a k9aVar = this.h;
        ArrayList arrayList3 = k9aVar.H;
        ArrayList arrayList4 = k9aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        k9aVar.d();
        if (k9aVar.getMeasuredHeight() > 0) {
            k9aVar.c(i, false, false);
        } else {
            k9aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((q8a) arrayList3.get(i4)).a(((q8a) arrayList3.get(i4)).b);
        }
        l9a l9aVar = this.F;
        l9aVar.setAdapter(null);
        n9a n9aVar = this.a;
        l9aVar.setAdapter(n9aVar);
        n9aVar.g();
        l9aVar.setCurrentItem(i);
    }

    public q8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public j9a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((j9a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (j9a) arrayList.get(i);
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
            ArrayList arrayList = this.G;
            if (closestPosition < arrayList.size()) {
                return ((p9a) arrayList.get(closestPosition)).a;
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
            i3 = ol.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        k9a k9aVar = this.h;
        ((FrameLayout.LayoutParams) k9aVar.getLayoutParams()).topMargin = i3;
        this.n = k9aVar.getFinalHeight();
        this.b = ol.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = ol.m;
        float M = (((ol.M(20.0f) + i3) + this.n) + ol.M(24.0f)) - ol.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((j9a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        j9a currentPage;
        float f;
        if (this.y >= ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= ol.M(20.0f)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            float f2 = this.J;
            if (z2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addUpdateListener(new o89(this, (byte) 26));
            ofFloat.setInterpolator(hb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(ol.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, hb.w);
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
            gib gibVar = this.r;
            nb8 x = gibVar.x();
            dib dibVar = gibVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            k9a k9aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (gibVar.O0 != null) {
                    s87 s87Var = (s87) gibVar.O0.i.get(Utilities.j(k9aVar.getClosestPosition(), gibVar.O0.i.size() - 1, 0));
                    long b = pbb.b(s87Var);
                    ImageReceiver imageReceiver = dibVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        dibVar.c = null;
                    }
                    whb whbVar = gibVar.o0;
                    int i4 = s87Var.l.id;
                    gib gibVar2 = whbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= whbVar.y0.size()) {
                            break;
                        } else if (b == pbb.b(gibVar2.O0.f(((Integer) ((ArrayList) whbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (gibVar2.R0) {
                                i2 = (whbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) whbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) whbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (whbVar.getCurrentPeerView() != null && whbVar.getCurrentItem() == i2) {
                                nb8 currentPeerView = whbVar.getCurrentPeerView();
                                if (currentPeerView.D1 != i6) {
                                    currentPeerView.D1 = i6;
                                    currentPeerView.e1(false);
                                }
                            } else {
                                whbVar.x(i2, false);
                                nb8 currentPeerView2 = whbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    qcb qcbVar = (qcb) currentPeerView2.getParent();
                                    qcbVar.a(true);
                                    ArrayList arrayList = whbVar.y0;
                                    nb8 nb8Var = qcbVar.a;
                                    long j = qcbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = qcbVar.c;
                                        nb8Var.v1 = j;
                                        nb8Var.t1 = arrayList2;
                                        nb8Var.g0(i6);
                                    } else {
                                        nb8Var.R0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.D1 != (closestPosition = k9aVar.getClosestPosition())) {
                    x.D1 = closestPosition;
                    x.e1(false);
                }
                k9aVar.d.abortAnimation();
                ValueAnimator valueAnimator = k9aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    k9aVar.N = null;
                }
                k9aVar.c(k9aVar.L, false, true);
            }
            if (x != null) {
                sa8 sa8Var = x.W0;
                k9aVar.a = sa8Var.getTop();
                k9aVar.b = sa8Var.getMeasuredWidth();
                k9aVar.c = sa8Var.getMeasuredHeight();
            }
            k9aVar.setProgressToOpen(this.f);
            l9a l9aVar = this.F;
            if (l9aVar.x0 && this.f != 1.0f) {
                l9aVar.onTouchEvent(ol.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                l9aVar.x0 = false;
            }
        }
    }
}
