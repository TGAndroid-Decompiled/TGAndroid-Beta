package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class uf2 extends FrameLayout {
    public final int[] E;
    public final hw1 a;
    public tf2 b;
    public List c;
    public boolean d;
    public ca7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public uf2(hw1 hw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = hw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        hw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new sf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new h02(this, (byte) 11));
        duration.addListener(new l91(this, (byte) 25));
        duration.start();
    }

    public final ca7 b() {
        x97 U6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            ca7 ca7Var = (ca7) this.c.get(0);
            if (ca7Var.d1() != 0 && (U6 = this.a.U6(ca7Var.d1())) != null) {
                ArrayList arrayList2 = U6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ca7 ca7Var2 = (ca7) obj;
                    TLRPC.Message message = ca7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return ca7Var2;
                    }
                }
            }
            return ca7Var;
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
                am.f3(new sf2(this, (byte) 0));
            }
            hw1 hw1Var = this.a;
            fs1 fs1Var = hw1Var.A0;
            int[] iArr = this.E;
            fs1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - hw1Var.qa;
            for (int i = 0; i < fs1Var.getChildCount(); i++) {
                View childAt = fs1Var.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    ca7 messageObject = td2Var.getMessageObject();
                    if (messageObject.f1() == this.e.f1()) {
                        boolean P3 = messageObject.P3();
                        tf2 tf2Var = this.b;
                        if (tf2Var != null) {
                            tf2Var.setMirrorX(P3);
                            tf2 tf2Var2 = this.b;
                            int M = am.M(4.0f);
                            boolean z6 = jh6.a0;
                            byte b2 = this.h;
                            if (!z6 && !P3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = am.M(f5);
                            int M3 = am.M(4.0f);
                            if (!jh6.a0 && !P3) {
                                b2 = 0;
                            }
                            tf2Var2.setPadding(i2, M2, M3 + b2, am.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = fs1Var.getHeight();
                        }
                        if (td2Var.getCurrentMessagesGroup() != null) {
                            w97 w97Var = td2Var.getCurrentMessagesGroup().m;
                            height2 = w97Var.d - w97Var.b;
                        } else {
                            height2 = td2Var.getHeight();
                        }
                        float y = (td2Var.getY() + f4) - am.M(74.0f);
                        float M4 = am.M(14.0f);
                        float M5 = height - am.M(218.0f);
                        qs1 qs1Var = hw1Var.m2;
                        if (qs1Var != null && qs1Var.getVisibility() == 0) {
                            M4 += qs1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - am.M(92.0f) && y <= M5) {
                                this.s = am.M(56.0f) + height2;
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
                        float interpolation = (r63.f.getInterpolation(this.n) * this.s) + y;
                        tf2 tf2Var3 = this.b;
                        if (tf2Var3 != null) {
                            if (z2 != tf2Var3.O) {
                                tf2Var3.setFlippedVertically(z2);
                                am.f3(new sf2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, hw1Var.s8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(i2f.a(interpolation, M4, M5));
                            this.b.setTranslationX(td2Var.W1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = j10.d(32.0f, td2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = j10.d(32.0f, td2Var.getWidth() - td2Var.getBackgroundDrawableRight(), (int) td2Var.W1(true));
                            int i3 = 3;
                            int M6 = am.M(40.0f) << 3;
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
            tf2 tf2Var4 = this.b;
            if (tf2Var4 != null && tf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.ca7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uf2.setSelectedMessages(java.util.List):void");
    }
}
