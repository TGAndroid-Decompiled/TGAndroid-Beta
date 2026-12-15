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
public final class fda extends FrameLayout {
    public long E;
    public final ada F;
    public final ArrayList G;
    public final ArrayList H;
    public final mca I;
    public float J;
    public final cda a;
    public float b;
    public float c;
    public float d;
    public final dda e;
    public float f;
    public final zca h;
    public float n;
    public final qmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public fda(qmb qmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new mca();
        s83 s83Var = qmbVar.E;
        this.r = qmbVar;
        zca zcaVar = new zca(this, qmbVar, getContext());
        this.h = zcaVar;
        Drawable e = o40.e(context, 2131232755);
        this.s = e;
        gzb.x(this, e, eyb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        dda ddaVar = new dda(this, context);
        this.e = ddaVar;
        ada adaVar = new ada(this, context);
        this.F = adaVar;
        adaVar.b(new iw(this, (byte) 4));
        cda cdaVar = new cda(this, qmbVar, context);
        this.a = cdaVar;
        adaVar.setAdapter(cdaVar);
        ddaVar.addView(adaVar, j3f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(zcaVar, j3f.c(-1.0f, -1));
        addView(ddaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        yca currentPage = getCurrentPage();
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
        ArrayList E = mj7.s1(this.r.h).g0.E(glc.h(glc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (bgb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        zca zcaVar = this.h;
        ArrayList arrayList3 = zcaVar.H;
        ArrayList arrayList4 = zcaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        zcaVar.d();
        if (zcaVar.getMeasuredHeight() > 0) {
            zcaVar.c(i, false, false);
        } else {
            zcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((fca) arrayList3.get(i4)).a(((fca) arrayList3.get(i4)).b);
        }
        ada adaVar = this.F;
        adaVar.setAdapter(null);
        cda cdaVar = this.a;
        adaVar.setAdapter(cdaVar);
        cdaVar.g();
        adaVar.setCurrentItem(i);
    }

    public fca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public yca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((yca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (yca) arrayList.get(i);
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
                return ((eda) arrayList.get(closestPosition)).a;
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
        zca zcaVar = this.h;
        ((FrameLayout.LayoutParams) zcaVar.getLayoutParams()).topMargin = i3;
        this.n = zcaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i3) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((yca) arrayList.get(i4)).setListBottomPadding(this.d);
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
        yca currentPage;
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
            ofFloat.addUpdateListener(new eaa(this, (byte) 3));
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
            qmb qmbVar = this.r;
            ff8 w = qmbVar.w();
            nmb nmbVar = qmbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            zca zcaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (qmbVar.O0 != null) {
                    bb7 bb7Var = (bb7) qmbVar.O0.i.get(Utilities.j(zcaVar.getClosestPosition(), qmbVar.O0.i.size() - 1, 0));
                    long b = vfb.b(bb7Var);
                    ImageReceiver imageReceiver = nmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        nmbVar.c = null;
                    }
                    gmb gmbVar = qmbVar.o0;
                    int i4 = bb7Var.l.id;
                    qmb qmbVar2 = gmbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= gmbVar.y0.size()) {
                            break;
                        } else if (b == vfb.b(qmbVar2.O0.f(((Integer) ((ArrayList) gmbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (qmbVar2.R0) {
                                i2 = (gmbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) gmbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) gmbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (gmbVar.getCurrentPeerView() != null && gmbVar.getCurrentItem() == i2) {
                                ff8 currentPeerView = gmbVar.getCurrentPeerView();
                                if (currentPeerView.k1 != i6) {
                                    currentPeerView.k1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                gmbVar.x(i2, false);
                                ff8 currentPeerView2 = gmbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    vgb vgbVar = (vgb) currentPeerView2.getParent();
                                    vgbVar.a(true);
                                    ArrayList arrayList = gmbVar.y0;
                                    ff8 ff8Var = vgbVar.a;
                                    long j = vgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = vgbVar.c;
                                        ff8Var.c1 = j;
                                        ff8Var.a1 = arrayList2;
                                        ff8Var.Y(i6);
                                    } else {
                                        ff8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = zcaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                zcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = zcaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    zcaVar.N = null;
                }
                zcaVar.c(zcaVar.L, false, true);
            }
            if (w != null) {
                le8 le8Var = w.D0;
                zcaVar.a = le8Var.getTop();
                zcaVar.b = le8Var.getMeasuredWidth();
                zcaVar.c = le8Var.getMeasuredHeight();
            }
            zcaVar.setProgressToOpen(this.f);
            ada adaVar = this.F;
            if (adaVar.x0 && this.f != 1.0f) {
                adaVar.onTouchEvent(bm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                adaVar.x0 = false;
            }
        }
    }
}
