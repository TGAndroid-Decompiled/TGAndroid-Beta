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
public final class r9a extends FrameLayout {
    public long E;
    public final m9a F;
    public final ArrayList G;
    public final ArrayList H;
    public final y8a I;
    public float J;
    public final o9a a;
    public float b;
    public float c;
    public float d;
    public final p9a e;
    public float f;
    public final l9a h;
    public float n;
    public final hib r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public r9a(hib hibVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new y8a();
        w73 w73Var = hibVar.E;
        this.r = hibVar;
        l9a l9aVar = new l9a(this, hibVar, getContext());
        this.h = l9aVar;
        Drawable e = z00.e(context, 2131232748);
        this.s = e;
        vub.x(this, e, xtb.h5, w73Var, PorterDuff.Mode.MULTIPLY);
        p9a p9aVar = new p9a(this, context);
        this.e = p9aVar;
        m9a m9aVar = new m9a(this, context);
        this.F = m9aVar;
        m9aVar.b(new xv(this, (byte) 4));
        o9a o9aVar = new o9a(this, hibVar, context);
        this.a = o9aVar;
        m9aVar.setAdapter(o9aVar);
        p9aVar.addView(m9aVar, tye.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(l9aVar, tye.c(-1.0f, -1));
        addView(p9aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        k9a currentPage = getCurrentPage();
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
        ArrayList E = zg7.s1(this.r.h).e0.E(ygc.h(ygc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (wbb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        l9a l9aVar = this.h;
        ArrayList arrayList3 = l9aVar.H;
        ArrayList arrayList4 = l9aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        l9aVar.d();
        if (l9aVar.getMeasuredHeight() > 0) {
            l9aVar.c(i, false, false);
        } else {
            l9aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((r8a) arrayList3.get(i4)).a(((r8a) arrayList3.get(i4)).b);
        }
        m9a m9aVar = this.F;
        m9aVar.setAdapter(null);
        o9a o9aVar = this.a;
        m9aVar.setAdapter(o9aVar);
        o9aVar.g();
        m9aVar.setCurrentItem(i);
    }

    public r8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public k9a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((k9a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (k9a) arrayList.get(i);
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
                return ((q9a) arrayList.get(closestPosition)).a;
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
        l9a l9aVar = this.h;
        ((FrameLayout.LayoutParams) l9aVar.getLayoutParams()).topMargin = i3;
        this.n = l9aVar.getFinalHeight();
        this.b = ol.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = ol.m;
        float M = (((ol.M(20.0f) + i3) + this.n) + ol.M(24.0f)) - ol.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((k9a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        k9a currentPage;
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
            ofFloat.addUpdateListener(new p89(this, (byte) 26));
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
            hib hibVar = this.r;
            ob8 x = hibVar.x();
            eib eibVar = hibVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            l9a l9aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (hibVar.O0 != null) {
                    t87 t87Var = (t87) hibVar.O0.i.get(Utilities.j(l9aVar.getClosestPosition(), hibVar.O0.i.size() - 1, 0));
                    long b = qbb.b(t87Var);
                    ImageReceiver imageReceiver = eibVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        eibVar.c = null;
                    }
                    xhb xhbVar = hibVar.o0;
                    int i4 = t87Var.l.id;
                    hib hibVar2 = xhbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= xhbVar.y0.size()) {
                            break;
                        } else if (b == qbb.b(hibVar2.O0.f(((Integer) ((ArrayList) xhbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (hibVar2.R0) {
                                i2 = (xhbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) xhbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) xhbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (xhbVar.getCurrentPeerView() != null && xhbVar.getCurrentItem() == i2) {
                                ob8 currentPeerView = xhbVar.getCurrentPeerView();
                                if (currentPeerView.D1 != i6) {
                                    currentPeerView.D1 = i6;
                                    currentPeerView.e1(false);
                                }
                            } else {
                                xhbVar.x(i2, false);
                                ob8 currentPeerView2 = xhbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    rcb rcbVar = (rcb) currentPeerView2.getParent();
                                    rcbVar.a(true);
                                    ArrayList arrayList = xhbVar.y0;
                                    ob8 ob8Var = rcbVar.a;
                                    long j = rcbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = rcbVar.c;
                                        ob8Var.v1 = j;
                                        ob8Var.t1 = arrayList2;
                                        ob8Var.g0(i6);
                                    } else {
                                        ob8Var.R0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.D1 != (closestPosition = l9aVar.getClosestPosition())) {
                    x.D1 = closestPosition;
                    x.e1(false);
                }
                l9aVar.d.abortAnimation();
                ValueAnimator valueAnimator = l9aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    l9aVar.N = null;
                }
                l9aVar.c(l9aVar.L, false, true);
            }
            if (x != null) {
                ta8 ta8Var = x.W0;
                l9aVar.a = ta8Var.getTop();
                l9aVar.b = ta8Var.getMeasuredWidth();
                l9aVar.c = ta8Var.getMeasuredHeight();
            }
            l9aVar.setProgressToOpen(this.f);
            m9a m9aVar = this.F;
            if (m9aVar.x0 && this.f != 1.0f) {
                m9aVar.onTouchEvent(ol.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                m9aVar.x0 = false;
            }
        }
    }
}
