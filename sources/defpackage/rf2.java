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
    public final int[] E;
    public final gw1 a;
    public qf2 b;
    public List c;
    public boolean d;
    public k97 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public rf2(gw1 gw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = gw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        gw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new pf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new lt1(this, (byte) 12));
        duration.addListener(new f91(this, (byte) 25));
        duration.start();
    }

    public final k97 b() {
        f97 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            k97 k97Var = (k97) this.c.get(0);
            if (k97Var.d1() != 0 && (T6 = this.a.T6(k97Var.d1())) != null) {
                ArrayList arrayList2 = T6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    k97 k97Var2 = (k97) obj;
                    TLRPC.Message message = k97Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return k97Var2;
                    }
                }
            }
            return k97Var;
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
                ul.e3(new pf2(this, (byte) 0));
            }
            gw1 gw1Var = this.a;
            cs1 cs1Var = gw1Var.A0;
            int[] iArr = this.E;
            cs1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - gw1Var.ma;
            for (int i = 0; i < cs1Var.getChildCount(); i++) {
                View childAt = cs1Var.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    k97 messageObject = qd2Var.getMessageObject();
                    if (messageObject.f1() == this.e.f1()) {
                        boolean P3 = messageObject.P3();
                        qf2 qf2Var = this.b;
                        if (qf2Var != null) {
                            qf2Var.setMirrorX(P3);
                            qf2 qf2Var2 = this.b;
                            int M = ul.M(4.0f);
                            boolean z6 = fg6.a0;
                            byte b2 = this.h;
                            if (!z6 && !P3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = ul.M(f5);
                            int M3 = ul.M(4.0f);
                            if (!fg6.a0 && !P3) {
                                b2 = 0;
                            }
                            qf2Var2.setPadding(i2, M2, M3 + b2, ul.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = cs1Var.getHeight();
                        }
                        if (qd2Var.getCurrentMessagesGroup() != null) {
                            e97 e97Var = qd2Var.getCurrentMessagesGroup().m;
                            height2 = e97Var.d - e97Var.b;
                        } else {
                            height2 = qd2Var.getHeight();
                        }
                        float y = (qd2Var.getY() + f4) - ul.M(74.0f);
                        float M4 = ul.M(14.0f);
                        float M5 = height - ul.M(218.0f);
                        ns1 ns1Var = gw1Var.m2;
                        if (ns1Var != null && ns1Var.getVisibility() == 0) {
                            M4 += ns1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - ul.M(92.0f) && y <= M5) {
                                this.s = ul.M(56.0f) + height2;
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
                        float interpolation = (n63.f.getInterpolation(this.n) * this.s) + y;
                        qf2 qf2Var3 = this.b;
                        if (qf2Var3 != null) {
                            if (z2 != qf2Var3.O) {
                                qf2Var3.setFlippedVertically(z2);
                                ul.e3(new pf2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, gw1Var.s8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(t1f.a(interpolation, M4, M5));
                            this.b.setTranslationX(qd2Var.T1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = f10.d(32.0f, qd2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = f10.d(32.0f, qd2Var.getWidth() - qd2Var.getBackgroundDrawableRight(), (int) qd2Var.T1(true));
                            int i3 = 3;
                            int M6 = ul.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (P3) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (P3) {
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

    public void setSelectedMessages(java.util.List<defpackage.k97> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf2.setSelectedMessages(java.util.List):void");
    }
}
