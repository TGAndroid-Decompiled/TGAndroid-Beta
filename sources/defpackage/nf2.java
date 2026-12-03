package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class nf2 extends FrameLayout {
    public final int[] E;
    public final cw1 a;
    public mf2 b;
    public List c;
    public boolean d;
    public u87 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public nf2(cw1 cw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = cw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        cw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new lf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new ht1(this, (byte) 12));
        duration.addListener(new a91(this, (byte) 25));
        duration.start();
    }

    public final u87 b() {
        p87 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            u87 u87Var = (u87) this.c.get(0);
            if (u87Var.d1() != 0 && (T6 = this.a.T6(u87Var.d1())) != null) {
                ArrayList arrayList2 = T6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    u87 u87Var2 = (u87) obj;
                    TLRPC.Message message = u87Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return u87Var2;
                    }
                }
            }
            return u87Var;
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
                pl.e3(new lf2(this, (byte) 0));
            }
            cw1 cw1Var = this.a;
            xr1 xr1Var = cw1Var.A0;
            int[] iArr = this.E;
            xr1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - cw1Var.ma;
            for (int i = 0; i < xr1Var.getChildCount(); i++) {
                View childAt = xr1Var.getChildAt(i);
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    u87 messageObject = md2Var.getMessageObject();
                    if (messageObject.f1() == this.e.f1()) {
                        boolean P3 = messageObject.P3();
                        mf2 mf2Var = this.b;
                        if (mf2Var != null) {
                            mf2Var.setMirrorX(P3);
                            mf2 mf2Var2 = this.b;
                            int M = pl.M(4.0f);
                            boolean z6 = qf6.a0;
                            byte b2 = this.h;
                            if (!z6 && !P3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = pl.M(f5);
                            int M3 = pl.M(4.0f);
                            if (!qf6.a0 && !P3) {
                                b2 = 0;
                            }
                            mf2Var2.setPadding(i2, M2, M3 + b2, pl.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = xr1Var.getHeight();
                        }
                        if (md2Var.getCurrentMessagesGroup() != null) {
                            o87 o87Var = md2Var.getCurrentMessagesGroup().m;
                            height2 = o87Var.d - o87Var.b;
                        } else {
                            height2 = md2Var.getHeight();
                        }
                        float y = (md2Var.getY() + f4) - pl.M(74.0f);
                        float M4 = pl.M(14.0f);
                        float M5 = height - pl.M(218.0f);
                        is1 is1Var = cw1Var.m2;
                        if (is1Var != null && is1Var.getVisibility() == 0) {
                            M4 += is1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - pl.M(92.0f) && y <= M5) {
                                this.s = pl.M(56.0f) + height2;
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
                        float interpolation = (k63.f.getInterpolation(this.n) * this.s) + y;
                        mf2 mf2Var3 = this.b;
                        if (mf2Var3 != null) {
                            if (z2 != mf2Var3.O) {
                                mf2Var3.setFlippedVertically(z2);
                                pl.e3(new lf2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, cw1Var.s8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(yze.a(interpolation, M4, M5));
                            this.b.setTranslationX(md2Var.U1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = a10.d(32.0f, md2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = a10.d(32.0f, md2Var.getWidth() - md2Var.getBackgroundDrawableRight(), (int) md2Var.U1(true));
                            int i3 = 3;
                            int M6 = pl.M(40.0f) << 3;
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
            mf2 mf2Var4 = this.b;
            if (mf2Var4 != null && mf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.u87> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf2.setSelectedMessages(java.util.List):void");
    }
}
