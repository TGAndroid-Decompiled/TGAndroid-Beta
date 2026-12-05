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
public abstract class ntb extends ytb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        ttb ttbVar;
        vr9 vr9Var;
        CharSequence q;
        String str;
        if (this.u0 && (ttbVar = this.W) != null && ((ld2) ttbVar).getMessageObject() != null && (vr9Var = ((ld2) this.W).getMessageObject().y2) != null && !vr9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = vr9Var.v(this.u, this.v);
            } catch (Exception e) {
                ef4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                pl.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        ttb ttbVar = this.W;
        if (ttbVar != null && ((ld2) ttbVar).B2() && !z) {
            ld2 ld2Var = (ld2) this.W;
            int f1 = ld2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            ld2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new by0(ld2Var, f1, (byte) 5));
            ofFloat.addListener(new ed2(ld2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(ttb ttbVar, ttb ttbVar2) {
        boolean z;
        ld2 ld2Var = (ld2) ttbVar;
        ld2 ld2Var2 = (ld2) ttbVar2;
        if (ld2Var2 != null && (ld2Var2.getMessageObject() == null || ld2Var2.getMessageObject().f1() == ld2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = ld2Var.getMessageObject().f1();
        try {
            int i = ld2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new b30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            ld2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = tla.a;
        SharedPreferences.Editor edit = kh7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(e97 e97Var) {
        try {
            int i = e97Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == e97Var.f1()) {
            e(true);
        }
    }

    public final void W(e97 e97Var, b97 b97Var, Canvas canvas) {
        e97 messageObject;
        ttb ttbVar = this.W;
        if (ttbVar != null && ((ld2) ttbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((ld2) this.W).getMessageObject()) != null && messageObject.B2 != null && e97Var.f1() == this.w) {
            int i = this.u;
            int i2 = b97Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, b97Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, b97Var.e.getText().length(), 0);
            if (j != j2) {
                boolean P3 = messageObject.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i5 = lvb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = lvb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (b97Var.J) {
                    i4 = pl.M(10.0f);
                } else if (b97Var.I) {
                    i4 = pl.M(0.0f);
                }
                g(canvas, b97Var.e, j, j2, true, true, i4);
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
            int i = lvb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = lvb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(e97 e97Var, vr9 vr9Var, Canvas canvas) {
        wtb wtbVar;
        ntb ntbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && vr9Var != null) {
            ArrayList arrayList = vr9Var.n;
            ttb ttbVar = this.W;
            if (ttbVar != null && ((ld2) ttbVar).getMessageObject() != null && ((ld2) this.W).getMessageObject().f1() == e97Var.f1()) {
                boolean P3 = e97Var.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i = lvb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = lvb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((wtb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) vr9Var.o.get(i3)).intValue();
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
                            canvas.translate(wtbVar.getX(), wtbVar.getY());
                            ntbVar = this;
                            canvas2 = canvas;
                            ntbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = ntbVar;
                            canvas = canvas2;
                        }
                    }
                    ntbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = ntbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(ld2 ld2Var, int i, int i2) {
        boolean z;
        if (ld2Var == null) {
            return;
        }
        this.W = ld2Var;
        this.w = ld2Var.getMessageObject().f1();
        if (((ld2) this.W).getMessageObject().D == 36 && ((ld2) this.W).getMessageObject().y2 != null) {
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
        o8f o8fVar = this.D;
        if (o8fVar != null) {
            o8fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        xtb xtbVar = this.C;
        if (xtbVar != null) {
            xtbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(ld2 ld2Var) {
        ArrayList arrayList;
        vr9 vr9Var;
        this.X = ld2Var;
        e97 messageObject = ld2Var.getMessageObject();
        sd2 sd2Var = ld2Var.yb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && ld2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, ld2Var.getDescriptionlayout().getWidth() + i, ld2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && ld2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, ld2Var.getFactCheckLayout().getWidth() + i2, ld2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (vr9Var = messageObject.y2) != null && !vr9Var.n.isEmpty()) {
            vr9 vr9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, vr9Var2.C + i3, vr9Var2.t() + i4);
        } else if (ld2Var.f2() && ld2Var.getCaptionLayout().f.size() > 0) {
            b97 b97Var = (b97) a10.g(1, ld2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, b97Var.e.getWidth() + i5, (int) (b97Var.r(ld2Var.getCaptionLayout().f, sd2Var) + this.d + b97Var.f + b97Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            b97 b97Var2 = (b97) a10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, b97Var2.e.getWidth() + i6, (int) (b97Var2.r(messageObject.B2, sd2Var) + this.d + b97Var2.f + b97Var2.e.getHeight()));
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
    public final void h(int i, sk2 sk2Var, boolean z) {
        ttb ttbVar;
        int i2;
        int M;
        b97 b97Var;
        int i3;
        int i4;
        int M2;
        c97 captionLayout;
        int i5;
        int M3;
        b97 b97Var2;
        int i6;
        int i7;
        int M4;
        vr9 vr9Var;
        wtb wtbVar;
        if (z) {
            ttbVar = this.X;
        } else {
            ttbVar = this.W;
        }
        ld2 ld2Var = (ld2) ttbVar;
        if (ld2Var == null) {
            sk2Var.d = null;
            return;
        }
        e97 messageObject = ld2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            sk2Var.d = ld2Var.getDescriptionlayout();
            sk2Var.b = 0.0f;
            sk2Var.c = 0.0f;
            sk2Var.a = 0;
        } else if (this.s0) {
            sk2Var.d = ld2Var.getFactCheckLayout();
            sk2Var.b = 0.0f;
            sk2Var.c = 0.0f;
            sk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                vr9Var = messageObject.y2;
            } else {
                vr9Var = null;
            }
            if (vr9Var != null) {
                ArrayList arrayList = vr9Var.o;
                ArrayList arrayList2 = vr9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((wtb) arrayList2.get(i8)).a().getText().length();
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
                    sk2Var.d = ((wtb) arrayList2.get(i8)).a();
                    sk2Var.b = wtbVar.getY();
                    sk2Var.c = wtbVar.getX();
                    sk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            sk2Var.d = null;
        } else if (ld2Var.f2()) {
            ArrayList arrayList3 = ld2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                sk2Var.d = ((b97) arrayList3.get(0)).e;
                sk2Var.b = b97Var2.f;
                b97 b97Var3 = (b97) arrayList3.get(0);
                if (b97Var3.J) {
                    i6 = pl.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (b97Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                sk2Var.c = f;
                if (b97Var3.I && !b97Var3.J) {
                    if (b97Var3.V) {
                        M4 = pl.M(14.0f);
                    } else {
                        M4 = pl.M(8.0f);
                    }
                    sk2Var.c = f + M4;
                }
                sk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                b97 b97Var4 = (b97) arrayList3.get(i9);
                int i10 = i - b97Var4.n;
                if (i10 >= 0 && i10 <= b97Var4.e.getText().length()) {
                    sk2Var.d = b97Var4.e;
                    sk2Var.b = b97Var4.q(arrayList3) + b97Var4.f;
                    if (b97Var4.J) {
                        i5 = pl.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (b97Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    sk2Var.c = f2;
                    if (b97Var4.I && !b97Var4.J) {
                        if (b97Var4.V) {
                            M3 = pl.M(14.0f);
                        } else {
                            M3 = pl.M(8.0f);
                        }
                        sk2Var.c = f2 + M3;
                    }
                    sk2Var.a = b97Var4.n;
                    return;
                }
            }
            sk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                sk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                sk2Var.d = ((b97) messageObject.B2.get(0)).e;
                sk2Var.b = b97Var.f;
                b97 b97Var5 = (b97) messageObject.B2.get(0);
                if (b97Var5.J) {
                    i3 = pl.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (b97Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                sk2Var.c = f3;
                if (b97Var5.I && !b97Var5.J) {
                    if (b97Var5.V) {
                        M2 = pl.M(14.0f);
                    } else {
                        M2 = pl.M(8.0f);
                    }
                    sk2Var.c = f3 + M2;
                }
                sk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    b97 b97Var6 = (b97) messageObject.B2.get(i11);
                    int i12 = i - b97Var6.n;
                    if (i12 >= 0 && i12 <= b97Var6.e.getText().length()) {
                        sk2Var.d = b97Var6.e;
                        sk2Var.b = b97Var6.q(messageObject.B2) + b97Var6.f;
                        if (b97Var6.J) {
                            i2 = pl.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (b97Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        sk2Var.c = f4;
                        if (b97Var6.I && !b97Var6.J) {
                            if (b97Var6.V) {
                                M = pl.M(14.0f);
                            } else {
                                M = pl.M(8.0f);
                            }
                            sk2Var.c = f4 + M;
                        }
                        sk2Var.a = b97Var6.n;
                        return;
                    }
                }
                sk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.ttb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntb.j(int, int, int, int, ttb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        vr9 vr9Var;
        ttb ttbVar = this.W;
        if (ttbVar != null && ((ld2) ttbVar).getMessageObject() != null) {
            e97 messageObject = ((ld2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((ld2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((ld2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    vr9Var = messageObject.y2;
                } else {
                    vr9Var = null;
                }
                if (vr9Var != null) {
                    ArrayList arrayList = vr9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((wtb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((ld2) this.W).f2()) {
                layout = ((b97) ((ld2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((b97) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.ttb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ntb.r(ttb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        ttb ttbVar = this.W;
        if (ttbVar != null && ((ld2) ttbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        ttb ttbVar2 = this.W;
        if (ttbVar2 != null) {
            if (this.s0 || this.t0) {
                ((ld2) ttbVar2).r2();
            }
        }
    }
}
