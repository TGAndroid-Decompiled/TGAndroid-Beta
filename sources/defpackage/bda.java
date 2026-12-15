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
public final class bda extends FrameLayout {
    public long E;
    public final wca F;
    public final ArrayList G;
    public final ArrayList H;
    public final ica I;
    public float J;
    public final yca a;
    public float b;
    public float c;
    public float d;
    public final zca e;
    public float f;
    public final vca h;
    public float n;
    public final gmb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public bda(gmb gmbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new ica();
        s83 s83Var = gmbVar.E;
        this.r = gmbVar;
        vca vcaVar = new vca(this, gmbVar, getContext());
        this.h = vcaVar;
        Drawable e = o40.e(context, 2131232755);
        this.s = e;
        xyb.x(this, e, vxb.b5, s83Var, PorterDuff.Mode.MULTIPLY);
        zca zcaVar = new zca(this, context);
        this.e = zcaVar;
        wca wcaVar = new wca(this, context);
        this.F = wcaVar;
        wcaVar.b(new iw(this, (byte) 4));
        yca ycaVar = new yca(this, gmbVar, context);
        this.a = ycaVar;
        wcaVar.setAdapter(ycaVar);
        zcaVar.addView(wcaVar, x2f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(vcaVar, x2f.c(-1.0f, -1));
        addView(zcaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        uca currentPage = getCurrentPage();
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
        ArrayList E = ij7.s1(this.r.h).g0.E(wkc.h(wkc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (xfb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        vca vcaVar = this.h;
        ArrayList arrayList3 = vcaVar.H;
        ArrayList arrayList4 = vcaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        vcaVar.d();
        if (vcaVar.getMeasuredHeight() > 0) {
            vcaVar.c(i, false, false);
        } else {
            vcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((bca) arrayList3.get(i4)).a(((bca) arrayList3.get(i4)).b);
        }
        wca wcaVar = this.F;
        wcaVar.setAdapter(null);
        yca ycaVar = this.a;
        wcaVar.setAdapter(ycaVar);
        ycaVar.g();
        wcaVar.setCurrentItem(i);
    }

    public bca getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public uca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((uca) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (uca) arrayList.get(i);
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
                return ((ada) arrayList.get(closestPosition)).a;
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
        vca vcaVar = this.h;
        ((FrameLayout.LayoutParams) vcaVar.getLayoutParams()).topMargin = i3;
        this.n = vcaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i3) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((uca) arrayList.get(i4)).setListBottomPadding(this.d);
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
        uca currentPage;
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
            ofFloat.addUpdateListener(new aaa(this, (byte) 3));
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
            gmb gmbVar = this.r;
            bf8 w = gmbVar.w();
            dmb dmbVar = gmbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            vca vcaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (gmbVar.O0 != null) {
                    xa7 xa7Var = (xa7) gmbVar.O0.i.get(Utilities.j(vcaVar.getClosestPosition(), gmbVar.O0.i.size() - 1, 0));
                    long b = rfb.b(xa7Var);
                    ImageReceiver imageReceiver = dmbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        dmbVar.c = null;
                    }
                    wlb wlbVar = gmbVar.o0;
                    int i4 = xa7Var.l.id;
                    gmb gmbVar2 = wlbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= wlbVar.y0.size()) {
                            break;
                        } else if (b == rfb.b(gmbVar2.O0.f(((Integer) ((ArrayList) wlbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (gmbVar2.R0) {
                                i2 = (wlbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) wlbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) wlbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (wlbVar.getCurrentPeerView() != null && wlbVar.getCurrentItem() == i2) {
                                bf8 currentPeerView = wlbVar.getCurrentPeerView();
                                if (currentPeerView.k1 != i6) {
                                    currentPeerView.k1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                wlbVar.x(i2, false);
                                bf8 currentPeerView2 = wlbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    rgb rgbVar = (rgb) currentPeerView2.getParent();
                                    rgbVar.a(true);
                                    ArrayList arrayList = wlbVar.y0;
                                    bf8 bf8Var = rgbVar.a;
                                    long j = rgbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = rgbVar.c;
                                        bf8Var.c1 = j;
                                        bf8Var.a1 = arrayList2;
                                        bf8Var.Y(i6);
                                    } else {
                                        bf8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.k1 != (closestPosition = vcaVar.getClosestPosition())) {
                    w.k1 = closestPosition;
                    w.W0(false);
                }
                vcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = vcaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vcaVar.N = null;
                }
                vcaVar.c(vcaVar.L, false, true);
            }
            if (w != null) {
                he8 he8Var = w.D0;
                vcaVar.a = he8Var.getTop();
                vcaVar.b = he8Var.getMeasuredWidth();
                vcaVar.c = he8Var.getMeasuredHeight();
            }
            vcaVar.setProgressToOpen(this.f);
            wca wcaVar = this.F;
            if (wcaVar.x0 && this.f != 1.0f) {
                wcaVar.onTouchEvent(bm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                wcaVar.x0 = false;
            }
        }
    }
}
