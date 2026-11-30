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
public final class r6a extends FrameLayout {
    public long E;
    public final m6a F;
    public final ArrayList G;
    public final ArrayList H;
    public final y5a I;
    public float J;
    public final o6a a;
    public float b;
    public float c;
    public float d;
    public final p6a e;
    public float f;
    public final l6a h;
    public float n;
    public final cfb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public r6a(cfb cfbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new y5a();
        g63 g63Var = cfbVar.E;
        this.r = cfbVar;
        l6a l6aVar = new l6a(this, cfbVar, getContext());
        this.h = l6aVar;
        Drawable e = b00.e(context, 2131232747);
        this.s = e;
        nrb.x(this, e, pqb.h5, g63Var, PorterDuff.Mode.MULTIPLY);
        p6a p6aVar = new p6a(this, context);
        this.e = p6aVar;
        m6a m6aVar = new m6a(this, context);
        this.F = m6aVar;
        m6aVar.b(new lv(this, (byte) 4));
        o6a o6aVar = new o6a(this, cfbVar, context);
        this.a = o6aVar;
        m6aVar.setAdapter(o6aVar);
        p6aVar.addView(m6aVar, que.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(l6aVar, que.c(-1.0f, -1));
        addView(p6aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        k6a currentPage = getCurrentPage();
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
        ArrayList E = ce7.s1(this.r.h).e0.E(pdc.h(pdc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (r8b) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        l6a l6aVar = this.h;
        ArrayList arrayList3 = l6aVar.H;
        ArrayList arrayList4 = l6aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        l6aVar.d();
        if (l6aVar.getMeasuredHeight() > 0) {
            l6aVar.c(i, false, false);
        } else {
            l6aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((r5a) arrayList3.get(i4)).a(((r5a) arrayList3.get(i4)).b);
        }
        m6a m6aVar = this.F;
        m6aVar.setAdapter(null);
        o6a o6aVar = this.a;
        m6aVar.setAdapter(o6aVar);
        o6aVar.g();
        m6aVar.setCurrentItem(i);
    }

    public r5a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public k6a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((k6a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (k6a) arrayList.get(i);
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
                return ((q6a) arrayList.get(closestPosition)).a;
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
            i3 = gl.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        l6a l6aVar = this.h;
        ((FrameLayout.LayoutParams) l6aVar.getLayoutParams()).topMargin = i3;
        this.n = l6aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i3) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((k6a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        k6a currentPage;
        float f;
        if (this.y >= gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= gl.M(20.0f)) {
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
            ofFloat.addUpdateListener(new k69(this, (byte) 22));
            ofFloat.setInterpolator(gb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(gl.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, gb.w);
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
            cfb cfbVar = this.r;
            m88 w = cfbVar.w();
            zeb zebVar = cfbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            l6a l6aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (cfbVar.O0 != null) {
                    y57 y57Var = (y57) cfbVar.O0.i.get(Utilities.j(l6aVar.getClosestPosition(), cfbVar.O0.i.size() - 1, 0));
                    long b = l8b.b(y57Var);
                    ImageReceiver imageReceiver = zebVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        zebVar.c = null;
                    }
                    seb sebVar = cfbVar.o0;
                    int i4 = y57Var.l.id;
                    cfb cfbVar2 = sebVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= sebVar.y0.size()) {
                            break;
                        } else if (b == l8b.b(cfbVar2.O0.f(((Integer) ((ArrayList) sebVar.y0.get(i5)).get(0)).intValue()))) {
                            if (cfbVar2.R0) {
                                i2 = (sebVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) sebVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) sebVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (sebVar.getCurrentPeerView() != null && sebVar.getCurrentItem() == i2) {
                                m88 currentPeerView = sebVar.getCurrentPeerView();
                                if (currentPeerView.t1 != i6) {
                                    currentPeerView.t1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                sebVar.x(i2, false);
                                m88 currentPeerView2 = sebVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    l9b l9bVar = (l9b) currentPeerView2.getParent();
                                    l9bVar.a(true);
                                    ArrayList arrayList = sebVar.y0;
                                    m88 m88Var = l9bVar.a;
                                    long j = l9bVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = l9bVar.c;
                                        m88Var.l1 = j;
                                        m88Var.j1 = arrayList2;
                                        m88Var.e0(i6);
                                    } else {
                                        m88Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.t1 != (closestPosition = l6aVar.getClosestPosition())) {
                    w.t1 = closestPosition;
                    w.c1(false);
                }
                l6aVar.d.abortAnimation();
                ValueAnimator valueAnimator = l6aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    l6aVar.N = null;
                }
                l6aVar.c(l6aVar.L, false, true);
            }
            if (w != null) {
                s78 s78Var = w.M0;
                l6aVar.a = s78Var.getTop();
                l6aVar.b = s78Var.getMeasuredWidth();
                l6aVar.c = s78Var.getMeasuredHeight();
            }
            l6aVar.setProgressToOpen(this.f);
            m6a m6aVar = this.F;
            if (m6aVar.x0 && this.f != 1.0f) {
                m6aVar.onTouchEvent(gl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                m6aVar.x0 = false;
            }
        }
    }
}
