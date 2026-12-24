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
public abstract class n6c extends y6c {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        t6c t6cVar;
        t2a t2aVar;
        CharSequence q;
        String str;
        if (this.u0 && (t6cVar = this.W) != null && ((eg2) t6cVar).getMessageObject() != null && (t2aVar = ((eg2) this.W).getMessageObject().z2) != null && !t2aVar.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = t2aVar.v(this.u, this.v);
            } catch (Exception e) {
                tk4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                cn.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        t6c t6cVar = this.W;
        if (t6cVar != null && ((eg2) t6cVar).K2() && !z) {
            eg2 eg2Var = (eg2) this.W;
            int i1 = eg2Var.getMessageObject().i1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(i1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            eg2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new yz0(eg2Var, i1, (byte) 4));
            ofFloat.addListener(new qf2(eg2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(i1, ofFloat);
        }
    }

    @Override
    public final void K(t6c t6cVar, t6c t6cVar2) {
        boolean z;
        eg2 eg2Var = (eg2) t6cVar;
        eg2 eg2Var2 = (eg2) t6cVar2;
        if (eg2Var2 != null && (eg2Var2.getMessageObject() == null || eg2Var2.getMessageObject().i1() == eg2Var.getMessageObject().i1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = eg2Var.getMessageObject().i1();
        try {
            int i = eg2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new v40((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            eg2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = yxa.a;
        SharedPreferences.Editor edit = pq7.f1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(fi7 fi7Var) {
        try {
            int i = fi7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == fi7Var.i1()) {
            e(true);
        }
    }

    public final void W(fi7 fi7Var, ci7 ci7Var, Canvas canvas) {
        fi7 messageObject;
        t6c t6cVar = this.W;
        if (t6cVar != null && ((eg2) t6cVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((eg2) this.W).getMessageObject()) != null && messageObject.C2 != null && fi7Var.i1() == this.w) {
            int i = this.u;
            int i2 = ci7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, ci7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, ci7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean a4 = messageObject.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i5 = l8c.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = l8c.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (ci7Var.M) {
                    i4 = cn.M(10.0f);
                } else if (ci7Var.L) {
                    i4 = cn.M(0.0f);
                }
                g(canvas, ci7Var.e, j, j2, true, true, i4);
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
            int i = l8c.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = l8c.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(fi7 fi7Var, t2a t2aVar, Canvas canvas) {
        w6c w6cVar;
        n6c n6cVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && t2aVar != null) {
            ArrayList arrayList = t2aVar.n;
            t6c t6cVar = this.W;
            if (t6cVar != null && ((eg2) t6cVar).getMessageObject() != null && ((eg2) this.W).getMessageObject().i1() == fi7Var.i1()) {
                boolean a4 = fi7Var.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i = l8c.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = l8c.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((w6c) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) t2aVar.o.get(i3)).intValue();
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
                            canvas.translate(w6cVar.getX(), w6cVar.getY());
                            n6cVar = this;
                            canvas2 = canvas;
                            n6cVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = n6cVar;
                            canvas = canvas2;
                        }
                    }
                    n6cVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = n6cVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(eg2 eg2Var, int i, int i2) {
        boolean z;
        if (eg2Var == null) {
            return;
        }
        this.W = eg2Var;
        this.w = eg2Var.getMessageObject().i1();
        if (((eg2) this.W).getMessageObject().D == 36 && ((eg2) this.W).getMessageObject().z2 != null) {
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
        npf npfVar = this.D;
        if (npfVar != null) {
            npfVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        x6c x6cVar = this.C;
        if (x6cVar != null) {
            x6cVar.setVisibility(0);
        }
        S();
    }

    public final void a0(eg2 eg2Var) {
        ArrayList arrayList;
        t2a t2aVar;
        this.X = eg2Var;
        fi7 messageObject = eg2Var.getMessageObject();
        lg2 lg2Var = eg2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && eg2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, eg2Var.getDescriptionlayout().getWidth() + i, eg2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && eg2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, eg2Var.getFactCheckLayout().getWidth() + i2, eg2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (t2aVar = messageObject.z2) != null && !t2aVar.n.isEmpty()) {
            t2a t2aVar2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, t2aVar2.C + i3, t2aVar2.t() + i4);
        } else if (eg2Var.l2() && eg2Var.getCaptionLayout().f.size() > 0) {
            ci7 ci7Var = (ci7) y50.g(1, eg2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, ci7Var.e.getWidth() + i5, (int) (ci7Var.r(eg2Var.getCaptionLayout().f, lg2Var) + this.d + ci7Var.f + ci7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            ci7 ci7Var2 = (ci7) y50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, ci7Var2.e.getWidth() + i6, (int) (ci7Var2.r(messageObject.C2, lg2Var) + this.d + ci7Var2.f + ci7Var2.e.getHeight()));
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
    public final void h(int i, tn2 tn2Var, boolean z) {
        t6c t6cVar;
        int i2;
        int M;
        ci7 ci7Var;
        int i3;
        int i4;
        int M2;
        di7 captionLayout;
        int i5;
        int M3;
        ci7 ci7Var2;
        int i6;
        int i7;
        int M4;
        t2a t2aVar;
        w6c w6cVar;
        if (z) {
            t6cVar = this.X;
        } else {
            t6cVar = this.W;
        }
        eg2 eg2Var = (eg2) t6cVar;
        if (eg2Var == null) {
            tn2Var.d = null;
            return;
        }
        fi7 messageObject = eg2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            tn2Var.d = eg2Var.getDescriptionlayout();
            tn2Var.b = 0.0f;
            tn2Var.c = 0.0f;
            tn2Var.a = 0;
        } else if (this.s0) {
            tn2Var.d = eg2Var.getFactCheckLayout();
            tn2Var.b = 0.0f;
            tn2Var.c = 0.0f;
            tn2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                t2aVar = messageObject.z2;
            } else {
                t2aVar = null;
            }
            if (t2aVar != null) {
                ArrayList arrayList = t2aVar.o;
                ArrayList arrayList2 = t2aVar.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((w6c) arrayList2.get(i8)).a().getText().length();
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
                    tn2Var.d = ((w6c) arrayList2.get(i8)).a();
                    tn2Var.b = w6cVar.getY();
                    tn2Var.c = w6cVar.getX();
                    tn2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            tn2Var.d = null;
        } else if (eg2Var.l2()) {
            ArrayList arrayList3 = eg2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                tn2Var.d = ((ci7) arrayList3.get(0)).e;
                tn2Var.b = ci7Var2.f;
                ci7 ci7Var3 = (ci7) arrayList3.get(0);
                if (ci7Var3.M) {
                    i6 = cn.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (ci7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                tn2Var.c = f;
                if (ci7Var3.L && !ci7Var3.M) {
                    if (ci7Var3.Y) {
                        M4 = cn.M(14.0f);
                    } else {
                        M4 = cn.M(8.0f);
                    }
                    tn2Var.c = f + M4;
                }
                tn2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                ci7 ci7Var4 = (ci7) arrayList3.get(i9);
                int i10 = i - ci7Var4.n;
                if (i10 >= 0 && i10 <= ci7Var4.e.getText().length()) {
                    tn2Var.d = ci7Var4.e;
                    tn2Var.b = ci7Var4.q(arrayList3) + ci7Var4.f;
                    if (ci7Var4.M) {
                        i5 = cn.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (ci7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    tn2Var.c = f2;
                    if (ci7Var4.L && !ci7Var4.M) {
                        if (ci7Var4.Y) {
                            M3 = cn.M(14.0f);
                        } else {
                            M3 = cn.M(8.0f);
                        }
                        tn2Var.c = f2 + M3;
                    }
                    tn2Var.a = ci7Var4.n;
                    return;
                }
            }
            tn2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                tn2Var.d = null;
            } else if (arrayList4.size() == 1) {
                tn2Var.d = ((ci7) messageObject.C2.get(0)).e;
                tn2Var.b = ci7Var.f;
                ci7 ci7Var5 = (ci7) messageObject.C2.get(0);
                if (ci7Var5.M) {
                    i3 = cn.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (ci7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                tn2Var.c = f3;
                if (ci7Var5.L && !ci7Var5.M) {
                    if (ci7Var5.Y) {
                        M2 = cn.M(14.0f);
                    } else {
                        M2 = cn.M(8.0f);
                    }
                    tn2Var.c = f3 + M2;
                }
                tn2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    ci7 ci7Var6 = (ci7) messageObject.C2.get(i11);
                    int i12 = i - ci7Var6.n;
                    if (i12 >= 0 && i12 <= ci7Var6.e.getText().length()) {
                        tn2Var.d = ci7Var6.e;
                        tn2Var.b = ci7Var6.q(messageObject.C2) + ci7Var6.f;
                        if (ci7Var6.M) {
                            i2 = cn.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (ci7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        tn2Var.c = f4;
                        if (ci7Var6.L && !ci7Var6.M) {
                            if (ci7Var6.Y) {
                                M = cn.M(14.0f);
                            } else {
                                M = cn.M(8.0f);
                            }
                            tn2Var.c = f4 + M;
                        }
                        tn2Var.a = ci7Var6.n;
                        return;
                    }
                }
                tn2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.t6c r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6c.j(int, int, int, int, t6c, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        t2a t2aVar;
        t6c t6cVar = this.W;
        if (t6cVar != null && ((eg2) t6cVar).getMessageObject() != null) {
            fi7 messageObject = ((eg2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((eg2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((eg2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    t2aVar = messageObject.z2;
                } else {
                    t2aVar = null;
                }
                if (t2aVar != null) {
                    ArrayList arrayList = t2aVar.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((w6c) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((eg2) this.W).l2()) {
                layout = ((ci7) ((eg2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((ci7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.t6c r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6c.r(t6c, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        t6c t6cVar = this.W;
        if (t6cVar != null && ((eg2) t6cVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        t6c t6cVar2 = this.W;
        if (t6cVar2 != null) {
            if (this.s0 || this.t0) {
                ((eg2) t6cVar2).y2();
            }
        }
    }
}
