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
public abstract class g5c extends r5c {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        m5c m5cVar;
        s1a s1aVar;
        CharSequence q;
        String str;
        if (this.u0 && (m5cVar = this.W) != null && ((dg2) m5cVar).getMessageObject() != null && (s1aVar = ((dg2) this.W).getMessageObject().z2) != null && !s1aVar.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = s1aVar.v(this.u, this.v);
            } catch (Exception e) {
                rk4.g(e, true);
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
        m5c m5cVar = this.W;
        if (m5cVar != null && ((dg2) m5cVar).K2() && !z) {
            dg2 dg2Var = (dg2) this.W;
            int i1 = dg2Var.getMessageObject().i1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(i1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            dg2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new xz0(dg2Var, i1, (byte) 4));
            ofFloat.addListener(new pf2(dg2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(i1, ofFloat);
        }
    }

    @Override
    public final void K(m5c m5cVar, m5c m5cVar2) {
        boolean z;
        dg2 dg2Var = (dg2) m5cVar;
        dg2 dg2Var2 = (dg2) m5cVar2;
        if (dg2Var2 != null && (dg2Var2.getMessageObject() == null || dg2Var2.getMessageObject().i1() == dg2Var.getMessageObject().i1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = dg2Var.getMessageObject().i1();
        try {
            int i = dg2Var.getMessageObject().k.edit_date;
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
            dg2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = xwa.a;
        SharedPreferences.Editor edit = cq7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(qh7 qh7Var) {
        try {
            int i = qh7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == qh7Var.i1()) {
            e(true);
        }
    }

    public final void W(qh7 qh7Var, nh7 nh7Var, Canvas canvas) {
        qh7 messageObject;
        m5c m5cVar = this.W;
        if (m5cVar != null && ((dg2) m5cVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((dg2) this.W).getMessageObject()) != null && messageObject.C2 != null && qh7Var.i1() == this.w) {
            int i = this.u;
            int i2 = nh7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, nh7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, nh7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean a4 = messageObject.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i5 = d7c.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = d7c.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (nh7Var.M) {
                    i4 = cn.M(10.0f);
                } else if (nh7Var.L) {
                    i4 = cn.M(0.0f);
                }
                g(canvas, nh7Var.e, j, j2, true, true, i4);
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
            int i = d7c.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = d7c.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(qh7 qh7Var, s1a s1aVar, Canvas canvas) {
        p5c p5cVar;
        g5c g5cVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && s1aVar != null) {
            ArrayList arrayList = s1aVar.n;
            m5c m5cVar = this.W;
            if (m5cVar != null && ((dg2) m5cVar).getMessageObject() != null && ((dg2) this.W).getMessageObject().i1() == qh7Var.i1()) {
                boolean a4 = qh7Var.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i = d7c.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = d7c.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((p5c) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) s1aVar.o.get(i3)).intValue();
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
                            canvas.translate(p5cVar.getX(), p5cVar.getY());
                            g5cVar = this;
                            canvas2 = canvas;
                            g5cVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = g5cVar;
                            canvas = canvas2;
                        }
                    }
                    g5cVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = g5cVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(dg2 dg2Var, int i, int i2) {
        boolean z;
        if (dg2Var == null) {
            return;
        }
        this.W = dg2Var;
        this.w = dg2Var.getMessageObject().i1();
        if (((dg2) this.W).getMessageObject().D == 36 && ((dg2) this.W).getMessageObject().z2 != null) {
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
        hof hofVar = this.D;
        if (hofVar != null) {
            hofVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        q5c q5cVar = this.C;
        if (q5cVar != null) {
            q5cVar.setVisibility(0);
        }
        S();
    }

    public final void a0(dg2 dg2Var) {
        ArrayList arrayList;
        s1a s1aVar;
        this.X = dg2Var;
        qh7 messageObject = dg2Var.getMessageObject();
        kg2 kg2Var = dg2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && dg2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, dg2Var.getDescriptionlayout().getWidth() + i, dg2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && dg2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, dg2Var.getFactCheckLayout().getWidth() + i2, dg2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (s1aVar = messageObject.z2) != null && !s1aVar.n.isEmpty()) {
            s1a s1aVar2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, s1aVar2.C + i3, s1aVar2.t() + i4);
        } else if (dg2Var.l2() && dg2Var.getCaptionLayout().f.size() > 0) {
            nh7 nh7Var = (nh7) y50.g(1, dg2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, nh7Var.e.getWidth() + i5, (int) (nh7Var.r(dg2Var.getCaptionLayout().f, kg2Var) + this.d + nh7Var.f + nh7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            nh7 nh7Var2 = (nh7) y50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, nh7Var2.e.getWidth() + i6, (int) (nh7Var2.r(messageObject.C2, kg2Var) + this.d + nh7Var2.f + nh7Var2.e.getHeight()));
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
    public final void h(int i, rn2 rn2Var, boolean z) {
        m5c m5cVar;
        int i2;
        int M;
        nh7 nh7Var;
        int i3;
        int i4;
        int M2;
        oh7 captionLayout;
        int i5;
        int M3;
        nh7 nh7Var2;
        int i6;
        int i7;
        int M4;
        s1a s1aVar;
        p5c p5cVar;
        if (z) {
            m5cVar = this.X;
        } else {
            m5cVar = this.W;
        }
        dg2 dg2Var = (dg2) m5cVar;
        if (dg2Var == null) {
            rn2Var.d = null;
            return;
        }
        qh7 messageObject = dg2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            rn2Var.d = dg2Var.getDescriptionlayout();
            rn2Var.b = 0.0f;
            rn2Var.c = 0.0f;
            rn2Var.a = 0;
        } else if (this.s0) {
            rn2Var.d = dg2Var.getFactCheckLayout();
            rn2Var.b = 0.0f;
            rn2Var.c = 0.0f;
            rn2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                s1aVar = messageObject.z2;
            } else {
                s1aVar = null;
            }
            if (s1aVar != null) {
                ArrayList arrayList = s1aVar.o;
                ArrayList arrayList2 = s1aVar.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((p5c) arrayList2.get(i8)).a().getText().length();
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
                    rn2Var.d = ((p5c) arrayList2.get(i8)).a();
                    rn2Var.b = p5cVar.getY();
                    rn2Var.c = p5cVar.getX();
                    rn2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            rn2Var.d = null;
        } else if (dg2Var.l2()) {
            ArrayList arrayList3 = dg2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                rn2Var.d = ((nh7) arrayList3.get(0)).e;
                rn2Var.b = nh7Var2.f;
                nh7 nh7Var3 = (nh7) arrayList3.get(0);
                if (nh7Var3.M) {
                    i6 = cn.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (nh7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                rn2Var.c = f;
                if (nh7Var3.L && !nh7Var3.M) {
                    if (nh7Var3.Y) {
                        M4 = cn.M(14.0f);
                    } else {
                        M4 = cn.M(8.0f);
                    }
                    rn2Var.c = f + M4;
                }
                rn2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                nh7 nh7Var4 = (nh7) arrayList3.get(i9);
                int i10 = i - nh7Var4.n;
                if (i10 >= 0 && i10 <= nh7Var4.e.getText().length()) {
                    rn2Var.d = nh7Var4.e;
                    rn2Var.b = nh7Var4.q(arrayList3) + nh7Var4.f;
                    if (nh7Var4.M) {
                        i5 = cn.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (nh7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    rn2Var.c = f2;
                    if (nh7Var4.L && !nh7Var4.M) {
                        if (nh7Var4.Y) {
                            M3 = cn.M(14.0f);
                        } else {
                            M3 = cn.M(8.0f);
                        }
                        rn2Var.c = f2 + M3;
                    }
                    rn2Var.a = nh7Var4.n;
                    return;
                }
            }
            rn2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                rn2Var.d = null;
            } else if (arrayList4.size() == 1) {
                rn2Var.d = ((nh7) messageObject.C2.get(0)).e;
                rn2Var.b = nh7Var.f;
                nh7 nh7Var5 = (nh7) messageObject.C2.get(0);
                if (nh7Var5.M) {
                    i3 = cn.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (nh7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                rn2Var.c = f3;
                if (nh7Var5.L && !nh7Var5.M) {
                    if (nh7Var5.Y) {
                        M2 = cn.M(14.0f);
                    } else {
                        M2 = cn.M(8.0f);
                    }
                    rn2Var.c = f3 + M2;
                }
                rn2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    nh7 nh7Var6 = (nh7) messageObject.C2.get(i11);
                    int i12 = i - nh7Var6.n;
                    if (i12 >= 0 && i12 <= nh7Var6.e.getText().length()) {
                        rn2Var.d = nh7Var6.e;
                        rn2Var.b = nh7Var6.q(messageObject.C2) + nh7Var6.f;
                        if (nh7Var6.M) {
                            i2 = cn.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (nh7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        rn2Var.c = f4;
                        if (nh7Var6.L && !nh7Var6.M) {
                            if (nh7Var6.Y) {
                                M = cn.M(14.0f);
                            } else {
                                M = cn.M(8.0f);
                            }
                            rn2Var.c = f4 + M;
                        }
                        rn2Var.a = nh7Var6.n;
                        return;
                    }
                }
                rn2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.m5c r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g5c.j(int, int, int, int, m5c, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        s1a s1aVar;
        m5c m5cVar = this.W;
        if (m5cVar != null && ((dg2) m5cVar).getMessageObject() != null) {
            qh7 messageObject = ((dg2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((dg2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((dg2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    s1aVar = messageObject.z2;
                } else {
                    s1aVar = null;
                }
                if (s1aVar != null) {
                    ArrayList arrayList = s1aVar.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((p5c) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((dg2) this.W).l2()) {
                layout = ((nh7) ((dg2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((nh7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.m5c r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g5c.r(m5c, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        m5c m5cVar = this.W;
        if (m5cVar != null && ((dg2) m5cVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        m5c m5cVar2 = this.W;
        if (m5cVar2 != null) {
            if (this.s0 || this.t0) {
                ((dg2) m5cVar2).y2();
            }
        }
    }
}
