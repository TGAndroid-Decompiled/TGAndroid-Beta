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
public final class bla extends FrameLayout {
    public long H;
    public final wka I;
    public final ArrayList J;
    public final ArrayList K;
    public final ika L;
    public float M;
    public final yka a;
    public float b;
    public float c;
    public float d;
    public final zka e;
    public float f;
    public final vka h;
    public float n;
    public final kub r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public bla(kub kubVar, Context context) {
        super(context);
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.L = new ika();
        y93 y93Var = kubVar.H;
        this.r = kubVar;
        vka vkaVar = new vka(this, kubVar, getContext());
        this.h = vkaVar;
        Drawable e = y40.e(context, 2131232759);
        this.s = e;
        m7c.x(this, e, j6c.b5, y93Var, PorterDuff.Mode.MULTIPLY);
        zka zkaVar = new zka(this, context);
        this.e = zkaVar;
        wka wkaVar = new wka(this, context);
        this.I = wkaVar;
        wkaVar.b(new kw(this, (byte) 4));
        yka ykaVar = new yka(this, kubVar, context);
        this.a = ykaVar;
        wkaVar.setAdapter(ykaVar);
        zkaVar.addView(wkaVar, zdf.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(vkaVar, zdf.c(-1.0f, -1));
        addView(zkaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        uka currentPage = getCurrentPage();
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
        ArrayList E = ep7.s1(this.r.h).j0.E(ztc.h(ztc.w0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (unb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        vka vkaVar = this.h;
        ArrayList arrayList3 = vkaVar.K;
        ArrayList arrayList4 = vkaVar.I;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        vkaVar.d();
        if (vkaVar.getMeasuredHeight() > 0) {
            vkaVar.c(i, false, false);
        } else {
            vkaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((aka) arrayList3.get(i4)).a(((aka) arrayList3.get(i4)).b);
        }
        wka wkaVar = this.I;
        wkaVar.setAdapter(null);
        yka ykaVar = this.a;
        wkaVar.setAdapter(ykaVar);
        ykaVar.g();
        wkaVar.setCurrentItem(i);
    }

    public aka getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public uka getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.K;
            if (i < arrayList.size()) {
                if (((Integer) ((uka) arrayList.get(i)).getTag()).intValue() == this.I.getCurrentItem()) {
                    return (uka) arrayList.get(i);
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
                return ((ala) arrayList.get(closestPosition)).a;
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
            i3 = cm.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        vka vkaVar = this.h;
        ((FrameLayout.LayoutParams) vkaVar.getLayoutParams()).topMargin = i3;
        this.n = vkaVar.getFinalHeight();
        this.b = cm.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = cm.m;
        float M = (((cm.M(20.0f) + i3) + this.n) + cm.M(24.0f)) - cm.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.K;
            if (i4 < arrayList.size()) {
                ((uka) arrayList.get(i4)).setListBottomPadding(this.d);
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
        uka currentPage;
        float f;
        if (this.y >= cm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= cm.M(20.0f)) {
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
            ofFloat.addUpdateListener(new vha(this, (byte) 4));
            ofFloat.setInterpolator(kb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(cm.S());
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
            kub kubVar = this.r;
            xl8 x = kubVar.x();
            hub hubVar = kubVar.w0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            vka vkaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (kubVar.R0 != null) {
                    ug7 ug7Var = (ug7) kubVar.R0.i.get(Utilities.j(vkaVar.getClosestPosition(), kubVar.R0.i.size() - 1, 0));
                    long b = onb.b(ug7Var);
                    ImageReceiver imageReceiver = hubVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.u0(true, true);
                        hubVar.c = null;
                    }
                    aub aubVar = kubVar.r0;
                    int i4 = ug7Var.l.id;
                    kub kubVar2 = aubVar.R0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= aubVar.B0.size()) {
                            break;
                        } else if (b == onb.b(kubVar2.R0.f(((Integer) ((ArrayList) aubVar.B0.get(i5)).get(0)).intValue()))) {
                            if (kubVar2.U0) {
                                i2 = (aubVar.B0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) aubVar.B0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) aubVar.B0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (aubVar.getCurrentPeerView() != null && aubVar.getCurrentItem() == i2) {
                                xl8 currentPeerView = aubVar.getCurrentPeerView();
                                if (currentPeerView.n1 != i6) {
                                    currentPeerView.n1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                aubVar.x(i2, false);
                                xl8 currentPeerView2 = aubVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    pob pobVar = (pob) currentPeerView2.getParent();
                                    pobVar.a(true);
                                    ArrayList arrayList = aubVar.B0;
                                    xl8 xl8Var = pobVar.a;
                                    long j = pobVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pobVar.c;
                                        xl8Var.f1 = j;
                                        xl8Var.d1 = arrayList2;
                                        xl8Var.Y(i6);
                                    } else {
                                        xl8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (x != null && x.n1 != (closestPosition = vkaVar.getClosestPosition())) {
                    x.n1 = closestPosition;
                    x.W0(false);
                }
                vkaVar.d.abortAnimation();
                ValueAnimator valueAnimator = vkaVar.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vkaVar.Q = null;
                }
                vkaVar.c(vkaVar.O, false, true);
            }
            if (x != null) {
                el8 el8Var = x.G0;
                vkaVar.a = el8Var.getTop();
                vkaVar.b = el8Var.getMeasuredWidth();
                vkaVar.c = el8Var.getMeasuredHeight();
            }
            vkaVar.setProgressToOpen(this.f);
            wka wkaVar = this.I;
            if (wkaVar.A0 && this.f != 1.0f) {
                wkaVar.onTouchEvent(cm.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                wkaVar.A0 = false;
            }
        }
    }
}
