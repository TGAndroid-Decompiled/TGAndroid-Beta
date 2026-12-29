package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class sf2 extends FrameLayout {
    public final int[] H;
    public final yv1 a;
    public rf2 b;
    public List c;
    public boolean d;
    public dc7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public sf2(yv1 yv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = yv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        yv1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new qf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new jt1(this, (byte) 13));
        duration.addListener(new sz0(this, (byte) 27));
        duration.start();
    }

    public final dc7 b() {
        xb7 d7;
        iic iicVar;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            dc7 dc7Var = (dc7) this.c.get(0);
            if (dc7Var.h1() != 0 && (d7 = this.a.d7(dc7Var.h1())) != null) {
                ArrayList arrayList2 = d7.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    dc7 dc7Var2 = (dc7) obj;
                    TLRPC.Message message = dc7Var2.k;
                    if (message != null && (iicVar = message.reactions) != null && (arrayList = iicVar.results) != null && !arrayList.isEmpty()) {
                        return dc7Var2;
                    }
                }
            }
            return dc7Var;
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
                nm.h3(new qf2(this, (byte) 0));
            }
            yv1 yv1Var = this.a;
            es1 es1Var = yv1Var.E0;
            int[] iArr = this.H;
            es1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - yv1Var.wa;
            for (int i = 0; i < es1Var.getChildCount(); i++) {
                View childAt = es1Var.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (messageObject.j1() == this.e.j1()) {
                        boolean c4 = messageObject.c4();
                        rf2 rf2Var = this.b;
                        if (rf2Var != null) {
                            rf2Var.setMirrorX(c4);
                            rf2 rf2Var2 = this.b;
                            int M = nm.M(4.0f);
                            boolean z6 = fj6.a0;
                            byte b2 = this.h;
                            if (!z6 && !c4) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = nm.M(f5);
                            int M3 = nm.M(4.0f);
                            if (!fj6.a0 && !c4) {
                                b2 = 0;
                            }
                            rf2Var2.setPadding(i2, M2, M3 + b2, nm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = es1Var.getHeight();
                        }
                        if (pd2Var.getCurrentMessagesGroup() != null) {
                            wb7 wb7Var = pd2Var.getCurrentMessagesGroup().m;
                            height2 = wb7Var.d - wb7Var.b;
                        } else {
                            height2 = pd2Var.getHeight();
                        }
                        float y = (pd2Var.getY() + f4) - nm.M(74.0f);
                        float M4 = nm.M(14.0f);
                        float M5 = height - nm.M(218.0f);
                        ns1 ns1Var = yv1Var.q2;
                        if (ns1Var != null && ns1Var.getVisibility() == 0) {
                            M4 += ns1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - nm.M(92.0f) && y <= M5) {
                                this.s = nm.M(56.0f) + height2;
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
                        float interpolation = (i63.f.getInterpolation(this.n) * this.s) + y;
                        rf2 rf2Var3 = this.b;
                        if (rf2Var3 != null) {
                            if (z2 != rf2Var3.R) {
                                rf2Var3.setFlippedVertically(z2);
                                nm.h3(new qf2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, yv1Var.y8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(mvh.a(interpolation, M4, M5));
                            this.b.setTranslationX(pd2Var.a2(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = h50.d(32.0f, pd2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = h50.d(32.0f, pd2Var.getWidth() - pd2Var.getBackgroundDrawableRight(), (int) pd2Var.a2(true));
                            int i3 = 3;
                            int M6 = nm.M(40.0f) << 3;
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
            rf2 rf2Var4 = this.b;
            if (rf2Var4 != null && rf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.dc7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf2.setSelectedMessages(java.util.List):void");
    }
}
