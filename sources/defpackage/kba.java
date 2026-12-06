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
public final class kba extends FrameLayout {
    public long E;
    public final fba F;
    public final ArrayList G;
    public final ArrayList H;
    public final qaa I;
    public float J;
    public final hba a;
    public float b;
    public float c;
    public float d;
    public final iba e;
    public float f;
    public final eba h;
    public float n;
    public final dkb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public kba(dkb dkbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new qaa();
        b83 b83Var = dkbVar.E;
        this.r = dkbVar;
        eba ebaVar = new eba(this, dkbVar, getContext());
        this.h = ebaVar;
        Drawable e = f10.e(context, 2131232752);
        this.s = e;
        qwb.x(this, e, svb.h5, b83Var, PorterDuff.Mode.MULTIPLY);
        iba ibaVar = new iba(this, context);
        this.e = ibaVar;
        fba fbaVar = new fba(this, context);
        this.F = fbaVar;
        fbaVar.b(new dw(this, (byte) 4));
        hba hbaVar = new hba(this, dkbVar, context);
        this.a = hbaVar;
        fbaVar.setAdapter(hbaVar);
        ibaVar.addView(fbaVar, n0f.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(ebaVar, n0f.c(-1.0f, -1));
        addView(ibaVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        cba currentPage = getCurrentPage();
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
        ArrayList E = qh7.s1(this.r.h).g0.E(uic.h(uic.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (udb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        eba ebaVar = this.h;
        ArrayList arrayList3 = ebaVar.H;
        ArrayList arrayList4 = ebaVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        ebaVar.d();
        if (ebaVar.getMeasuredHeight() > 0) {
            ebaVar.c(i, false, false);
        } else {
            ebaVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((jaa) arrayList3.get(i4)).a(((jaa) arrayList3.get(i4)).b);
        }
        fba fbaVar = this.F;
        fbaVar.setAdapter(null);
        hba hbaVar = this.a;
        fbaVar.setAdapter(hbaVar);
        hbaVar.g();
        fbaVar.setCurrentItem(i);
    }

    public jaa getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public cba getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((cba) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (cba) arrayList.get(i);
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
                return ((jba) arrayList.get(closestPosition)).a;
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
            i3 = ul.m;
        } else {
            i3 = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        eba ebaVar = this.h;
        ((FrameLayout.LayoutParams) ebaVar.getLayoutParams()).topMargin = i3;
        this.n = ebaVar.getFinalHeight();
        this.b = ul.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = ul.m;
        float M = (((ul.M(20.0f) + i3) + this.n) + ul.M(24.0f)) - ul.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((cba) arrayList.get(i4)).setListBottomPadding(this.d);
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
        cba currentPage;
        float f;
        if (this.y >= ul.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        if (i >= ul.M(20.0f)) {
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
            ofFloat.addUpdateListener(new dba(this, (byte) 0));
            ofFloat.setInterpolator(jb.w);
            ofFloat.setDuration(250L);
            ofFloat.start();
        }
        this.y = i;
        if (i > 0 && (currentPage = getCurrentPage()) != null) {
            currentPage.r.dispatchTouchEvent(ul.S());
            FrameLayout frameLayout = currentPage.c;
            if (frameLayout.getTranslationY() != 0.0f) {
                currentPage.d.B((int) frameLayout.getTranslationY(), 250L, jb.w);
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
            dkb dkbVar = this.r;
            dd8 w = dkbVar.w();
            akb akbVar = dkbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            eba ebaVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (dkbVar.O0 != null) {
                    k97 k97Var = (k97) dkbVar.O0.i.get(Utilities.j(ebaVar.getClosestPosition(), dkbVar.O0.i.size() - 1, 0));
                    long b = odb.b(k97Var);
                    ImageReceiver imageReceiver = akbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        akbVar.c = null;
                    }
                    tjb tjbVar = dkbVar.o0;
                    int i4 = k97Var.l.id;
                    dkb dkbVar2 = tjbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= tjbVar.y0.size()) {
                            break;
                        } else if (b == odb.b(dkbVar2.O0.f(((Integer) ((ArrayList) tjbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (dkbVar2.R0) {
                                i2 = (tjbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) tjbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) tjbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (tjbVar.getCurrentPeerView() != null && tjbVar.getCurrentItem() == i2) {
                                dd8 currentPeerView = tjbVar.getCurrentPeerView();
                                if (currentPeerView.j1 != i6) {
                                    currentPeerView.j1 = i6;
                                    currentPeerView.W0(false);
                                }
                            } else {
                                tjbVar.x(i2, false);
                                dd8 currentPeerView2 = tjbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    peb pebVar = (peb) currentPeerView2.getParent();
                                    pebVar.a(true);
                                    ArrayList arrayList = tjbVar.y0;
                                    dd8 dd8Var = pebVar.a;
                                    long j = pebVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = pebVar.c;
                                        dd8Var.b1 = j;
                                        dd8Var.Z0 = arrayList2;
                                        dd8Var.Y(i6);
                                    } else {
                                        dd8Var.J0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.j1 != (closestPosition = ebaVar.getClosestPosition())) {
                    w.j1 = closestPosition;
                    w.W0(false);
                }
                ebaVar.d.abortAnimation();
                ValueAnimator valueAnimator = ebaVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ebaVar.N = null;
                }
                ebaVar.c(ebaVar.L, false, true);
            }
            if (w != null) {
                kc8 kc8Var = w.C0;
                ebaVar.a = kc8Var.getTop();
                ebaVar.b = kc8Var.getMeasuredWidth();
                ebaVar.c = kc8Var.getMeasuredHeight();
            }
            ebaVar.setProgressToOpen(this.f);
            fba fbaVar = this.F;
            if (fbaVar.x0 && this.f != 1.0f) {
                fbaVar.onTouchEvent(ul.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                fbaVar.x0 = false;
            }
        }
    }
}
