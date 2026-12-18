package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class gh2 extends FrameLayout {
    public final int[] H;
    public final zw1 a;
    public fh2 b;
    public List c;
    public boolean d;
    public ug7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public gh2(zw1 zw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.H = new int[2];
        setVisibility(8);
        this.a = zw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        zw1Var.D0.l(new x(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new eh2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new h12(this, (byte) 12));
        duration.addListener(new fa1(this, (byte) 26));
        duration.start();
    }

    public final ug7 b() {
        pg7 Z6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            ug7 ug7Var = (ug7) this.c.get(0);
            if (ug7Var.d1() != 0 && (Z6 = this.a.Z6(ug7Var.d1())) != null) {
                ArrayList arrayList2 = Z6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ug7 ug7Var2 = (ug7) obj;
                    TLRPC.Message message = ug7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return ug7Var2;
                    }
                }
            }
            return ug7Var;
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
                cm.f3(new eh2(this, (byte) 0));
            }
            zw1 zw1Var = this.a;
            xs1 xs1Var = zw1Var.D0;
            int[] iArr = this.H;
            xs1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - zw1Var.ta;
            for (int i = 0; i < xs1Var.getChildCount(); i++) {
                View childAt = xs1Var.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (messageObject.f1() == this.e.f1()) {
                        boolean T3 = messageObject.T3();
                        fh2 fh2Var = this.b;
                        if (fh2Var != null) {
                            fh2Var.setMirrorX(T3);
                            fh2 fh2Var2 = this.b;
                            int M = cm.M(4.0f);
                            boolean z6 = on6.a0;
                            byte b2 = this.h;
                            if (!z6 && !T3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = cm.M(f5);
                            int M3 = cm.M(4.0f);
                            if (!on6.a0 && !T3) {
                                b2 = 0;
                            }
                            fh2Var2.setPadding(i2, M2, M3 + b2, cm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = xs1Var.getHeight();
                        }
                        if (bf2Var.getCurrentMessagesGroup() != null) {
                            og7 og7Var = bf2Var.getCurrentMessagesGroup().m;
                            height2 = og7Var.d - og7Var.b;
                        } else {
                            height2 = bf2Var.getHeight();
                        }
                        float y = (bf2Var.getY() + f4) - cm.M(74.0f);
                        float M4 = cm.M(14.0f);
                        float M5 = height - cm.M(218.0f);
                        it1 it1Var = zw1Var.p2;
                        if (it1Var != null && it1Var.getVisibility() == 0) {
                            M4 += it1Var.getHeight();
                        }
                        float f6 = height2;
                        if (y > M4 - (f6 / 2.0f) && y < M5) {
                            this.r = 0.0f;
                            z3 = true;
                            z2 = false;
                        } else {
                            if (y >= (M4 - f6) - cm.M(92.0f) && y <= M5) {
                                this.s = cm.M(56.0f) + height2;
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
                        float interpolation = (i83.f.getInterpolation(this.n) * this.s) + y;
                        fh2 fh2Var3 = this.b;
                        if (fh2Var3 != null) {
                            if (z2 != fh2Var3.R) {
                                fh2Var3.setFlippedVertically(z2);
                                cm.f3(new eh2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, zw1Var.v8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(dff.a(interpolation, M4, M5));
                            this.b.setTranslationX(bf2Var.U1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = y40.d(32.0f, bf2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = y40.d(32.0f, bf2Var.getWidth() - bf2Var.getBackgroundDrawableRight(), (int) bf2Var.U1(true));
                            int i3 = 3;
                            int M6 = cm.M(40.0f) << 3;
                            if ((getWidth() - d2) - d < M6) {
                                if (T3) {
                                    d = Math.min(d, getWidth() - M6);
                                    d2 = 0;
                                } else {
                                    d2 = Math.min(d2, getWidth() - M6);
                                    d = 0;
                                }
                            }
                            if (T3) {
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
            fh2 fh2Var4 = this.b;
            if (fh2Var4 != null && fh2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.ug7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh2.setSelectedMessages(java.util.List):void");
    }
}
