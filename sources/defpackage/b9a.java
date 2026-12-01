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
public final class b9a extends FrameLayout {
    public long E;
    public final w8a F;
    public final ArrayList G;
    public final ArrayList H;
    public final i8a I;
    public float J;
    public final y8a a;
    public float b;
    public float c;
    public float d;
    public final z8a e;
    public float f;
    public final v8a h;
    public float n;
    public final nhb r;
    public final Drawable s;
    public float w;
    public boolean x;
    public int y;

    public b9a(nhb nhbVar, Context context) {
        super(context);
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new i8a();
        d73 d73Var = nhbVar.E;
        this.r = nhbVar;
        v8a v8aVar = new v8a(this, nhbVar, getContext());
        this.h = v8aVar;
        Drawable e = m00.e(context, 2131232747);
        this.s = e;
        aub.x(this, e, ctb.h5, d73Var, PorterDuff.Mode.MULTIPLY);
        z8a z8aVar = new z8a(this, context);
        this.e = z8aVar;
        w8a w8aVar = new w8a(this, context);
        this.F = w8aVar;
        w8aVar.b(new kv(this, (byte) 4));
        y8a y8aVar = new y8a(this, nhbVar, context);
        this.a = y8aVar;
        w8aVar.setAdapter(y8aVar);
        z8aVar.addView(w8aVar, uxe.d(-1, -1.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(v8aVar, uxe.c(-1.0f, -1));
        addView(z8aVar);
        setVisibility(4);
    }

    public float getCurrentTopOffset() {
        float f = this.d;
        u8a currentPage = getCurrentPage();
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
        ArrayList E = fg7.s1(this.r.h).e0.E(bgc.h(bgc.t0).e());
        if (E != null) {
            for (int i3 = 0; i3 < E.size(); i3++) {
                ?? obj2 = new Object();
                obj2.b = (cbb) E.get(i3);
                arrayList2.add(obj2);
            }
        }
        v8a v8aVar = this.h;
        ArrayList arrayList3 = v8aVar.H;
        ArrayList arrayList4 = v8aVar.F;
        arrayList4.clear();
        arrayList4.addAll(arrayList2);
        v8aVar.d();
        if (v8aVar.getMeasuredHeight() > 0) {
            v8aVar.c(i, false, false);
        } else {
            v8aVar.x = i;
        }
        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
            ((b8a) arrayList3.get(i4)).a(((b8a) arrayList3.get(i4)).b);
        }
        w8a w8aVar = this.F;
        w8aVar.setAdapter(null);
        y8a y8aVar = this.a;
        w8aVar.setAdapter(y8aVar);
        y8aVar.g();
        w8aVar.setCurrentItem(i);
    }

    public b8a getCrossfadeToImage() {
        return this.h.getCenteredImageReciever();
    }

    public u8a getCurrentPage() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i < arrayList.size()) {
                if (((Integer) ((u8a) arrayList.get(i)).getTag()).intValue() == this.F.getCurrentItem()) {
                    return (u8a) arrayList.get(i);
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
                return ((a9a) arrayList.get(closestPosition)).a;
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
        v8a v8aVar = this.h;
        ((FrameLayout.LayoutParams) v8aVar.getLayoutParams()).topMargin = i3;
        this.n = v8aVar.getFinalHeight();
        this.b = gl.M(20.0f) + i3;
        ((FrameLayout.LayoutParams) this.e.getLayoutParams()).topMargin = gl.m;
        float M = (((gl.M(20.0f) + i3) + this.n) + gl.M(24.0f)) - gl.m;
        this.d = M;
        this.c = size - M;
        while (true) {
            ArrayList arrayList = this.H;
            if (i4 < arrayList.size()) {
                ((u8a) arrayList.get(i4)).setListBottomPadding(this.d);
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
        u8a currentPage;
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
            ofFloat.addUpdateListener(new w79(this, (byte) 26));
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
            nhb nhbVar = this.r;
            xa8 w = nhbVar.w();
            khb khbVar = nhbVar.t0;
            int i3 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
            v8a v8aVar = this.h;
            if (i3 == 0 && this.f != 1.0f) {
                if (nhbVar.O0 != null) {
                    a87 a87Var = (a87) nhbVar.O0.i.get(Utilities.j(v8aVar.getClosestPosition(), nhbVar.O0.i.size() - 1, 0));
                    long b = wab.b(a87Var);
                    ImageReceiver imageReceiver = khbVar.c;
                    if (imageReceiver != null) {
                        imageReceiver.v0(true, true);
                        khbVar.c = null;
                    }
                    dhb dhbVar = nhbVar.o0;
                    int i4 = a87Var.l.id;
                    nhb nhbVar2 = dhbVar.O0;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= dhbVar.y0.size()) {
                            break;
                        } else if (b == wab.b(nhbVar2.O0.f(((Integer) ((ArrayList) dhbVar.y0.get(i5)).get(0)).intValue()))) {
                            if (nhbVar2.R0) {
                                i2 = (dhbVar.y0.size() - 1) - i5;
                            } else {
                                i2 = i5;
                            }
                            int i6 = 0;
                            while (true) {
                                if (i6 < ((ArrayList) dhbVar.y0.get(i5)).size()) {
                                    if (((Integer) ((ArrayList) dhbVar.y0.get(i5)).get(i6)).intValue() == i4) {
                                        break;
                                    }
                                    i6++;
                                } else {
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (dhbVar.getCurrentPeerView() != null && dhbVar.getCurrentItem() == i2) {
                                xa8 currentPeerView = dhbVar.getCurrentPeerView();
                                if (currentPeerView.z1 != i6) {
                                    currentPeerView.z1 = i6;
                                    currentPeerView.c1(false);
                                }
                            } else {
                                dhbVar.x(i2, false);
                                xa8 currentPeerView2 = dhbVar.getCurrentPeerView();
                                if (currentPeerView2 != null) {
                                    xbb xbbVar = (xbb) currentPeerView2.getParent();
                                    xbbVar.a(true);
                                    ArrayList arrayList = dhbVar.y0;
                                    xa8 xa8Var = xbbVar.a;
                                    long j = xbbVar.b;
                                    if (arrayList != null) {
                                        ArrayList arrayList2 = xbbVar.c;
                                        xa8Var.r1 = j;
                                        xa8Var.p1 = arrayList2;
                                        xa8Var.e0(i6);
                                    } else {
                                        xa8Var.P0(i6, j);
                                    }
                                }
                            }
                        } else {
                            i5++;
                        }
                    }
                } else if (w != null && w.z1 != (closestPosition = v8aVar.getClosestPosition())) {
                    w.z1 = closestPosition;
                    w.c1(false);
                }
                v8aVar.d.abortAnimation();
                ValueAnimator valueAnimator = v8aVar.N;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    v8aVar.N = null;
                }
                v8aVar.c(v8aVar.L, false, true);
            }
            if (w != null) {
                ca8 ca8Var = w.S0;
                v8aVar.a = ca8Var.getTop();
                v8aVar.b = ca8Var.getMeasuredWidth();
                v8aVar.c = ca8Var.getMeasuredHeight();
            }
            v8aVar.setProgressToOpen(this.f);
            w8a w8aVar = this.F;
            if (w8aVar.x0 && this.f != 1.0f) {
                w8aVar.onTouchEvent(gl.S());
            }
            if (this.f == 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            if (this.f != 1.0f) {
                w8aVar.x0 = false;
            }
        }
    }
}
