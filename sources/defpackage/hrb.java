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
public abstract class hrb extends srb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        nrb nrbVar;
        bq9 bq9Var;
        CharSequence q;
        String str;
        if (this.u0 && (nrbVar = this.W) != null && ((yc2) nrbVar).getMessageObject() != null && (bq9Var = ((yc2) this.W).getMessageObject().y2) != null && !bq9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = bq9Var.v(this.u, this.v);
            } catch (Exception e) {
                zd4.g(e, true);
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
        nrb nrbVar = this.W;
        if (nrbVar != null && ((yc2) nrbVar).B2() && !z) {
            yc2 yc2Var = (yc2) this.W;
            int e1 = yc2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            yc2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ox0(yc2Var, e1, (byte) 5));
            ofFloat.addListener(new rc2(yc2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(nrb nrbVar, nrb nrbVar2) {
        boolean z;
        yc2 yc2Var = (yc2) nrbVar;
        yc2 yc2Var2 = (yc2) nrbVar2;
        if (yc2Var2 != null && (yc2Var2.getMessageObject() == null || yc2Var2.getMessageObject().e1() == yc2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = yc2Var.getMessageObject().e1();
        try {
            int i = yc2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new n20((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            yc2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = wja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(z77 z77Var) {
        try {
            int i = z77Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == z77Var.e1()) {
            e(true);
        }
    }

    public final void W(z77 z77Var, w77 w77Var, Canvas canvas) {
        z77 messageObject;
        nrb nrbVar = this.W;
        if (nrbVar != null && ((yc2) nrbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((yc2) this.W).getMessageObject()) != null && messageObject.B2 != null && z77Var.e1() == this.w) {
            int i = this.u;
            int i2 = w77Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, w77Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, w77Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = etb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = etb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (w77Var.J) {
                    i4 = gl.M(10.0f);
                } else if (w77Var.I) {
                    i4 = gl.M(0.0f);
                }
                g(canvas, w77Var.e, j, j2, true, true, i4);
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
            int i = etb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = etb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(z77 z77Var, bq9 bq9Var, Canvas canvas) {
        qrb qrbVar;
        hrb hrbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && bq9Var != null) {
            ArrayList arrayList = bq9Var.n;
            nrb nrbVar = this.W;
            if (nrbVar != null && ((yc2) nrbVar).getMessageObject() != null && ((yc2) this.W).getMessageObject().e1() == z77Var.e1()) {
                boolean O3 = z77Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = etb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = etb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((qrb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) bq9Var.o.get(i3)).intValue();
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
                            canvas.translate(qrbVar.getX(), qrbVar.getY());
                            hrbVar = this;
                            canvas2 = canvas;
                            hrbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = hrbVar;
                            canvas = canvas2;
                        }
                    }
                    hrbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = hrbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(yc2 yc2Var, int i, int i2) {
        boolean z;
        if (yc2Var == null) {
            return;
        }
        this.W = yc2Var;
        this.w = yc2Var.getMessageObject().e1();
        if (((yc2) this.W).getMessageObject().D == 36 && ((yc2) this.W).getMessageObject().y2 != null) {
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
        w5f w5fVar = this.D;
        if (w5fVar != null) {
            w5fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        rrb rrbVar = this.C;
        if (rrbVar != null) {
            rrbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(yc2 yc2Var) {
        ArrayList arrayList;
        bq9 bq9Var;
        this.X = yc2Var;
        z77 messageObject = yc2Var.getMessageObject();
        fd2 fd2Var = yc2Var.vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && yc2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, yc2Var.getDescriptionlayout().getWidth() + i, yc2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && yc2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, yc2Var.getFactCheckLayout().getWidth() + i2, yc2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (bq9Var = messageObject.y2) != null && !bq9Var.n.isEmpty()) {
            bq9 bq9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, bq9Var2.C + i3, bq9Var2.t() + i4);
        } else if (yc2Var.f2() && yc2Var.getCaptionLayout().e.size() > 0) {
            w77 w77Var = (w77) m00.g(1, yc2Var.getCaptionLayout().e);
            int i5 = this.c;
            rect.set(i5, this.d, w77Var.e.getWidth() + i5, (int) (w77Var.r(yc2Var.getCaptionLayout().e, fd2Var) + this.d + w77Var.f + w77Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            w77 w77Var2 = (w77) m00.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, w77Var2.e.getWidth() + i6, (int) (w77Var2.r(messageObject.B2, fd2Var) + this.d + w77Var2.f + w77Var2.e.getHeight()));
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
    public final void h(int i, fk2 fk2Var, boolean z) {
        nrb nrbVar;
        int i2;
        int M;
        w77 w77Var;
        int i3;
        int i4;
        int M2;
        int i5;
        int M3;
        w77 w77Var2;
        int i6;
        int i7;
        int M4;
        bq9 bq9Var;
        qrb qrbVar;
        if (z) {
            nrbVar = this.X;
        } else {
            nrbVar = this.W;
        }
        yc2 yc2Var = (yc2) nrbVar;
        if (yc2Var == null) {
            fk2Var.d = null;
            return;
        }
        z77 messageObject = yc2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            fk2Var.d = yc2Var.getDescriptionlayout();
            fk2Var.b = 0.0f;
            fk2Var.c = 0.0f;
            fk2Var.a = 0;
        } else if (this.s0) {
            fk2Var.d = yc2Var.getFactCheckLayout();
            fk2Var.b = 0.0f;
            fk2Var.c = 0.0f;
            fk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                bq9Var = messageObject.y2;
            } else {
                bq9Var = null;
            }
            if (bq9Var != null) {
                ArrayList arrayList = bq9Var.o;
                ArrayList arrayList2 = bq9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((qrb) arrayList2.get(i8)).a().getText().length();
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
                    fk2Var.d = ((qrb) arrayList2.get(i8)).a();
                    fk2Var.b = qrbVar.getY();
                    fk2Var.c = qrbVar.getX();
                    fk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            fk2Var.d = null;
        } else if (yc2Var.f2()) {
            x77 captionLayout = yc2Var.getCaptionLayout();
            ArrayList arrayList3 = captionLayout.e;
            float f = captionLayout.d;
            if (arrayList3.size() == 1) {
                fk2Var.d = ((w77) arrayList3.get(0)).e;
                fk2Var.b = w77Var2.f;
                w77 w77Var3 = (w77) arrayList3.get(0);
                if (w77Var3.J) {
                    i6 = gl.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (w77Var3.n()) {
                    i7 = ((int) Math.ceil(f)) - i6;
                } else {
                    i7 = 0;
                }
                float f2 = -i7;
                fk2Var.c = f2;
                if (w77Var3.I && !w77Var3.J) {
                    if (w77Var3.V) {
                        M4 = gl.M(14.0f);
                    } else {
                        M4 = gl.M(8.0f);
                    }
                    fk2Var.c = f2 + M4;
                }
                fk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                w77 w77Var4 = (w77) arrayList3.get(i9);
                int i10 = i - w77Var4.n;
                if (i10 >= 0 && i10 <= w77Var4.e.getText().length()) {
                    fk2Var.d = w77Var4.e;
                    fk2Var.b = w77Var4.q(arrayList3) + w77Var4.f;
                    if (w77Var4.J) {
                        i5 = gl.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (w77Var4.n()) {
                        i8 = ((int) Math.ceil(f)) - i5;
                    }
                    float f3 = -i8;
                    fk2Var.c = f3;
                    if (w77Var4.I && !w77Var4.J) {
                        if (w77Var4.V) {
                            M3 = gl.M(14.0f);
                        } else {
                            M3 = gl.M(8.0f);
                        }
                        fk2Var.c = f3 + M3;
                    }
                    fk2Var.a = w77Var4.n;
                    return;
                }
            }
            fk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                fk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                fk2Var.d = ((w77) messageObject.B2.get(0)).e;
                fk2Var.b = w77Var.f;
                w77 w77Var5 = (w77) messageObject.B2.get(0);
                if (w77Var5.J) {
                    i3 = gl.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (w77Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f4 = -i4;
                fk2Var.c = f4;
                if (w77Var5.I && !w77Var5.J) {
                    if (w77Var5.V) {
                        M2 = gl.M(14.0f);
                    } else {
                        M2 = gl.M(8.0f);
                    }
                    fk2Var.c = f4 + M2;
                }
                fk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    w77 w77Var6 = (w77) messageObject.B2.get(i11);
                    int i12 = i - w77Var6.n;
                    if (i12 >= 0 && i12 <= w77Var6.e.getText().length()) {
                        fk2Var.d = w77Var6.e;
                        fk2Var.b = w77Var6.q(messageObject.B2) + w77Var6.f;
                        if (w77Var6.J) {
                            i2 = gl.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (w77Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f5 = -i8;
                        fk2Var.c = f5;
                        if (w77Var6.I && !w77Var6.J) {
                            if (w77Var6.V) {
                                M = gl.M(14.0f);
                            } else {
                                M = gl.M(8.0f);
                            }
                            fk2Var.c = f5 + M;
                        }
                        fk2Var.a = w77Var6.n;
                        return;
                    }
                }
                fk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.nrb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hrb.j(int, int, int, int, nrb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        bq9 bq9Var;
        nrb nrbVar = this.W;
        if (nrbVar != null && ((yc2) nrbVar).getMessageObject() != null) {
            z77 messageObject = ((yc2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((yc2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((yc2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    bq9Var = messageObject.y2;
                } else {
                    bq9Var = null;
                }
                if (bq9Var != null) {
                    ArrayList arrayList = bq9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((qrb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((yc2) this.W).f2()) {
                layout = ((w77) ((yc2) this.W).getCaptionLayout().e.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((w77) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.nrb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hrb.r(nrb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        nrb nrbVar = this.W;
        if (nrbVar != null && ((yc2) nrbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        nrb nrbVar2 = this.W;
        if (nrbVar2 != null) {
            if (this.s0 || this.t0) {
                ((yc2) nrbVar2).r2();
            }
        }
    }
}
