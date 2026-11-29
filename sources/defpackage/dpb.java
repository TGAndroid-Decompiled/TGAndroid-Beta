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
public abstract class dpb extends opb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        jpb jpbVar;
        zn9 zn9Var;
        CharSequence q;
        String str;
        if (this.u0 && (jpbVar = this.W) != null && ((bd2) jpbVar).getMessageObject() != null && (zn9Var = ((bd2) this.W).getMessageObject().y2) != null && !zn9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = zn9Var.v(this.u, this.v);
            } catch (Exception e) {
                fd4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                hm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        jpb jpbVar = this.W;
        if (jpbVar != null && ((bd2) jpbVar).B2() && !z) {
            bd2 bd2Var = (bd2) this.W;
            int e1 = bd2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            bd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new cy0(bd2Var, e1, (byte) 5));
            ofFloat.addListener(new uc2(bd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(jpb jpbVar, jpb jpbVar2) {
        boolean z;
        bd2 bd2Var = (bd2) jpbVar;
        bd2 bd2Var2 = (bd2) jpbVar2;
        if (bd2Var2 != null && (bd2Var2.getMessageObject() == null || bd2Var2.getMessageObject().e1() == bd2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = bd2Var.getMessageObject().e1();
        try {
            int i = bd2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new d30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            bd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = rha.a;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(s67 s67Var) {
        try {
            int i = s67Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == s67Var.e1()) {
            e(true);
        }
    }

    public final void W(s67 s67Var, p67 p67Var, Canvas canvas) {
        s67 messageObject;
        jpb jpbVar = this.W;
        if (jpbVar != null && ((bd2) jpbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((bd2) this.W).getMessageObject()) != null && messageObject.B2 != null && s67Var.e1() == this.w) {
            int i = this.u;
            int i2 = p67Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, p67Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, p67Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = brb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = brb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (p67Var.J) {
                    i4 = hm.L(10.0f);
                } else if (p67Var.I) {
                    i4 = hm.L(0.0f);
                }
                g(canvas, p67Var.e, j, j2, true, true, i4);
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
            int i = brb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = brb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(s67 s67Var, zn9 zn9Var, Canvas canvas) {
        mpb mpbVar;
        dpb dpbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && zn9Var != null) {
            ArrayList arrayList = zn9Var.n;
            jpb jpbVar = this.W;
            if (jpbVar != null && ((bd2) jpbVar).getMessageObject() != null && ((bd2) this.W).getMessageObject().e1() == s67Var.e1()) {
                boolean O3 = s67Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = brb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = brb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((mpb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) zn9Var.o.get(i3)).intValue();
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
                            canvas.translate(mpbVar.getX(), mpbVar.getY());
                            dpbVar = this;
                            canvas2 = canvas;
                            dpbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = dpbVar;
                            canvas = canvas2;
                        }
                    }
                    dpbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = dpbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(bd2 bd2Var, int i, int i2) {
        boolean z;
        if (bd2Var == null) {
            return;
        }
        this.W = bd2Var;
        this.w = bd2Var.getMessageObject().e1();
        if (((bd2) this.W).getMessageObject().D == 36 && ((bd2) this.W).getMessageObject().y2 != null) {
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
        l3f l3fVar = this.D;
        if (l3fVar != null) {
            l3fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        npb npbVar = this.C;
        if (npbVar != null) {
            npbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(bd2 bd2Var) {
        ArrayList arrayList;
        zn9 zn9Var;
        this.X = bd2Var;
        s67 messageObject = bd2Var.getMessageObject();
        id2 id2Var = bd2Var.vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && bd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, bd2Var.getDescriptionlayout().getWidth() + i, bd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && bd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, bd2Var.getFactCheckLayout().getWidth() + i2, bd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (zn9Var = messageObject.y2) != null && !zn9Var.n.isEmpty()) {
            zn9 zn9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, zn9Var2.C + i3, zn9Var2.t() + i4);
        } else if (bd2Var.f2() && bd2Var.getCaptionLayout().e.size() > 0) {
            p67 p67Var = (p67) b10.g(1, bd2Var.getCaptionLayout().e);
            int i5 = this.c;
            rect.set(i5, this.d, p67Var.e.getWidth() + i5, (int) (p67Var.p(bd2Var.getCaptionLayout().e, id2Var) + this.d + p67Var.f + p67Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            p67 p67Var2 = (p67) b10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, p67Var2.e.getWidth() + i6, (int) (p67Var2.p(messageObject.B2, id2Var) + this.d + p67Var2.f + p67Var2.e.getHeight()));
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
    public final void h(int i, kk2 kk2Var, boolean z) {
        jpb jpbVar;
        int i2;
        int L;
        p67 p67Var;
        int i3;
        int i4;
        int L2;
        int i5;
        int L3;
        p67 p67Var2;
        int i6;
        int i7;
        int L4;
        zn9 zn9Var;
        mpb mpbVar;
        if (z) {
            jpbVar = this.X;
        } else {
            jpbVar = this.W;
        }
        bd2 bd2Var = (bd2) jpbVar;
        if (bd2Var == null) {
            kk2Var.d = null;
            return;
        }
        s67 messageObject = bd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            kk2Var.d = bd2Var.getDescriptionlayout();
            kk2Var.b = 0.0f;
            kk2Var.c = 0.0f;
            kk2Var.a = 0;
        } else if (this.s0) {
            kk2Var.d = bd2Var.getFactCheckLayout();
            kk2Var.b = 0.0f;
            kk2Var.c = 0.0f;
            kk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                zn9Var = messageObject.y2;
            } else {
                zn9Var = null;
            }
            if (zn9Var != null) {
                ArrayList arrayList = zn9Var.o;
                ArrayList arrayList2 = zn9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((mpb) arrayList2.get(i8)).a().getText().length();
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
                    kk2Var.d = ((mpb) arrayList2.get(i8)).a();
                    kk2Var.b = mpbVar.getY();
                    kk2Var.c = mpbVar.getX();
                    kk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            kk2Var.d = null;
        } else if (bd2Var.f2()) {
            q67 captionLayout = bd2Var.getCaptionLayout();
            ArrayList arrayList3 = captionLayout.e;
            float f = captionLayout.d;
            if (arrayList3.size() == 1) {
                kk2Var.d = ((p67) arrayList3.get(0)).e;
                kk2Var.b = p67Var2.f;
                p67 p67Var3 = (p67) arrayList3.get(0);
                if (p67Var3.J) {
                    i6 = hm.L(10.0f);
                } else {
                    i6 = 0;
                }
                if (p67Var3.l()) {
                    i7 = ((int) Math.ceil(f)) - i6;
                } else {
                    i7 = 0;
                }
                float f2 = -i7;
                kk2Var.c = f2;
                if (p67Var3.I && !p67Var3.J) {
                    if (p67Var3.V) {
                        L4 = hm.L(14.0f);
                    } else {
                        L4 = hm.L(8.0f);
                    }
                    kk2Var.c = f2 + L4;
                }
                kk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                p67 p67Var4 = (p67) arrayList3.get(i9);
                int i10 = i - p67Var4.n;
                if (i10 >= 0 && i10 <= p67Var4.e.getText().length()) {
                    kk2Var.d = p67Var4.e;
                    kk2Var.b = p67Var4.o(arrayList3) + p67Var4.f;
                    if (p67Var4.J) {
                        i5 = hm.L(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (p67Var4.l()) {
                        i8 = ((int) Math.ceil(f)) - i5;
                    }
                    float f3 = -i8;
                    kk2Var.c = f3;
                    if (p67Var4.I && !p67Var4.J) {
                        if (p67Var4.V) {
                            L3 = hm.L(14.0f);
                        } else {
                            L3 = hm.L(8.0f);
                        }
                        kk2Var.c = f3 + L3;
                    }
                    kk2Var.a = p67Var4.n;
                    return;
                }
            }
            kk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                kk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                kk2Var.d = ((p67) messageObject.B2.get(0)).e;
                kk2Var.b = p67Var.f;
                p67 p67Var5 = (p67) messageObject.B2.get(0);
                if (p67Var5.J) {
                    i3 = hm.L(10.0f);
                } else {
                    i3 = 0;
                }
                if (p67Var5.l()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f4 = -i4;
                kk2Var.c = f4;
                if (p67Var5.I && !p67Var5.J) {
                    if (p67Var5.V) {
                        L2 = hm.L(14.0f);
                    } else {
                        L2 = hm.L(8.0f);
                    }
                    kk2Var.c = f4 + L2;
                }
                kk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    p67 p67Var6 = (p67) messageObject.B2.get(i11);
                    int i12 = i - p67Var6.n;
                    if (i12 >= 0 && i12 <= p67Var6.e.getText().length()) {
                        kk2Var.d = p67Var6.e;
                        kk2Var.b = p67Var6.o(messageObject.B2) + p67Var6.f;
                        if (p67Var6.J) {
                            i2 = hm.L(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (p67Var6.l()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f5 = -i8;
                        kk2Var.c = f5;
                        if (p67Var6.I && !p67Var6.J) {
                            if (p67Var6.V) {
                                L = hm.L(14.0f);
                            } else {
                                L = hm.L(8.0f);
                            }
                            kk2Var.c = f5 + L;
                        }
                        kk2Var.a = p67Var6.n;
                        return;
                    }
                }
                kk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.jpb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpb.j(int, int, int, int, jpb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        zn9 zn9Var;
        jpb jpbVar = this.W;
        if (jpbVar != null && ((bd2) jpbVar).getMessageObject() != null) {
            s67 messageObject = ((bd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((bd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((bd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    zn9Var = messageObject.y2;
                } else {
                    zn9Var = null;
                }
                if (zn9Var != null) {
                    ArrayList arrayList = zn9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((mpb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((bd2) this.W).f2()) {
                layout = ((p67) ((bd2) this.W).getCaptionLayout().e.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((p67) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.jpb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpb.r(jpb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        jpb jpbVar = this.W;
        if (jpbVar != null && ((bd2) jpbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        jpb jpbVar2 = this.W;
        if (jpbVar2 != null) {
            if (this.s0 || this.t0) {
                ((bd2) jpbVar2).r2();
            }
        }
    }
}
