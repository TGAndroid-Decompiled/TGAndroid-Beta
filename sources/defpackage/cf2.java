package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class cf2 extends FrameLayout {
    public final int[] E;
    public final zv1 a;
    public bf2 b;
    public List c;
    public boolean d;
    public s67 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public cf2(zv1 zv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = zv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        zv1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new af2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ft1(this, (byte) 10));
        duration.addListener(new c91(this, (byte) 25));
        duration.start();
    }

    public final s67 b() {
        n67 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            s67 s67Var = (s67) this.c.get(0);
            if (s67Var.c1() != 0 && (T6 = this.a.T6(s67Var.c1())) != null) {
                ArrayList arrayList2 = T6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    s67 s67Var2 = (s67) obj;
                    TLRPC.Message message = s67Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return s67Var2;
                    }
                }
            }
            return s67Var;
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
                hm.c3(new af2(this, (byte) 0));
            }
            zv1 zv1Var = this.a;
            wr1 wr1Var = zv1Var.A0;
            int[] iArr = this.E;
            wr1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - zv1Var.la;
            for (int i = 0; i < wr1Var.getChildCount(); i++) {
                View childAt = wr1Var.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    s67 messageObject = bd2Var.getMessageObject();
                    if (messageObject.e1() == this.e.e1()) {
                        boolean O3 = messageObject.O3();
                        bf2 bf2Var = this.b;
                        if (bf2Var != null) {
                            bf2Var.setMirrorX(O3);
                            bf2 bf2Var2 = this.b;
                            int L = hm.L(4.0f);
                            boolean z6 = nd6.a0;
                            byte b2 = this.h;
                            if (!z6 && !O3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = L + b;
                            float f5 = this.f;
                            int L2 = hm.L(f5);
                            int L3 = hm.L(4.0f);
                            if (!nd6.a0 && !O3) {
                                b2 = 0;
                            }
                            bf2Var2.setPadding(i2, L2, L3 + b2, hm.L(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = wr1Var.getHeight();
                        }
                        if (bd2Var.getCurrentMessagesGroup() != null) {
                            m67 m67Var = bd2Var.getCurrentMessagesGroup().m;
                            height2 = m67Var.d - m67Var.b;
                        } else {
                            height2 = bd2Var.getHeight();
                        }
                        float y = (bd2Var.getY() + f4) - hm.L(74.0f);
                        float L4 = hm.L(14.0f);
                        float L5 = height - hm.L(218.0f);
                        hs1 hs1Var = zv1Var.m2;
                        if (hs1Var != null && hs1Var.getVisibility() == 0) {
                            L4 += hs1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > L4 - (f6 / 2.0f) && y < L5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (L4 - f6) - hm.L(92.0f) && y <= L5) {
                                this.s = hm.L(56.0f) + height2;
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
                        float interpolation = (r53.f.getInterpolation(this.n) * this.s) + y;
                        bf2 bf2Var3 = this.b;
                        if (bf2Var3 != null) {
                            if (z2 != bf2Var3.O) {
                                bf2Var3.setFlippedVertically(z2);
                                hm.c3(new af2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, zv1Var.r8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(owe.a(interpolation, L4, L5));
                            this.b.setTranslationX(bd2Var.U1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = b10.d(32.0f, bd2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = b10.d(32.0f, bd2Var.getWidth() - bd2Var.getBackgroundDrawableRight(), (int) bd2Var.U1(true));
                            int i3 = 3;
                            int L6 = hm.L(40.0f) << 3;
                            if ((getWidth() - d2) - d < L6) {
                                if (O3) {
                                    d = Math.min(d, getWidth() - L6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - L6);
                                    d = 0;
                                }
                            }
                            if (O3) {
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
            bf2 bf2Var4 = this.b;
            if (bf2Var4 != null && bf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.s67> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf2.setSelectedMessages(java.util.List):void");
    }
}
