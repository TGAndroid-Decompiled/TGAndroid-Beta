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
public abstract class utb extends fub {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        aub aubVar;
        gs9 gs9Var;
        CharSequence q;
        String str;
        if (this.u0 && (aubVar = this.W) != null && ((qd2) aubVar).getMessageObject() != null && (gs9Var = ((qd2) this.W).getMessageObject().y2) != null && !gs9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = gs9Var.v(this.u, this.v);
            } catch (Exception e) {
                if4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                ul.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        aub aubVar = this.W;
        if (aubVar != null && ((qd2) aubVar).z2() && !z) {
            qd2 qd2Var = (qd2) this.W;
            int f1 = qd2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            qd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new gy0(qd2Var, f1, (byte) 5));
            ofFloat.addListener(new jd2(qd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(aub aubVar, aub aubVar2) {
        boolean z;
        qd2 qd2Var = (qd2) aubVar;
        qd2 qd2Var2 = (qd2) aubVar2;
        if (qd2Var2 != null && (qd2Var2.getMessageObject() == null || qd2Var2.getMessageObject().f1() == qd2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = qd2Var.getMessageObject().f1();
        try {
            int i = qd2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new g30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            qd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = fma.a;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(k97 k97Var) {
        try {
            int i = k97Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == k97Var.f1()) {
            e(true);
        }
    }

    public final void W(k97 k97Var, h97 h97Var, Canvas canvas) {
        k97 messageObject;
        aub aubVar = this.W;
        if (aubVar != null && ((qd2) aubVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((qd2) this.W).getMessageObject()) != null && messageObject.B2 != null && k97Var.f1() == this.w) {
            int i = this.u;
            int i2 = h97Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, h97Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, h97Var.e.getText().length(), 0);
            if (j != j2) {
                boolean P3 = messageObject.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i5 = svb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = svb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (h97Var.J) {
                    i4 = ul.M(10.0f);
                } else if (h97Var.I) {
                    i4 = ul.M(0.0f);
                }
                g(canvas, h97Var.e, j, j2, true, true, i4);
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
            int i = svb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = svb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(k97 k97Var, gs9 gs9Var, Canvas canvas) {
        dub dubVar;
        utb utbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && gs9Var != null) {
            ArrayList arrayList = gs9Var.n;
            aub aubVar = this.W;
            if (aubVar != null && ((qd2) aubVar).getMessageObject() != null && ((qd2) this.W).getMessageObject().f1() == k97Var.f1()) {
                boolean P3 = k97Var.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i = svb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = svb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((dub) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) gs9Var.o.get(i3)).intValue();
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
                            canvas.translate(dubVar.getX(), dubVar.getY());
                            utbVar = this;
                            canvas2 = canvas;
                            utbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = utbVar;
                            canvas = canvas2;
                        }
                    }
                    utbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = utbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(qd2 qd2Var, int i, int i2) {
        boolean z;
        if (qd2Var == null) {
            return;
        }
        this.W = qd2Var;
        this.w = qd2Var.getMessageObject().f1();
        if (((qd2) this.W).getMessageObject().D == 36 && ((qd2) this.W).getMessageObject().y2 != null) {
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
        t8f t8fVar = this.D;
        if (t8fVar != null) {
            t8fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        eub eubVar = this.C;
        if (eubVar != null) {
            eubVar.setVisibility(0);
        }
        S();
    }

    public final void a0(qd2 qd2Var) {
        ArrayList arrayList;
        gs9 gs9Var;
        this.X = qd2Var;
        k97 messageObject = qd2Var.getMessageObject();
        xd2 xd2Var = qd2Var.xb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && qd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, qd2Var.getDescriptionlayout().getWidth() + i, qd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && qd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, qd2Var.getFactCheckLayout().getWidth() + i2, qd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (gs9Var = messageObject.y2) != null && !gs9Var.n.isEmpty()) {
            gs9 gs9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, gs9Var2.C + i3, gs9Var2.t() + i4);
        } else if (qd2Var.e2() && qd2Var.getCaptionLayout().f.size() > 0) {
            h97 h97Var = (h97) f10.g(1, qd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, h97Var.e.getWidth() + i5, (int) (h97Var.r(qd2Var.getCaptionLayout().f, xd2Var) + this.d + h97Var.f + h97Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            h97 h97Var2 = (h97) f10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, h97Var2.e.getWidth() + i6, (int) (h97Var2.r(messageObject.B2, xd2Var) + this.d + h97Var2.f + h97Var2.e.getHeight()));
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
    public final void h(int i, xk2 xk2Var, boolean z) {
        aub aubVar;
        int i2;
        int M;
        h97 h97Var;
        int i3;
        int i4;
        int M2;
        i97 captionLayout;
        int i5;
        int M3;
        h97 h97Var2;
        int i6;
        int i7;
        int M4;
        gs9 gs9Var;
        dub dubVar;
        if (z) {
            aubVar = this.X;
        } else {
            aubVar = this.W;
        }
        qd2 qd2Var = (qd2) aubVar;
        if (qd2Var == null) {
            xk2Var.d = null;
            return;
        }
        k97 messageObject = qd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            xk2Var.d = qd2Var.getDescriptionlayout();
            xk2Var.b = 0.0f;
            xk2Var.c = 0.0f;
            xk2Var.a = 0;
        } else if (this.s0) {
            xk2Var.d = qd2Var.getFactCheckLayout();
            xk2Var.b = 0.0f;
            xk2Var.c = 0.0f;
            xk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                gs9Var = messageObject.y2;
            } else {
                gs9Var = null;
            }
            if (gs9Var != null) {
                ArrayList arrayList = gs9Var.o;
                ArrayList arrayList2 = gs9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((dub) arrayList2.get(i8)).a().getText().length();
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
                    xk2Var.d = ((dub) arrayList2.get(i8)).a();
                    xk2Var.b = dubVar.getY();
                    xk2Var.c = dubVar.getX();
                    xk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            xk2Var.d = null;
        } else if (qd2Var.e2()) {
            ArrayList arrayList3 = qd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                xk2Var.d = ((h97) arrayList3.get(0)).e;
                xk2Var.b = h97Var2.f;
                h97 h97Var3 = (h97) arrayList3.get(0);
                if (h97Var3.J) {
                    i6 = ul.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (h97Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                xk2Var.c = f;
                if (h97Var3.I && !h97Var3.J) {
                    if (h97Var3.V) {
                        M4 = ul.M(14.0f);
                    } else {
                        M4 = ul.M(8.0f);
                    }
                    xk2Var.c = f + M4;
                }
                xk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                h97 h97Var4 = (h97) arrayList3.get(i9);
                int i10 = i - h97Var4.n;
                if (i10 >= 0 && i10 <= h97Var4.e.getText().length()) {
                    xk2Var.d = h97Var4.e;
                    xk2Var.b = h97Var4.q(arrayList3) + h97Var4.f;
                    if (h97Var4.J) {
                        i5 = ul.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (h97Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    xk2Var.c = f2;
                    if (h97Var4.I && !h97Var4.J) {
                        if (h97Var4.V) {
                            M3 = ul.M(14.0f);
                        } else {
                            M3 = ul.M(8.0f);
                        }
                        xk2Var.c = f2 + M3;
                    }
                    xk2Var.a = h97Var4.n;
                    return;
                }
            }
            xk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                xk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                xk2Var.d = ((h97) messageObject.B2.get(0)).e;
                xk2Var.b = h97Var.f;
                h97 h97Var5 = (h97) messageObject.B2.get(0);
                if (h97Var5.J) {
                    i3 = ul.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (h97Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                xk2Var.c = f3;
                if (h97Var5.I && !h97Var5.J) {
                    if (h97Var5.V) {
                        M2 = ul.M(14.0f);
                    } else {
                        M2 = ul.M(8.0f);
                    }
                    xk2Var.c = f3 + M2;
                }
                xk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    h97 h97Var6 = (h97) messageObject.B2.get(i11);
                    int i12 = i - h97Var6.n;
                    if (i12 >= 0 && i12 <= h97Var6.e.getText().length()) {
                        xk2Var.d = h97Var6.e;
                        xk2Var.b = h97Var6.q(messageObject.B2) + h97Var6.f;
                        if (h97Var6.J) {
                            i2 = ul.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (h97Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        xk2Var.c = f4;
                        if (h97Var6.I && !h97Var6.J) {
                            if (h97Var6.V) {
                                M = ul.M(14.0f);
                            } else {
                                M = ul.M(8.0f);
                            }
                            xk2Var.c = f4 + M;
                        }
                        xk2Var.a = h97Var6.n;
                        return;
                    }
                }
                xk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.aub r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utb.j(int, int, int, int, aub, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        gs9 gs9Var;
        aub aubVar = this.W;
        if (aubVar != null && ((qd2) aubVar).getMessageObject() != null) {
            k97 messageObject = ((qd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((qd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((qd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    gs9Var = messageObject.y2;
                } else {
                    gs9Var = null;
                }
                if (gs9Var != null) {
                    ArrayList arrayList = gs9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((dub) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((qd2) this.W).e2()) {
                layout = ((h97) ((qd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((h97) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.aub r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utb.r(aub, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        aub aubVar = this.W;
        if (aubVar != null && ((qd2) aubVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        aub aubVar2 = this.W;
        if (aubVar2 != null) {
            if (this.s0 || this.t0) {
                ((qd2) aubVar2).q2();
            }
        }
    }
}
