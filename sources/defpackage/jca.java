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
public final class jca extends FrameLayout {
    public long H;
    public final eca I;
    public final ArrayList J;
    public final ArrayList K;
    public final qba L;
    public float M;
    public final gca a;
    public float b;
    public float c;
    public float d;
    public final hca e;
    public float f;
    public final dca h;
    public float n;
    public final qkb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public jca(qkb qkbVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new qba();
        x73 x73Var = qkbVar.H;
        this.r = qkbVar;
        dca dcaVar = new dca(this, qkbVar, getContext());
        this.h = dcaVar;
        Drawable e = h50.e(context, 2131232760);
        this.s = e;
        cke.x(this, e, aje.b5, x73Var, PorterDuff.Mode.MULTIPLY);
        hca hcaVar = new hca(this, context);
        this.e = hcaVar;
        eca ecaVar = new eca(this, context);
        this.I = ecaVar;
        ecaVar.b(new uw(this, (byte) 6));
        gca gcaVar = new gca(this, qkbVar, context);
        this.a = gcaVar;
        ecaVar.setAdapter(gcaVar);
        hcaVar.addView(ecaVar, nqh.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(dcaVar, nqh.c(-1.0f, -1));
        addView(hcaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        cca currentPage = getCurrentPage();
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
        ArrayList E = gj7.w1(this.r.h).j0.E(b6f.h(b6f.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (ceb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        dca dcaVar = this.h;
        ArrayList arrayList3 = dcaVar.K;
        ArrayList arrayList4 = dcaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        dcaVar.d();
        if (dcaVar.getMeasuredHeight() > 0) {
            dcaVar.c(i, false, false);
        } else {
            dcaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((jba) arrayList3.get(i4)).a(((jba) arrayList3.get(i4)).b);
        }
        eca ecaVar = this.I;
        ecaVar.setAdapter(null);
        gca gcaVar = this.a;
        ecaVar.setAdapter(gcaVar);
        gcaVar.g();
        ecaVar.setCurrentItem(i);
    }

    public jba getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public cca getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((cca) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (cca) arrayList.get(i);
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
                return ((ica) arrayList.get(closestPosition)).a;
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
            i3 = nm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        dca dcaVar = this.h;
        ((FrameLayout.LayoutParams) dcaVar.getLayoutParams()).topMargin = i3;
        this.n = dcaVar.getFinalHeight();
        this.b = nm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = nm.m;
        float M = (((nm.M(20.0f) + i3) + this.n) + nm.M(24.0f)) - nm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((cca) arrayList.get(i4)).setListBottomPadding(this.d);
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
        cca currentPage;
        float f;
        if (this.y >= nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= nm.M(20.0f)) {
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
            ofFloat.addUpdateListener(new k6a(this, (byte) 6));
            ofFloat.setInterpolator(ib.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(nm.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.A((int) frameLayout.getTranslationY(), 250L, ib.w);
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
            qkb qkbVar = this.r;
            bf8 x = qkbVar.x();
            nkb nkbVar = qkbVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            dca dcaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (qkbVar.R0 != null) {
                    xa7 xa7Var = (xa7) qkbVar.R0.i.get(Utilities.j(dcaVar.getClosestPosition(), qkbVar.R0.i.size() - 1, 0));
                    long b = wdb.b(xa7Var);
                    ImageReceiver imageReceiver = nkbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.t0(true, true);
                        nkbVar.c = null;
                    }
                    gkb gkbVar = qkbVar.r0;
                    int i4 = xa7Var.l.id;
                    qkb qkbVar2 = gkbVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= gkbVar.B0.size()) {
                            break;
                        } else if (b == wdb.b(qkbVar2.R0.f(((Integer) ((ArrayList) gkbVar.B0.get(i5)).get(0)).intValue()))) {
                            if (qkbVar2.U0) {
                                i2 = (gkbVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) gkbVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) gkbVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (gkbVar.getCurrentPeerView() != null && gkbVar.getCurrentItem() == i2) {
                                bf8 currentPeerView = gkbVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                gkbVar.x(i2, false);
                                bf8 currentPeerView2 = gkbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    web webVar = (web) currentPeerView2.getParent();
                                    webVar.a(true);
                                    ArrayList arrayList = gkbVar.B0;
                                    bf8 bf8Var = webVar.a;
                                    long j = webVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = webVar.c;
                                        bf8Var.f1 = j;
                                        bf8Var.d1 = arrayList2;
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
                } else if (x != null && x.n1 != (closestPosition = dcaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                dcaVar.d.abortAnimation();
                ValueAnimator valueAnimator = dcaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    dcaVar.Q = null;
                }
                dcaVar.c(dcaVar.O, false, true);
            }
            if (x != null) {
                ie8 ie8Var = x.G0;
                dcaVar.a = ie8Var.getTop();
                dcaVar.b = ie8Var.getMeasuredWidth();
                dcaVar.c = ie8Var.getMeasuredHeight();
            }
            dcaVar.setProgressToOpen(this.f);
            eca ecaVar = this.I;
            if (ecaVar.A0 && this.f != 1.0f) {
                ecaVar.onTouchEvent(nm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                ecaVar.A0 = false;
            }
        }
    }
}
