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
public final class c9a extends FrameLayout {
    public long E;
    public final x8a F;
    public final ArrayList G;
    public final ArrayList H;
    public final j8a I;
    public float J;
    public final z8a a;
    public float b;
    public float c;
    public float d;
    public final a9a e;
    public float f;
    public final w8a h;
    public float n;
    public final ohb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public c9a(ohb ohbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new j8a();
        d73 d73Var = ohbVar.E;
        this.r = ohbVar;
        w8a w8aVar = new w8a(this, ohbVar, getContext());
        this.h = w8aVar;
        Drawable e = m00.e(context, 2131232748);
        this.s = e;
        cub.x(this, e, etb.h5, d73Var, PorterDuff.Mode.MULTIPLY);
        a9a a9aVar = new a9a(this, context);
        this.e = a9aVar;
        x8a x8aVar = new x8a(this, context);
        this.F = x8aVar;
        x8aVar.b(new kv(this, (byte) 4));
        z8a z8aVar = new z8a(this, ohbVar, context);
        this.a = z8aVar;
        x8aVar.setAdapter(z8aVar);
        a9aVar.addView(x8aVar, vxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(w8aVar, vxe.c(-1.0f, -1));
        addView(a9aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        v8a currentPage = getCurrentPage();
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
        ArrayList E = fg7.s1(this.r.h).e0.E(dgc.h(dgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (dbb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        w8a w8aVar = this.h;
        ArrayList arrayList3 = w8aVar.H;
        ArrayList arrayList4 = w8aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        w8aVar.d();
        if (w8aVar.getMeasuredHeight() > 0) {
            w8aVar.c(i, false, false);
        } else {
            w8aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((c8a) arrayList3.get(i4)).a(((c8a) arrayList3.get(i4)).b);
        }
        x8a x8aVar = this.F;
        x8aVar.setAdapter(null);
        z8a z8aVar = this.a;
        x8aVar.setAdapter(z8aVar);
        z8aVar.g();
        x8aVar.setCurrentItem(i);
    }

    public c8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public v8a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((v8a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (v8a) arrayList.get(i);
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
                return ((b9a) arrayList.get(closestPosition)).a;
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
        w8a w8aVar = this.h;
        ((FrameLayout.LayoutParams) w8aVar.getLayoutParams()).topMargin = i3;
        this.n = w8aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i3) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((v8a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        v8a currentPage;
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
            ofFloat.addUpdateListener(new x79(this, (byte) 26));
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
            ohb ohbVar = this.r;
            ya8 w = ohbVar.w();
            lhb lhbVar = ohbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            w8a w8aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (ohbVar.O0 != null) {
                    z77 z77Var = (z77) ohbVar.O0.i.get(Utilities.j(w8aVar.getClosestPosition(), ohbVar.O0.i.size() - 1, 0));
                    long b = xab.b(z77Var);
                    ImageReceiver imageReceiver = lhbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        lhbVar.c = null;
                    }
                    ehb ehbVar = ohbVar.o0;
                    int i4 = z77Var.l.id;
                    ohb ohbVar2 = ehbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= ehbVar.y0.size()) {
                            break;
                        } else if (b == xab.b(ohbVar2.O0.f(((Integer) ((ArrayList) ehbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (ohbVar2.R0) {
                                i2 = (ehbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) ehbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) ehbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (ehbVar.getCurrentPeerView() != null && ehbVar.getCurrentItem() == i2) {
                                ya8 currentPeerView = ehbVar.getCurrentPeerView();
                                if (currentPeerView.z1 != i6) {
                                    currentPeerView.z1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                ehbVar.x(i2, false);
                                ya8 currentPeerView2 = ehbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    ybb ybbVar = (ybb) currentPeerView2.getParent();
                                    ybbVar.a(true);
                                    ArrayList arrayList = ehbVar.y0;
                                    ya8 ya8Var = ybbVar.a;
                                    long j = ybbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = ybbVar.c;
                                        ya8Var.r1 = j;
                                        ya8Var.p1 = arrayList2;
                                        ya8Var.e0(i6);
                                    } else {
                                        ya8Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = w8aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                w8aVar.d.abortAnimation();
                ValueAnimator valueAnimator = w8aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    w8aVar.N = null;
                }
                w8aVar.c(w8aVar.L, false, true);
            }
            if (w != null) {
                da8 da8Var = w.S0;
                w8aVar.a = da8Var.getTop();
                w8aVar.b = da8Var.getMeasuredWidth();
                w8aVar.c = da8Var.getMeasuredHeight();
            }
            w8aVar.setProgressToOpen(this.f);
            x8a x8aVar = this.F;
            if (x8aVar.x0 && this.f != 1.0f) {
                x8aVar.onTouchEvent(gl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                x8aVar.x0 = false;
            }
        }
    }
}
