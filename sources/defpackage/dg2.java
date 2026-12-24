package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class dg2 extends FrameLayout {
    public final int[] E;
    public final zv1 a;
    public cg2 b;
    public List c;
    public boolean d;
    public fc7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public dg2(zv1 zv1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = zv1Var;
        setClipToPadding(false);
        setClipChildren(false);
        zv1Var.B0.l(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new bg2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new a02(this, (byte) 11));
        duration.addListener(new l91(this, (byte) 25));
        duration.start();
    }

    public final fc7 b() {
        ac7 S6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            fc7 fc7Var = (fc7) this.c.get(0);
            if (fc7Var.g1() != 0 && (S6 = this.a.S6(fc7Var.g1())) != null) {
                ArrayList arrayList2 = S6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    fc7 fc7Var2 = (fc7) obj;
                    TLRPC.Message message = fc7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return fc7Var2;
                    }
                }
            }
            return fc7Var;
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
                bm.g3(new bg2(this, (byte) 0));
            }
            zv1 zv1Var = this.a;
            yr1 yr1Var = zv1Var.B0;
            int[] iArr = this.E;
            yr1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - zv1Var.ra;
            for (int i = 0; i < yr1Var.getChildCount(); i++) {
                View childAt = yr1Var.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (messageObject.i1() == this.e.i1()) {
                        boolean Y3 = messageObject.Y3();
                        cg2 cg2Var = this.b;
                        if (cg2Var != null) {
                            cg2Var.setMirrorX(Y3);
                            cg2 cg2Var2 = this.b;
                            int M = bm.M(4.0f);
                            boolean z6 = wi6.a0;
                            byte b2 = this.h;
                            if (!z6 && !Y3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = bm.M(f5);
                            int M3 = bm.M(4.0f);
                            if (!wi6.a0 && !Y3) {
                                b2 = 0;
                            }
                            cg2Var2.setPadding(i2, M2, M3 + b2, bm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = yr1Var.getHeight();
                        }
                        if (yd2Var.getCurrentMessagesGroup() != null) {
                            zb7 zb7Var = yd2Var.getCurrentMessagesGroup().m;
                            height2 = zb7Var.d - zb7Var.b;
                        } else {
                            height2 = yd2Var.getHeight();
                        }
                        float y = (yd2Var.getY() + f4) - bm.M(74.0f);
                        float M4 = bm.M(14.0f);
                        float M5 = height - bm.M(218.0f);
                        js1 js1Var = zv1Var.n2;
                        if (js1Var != null && js1Var.getVisibility() == 0) {
                            M4 += js1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - bm.M(92.0f) && y <= M5) {
                                this.s = bm.M(56.0f) + height2;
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
                        float interpolation = (a73.f.getInterpolation(this.n) * this.s) + y;
                        cg2 cg2Var3 = this.b;
                        if (cg2Var3 != null) {
                            if (z2 != cg2Var3.O) {
                                cg2Var3.setFlippedVertically(z2);
                                bm.g3(new bg2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, zv1Var.u8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(u7f.a(interpolation, M4, M5));
                            this.b.setTranslationX(yd2Var.W1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = o40.d(32.0f, yd2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = o40.d(32.0f, yd2Var.getWidth() - yd2Var.getBackgroundDrawableRight(), (int) yd2Var.W1(true));
                            int i3 = 3;
                            int M6 = bm.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (Y3) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (Y3) {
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
            cg2 cg2Var4 = this.b;
            if (cg2Var4 != null && cg2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.fc7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dg2.setSelectedMessages(java.util.List):void");
    }
}
