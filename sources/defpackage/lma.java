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
public final class lma extends FrameLayout {
    public long H;
    public final gma I;
    public final ArrayList J;
    public final ArrayList K;
    public final sla L;
    public float M;
    public final ima a;
    public float b;
    public float c;
    public float d;
    public final jma e;
    public float f;
    public final fma h;
    public float n;
    public final ewb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public lma(ewb ewbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new sla();
        ua3 ua3Var = ewbVar.H;
        this.r = ewbVar;
        fma fmaVar = new fma(this, ewbVar, getContext());
        this.h = fmaVar;
        Drawable e = w50.e(context, 2131232760);
        this.s = e;
        qsd.x(this, e, ord.b5, ua3Var, PorterDuff.Mode.MULTIPLY);
        jma jmaVar = new jma(this, context);
        this.e = jmaVar;
        gma gmaVar = new gma(this, context);
        this.I = gmaVar;
        gmaVar.b(new ix(this, (byte) 4));
        ima imaVar = new ima(this, ewbVar, context);
        this.a = imaVar;
        gmaVar.setAdapter(imaVar);
        jmaVar.addView(gmaVar, tzg.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(fmaVar, tzg.c(-1.0f, -1));
        addView(jmaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        ema currentPage = getCurrentPage();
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
        ArrayList E = kq7.w1(this.r.h).j0.E(mfe.h(mfe.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (mpb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        fma fmaVar = this.h;
        ArrayList arrayList3 = fmaVar.K;
        ArrayList arrayList4 = fmaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        fmaVar.d();
        if (fmaVar.getMeasuredHeight() > 0) {
            fmaVar.c(i, false, false);
        } else {
            fmaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((lla) arrayList3.get(i4)).a(((lla) arrayList3.get(i4)).b);
        }
        gma gmaVar = this.I;
        gmaVar.setAdapter(null);
        ima imaVar = this.a;
        gmaVar.setAdapter(imaVar);
        imaVar.g();
        gmaVar.setCurrentItem(i);
    }

    public lla getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public ema getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((ema) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (ema) arrayList.get(i);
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
                return ((kma) arrayList.get(closestPosition)).a;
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
            i3 = an.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        fma fmaVar = this.h;
        ((FrameLayout.LayoutParams) fmaVar.getLayoutParams()).topMargin = i3;
        this.n = fmaVar.getFinalHeight();
        this.b = an.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = an.m;
        float M = (((an.M(20.0f) + i3) + this.n) + an.M(24.0f)) - an.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((ema) arrayList.get(i4)).setListBottomPadding(this.d);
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
        ema currentPage;
        float f;
        if (this.y >= an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= an.M(20.0f)) {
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
            ofFloat.addUpdateListener(new fga(this, (byte) 6));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(an.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.B((int) frameLayout.getTranslationY(), 250L, kb.w);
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
            ewb ewbVar = this.r;
            fn8 x = ewbVar.x();
            bwb bwbVar = ewbVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            fma fmaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (ewbVar.R0 != null) {
                    vh7 vh7Var = (vh7) ewbVar.R0.i.get(Utilities.j(fmaVar.getClosestPosition(), ewbVar.R0.i.size() - 1, 0));
                    long b = fpb.b(vh7Var);
                    ImageReceiver imageReceiver = bwbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        bwbVar.c = null;
                    }
                    uvb uvbVar = ewbVar.r0;
                    int i4 = vh7Var.l.id;
                    ewb ewbVar2 = uvbVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= uvbVar.B0.size()) {
                            break;
                        } else if (b == fpb.b(ewbVar2.R0.f(((Integer) ((ArrayList) uvbVar.B0.get(i5)).get(0)).intValue()))) {
                            if (ewbVar2.U0) {
                                i2 = (uvbVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) uvbVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) uvbVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (uvbVar.getCurrentPeerView() != null && uvbVar.getCurrentItem() == i2) {
                                fn8 currentPeerView = uvbVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                uvbVar.x(i2, false);
                                fn8 currentPeerView2 = uvbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    gqb gqbVar = (gqb) currentPeerView2.getParent();
                                    gqbVar.a(true);
                                    ArrayList arrayList = uvbVar.B0;
                                    fn8 fn8Var = gqbVar.a;
                                    long j = gqbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = gqbVar.c;
                                        fn8Var.f1 = j;
                                        fn8Var.d1 = arrayList2;
                                        fn8Var.Y(i6);
                                    } else {
                                        fn8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = fmaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                fmaVar.d.abortAnimation();
                ValueAnimator valueAnimator = fmaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    fmaVar.Q = null;
                }
                fmaVar.c(fmaVar.O, false, true);
            }
            if (x != null) {
                mm8 mm8Var = x.G0;
                fmaVar.a = mm8Var.getTop();
                fmaVar.b = mm8Var.getMeasuredWidth();
                fmaVar.c = mm8Var.getMeasuredHeight();
            }
            fmaVar.setProgressToOpen(this.f);
            gma gmaVar = this.I;
            if (gmaVar.A0 && this.f != 1.0f) {
                gmaVar.onTouchEvent(an.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                gmaVar.A0 = false;
            }
        }
    }
}
