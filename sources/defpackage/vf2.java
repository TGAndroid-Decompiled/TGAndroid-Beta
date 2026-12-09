package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class vf2 extends FrameLayout {
    public final int[] E;
    public final kw1 a;
    public uf2 b;
    public List c;
    public boolean d;
    public pa7 e;
    public final byte f;
    public final byte h;
    public float n;
    public float r;
    public float s;
    public long w;
    public boolean x;
    public boolean y;

    public vf2(kw1 kw1Var, Context context) {
        super(context);
        this.c = Collections.EMPTY_LIST;
        this.f = (byte) 22;
        this.h = (byte) 24;
        this.E = new int[2];
        setVisibility(8);
        this.a = kw1Var;
        setClipToPadding(false);
        setClipChildren(false);
        kw1Var.A0.j(new y(this, (byte) 26));
    }

    public final void a(boolean z) {
        if (z) {
            setVisibility(0);
            post(new tf2(this, (byte) 1));
            return;
        }
        this.y = false;
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(150L);
        duration.addUpdateListener(new eq1(this, (byte) 13));
        duration.addListener(new l91(this, (byte) 25));
        duration.start();
    }

    public final pa7 b() {
        ka7 T6;
        TLRPC.TL_messageReactions tL_messageReactions;
        ArrayList<TLRPC.ReactionCount> arrayList;
        if (this.d && !this.c.isEmpty()) {
            int i = 0;
            pa7 pa7Var = (pa7) this.c.get(0);
            if (pa7Var.d1() != 0 && (T6 = this.a.T6(pa7Var.d1())) != null) {
                ArrayList arrayList2 = T6.d;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    pa7 pa7Var2 = (pa7) obj;
                    TLRPC.Message message = pa7Var2.k;
                    if (message != null && (tL_messageReactions = message.reactions) != null && (arrayList = tL_messageReactions.results) != null && !arrayList.isEmpty()) {
                        return pa7Var2;
                    }
                }
            }
            return pa7Var;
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
                bm.f3(new tf2(this, (byte) 0));
            }
            kw1 kw1Var = this.a;
            hs1 hs1Var = kw1Var.A0;
            int[] iArr = this.E;
            hs1Var.getLocationInWindow(iArr);
            boolean z5 = true;
            getLocationInWindow(iArr);
            float f4 = (iArr[1] - iArr[1]) - kw1Var.ma;
            for (int i = 0; i < hs1Var.getChildCount(); i++) {
                View childAt = hs1Var.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (messageObject.f1() == this.e.f1()) {
                        boolean P3 = messageObject.P3();
                        uf2 uf2Var = this.b;
                        if (uf2Var != null) {
                            uf2Var.setMirrorX(P3);
                            uf2 uf2Var2 = this.b;
                            int M = bm.M(4.0f);
                            boolean z6 = kh6.a0;
                            byte b2 = this.h;
                            if (!z6 && !P3) {
                                b = b2;
                            } else {
                                b = 0;
                            }
                            int i2 = M + b;
                            float f5 = this.f;
                            int M2 = bm.M(f5);
                            int M3 = bm.M(4.0f);
                            if (!kh6.a0 && !P3) {
                                b2 = 0;
                            }
                            uf2Var2.setPadding(i2, M2, M3 + b2, bm.M(f5));
                        }
                        if (getHeight() != 0) {
                            height = getHeight();
                        } else {
                            height = hs1Var.getHeight();
                        }
                        if (vd2Var.getCurrentMessagesGroup() != null) {
                            ja7 ja7Var = vd2Var.getCurrentMessagesGroup().m;
                            height2 = ja7Var.d - ja7Var.b;
                        } else {
                            height2 = vd2Var.getHeight();
                        }
                        float y = (vd2Var.getY() + f4) - bm.M(74.0f);
                        float M4 = bm.M(14.0f);
                        float M5 = height - bm.M(218.0f);
                        ss1 ss1Var = kw1Var.m2;
                        if (ss1Var != null && ss1Var.getVisibility() == 0) {
                            M4 += ss1Var.getHeight();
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
                        float interpolation = (t63.f.getInterpolation(this.n) * this.s) + y;
                        uf2 uf2Var3 = this.b;
                        if (uf2Var3 != null) {
                            if (z2 != uf2Var3.O) {
                                uf2Var3.setFlippedVertically(z2);
                                bm.f3(new tf2(this, (byte) 0));
                            }
                            if (z3 != this.b.isEnabled()) {
                                this.b.setEnabled(z3);
                                this.b.invalidate();
                                if (z3) {
                                    this.b.setVisibility(0);
                                    if (!this.y) {
                                        this.y = true;
                                        this.b.m(this.e, kw1Var.s8, true);
                                    }
                                }
                            }
                            this.b.setTranslationY(r2f.a(interpolation, M4, M5));
                            this.b.setTranslationX(vd2Var.T1(true));
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
                            int d = k10.d(32.0f, vd2Var.getBackgroundDrawableLeft(), 0);
                            int d2 = k10.d(32.0f, vd2Var.getWidth() - vd2Var.getBackgroundDrawableRight(), (int) vd2Var.T1(true));
                            int i3 = 3;
                            int M6 = bm.M(40.0f) << 3;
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
            uf2 uf2Var4 = this.b;
            if (uf2Var4 != null && uf2Var4.isEnabled()) {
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

    public void setSelectedMessages(java.util.List<defpackage.pa7> r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf2.setSelectedMessages(java.util.List):void");
    }
}
