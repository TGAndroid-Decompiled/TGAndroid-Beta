package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class rf2 extends FrameLayout {
    public final int[] H;
    public final yv1 a;
    public qf2 b;
    public List c;
    public boolean d;
    public xa7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public rf2(yv1 yv1Var, Context context) {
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
            post(new pf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ht1(this, (byte) 13));
        duration.addListener(new sz0(this, (byte) 27));
        duration.start();
    }

    public final xa7 b() {
        ra7 d7;
        qfc qfcVar;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            xa7 xa7Var = (xa7) this.c.get(0);
            if (xa7Var.h1() != 0 && (d7 = this.a.d7(xa7Var.h1())) != null) {
                ArrayList arrayList2 = d7.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    xa7 xa7Var2 = (xa7) obj;
                    TLRPC.Message message = xa7Var2.k;
                    if (message != null && (qfcVar = message.reactions) != null && (arrayList = qfcVar.results) != null && !arrayList.isEmpty()) {
                        return xa7Var2;
                    }
                }
            }
            return xa7Var;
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
                nm.h3(new pf2(this, (byte) 0));
            }
            yv1 yv1Var = this.a;
            cs1 cs1Var = yv1Var.E0;
            int[] iArr = this.H;
            cs1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - yv1Var.wa;
            for (int i = 0; i < cs1Var.getChildCount(); i++) {
                View childAt = cs1Var.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    xa7 messageObject = od2Var.getMessageObject();
                    if (messageObject.j1() == this.e.j1()) {
                        boolean b4 = messageObject.b4();
                        qf2 qf2Var = this.b;
                        if (qf2Var != null) {
                            qf2Var.setMirrorX(b4);
                            qf2 qf2Var2 = this.b;
                            int M = nm.M(4.0f);
                            boolean z6 = ki6.a0;
                            byte b2 = this.h;
                            if (!z6 && !b4) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = nm.M(f5);
                            int M3 = nm.M(4.0f);
                            if (!ki6.a0 && !b4) {
                                b2 = 0;
                            }
                            qf2Var2.setPadding(i2, M2, M3 + b2, nm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = cs1Var.getHeight();
                        }
                        if (od2Var.getCurrentMessagesGroup() != null) {
                            qa7 qa7Var = od2Var.getCurrentMessagesGroup().m;
                            height2 = qa7Var.d - qa7Var.b;
                        } else {
                            height2 = od2Var.getHeight();
                        }
                        float y = (od2Var.getY() + f4) - nm.M(74.0f);
                        float M4 = nm.M(14.0f);
                        float M5 = height - nm.M(218.0f);
                        ls1 ls1Var = yv1Var.q2;
                        if (ls1Var != null && ls1Var.getVisibility() == 0) {
                            M4 += ls1Var.getHeight();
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
                        float interpolation = (h63.f.getInterpolation(this.n) * this.s) + y;
                        qf2 qf2Var3 = this.b;
                        if (qf2Var3 != null) {
                            if (z2 != qf2Var3.R) {
                                qf2Var3.setFlippedVertically(z2);
                                nm.h3(new pf2(this, (byte) 0));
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
                            this.b.setTranslationY(trh.a(interpolation, M4, M5));
                            this.b.setTranslationX(od2Var.Y1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = h50.d(32.0f, od2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = h50.d(32.0f, od2Var.getWidth() - od2Var.getBackgroundDrawableRight(), (int) od2Var.Y1(true));
                            int i3 = 3;
                            int M6 = nm.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (b4) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (b4) {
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
            qf2 qf2Var4 = this.b;
            if (qf2Var4 != null && qf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.xa7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.setSelectedMessages(java.util.List):void");
    }
}
