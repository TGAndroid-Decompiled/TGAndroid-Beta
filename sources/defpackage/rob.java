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
public abstract class rob extends cpb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        xob xobVar;
        pn9 pn9Var;
        CharSequence q;
        String str;
        if (this.u0 && (xobVar = this.W) != null && ((ec2) xobVar).getMessageObject() != null && (pn9Var = ((ec2) this.W).getMessageObject().y2) != null && !pn9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = pn9Var.v(this.u, this.v);
            } catch (Exception e) {
                yc4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                gl.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        xob xobVar = this.W;
        if (xobVar != null && ((ec2) xobVar).B2() && !z) {
            ec2 ec2Var = (ec2) this.W;
            int e1 = ec2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            ec2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new dx0(ec2Var, e1, (byte) 5));
            ofFloat.addListener(new xb2(ec2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(xob xobVar, xob xobVar2) {
        boolean z;
        ec2 ec2Var = (ec2) xobVar;
        ec2 ec2Var2 = (ec2) xobVar2;
        if (ec2Var2 != null && (ec2Var2.getMessageObject() == null || ec2Var2.getMessageObject().e1() == ec2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = ec2Var.getMessageObject().e1();
        try {
            int i = ec2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new d20((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            ec2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = kha.a;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(y57 y57Var) {
        try {
            int i = y57Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == y57Var.e1()) {
            e(true);
        }
    }

    public final void W(y57 y57Var, v57 v57Var, Canvas canvas) {
        y57 messageObject;
        xob xobVar = this.W;
        if (xobVar != null && ((ec2) xobVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((ec2) this.W).getMessageObject()) != null && messageObject.B2 != null && y57Var.e1() == this.w) {
            int i = this.u;
            int i2 = v57Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, v57Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, v57Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = pqb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = pqb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (v57Var.J) {
                    i4 = gl.M(10.0f);
                } else if (v57Var.I) {
                    i4 = gl.M(0.0f);
                }
                g(canvas, v57Var.e, j, j2, true, true, i4);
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
            int i = pqb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = pqb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(y57 y57Var, pn9 pn9Var, Canvas canvas) {
        apb apbVar;
        rob robVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && pn9Var != null) {
            ArrayList arrayList = pn9Var.n;
            xob xobVar = this.W;
            if (xobVar != null && ((ec2) xobVar).getMessageObject() != null && ((ec2) this.W).getMessageObject().e1() == y57Var.e1()) {
                boolean O3 = y57Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = pqb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = pqb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((apb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) pn9Var.o.get(i3)).intValue();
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
                            canvas.translate(apbVar.getX(), apbVar.getY());
                            robVar = this;
                            canvas2 = canvas;
                            robVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = robVar;
                            canvas = canvas2;
                        }
                    }
                    robVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = robVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(ec2 ec2Var, int i, int i2) {
        boolean z;
        if (ec2Var == null) {
            return;
        }
        this.W = ec2Var;
        this.w = ec2Var.getMessageObject().e1();
        if (((ec2) this.W).getMessageObject().D == 36 && ((ec2) this.W).getMessageObject().y2 != null) {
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
        z2f z2fVar = this.D;
        if (z2fVar != null) {
            z2fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        bpb bpbVar = this.C;
        if (bpbVar != null) {
            bpbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(ec2 ec2Var) {
        ArrayList arrayList;
        pn9 pn9Var;
        this.X = ec2Var;
        y57 messageObject = ec2Var.getMessageObject();
        lc2 lc2Var = ec2Var.vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && ec2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, ec2Var.getDescriptionlayout().getWidth() + i, ec2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && ec2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, ec2Var.getFactCheckLayout().getWidth() + i2, ec2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (pn9Var = messageObject.y2) != null && !pn9Var.n.isEmpty()) {
            pn9 pn9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, pn9Var2.C + i3, pn9Var2.t() + i4);
        } else if (ec2Var.f2() && ec2Var.getCaptionLayout().e.size() > 0) {
            v57 v57Var = (v57) b00.g(1, ec2Var.getCaptionLayout().e);
            int i5 = this.c;
            rect.set(i5, this.d, v57Var.e.getWidth() + i5, (int) (v57Var.p(ec2Var.getCaptionLayout().e, lc2Var) + this.d + v57Var.f + v57Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            v57 v57Var2 = (v57) b00.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, v57Var2.e.getWidth() + i6, (int) (v57Var2.p(messageObject.B2, lc2Var) + this.d + v57Var2.f + v57Var2.e.getHeight()));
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
    public final void h(int i, lj2 lj2Var, boolean z) {
        xob xobVar;
        int i2;
        int M;
        v57 v57Var;
        int i3;
        int i4;
        int M2;
        int i5;
        int M3;
        v57 v57Var2;
        int i6;
        int i7;
        int M4;
        pn9 pn9Var;
        apb apbVar;
        if (z) {
            xobVar = this.X;
        } else {
            xobVar = this.W;
        }
        ec2 ec2Var = (ec2) xobVar;
        if (ec2Var == null) {
            lj2Var.d = null;
            return;
        }
        y57 messageObject = ec2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            lj2Var.d = ec2Var.getDescriptionlayout();
            lj2Var.b = 0.0f;
            lj2Var.c = 0.0f;
            lj2Var.a = 0;
        } else if (this.s0) {
            lj2Var.d = ec2Var.getFactCheckLayout();
            lj2Var.b = 0.0f;
            lj2Var.c = 0.0f;
            lj2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                pn9Var = messageObject.y2;
            } else {
                pn9Var = null;
            }
            if (pn9Var != null) {
                ArrayList arrayList = pn9Var.o;
                ArrayList arrayList2 = pn9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((apb) arrayList2.get(i8)).a().getText().length();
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
                    lj2Var.d = ((apb) arrayList2.get(i8)).a();
                    lj2Var.b = apbVar.getY();
                    lj2Var.c = apbVar.getX();
                    lj2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            lj2Var.d = null;
        } else if (ec2Var.f2()) {
            w57 captionLayout = ec2Var.getCaptionLayout();
            ArrayList arrayList3 = captionLayout.e;
            float f = captionLayout.d;
            if (arrayList3.size() == 1) {
                lj2Var.d = ((v57) arrayList3.get(0)).e;
                lj2Var.b = v57Var2.f;
                v57 v57Var3 = (v57) arrayList3.get(0);
                if (v57Var3.J) {
                    i6 = gl.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (v57Var3.l()) {
                    i7 = ((int) Math.ceil(f)) - i6;
                } else {
                    i7 = 0;
                }
                float f2 = -i7;
                lj2Var.c = f2;
                if (v57Var3.I && !v57Var3.J) {
                    if (v57Var3.V) {
                        M4 = gl.M(14.0f);
                    } else {
                        M4 = gl.M(8.0f);
                    }
                    lj2Var.c = f2 + M4;
                }
                lj2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                v57 v57Var4 = (v57) arrayList3.get(i9);
                int i10 = i - v57Var4.n;
                if (i10 >= 0 && i10 <= v57Var4.e.getText().length()) {
                    lj2Var.d = v57Var4.e;
                    lj2Var.b = v57Var4.o(arrayList3) + v57Var4.f;
                    if (v57Var4.J) {
                        i5 = gl.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (v57Var4.l()) {
                        i8 = ((int) Math.ceil(f)) - i5;
                    }
                    float f3 = -i8;
                    lj2Var.c = f3;
                    if (v57Var4.I && !v57Var4.J) {
                        if (v57Var4.V) {
                            M3 = gl.M(14.0f);
                        } else {
                            M3 = gl.M(8.0f);
                        }
                        lj2Var.c = f3 + M3;
                    }
                    lj2Var.a = v57Var4.n;
                    return;
                }
            }
            lj2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                lj2Var.d = null;
            } else if (arrayList4.size() == 1) {
                lj2Var.d = ((v57) messageObject.B2.get(0)).e;
                lj2Var.b = v57Var.f;
                v57 v57Var5 = (v57) messageObject.B2.get(0);
                if (v57Var5.J) {
                    i3 = gl.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (v57Var5.l()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f4 = -i4;
                lj2Var.c = f4;
                if (v57Var5.I && !v57Var5.J) {
                    if (v57Var5.V) {
                        M2 = gl.M(14.0f);
                    } else {
                        M2 = gl.M(8.0f);
                    }
                    lj2Var.c = f4 + M2;
                }
                lj2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    v57 v57Var6 = (v57) messageObject.B2.get(i11);
                    int i12 = i - v57Var6.n;
                    if (i12 >= 0 && i12 <= v57Var6.e.getText().length()) {
                        lj2Var.d = v57Var6.e;
                        lj2Var.b = v57Var6.o(messageObject.B2) + v57Var6.f;
                        if (v57Var6.J) {
                            i2 = gl.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (v57Var6.l()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f5 = -i8;
                        lj2Var.c = f5;
                        if (v57Var6.I && !v57Var6.J) {
                            if (v57Var6.V) {
                                M = gl.M(14.0f);
                            } else {
                                M = gl.M(8.0f);
                            }
                            lj2Var.c = f5 + M;
                        }
                        lj2Var.a = v57Var6.n;
                        return;
                    }
                }
                lj2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.xob r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rob.j(int, int, int, int, xob, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        pn9 pn9Var;
        xob xobVar = this.W;
        if (xobVar != null && ((ec2) xobVar).getMessageObject() != null) {
            y57 messageObject = ((ec2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((ec2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((ec2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    pn9Var = messageObject.y2;
                } else {
                    pn9Var = null;
                }
                if (pn9Var != null) {
                    ArrayList arrayList = pn9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((apb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((ec2) this.W).f2()) {
                layout = ((v57) ((ec2) this.W).getCaptionLayout().e.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((v57) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.xob r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rob.r(xob, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        xob xobVar = this.W;
        if (xobVar != null && ((ec2) xobVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        xob xobVar2 = this.W;
        if (xobVar2 != null) {
            if (this.s0 || this.t0) {
                ((ec2) xobVar2).r2();
            }
        }
    }
}
