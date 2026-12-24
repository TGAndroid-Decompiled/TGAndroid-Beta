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
public final class dfa extends FrameLayout {
    public long E;
    public final yea F;
    public final ArrayList G;
    public final ArrayList H;
    public final kea I;
    public float J;
    public final afa a;
    public float b;
    public float c;
    public float d;
    public final bfa e;
    public float f;
    public final xea h;
    public float n;
    public final qob r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public dfa(qob qobVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new kea();
        n83 n83Var = qobVar.E;
        this.r = qobVar;
        xea xeaVar = new xea(this, qobVar, getContext());
        this.h = xeaVar;
        Drawable e = o40.e(context, 2131232759);
        this.s = e;
        r1c.x(this, e, p0c.b5, n83Var, PorterDuff.Mode.MULTIPLY);
        bfa bfaVar = new bfa(this, context);
        this.e = bfaVar;
        yea yeaVar = new yea(this, context);
        this.F = yeaVar;
        yeaVar.b(new iw(this, (byte) 4));
        afa afaVar = new afa(this, qobVar, context);
        this.a = afaVar;
        yeaVar.setAdapter(afaVar);
        bfaVar.addView(yeaVar, n6f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(xeaVar, n6f.c(-1.0f, -1));
        addView(bfaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        wea currentPage = getCurrentPage();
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
        ArrayList E = pk7.u1(this.r.h).g0.E(znc.h(znc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (xhb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        xea xeaVar = this.h;
        ArrayList arrayList3 = xeaVar.H;
        ArrayList arrayList4 = xeaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        xeaVar.d();
        if (xeaVar.getMeasuredHeight() > 0) {
            xeaVar.c(i, false, false);
        } else {
            xeaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((cea) arrayList3.get(i4)).a(((cea) arrayList3.get(i4)).b);
        }
        yea yeaVar = this.F;
        yeaVar.setAdapter(null);
        afa afaVar = this.a;
        yeaVar.setAdapter(afaVar);
        afaVar.g();
        yeaVar.setCurrentItem(i);
    }

    public cea getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public wea getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((wea) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (wea) arrayList.get(i);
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
                return ((cfa) arrayList.get(closestPosition)).a;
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
        xea xeaVar = this.h;
        ((FrameLayout.LayoutParams) xeaVar.getLayoutParams()).topMargin = i3;
        this.n = xeaVar.getFinalHeight();
        this.b = bm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = bm.m;
        float M = (((bm.M(20.0f) + i3) + this.n) + bm.M(24.0f)) - bm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((wea) arrayList.get(i4)).setListBottomPadding(this.d);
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
        wea currentPage;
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
            ofFloat.addUpdateListener(new bca(this, (byte) 3));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(bm.S());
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
            qob qobVar = this.r;
            vg8 x = qobVar.x();
            nob nobVar = qobVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            xea xeaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (qobVar.O0 != null) {
                    fc7 fc7Var = (fc7) qobVar.O0.i.get(Utilities.j(xeaVar.getClosestPosition(), qobVar.O0.i.size() - 1, 0));
                    long b = rhb.b(fc7Var);
                    ImageReceiver imageReceiver = nobVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        nobVar.c = null;
                    }
                    gob gobVar = qobVar.o0;
                    int i4 = fc7Var.l.id;
                    qob qobVar2 = gobVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= gobVar.y0.size()) {
                            break;
                        } else if (b == rhb.b(qobVar2.O0.f(((Integer) ((ArrayList) gobVar.y0.get(i5)).get(0)).intValue()))) {
                            if (qobVar2.R0) {
                                i2 = (gobVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) gobVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) gobVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (gobVar.getCurrentPeerView() != null && gobVar.getCurrentItem() == i2) {
                                vg8 currentPeerView = gobVar.getCurrentPeerView();
                                if (currentPeerView.k1 != i6) {
                                    currentPeerView.k1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                gobVar.x(i2, false);
                                vg8 currentPeerView2 = gobVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    rib ribVar = (rib) currentPeerView2.getParent();
                                    ribVar.a(true);
                                    ArrayList arrayList = gobVar.y0;
                                    vg8 vg8Var = ribVar.a;
                                    long j = ribVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ribVar.c;
                                        vg8Var.c1 = j;
                                        vg8Var.a1 = arrayList2;
                                        vg8Var.Y(i6);
                                    } else {
                                        vg8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.k1 != (closestPosition = xeaVar.getClosestPosition())) {
                    x.k1 = closestPosition;
                    x.W0(false);
                }
                xeaVar.d.abortAnimation();
                ValueAnimator valueAnimator = xeaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xeaVar.N = null;
                }
                xeaVar.c(xeaVar.L, false, true);
            }
            if (x != null) {
                cg8 cg8Var = x.D0;
                xeaVar.a = cg8Var.getTop();
                xeaVar.b = cg8Var.getMeasuredWidth();
                xeaVar.c = cg8Var.getMeasuredHeight();
            }
            xeaVar.setProgressToOpen(this.f);
            yea yeaVar = this.F;
            if (yeaVar.x0 && this.f != 1.0f) {
                yeaVar.onTouchEvent(bm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                yeaVar.x0 = false;
            }
        }
    }
}
