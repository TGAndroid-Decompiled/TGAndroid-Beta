package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class ryb extends czb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        xyb xybVar;
        aw9 aw9Var;
        CharSequence q;
        String str;
        if (this.u0 && (xybVar = this.W) != null && ((yd2) xybVar).getMessageObject() != null && (aw9Var = ((yd2) this.W).getMessageObject().z2) != null && !aw9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = aw9Var.v(this.u, this.v);
            } catch (Exception e) {
                zf4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                bm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        xyb xybVar = this.W;
        if (xybVar != null && ((yd2) xybVar).K2() && !z) {
            yd2 yd2Var = (yd2) this.W;
            int i1 = yd2Var.getMessageObject().i1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(i1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            yd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new hy0(yd2Var, i1, (byte) 5));
            ofFloat.addListener(new qd2(yd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(i1, ofFloat);
        }
    }

    @Override
    public final void K(xyb xybVar, xyb xybVar2) {
        boolean z;
        yd2 yd2Var = (yd2) xybVar;
        yd2 yd2Var2 = (yd2) xybVar2;
        if (yd2Var2 != null && (yd2Var2.getMessageObject() == null || yd2Var2.getMessageObject().i1() == yd2Var.getMessageObject().i1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = yd2Var.getMessageObject().i1();
        try {
            int i = yd2Var.getMessageObject().k.edit_date;
        } catch (Exception unused) {
        }
        this.U = 0.0f;
        this.q0 = this.r0;
        this.s0 = this.t0;
        this.u0 = this.v0;
        int i2 = this.w;
        SparseArray sparseArray = this.p0;
        Animator animator = (Animator) sparseArray.get(i2);
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new k30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            yd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = hqa.a;
        SharedPreferences.Editor edit = pk7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(fc7 fc7Var) {
        try {
            int i = fc7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == fc7Var.i1()) {
            e(true);
        }
    }

    public final void W(fc7 fc7Var, cc7 cc7Var, Canvas canvas) {
        fc7 messageObject;
        xyb xybVar = this.W;
        if (xybVar != null && ((yd2) xybVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((yd2) this.W).getMessageObject()) != null && messageObject.C2 != null && fc7Var.i1() == this.w) {
            int i = this.u;
            int i2 = cc7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, cc7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, cc7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean Y3 = messageObject.Y3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Y3) {
                    int i5 = p0c.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = p0c.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (cc7Var.J) {
                    i4 = bm.M(10.0f);
                } else if (cc7Var.I) {
                    i4 = bm.M(0.0f);
                }
                g(canvas, cc7Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void X(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (!this.q0) {
            return;
        }
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (z) {
            int i = p0c.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = p0c.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(fc7 fc7Var, aw9 aw9Var, Canvas canvas) {
        azb azbVar;
        ryb rybVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && aw9Var != null) {
            ArrayList arrayList = aw9Var.n;
            xyb xybVar = this.W;
            if (xybVar != null && ((yd2) xybVar).getMessageObject() != null && ((yd2) this.W).getMessageObject().i1() == fc7Var.i1()) {
                boolean Y3 = fc7Var.Y3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Y3) {
                    int i = p0c.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = p0c.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((azb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) aw9Var.o.get(i3)).intValue();
                        int length = a.getText().length();
                        int j = Utilities.j(this.u - intValue, length, 0);
                        int j2 = Utilities.j(this.v - intValue, length, 0);
                        if (j != j2) {
                            boolean z2 = true;
                            if (this.u >= intValue) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (this.v > intValue + length) {
                                z2 = false;
                            }
                            canvas.save();
                            canvas.translate(azbVar.getX(), azbVar.getY());
                            rybVar = this;
                            canvas2 = canvas;
                            rybVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = rybVar;
                            canvas = canvas2;
                        }
                    }
                    rybVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = rybVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(yd2 yd2Var, int i, int i2) {
        boolean z;
        if (yd2Var == null) {
            return;
        }
        this.W = yd2Var;
        this.w = yd2Var.getMessageObject().i1();
        if (((yd2) this.W).getMessageObject().D == 36 && ((yd2) this.W).getMessageObject().z2 != null) {
            z = true;
        } else {
            z = false;
        }
        this.u0 = z;
        if (z) {
            this.q0 = false;
            this.s0 = false;
        }
        this.u = i;
        this.v = i2;
        v();
        tef tefVar = this.D;
        if (tefVar != null) {
            tefVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        bzb bzbVar = this.C;
        if (bzbVar != null) {
            bzbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(yd2 yd2Var) {
        ArrayList arrayList;
        aw9 aw9Var;
        this.X = yd2Var;
        fc7 messageObject = yd2Var.getMessageObject();
        fe2 fe2Var = yd2Var.Ab;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && yd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, yd2Var.getDescriptionlayout().getWidth() + i, yd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && yd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, yd2Var.getFactCheckLayout().getWidth() + i2, yd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (aw9Var = messageObject.z2) != null && !aw9Var.n.isEmpty()) {
            aw9 aw9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, aw9Var2.C + i3, aw9Var2.t() + i4);
        } else if (yd2Var.l2() && yd2Var.getCaptionLayout().f.size() > 0) {
            cc7 cc7Var = (cc7) o40.h(1, yd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, cc7Var.e.getWidth() + i5, (int) (cc7Var.r(yd2Var.getCaptionLayout().f, fe2Var) + this.d + cc7Var.f + cc7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            cc7 cc7Var2 = (cc7) o40.h(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, cc7Var2.e.getWidth() + i6, (int) (cc7Var2.r(messageObject.C2, fe2Var) + this.d + cc7Var2.f + cc7Var2.e.getHeight()));
        } else {
            this.X = null;
        }
    }

    public final void b0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return;
        }
        this.a = i;
        this.b = i2;
        v();
    }

    @Override
    public final void e(boolean z) {
        super.e(z);
        this.q0 = false;
        this.s0 = false;
        this.u0 = false;
    }

    @Override
    public final void h(int i, nl2 nl2Var, boolean z) {
        xyb xybVar;
        int i2;
        int M;
        cc7 cc7Var;
        int i3;
        int i4;
        int M2;
        dc7 captionLayout;
        int i5;
        int M3;
        cc7 cc7Var2;
        int i6;
        int i7;
        int M4;
        aw9 aw9Var;
        azb azbVar;
        if (z) {
            xybVar = this.X;
        } else {
            xybVar = this.W;
        }
        yd2 yd2Var = (yd2) xybVar;
        if (yd2Var == null) {
            nl2Var.d = null;
            return;
        }
        fc7 messageObject = yd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            nl2Var.d = yd2Var.getDescriptionlayout();
            nl2Var.b = 0.0f;
            nl2Var.c = 0.0f;
            nl2Var.a = 0;
        } else if (this.s0) {
            nl2Var.d = yd2Var.getFactCheckLayout();
            nl2Var.b = 0.0f;
            nl2Var.c = 0.0f;
            nl2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                aw9Var = messageObject.z2;
            } else {
                aw9Var = null;
            }
            if (aw9Var != null) {
                ArrayList arrayList = aw9Var.o;
                ArrayList arrayList2 = aw9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((azb) arrayList2.get(i8)).a().getText().length();
                            if (i >= intValue && i <= intValue + length) {
                                break;
                            }
                            i8++;
                        } else {
                            i8 = -1;
                            break;
                        }
                    }
                    if (i8 < 0) {
                        i8 = arrayList2.size() - 1;
                    }
                    nl2Var.d = ((azb) arrayList2.get(i8)).a();
                    nl2Var.b = azbVar.getY();
                    nl2Var.c = azbVar.getX();
                    nl2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            nl2Var.d = null;
        } else if (yd2Var.l2()) {
            ArrayList arrayList3 = yd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                nl2Var.d = ((cc7) arrayList3.get(0)).e;
                nl2Var.b = cc7Var2.f;
                cc7 cc7Var3 = (cc7) arrayList3.get(0);
                if (cc7Var3.J) {
                    i6 = bm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (cc7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                nl2Var.c = f;
                if (cc7Var3.I && !cc7Var3.J) {
                    if (cc7Var3.V) {
                        M4 = bm.M(14.0f);
                    } else {
                        M4 = bm.M(8.0f);
                    }
                    nl2Var.c = f + M4;
                }
                nl2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                cc7 cc7Var4 = (cc7) arrayList3.get(i9);
                int i10 = i - cc7Var4.n;
                if (i10 >= 0 && i10 <= cc7Var4.e.getText().length()) {
                    nl2Var.d = cc7Var4.e;
                    nl2Var.b = cc7Var4.q(arrayList3) + cc7Var4.f;
                    if (cc7Var4.J) {
                        i5 = bm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (cc7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    nl2Var.c = f2;
                    if (cc7Var4.I && !cc7Var4.J) {
                        if (cc7Var4.V) {
                            M3 = bm.M(14.0f);
                        } else {
                            M3 = bm.M(8.0f);
                        }
                        nl2Var.c = f2 + M3;
                    }
                    nl2Var.a = cc7Var4.n;
                    return;
                }
            }
            nl2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                nl2Var.d = null;
            } else if (arrayList4.size() == 1) {
                nl2Var.d = ((cc7) messageObject.C2.get(0)).e;
                nl2Var.b = cc7Var.f;
                cc7 cc7Var5 = (cc7) messageObject.C2.get(0);
                if (cc7Var5.J) {
                    i3 = bm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (cc7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                nl2Var.c = f3;
                if (cc7Var5.I && !cc7Var5.J) {
                    if (cc7Var5.V) {
                        M2 = bm.M(14.0f);
                    } else {
                        M2 = bm.M(8.0f);
                    }
                    nl2Var.c = f3 + M2;
                }
                nl2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    cc7 cc7Var6 = (cc7) messageObject.C2.get(i11);
                    int i12 = i - cc7Var6.n;
                    if (i12 >= 0 && i12 <= cc7Var6.e.getText().length()) {
                        nl2Var.d = cc7Var6.e;
                        nl2Var.b = cc7Var6.q(messageObject.C2) + cc7Var6.f;
                        if (cc7Var6.J) {
                            i2 = bm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (cc7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        nl2Var.c = f4;
                        if (cc7Var6.I && !cc7Var6.J) {
                            if (cc7Var6.V) {
                                M = bm.M(14.0f);
                            } else {
                                M = bm.M(8.0f);
                            }
                            nl2Var.c = f4 + M;
                        }
                        nl2Var.a = cc7Var6.n;
                        return;
                    }
                }
                nl2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.xyb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryb.j(int, int, int, int, xyb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        aw9 aw9Var;
        xyb xybVar = this.W;
        if (xybVar != null && ((yd2) xybVar).getMessageObject() != null) {
            fc7 messageObject = ((yd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((yd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((yd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    aw9Var = messageObject.z2;
                } else {
                    aw9Var = null;
                }
                if (aw9Var != null) {
                    ArrayList arrayList = aw9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((azb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((yd2) this.W).l2()) {
                layout = ((cc7) ((yd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((cc7) arrayList2.get(0)).e;
                }
                layout = null;
            }
            if (layout != null) {
                return layout.getLineBottom(0) - layout.getLineTop(0);
            }
        }
        return 0;
    }

    @Override
    public final java.lang.CharSequence r(defpackage.xyb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryb.r(xyb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        xyb xybVar = this.W;
        if (xybVar != null && ((yd2) xybVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        xyb xybVar2 = this.W;
        if (xybVar2 != null) {
            if (this.s0 || this.t0) {
                ((yd2) xybVar2).y2();
            }
        }
    }
}
