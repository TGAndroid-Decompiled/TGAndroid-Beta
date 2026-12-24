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
public final class tma extends FrameLayout {
    public long H;
    public final oma I;
    public final ArrayList J;
    public final ArrayList K;
    public final ama L;
    public float M;
    public final qma a;
    public float b;
    public float c;
    public float d;
    public final rma e;
    public float f;
    public final nma h;
    public float n;
    public final lwb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public tma(lwb lwbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ama();
        cb3 cb3Var = lwbVar.H;
        this.r = lwbVar;
        nma nmaVar = new nma(this, lwbVar, getContext());
        this.h = nmaVar;
        Drawable e = y50.e(context, 2131232760);
        this.s = e;
        n9c.x(this, e, l8c.b5, cb3Var, PorterDuff.Mode.MULTIPLY);
        rma rmaVar = new rma(this, context);
        this.e = rmaVar;
        oma omaVar = new oma(this, context);
        this.I = omaVar;
        omaVar.b(new kx(this, (byte) 4));
        qma qmaVar = new qma(this, lwbVar, context);
        this.a = qmaVar;
        omaVar.setAdapter(qmaVar);
        rmaVar.addView(omaVar, mgf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(nmaVar, mgf.c(-1.0f, -1));
        addView(rmaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        mma currentPage = getCurrentPage();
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
        ArrayList E = pq7.v1(this.r.h).j0.E(hwc.h(hwc.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (tpb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        nma nmaVar = this.h;
        ArrayList arrayList3 = nmaVar.K;
        ArrayList arrayList4 = nmaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        nmaVar.d();
        if (nmaVar.getMeasuredHeight() > 0) {
            nmaVar.c(i, false, false);
        } else {
            nmaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((tla) arrayList3.get(i4)).a(((tla) arrayList3.get(i4)).b);
        }
        oma omaVar = this.I;
        omaVar.setAdapter(null);
        qma qmaVar = this.a;
        omaVar.setAdapter(qmaVar);
        qmaVar.g();
        omaVar.setCurrentItem(i);
    }

    public tla getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public mma getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((mma) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (mma) arrayList.get(i);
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
                return ((sma) arrayList.get(closestPosition)).a;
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
            i3 = cn.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        nma nmaVar = this.h;
        ((FrameLayout.LayoutParams) nmaVar.getLayoutParams()).topMargin = i3;
        this.n = nmaVar.getFinalHeight();
        this.b = cn.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = cn.m;
        float M = (((cn.M(20.0f) + i3) + this.n) + cn.M(24.0f)) - cn.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((mma) arrayList.get(i4)).setListBottomPadding(this.d);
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
        mma currentPage;
        float f;
        if (this.y >= cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= cn.M(20.0f)) {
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
            ofFloat.addUpdateListener(new mia(this, (byte) 5));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(cn.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, kb.w);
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
            lwb lwbVar = this.r;
            jn8 w = lwbVar.w();
            iwb iwbVar = lwbVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            nma nmaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (lwbVar.R0 != null) {
                    fi7 fi7Var = (fi7) lwbVar.R0.i.get(Utilities.j(nmaVar.getClosestPosition(), lwbVar.R0.i.size() - 1, 0));
                    long b = mpb.b(fi7Var);
                    ImageReceiver imageReceiver = iwbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        iwbVar.c = null;
                    }
                    bwb bwbVar = lwbVar.r0;
                    int i4 = fi7Var.l.id;
                    lwb lwbVar2 = bwbVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= bwbVar.B0.size()) {
                            break;
                        } else if (b == mpb.b(lwbVar2.R0.f(((Integer) ((ArrayList) bwbVar.B0.get(i5)).get(0)).intValue()))) {
                            if (lwbVar2.U0) {
                                i2 = (bwbVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) bwbVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) bwbVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (bwbVar.getCurrentPeerView() != null && bwbVar.getCurrentItem() == i2) {
                                jn8 currentPeerView = bwbVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                bwbVar.x(i2, false);
                                jn8 currentPeerView2 = bwbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    nqb nqbVar = (nqb) currentPeerView2.getParent();
                                    nqbVar.a(true);
                                    ArrayList arrayList = bwbVar.B0;
                                    jn8 jn8Var = nqbVar.a;
                                    long j = nqbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = nqbVar.c;
                                        jn8Var.f1 = j;
                                        jn8Var.d1 = arrayList2;
                                        jn8Var.Y(i6);
                                    } else {
                                        jn8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.n1 != (closestPosition = nmaVar.getClosestPosition())) {
                    w.n1 = closestPosition;
                    w.W0(false);
                }
                nmaVar.d.abortAnimation();
                ValueAnimator valueAnimator = nmaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nmaVar.Q = null;
                }
                nmaVar.c(nmaVar.O, false, true);
            }
            if (w != null) {
                qm8 qm8Var = w.G0;
                nmaVar.a = qm8Var.getTop();
                nmaVar.b = qm8Var.getMeasuredWidth();
                nmaVar.c = qm8Var.getMeasuredHeight();
            }
            nmaVar.setProgressToOpen(this.f);
            oma omaVar = this.I;
            if (omaVar.A0 && this.f != 1.0f) {
                omaVar.onTouchEvent(cn.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                omaVar.A0 = false;
            }
        }
    }
}
