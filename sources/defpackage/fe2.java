package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class fe2 extends FrameLayout {
    public final int[] E;
    public final cv1 a;
    public de2 b;
    public List c;
    public boolean d;
    public y57 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public fe2(cv1 cv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = cv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        cv1Var.A0.j(new y(this, (byte) 25));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new ce2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new dz1(this, (byte) 9));
        duration.addListener(new lb1(this, (byte) 23));
        duration.start();
    }

    public final y57 b() {
        t57 S6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            y57 y57Var = (y57) this.c.get(0);
            if (y57Var.c1() != 0 && (S6 = this.a.S6(y57Var.c1())) != null) {
                ArrayList arrayList2 = S6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    y57 y57Var2 = (y57) obj;
                    TLRPC.Message message = y57Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return y57Var2;
                    }
                }
            }
            return y57Var;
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
                gl.d3(new ce2(this, (byte) 0));
            }
            cv1 cv1Var = this.a;
            yq1 yq1Var = cv1Var.A0;
            int[] iArr = this.E;
            yq1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - cv1Var.la;
            for (int i = 0; i < yq1Var.getChildCount(); i++) {
                View childAt = yq1Var.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    y57 messageObject = ec2Var.getMessageObject();
                    if (messageObject.e1() == this.e.e1()) {
                        boolean O3 = messageObject.O3();
                        de2 de2Var = this.b;
                        if (de2Var != null) {
                            de2Var.setMirrorX(O3);
                            de2 de2Var2 = this.b;
                            int M = gl.M(4.0f);
                            boolean z6 = sc6.a0;
                            byte b2 = this.h;
                            if (!z6 && !O3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = gl.M(f5);
                            int M3 = gl.M(4.0f);
                            if (!sc6.a0 && !O3) {
                                b2 = 0;
                            }
                            de2Var2.setPadding(i2, M2, M3 + b2, gl.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = yq1Var.getHeight();
                        }
                        if (ec2Var.getCurrentMessagesGroup() != null) {
                            s57 s57Var = ec2Var.getCurrentMessagesGroup().m;
                            height2 = s57Var.d - s57Var.b;
                        } else {
                            height2 = ec2Var.getHeight();
                        }
                        float y = (ec2Var.getY() + f4) - gl.M(74.0f);
                        float M4 = gl.M(14.0f);
                        float M5 = height - gl.M(218.0f);
                        jr1 jr1Var = cv1Var.m2;
                        if (jr1Var != null && jr1Var.getVisibility() == 0) {
                            M4 += jr1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - gl.M(92.0f) && y <= M5) {
                                this.s = gl.M(56.0f) + height2;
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
                        de2 de2Var3 = this.b;
                        if (de2Var3 != null) {
                            if (z2 != de2Var3.O) {
                                de2Var3.setFlippedVertically(z2);
                                gl.d3(new ce2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, cv1Var.r8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(bwe.a(interpolation, M4, M5));
                            this.b.setTranslationX(ec2Var.U1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = b00.d(32.0f, ec2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = b00.d(32.0f, ec2Var.getWidth() - ec2Var.getBackgroundDrawableRight(), (int) ec2Var.U1(true));
                            int i3 = 3;
                            int M6 = gl.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (O3) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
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
            de2 de2Var4 = this.b;
            if (de2Var4 != null && de2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.y57> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe2.setSelectedMessages(java.util.List):void");
    }
}
