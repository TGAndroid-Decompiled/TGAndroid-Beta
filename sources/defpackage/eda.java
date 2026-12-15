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
public final class eda extends FrameLayout {
    public long E;
    public final zca F;
    public final ArrayList G;
    public final ArrayList H;
    public final lca I;
    public float J;
    public final bda a;
    public float b;
    public float c;
    public float d;
    public final cda e;
    public float f;
    public final yca h;
    public float n;
    public final nmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public eda(nmb nmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new lca();
        s83 s83Var = nmbVar.E;
        this.r = nmbVar;
        yca ycaVar = new yca(this, nmbVar, getContext());
        this.h = ycaVar;
        Drawable e = o40.e(context, 2131232755);
        this.s = e;
        ezb.x(this, e, cyb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        cda cdaVar = new cda(this, context);
        this.e = cdaVar;
        zca zcaVar = new zca(this, context);
        this.F = zcaVar;
        zcaVar.b(new iw(this, (byte) 4));
        bda bdaVar = new bda(this, nmbVar, context);
        this.a = bdaVar;
        zcaVar.setAdapter(bdaVar);
        cdaVar.addView(zcaVar, h3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ycaVar, h3f.c(-1.0f, -1));
        addView(cdaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        xca currentPage = getCurrentPage();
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
        ArrayList E = lj7.s1(this.r.h).g0.E(dlc.h(dlc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (agb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        yca ycaVar = this.h;
        ArrayList arrayList3 = ycaVar.H;
        ArrayList arrayList4 = ycaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        ycaVar.d();
        if (ycaVar.getMeasuredHeight() > 0) {
            ycaVar.c(i, false, false);
        } else {
            ycaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((eca) arrayList3.get(i4)).a(((eca) arrayList3.get(i4)).b);
        }
        zca zcaVar = this.F;
        zcaVar.setAdapter(null);
        bda bdaVar = this.a;
        zcaVar.setAdapter(bdaVar);
        bdaVar.g();
        zcaVar.setCurrentItem(i);
    }

    public eca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public xca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((xca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (xca) arrayList.get(i);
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
                return ((dda) arrayList.get(closestPosition)).a;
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
            i3 = bm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        yca ycaVar = this.h;
        ((FrameLayout.LayoutParams) ycaVar.getLayoutParams()).topMargin = i3;
        this.n = ycaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i3) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((xca) arrayList.get(i4)).setListBottomPadding(this.d);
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
        xca currentPage;
        float f;
        if (this.y >= bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= bm.M(20.0f)) {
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
            ofFloat.addUpdateListener(new daa(this, (byte) 3));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(bm.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.z((int) frameLayout.getTranslationY(), 250L, kb.w);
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
            nmb nmbVar = this.r;
            ef8 w = nmbVar.w();
            kmb kmbVar = nmbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            yca ycaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (nmbVar.O0 != null) {
                    ab7 ab7Var = (ab7) nmbVar.O0.i.get(Utilities.j(ycaVar.getClosestPosition(), nmbVar.O0.i.size() - 1, 0));
                    long b = ufb.b(ab7Var);
                    ImageReceiver imageReceiver = kmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        kmbVar.c = null;
                    }
                    dmb dmbVar = nmbVar.o0;
                    int i4 = ab7Var.l.id;
                    nmb nmbVar2 = dmbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= dmbVar.y0.size()) {
                            break;
                        } else if (b == ufb.b(nmbVar2.O0.f(((Integer) ((ArrayList) dmbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (nmbVar2.R0) {
                                i2 = (dmbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) dmbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) dmbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (dmbVar.getCurrentPeerView() != null && dmbVar.getCurrentItem() == i2) {
                                ef8 currentPeerView = dmbVar.getCurrentPeerView();
                                if (currentPeerView.k1 != i6) {
                                    currentPeerView.k1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                dmbVar.x(i2, false);
                                ef8 currentPeerView2 = dmbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    ugb ugbVar = (ugb) currentPeerView2.getParent();
                                    ugbVar.a(true);
                                    ArrayList arrayList = dmbVar.y0;
                                    ef8 ef8Var = ugbVar.a;
                                    long j = ugbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ugbVar.c;
                                        ef8Var.c1 = j;
                                        ef8Var.a1 = arrayList2;
                                        ef8Var.Y(i6);
                                    } else {
                                        ef8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = ycaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                ycaVar.d.abortAnimation();
                ValueAnimator valueAnimator = ycaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ycaVar.N = null;
                }
                ycaVar.c(ycaVar.L, false, true);
            }
            if (w != null) {
                ke8 ke8Var = w.D0;
                ycaVar.a = ke8Var.getTop();
                ycaVar.b = ke8Var.getMeasuredWidth();
                ycaVar.c = ke8Var.getMeasuredHeight();
            }
            ycaVar.setProgressToOpen(this.f);
            zca zcaVar = this.F;
            if (zcaVar.x0 && this.f != 1.0f) {
                zcaVar.onTouchEvent(bm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                zcaVar.x0 = false;
            }
        }
    }
}
