package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ie2 extends FrameLayout {
    public final int[] H;
    public final wu1 a;
    public he2 b;
    public List c;
    public boolean d;
    public z77 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ie2(wu1 wu1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = wu1Var;
        setClipToPadding(false);
        setClipChildren(false);
        wu1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new ge2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ls1(this, (byte) 13));
        duration.addListener(new hz0(this, (byte) 27));
        duration.start();
    }

    public final z77 b() {
        u77 d7;
        ygc ygcVar;
        ArrayList<rqc> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            z77 z77Var = (z77) this.c.get(0);
            if (z77Var.h1() != 0 && (d7 = this.a.d7(z77Var.h1())) != null) {
                ArrayList arrayList2 = d7.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    z77 z77Var2 = (z77) obj;
                    fac facVar = z77Var2.k;
                    if (facVar != null && (ygcVar = facVar.reactions) != null && (arrayList = ygcVar.results) != null && !arrayList.isEmpty()) {
                        return z77Var2;
                    }
                }
            }
            return z77Var;
        }
        return null;
    }

    public final void c(boolean z) {
        int height;
        int height2;
        boolean z2;
        boolean z3;
        byte b;
        if (this.d && this.e != null && this.b != null) {
            long min = Math.min(16L, System.currentTimeMillis() - this.w);
            this.w = System.currentTimeMillis();
            float f = this.n;
            float f2 = this.r;
            boolean z4 = false;
            if (f != f2) {
                float f3 = ((float) min) / 220.0f;
                if (f2 > f) {
                    this.n = Math.min(f + f3, f2);
                } else if (f2 < f) {
                    this.n = Math.max(f - f3, f2);
                }
                pm.h3(new ge2(this, (byte) 0));
            }
            wu1 wu1Var = this.a;
            jr1 jr1Var = wu1Var.E0;
            int[] iArr = this.H;
            jr1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - wu1Var.wa;
            for (int i = 0; i < jr1Var.getChildCount(); i++) {
                View childAt = jr1Var.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    z77 messageObject = hc2Var.getMessageObject();
                    if (messageObject.j1() == this.e.j1()) {
                        boolean c4 = messageObject.c4();
                        he2 he2Var = this.b;
                        if (he2Var != null) {
                            he2Var.setMirrorX(c4);
                            he2 he2Var2 = this.b;
                            int M = pm.M(4.0f);
                            boolean z6 = rf6.a0;
                            byte b2 = this.h;
                            if (!z6 && !c4) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = pm.M(f5);
                            int M3 = pm.M(4.0f);
                            if (!rf6.a0 && !c4) {
                                b2 = 0;
                            }
                            he2Var2.setPadding(i2, M2, M3 + b2, pm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = jr1Var.getHeight();
                        }
                        if (hc2Var.getCurrentMessagesGroup() != null) {
                            t77 t77Var = hc2Var.getCurrentMessagesGroup().m;
                            height2 = t77Var.d - t77Var.b;
                        } else {
                            height2 = hc2Var.getHeight();
                        }
                        float y = (hc2Var.getY() + f4) - pm.M(74.0f);
                        float M4 = pm.M(14.0f);
                        float M5 = height - pm.M(218.0f);
                        sr1 sr1Var = wu1Var.q2;
                        if (sr1Var != null && sr1Var.getVisibility() == 0) {
                            M4 += sr1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - pm.M(92.0f) && y <= M5) {
                                this.s = pm.M(56.0f) + height2;
                                this.r = 1.0f;
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = z2;
                        }
                        if (!z) {
                            this.n = this.r;
                        }
                        float interpolation = (t43.f.getInterpolation(this.n) * this.s) + y;
                        he2 he2Var3 = this.b;
                        if (he2Var3 != null) {
                            if (z2 != he2Var3.R) {
                                he2Var3.setFlippedVertically(z2);
                                pm.h3(new ge2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, wu1Var.y8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(o3i.a(interpolation, M4, M5));
                            this.b.setTranslationX(hc2Var.a2(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = c50.d(32.0f, hc2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = c50.d(32.0f, hc2Var.getWidth() - hc2Var.getBackgroundDrawableRight(), (int) hc2Var.a2(true));
                            int i3 = 3;
                            int M6 = pm.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (c4) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (c4) {
                                i3 = 5;
                            }
                            if (i3 != layoutParams.gravity) {
                                layoutParams.gravity = i3;
                                z4 = true;
                            }
                            if (d != layoutParams.leftMargin) {
                                layoutParams.leftMargin = d;
                                z4 = true;
                            }
                            if (d2 != layoutParams.rightMargin) {
                                layoutParams.rightMargin = d2;
                            } else {
                                z5 = z4;
                            }
                            if (z5) {
                                this.b.requestLayout();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
            }
            he2 he2Var4 = this.b;
            if (he2Var4 != null && he2Var4.isEnabled()) {
                this.b.setEnabled(false);
            }
        }
    }

    public final boolean d() {
        if (this.d && !this.x) {
            return true;
        }
        return false;
    }

    public void setHiddenByScroll(boolean z) {
        this.x = z;
        if (z) {
            a(false);
        }
    }

    public void setSelectedMessages(java.util.List<defpackage.z77> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie2.setSelectedMessages(java.util.List):void");
    }
}
