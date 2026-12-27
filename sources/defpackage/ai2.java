package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ai2 extends FrameLayout {
    public final int[] H;
    public final rx1 a;
    public zh2 b;
    public List c;
    public boolean d;
    public vh7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public ai2(rx1 rx1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = rx1Var;
        setClipToPadding(false);
        setClipChildren(false);
        rx1Var.E0.l(new x(this, (byte) 27));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new yh2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new vu1(this, (byte) 13));
        duration.addListener(new k01(this, (byte) 28));
        duration.start();
    }

    public final vh7 b() {
        qh7 d7;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            vh7 vh7Var = (vh7) this.c.get(0);
            if (vh7Var.g1() != 0 && (d7 = this.a.d7(vh7Var.g1())) != null) {
                ArrayList arrayList2 = d7.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    vh7 vh7Var2 = (vh7) obj;
                    TLRPC.Message message = vh7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return vh7Var2;
                    }
                }
            }
            return vh7Var;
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
                an.h3(new yh2(this, (byte) 0));
            }
            rx1 rx1Var = this.a;
            pt1 pt1Var = rx1Var.E0;
            int[] iArr = this.H;
            pt1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - rx1Var.wa;
            for (int i = 0; i < pt1Var.getChildCount(); i++) {
                View childAt = pt1Var.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (messageObject.i1() == this.e.i1()) {
                        boolean a4 = messageObject.a4();
                        zh2 zh2Var = this.b;
                        if (zh2Var != null) {
                            zh2Var.setMirrorX(a4);
                            zh2 zh2Var2 = this.b;
                            int M = an.M(4.0f);
                            boolean z6 = qo6.a0;
                            byte b2 = this.h;
                            if (!z6 && !a4) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = an.M(f5);
                            int M3 = an.M(4.0f);
                            if (!qo6.a0 && !a4) {
                                b2 = 0;
                            }
                            zh2Var2.setPadding(i2, M2, M3 + b2, an.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = pt1Var.getHeight();
                        }
                        if (wf2Var.getCurrentMessagesGroup() != null) {
                            ph7 ph7Var = wf2Var.getCurrentMessagesGroup().m;
                            height2 = ph7Var.d - ph7Var.b;
                        } else {
                            height2 = wf2Var.getHeight();
                        }
                        float y = (wf2Var.getY() + f4) - an.M(74.0f);
                        float M4 = an.M(14.0f);
                        float M5 = height - an.M(218.0f);
                        yt1 yt1Var = rx1Var.q2;
                        if (yt1Var != null && yt1Var.getVisibility() == 0) {
                            M4 += yt1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - an.M(92.0f) && y <= M5) {
                                this.s = an.M(56.0f) + height2;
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
                        float interpolation = (d93.f.getInterpolation(this.n) * this.s) + y;
                        zh2 zh2Var3 = this.b;
                        if (zh2Var3 != null) {
                            if (z2 != zh2Var3.R) {
                                zh2Var3.setFlippedVertically(z2);
                                an.h3(new yh2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, rx1Var.y8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(x0h.a(interpolation, M4, M5));
                            this.b.setTranslationX(wf2Var.Y1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = w50.d(32.0f, wf2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = w50.d(32.0f, wf2Var.getWidth() - wf2Var.getBackgroundDrawableRight(), (int) wf2Var.Y1(true));
                            int i3 = 3;
                            int M6 = an.M(40.0f) << 3;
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
            zh2 zh2Var4 = this.b;
            if (zh2Var4 != null && zh2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.vh7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai2.setSelectedMessages(java.util.List):void");
    }
}
