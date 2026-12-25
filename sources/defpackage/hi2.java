package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class hi2 extends FrameLayout {
    public final int[] H;
    public final wx1 a;
    public gi2 b;
    public List c;
    public boolean d;
    public qh7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public hi2(wx1 wx1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = wx1Var;
        setClipToPadding(false);
        setClipChildren(false);
        wx1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new fi2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new av1(this, (byte) 13));
        duration.addListener(new p01(this, (byte) 28));
        duration.start();
    }

    public final qh7 b() {
        lh7 a7;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            qh7 qh7Var = (qh7) this.c.get(0);
            if (qh7Var.g1() != 0 && (a7 = this.a.a7(qh7Var.g1())) != null) {
                ArrayList arrayList2 = a7.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    qh7 qh7Var2 = (qh7) obj;
                    TLRPC.Message message = qh7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return qh7Var2;
                    }
                }
            }
            return qh7Var;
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
                cn.g3(new fi2(this, (byte) 0));
            }
            wx1 wx1Var = this.a;
            tt1 tt1Var = wx1Var.E0;
            int[] iArr = this.H;
            tt1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - wx1Var.va;
            for (int i = 0; i < tt1Var.getChildCount(); i++) {
                View childAt = tt1Var.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    qh7 messageObject = dg2Var.getMessageObject();
                    if (messageObject.i1() == this.e.i1()) {
                        boolean a4 = messageObject.a4();
                        gi2 gi2Var = this.b;
                        if (gi2Var != null) {
                            gi2Var.setMirrorX(a4);
                            gi2 gi2Var2 = this.b;
                            int M = cn.M(4.0f);
                            boolean z6 = uo6.a0;
                            byte b2 = this.h;
                            if (!z6 && !a4) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = cn.M(f5);
                            int M3 = cn.M(4.0f);
                            if (!uo6.a0 && !a4) {
                                b2 = 0;
                            }
                            gi2Var2.setPadding(i2, M2, M3 + b2, cn.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = tt1Var.getHeight();
                        }
                        if (dg2Var.getCurrentMessagesGroup() != null) {
                            kh7 kh7Var = dg2Var.getCurrentMessagesGroup().m;
                            height2 = kh7Var.d - kh7Var.b;
                        } else {
                            height2 = dg2Var.getHeight();
                        }
                        float y = (dg2Var.getY() + f4) - cn.M(74.0f);
                        float M4 = cn.M(14.0f);
                        float M5 = height - cn.M(218.0f);
                        du1 du1Var = wx1Var.q2;
                        if (du1Var != null && du1Var.getVisibility() == 0) {
                            M4 += du1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - cn.M(92.0f) && y <= M5) {
                                this.s = cn.M(56.0f) + height2;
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
                        float interpolation = (k93.f.getInterpolation(this.n) * this.s) + y;
                        gi2 gi2Var3 = this.b;
                        if (gi2Var3 != null) {
                            if (z2 != gi2Var3.R) {
                                gi2Var3.setFlippedVertically(z2);
                                cn.g3(new fi2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, wx1Var.x8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(igf.a(interpolation, M4, M5));
                            this.b.setTranslationX(dg2Var.X1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = y50.d(32.0f, dg2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = y50.d(32.0f, dg2Var.getWidth() - dg2Var.getBackgroundDrawableRight(), (int) dg2Var.X1(true));
                            int i3 = 3;
                            int M6 = cn.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (a4) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (a4) {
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
            gi2 gi2Var4 = this.b;
            if (gi2Var4 != null && gi2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.qh7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi2.setSelectedMessages(java.util.List):void");
    }
}
