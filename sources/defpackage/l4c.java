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
public abstract class l4c extends w4c {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        r4c r4cVar;
        d1a d1aVar;
        CharSequence q;
        String str;
        if (this.u0 && (r4cVar = this.W) != null && ((bf2) r4cVar).getMessageObject() != null && (d1aVar = ((bf2) this.W).getMessageObject().y2) != null && !d1aVar.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = d1aVar.v(this.u, this.v);
            } catch (Exception e) {
                pj4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                cm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        r4c r4cVar = this.W;
        if (r4cVar != null && ((bf2) r4cVar).C2() && !z) {
            bf2 bf2Var = (bf2) this.W;
            int f1 = bf2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            bf2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new zy0(bf2Var, f1, (byte) 4));
            ofFloat.addListener(new ue2(bf2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(r4c r4cVar, r4c r4cVar2) {
        boolean z;
        bf2 bf2Var = (bf2) r4cVar;
        bf2 bf2Var2 = (bf2) r4cVar2;
        if (bf2Var2 != null && (bf2Var2.getMessageObject() == null || bf2Var2.getMessageObject().f1() == bf2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = bf2Var.getMessageObject().f1();
        try {
            int i = bf2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new u30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            bf2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = hwa.a;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(ug7 ug7Var) {
        try {
            int i = ug7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == ug7Var.f1()) {
            e(true);
        }
    }

    public final void W(ug7 ug7Var, rg7 rg7Var, Canvas canvas) {
        ug7 messageObject;
        r4c r4cVar = this.W;
        if (r4cVar != null && ((bf2) r4cVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((bf2) this.W).getMessageObject()) != null && messageObject.B2 != null && ug7Var.f1() == this.w) {
            int i = this.u;
            int i2 = rg7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, rg7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, rg7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean T3 = messageObject.T3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (T3) {
                    int i5 = j6c.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = j6c.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (rg7Var.M) {
                    i4 = cm.M(10.0f);
                } else if (rg7Var.L) {
                    i4 = cm.M(0.0f);
                }
                g(canvas, rg7Var.e, j, j2, true, true, i4);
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
            int i = j6c.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = j6c.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(ug7 ug7Var, d1a d1aVar, Canvas canvas) {
        u4c u4cVar;
        l4c l4cVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && d1aVar != null) {
            ArrayList arrayList = d1aVar.n;
            r4c r4cVar = this.W;
            if (r4cVar != null && ((bf2) r4cVar).getMessageObject() != null && ((bf2) this.W).getMessageObject().f1() == ug7Var.f1()) {
                boolean T3 = ug7Var.T3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (T3) {
                    int i = j6c.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = j6c.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((u4c) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) d1aVar.o.get(i3)).intValue();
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
                            canvas.translate(u4cVar.getX(), u4cVar.getY());
                            l4cVar = this;
                            canvas2 = canvas;
                            l4cVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = l4cVar;
                            canvas = canvas2;
                        }
                    }
                    l4cVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = l4cVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(bf2 bf2Var, int i, int i2) {
        boolean z;
        if (bf2Var == null) {
            return;
        }
        this.W = bf2Var;
        this.w = bf2Var.getMessageObject().f1();
        if (((bf2) this.W).getMessageObject().D == 36 && ((bf2) this.W).getMessageObject().y2 != null) {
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
        anf anfVar = this.D;
        if (anfVar != null) {
            anfVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        v4c v4cVar = this.C;
        if (v4cVar != null) {
            v4cVar.setVisibility(0);
        }
        S();
    }

    public final void a0(bf2 bf2Var) {
        ArrayList arrayList;
        d1a d1aVar;
        this.X = bf2Var;
        ug7 messageObject = bf2Var.getMessageObject();
        if2 if2Var = bf2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && bf2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, bf2Var.getDescriptionlayout().getWidth() + i, bf2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && bf2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, bf2Var.getFactCheckLayout().getWidth() + i2, bf2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (d1aVar = messageObject.y2) != null && !d1aVar.n.isEmpty()) {
            d1a d1aVar2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, d1aVar2.C + i3, d1aVar2.t() + i4);
        } else if (bf2Var.h2() && bf2Var.getCaptionLayout().f.size() > 0) {
            rg7 rg7Var = (rg7) y40.g(1, bf2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, rg7Var.e.getWidth() + i5, (int) (rg7Var.r(bf2Var.getCaptionLayout().f, if2Var) + this.d + rg7Var.f + rg7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            rg7 rg7Var2 = (rg7) y40.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, rg7Var2.e.getWidth() + i6, (int) (rg7Var2.r(messageObject.B2, if2Var) + this.d + rg7Var2.f + rg7Var2.e.getHeight()));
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
    public final void h(int i, qm2 qm2Var, boolean z) {
        r4c r4cVar;
        int i2;
        int M;
        rg7 rg7Var;
        int i3;
        int i4;
        int M2;
        sg7 captionLayout;
        int i5;
        int M3;
        rg7 rg7Var2;
        int i6;
        int i7;
        int M4;
        d1a d1aVar;
        u4c u4cVar;
        if (z) {
            r4cVar = this.X;
        } else {
            r4cVar = this.W;
        }
        bf2 bf2Var = (bf2) r4cVar;
        if (bf2Var == null) {
            qm2Var.d = null;
            return;
        }
        ug7 messageObject = bf2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            qm2Var.d = bf2Var.getDescriptionlayout();
            qm2Var.b = 0.0f;
            qm2Var.c = 0.0f;
            qm2Var.a = 0;
        } else if (this.s0) {
            qm2Var.d = bf2Var.getFactCheckLayout();
            qm2Var.b = 0.0f;
            qm2Var.c = 0.0f;
            qm2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                d1aVar = messageObject.y2;
            } else {
                d1aVar = null;
            }
            if (d1aVar != null) {
                ArrayList arrayList = d1aVar.o;
                ArrayList arrayList2 = d1aVar.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((u4c) arrayList2.get(i8)).a().getText().length();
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
                    qm2Var.d = ((u4c) arrayList2.get(i8)).a();
                    qm2Var.b = u4cVar.getY();
                    qm2Var.c = u4cVar.getX();
                    qm2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            qm2Var.d = null;
        } else if (bf2Var.h2()) {
            ArrayList arrayList3 = bf2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                qm2Var.d = ((rg7) arrayList3.get(0)).e;
                qm2Var.b = rg7Var2.f;
                rg7 rg7Var3 = (rg7) arrayList3.get(0);
                if (rg7Var3.M) {
                    i6 = cm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (rg7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                qm2Var.c = f;
                if (rg7Var3.L && !rg7Var3.M) {
                    if (rg7Var3.Y) {
                        M4 = cm.M(14.0f);
                    } else {
                        M4 = cm.M(8.0f);
                    }
                    qm2Var.c = f + M4;
                }
                qm2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                rg7 rg7Var4 = (rg7) arrayList3.get(i9);
                int i10 = i - rg7Var4.n;
                if (i10 >= 0 && i10 <= rg7Var4.e.getText().length()) {
                    qm2Var.d = rg7Var4.e;
                    qm2Var.b = rg7Var4.q(arrayList3) + rg7Var4.f;
                    if (rg7Var4.M) {
                        i5 = cm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (rg7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    qm2Var.c = f2;
                    if (rg7Var4.L && !rg7Var4.M) {
                        if (rg7Var4.Y) {
                            M3 = cm.M(14.0f);
                        } else {
                            M3 = cm.M(8.0f);
                        }
                        qm2Var.c = f2 + M3;
                    }
                    qm2Var.a = rg7Var4.n;
                    return;
                }
            }
            qm2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                qm2Var.d = null;
            } else if (arrayList4.size() == 1) {
                qm2Var.d = ((rg7) messageObject.B2.get(0)).e;
                qm2Var.b = rg7Var.f;
                rg7 rg7Var5 = (rg7) messageObject.B2.get(0);
                if (rg7Var5.M) {
                    i3 = cm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (rg7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                qm2Var.c = f3;
                if (rg7Var5.L && !rg7Var5.M) {
                    if (rg7Var5.Y) {
                        M2 = cm.M(14.0f);
                    } else {
                        M2 = cm.M(8.0f);
                    }
                    qm2Var.c = f3 + M2;
                }
                qm2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    rg7 rg7Var6 = (rg7) messageObject.B2.get(i11);
                    int i12 = i - rg7Var6.n;
                    if (i12 >= 0 && i12 <= rg7Var6.e.getText().length()) {
                        qm2Var.d = rg7Var6.e;
                        qm2Var.b = rg7Var6.q(messageObject.B2) + rg7Var6.f;
                        if (rg7Var6.M) {
                            i2 = cm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (rg7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        qm2Var.c = f4;
                        if (rg7Var6.L && !rg7Var6.M) {
                            if (rg7Var6.Y) {
                                M = cm.M(14.0f);
                            } else {
                                M = cm.M(8.0f);
                            }
                            qm2Var.c = f4 + M;
                        }
                        qm2Var.a = rg7Var6.n;
                        return;
                    }
                }
                qm2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.r4c r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4c.j(int, int, int, int, r4c, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        d1a d1aVar;
        r4c r4cVar = this.W;
        if (r4cVar != null && ((bf2) r4cVar).getMessageObject() != null) {
            ug7 messageObject = ((bf2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((bf2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((bf2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    d1aVar = messageObject.y2;
                } else {
                    d1aVar = null;
                }
                if (d1aVar != null) {
                    ArrayList arrayList = d1aVar.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((u4c) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((bf2) this.W).h2()) {
                layout = ((rg7) ((bf2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((rg7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.r4c r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4c.r(r4c, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        r4c r4cVar = this.W;
        if (r4cVar != null && ((bf2) r4cVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        r4c r4cVar2 = this.W;
        if (r4cVar2 != null) {
            if (this.s0 || this.t0) {
                ((bf2) r4cVar2).t2();
            }
        }
    }
}
