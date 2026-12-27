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
public abstract class rpd extends cqd {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        xpd xpdVar;
        m2a m2aVar;
        CharSequence q;
        String str;
        if (this.u0 && (xpdVar = this.W) != null && ((wf2) xpdVar).getMessageObject() != null && (m2aVar = ((wf2) this.W).getMessageObject().z2) != null && !m2aVar.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = m2aVar.v(this.u, this.v);
            } catch (Exception e) {
                mk4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                an.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        xpd xpdVar = this.W;
        if (xpdVar != null && ((wf2) xpdVar).L2() && !z) {
            wf2 wf2Var = (wf2) this.W;
            int i1 = wf2Var.getMessageObject().i1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(i1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            wf2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new tz0(wf2Var, i1, (byte) 4));
            ofFloat.addListener(new if2(wf2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(i1, ofFloat);
        }
    }

    @Override
    public final void K(xpd xpdVar, xpd xpdVar2) {
        boolean z;
        wf2 wf2Var = (wf2) xpdVar;
        wf2 wf2Var2 = (wf2) xpdVar2;
        if (wf2Var2 != null && (wf2Var2.getMessageObject() == null || wf2Var2.getMessageObject().i1() == wf2Var.getMessageObject().i1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = wf2Var.getMessageObject().i1();
        try {
            int i = wf2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new t40((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            wf2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = pxa.a;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(vh7 vh7Var) {
        try {
            int i = vh7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == vh7Var.i1()) {
            e(true);
        }
    }

    public final void W(vh7 vh7Var, sh7 sh7Var, Canvas canvas) {
        vh7 messageObject;
        xpd xpdVar = this.W;
        if (xpdVar != null && ((wf2) xpdVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((wf2) this.W).getMessageObject()) != null && messageObject.C2 != null && vh7Var.i1() == this.w) {
            int i = this.u;
            int i2 = sh7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, sh7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, sh7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean a4 = messageObject.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i5 = ord.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = ord.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (sh7Var.M) {
                    i4 = an.M(10.0f);
                } else if (sh7Var.L) {
                    i4 = an.M(0.0f);
                }
                g(canvas, sh7Var.e, j, j2, true, true, i4);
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
            int i = ord.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = ord.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(vh7 vh7Var, m2a m2aVar, Canvas canvas) {
        aqd aqdVar;
        rpd rpdVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && m2aVar != null) {
            ArrayList arrayList = m2aVar.n;
            xpd xpdVar = this.W;
            if (xpdVar != null && ((wf2) xpdVar).getMessageObject() != null && ((wf2) this.W).getMessageObject().i1() == vh7Var.i1()) {
                boolean a4 = vh7Var.a4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (a4) {
                    int i = ord.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = ord.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((aqd) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) m2aVar.o.get(i3)).intValue();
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
                            canvas.translate(aqdVar.getX(), aqdVar.getY());
                            rpdVar = this;
                            canvas2 = canvas;
                            rpdVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = rpdVar;
                            canvas = canvas2;
                        }
                    }
                    rpdVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = rpdVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(wf2 wf2Var, int i, int i2) {
        boolean z;
        if (wf2Var == null) {
            return;
        }
        this.W = wf2Var;
        this.w = wf2Var.getMessageObject().i1();
        if (((wf2) this.W).getMessageObject().D == 36 && ((wf2) this.W).getMessageObject().z2 != null) {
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
        f9h f9hVar = this.D;
        if (f9hVar != null) {
            f9hVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        bqd bqdVar = this.C;
        if (bqdVar != null) {
            bqdVar.setVisibility(0);
        }
        S();
    }

    public final void a0(wf2 wf2Var) {
        ArrayList arrayList;
        m2a m2aVar;
        this.X = wf2Var;
        vh7 messageObject = wf2Var.getMessageObject();
        dg2 dg2Var = wf2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && wf2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, wf2Var.getDescriptionlayout().getWidth() + i, wf2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && wf2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, wf2Var.getFactCheckLayout().getWidth() + i2, wf2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (m2aVar = messageObject.z2) != null && !m2aVar.n.isEmpty()) {
            m2a m2aVar2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, m2aVar2.C + i3, m2aVar2.t() + i4);
        } else if (wf2Var.m2() && wf2Var.getCaptionLayout().f.size() > 0) {
            sh7 sh7Var = (sh7) w50.g(1, wf2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, sh7Var.e.getWidth() + i5, (int) (sh7Var.r(wf2Var.getCaptionLayout().f, dg2Var) + this.d + sh7Var.f + sh7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            sh7 sh7Var2 = (sh7) w50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, sh7Var2.e.getWidth() + i6, (int) (sh7Var2.r(messageObject.C2, dg2Var) + this.d + sh7Var2.f + sh7Var2.e.getHeight()));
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
    public final void h(int i, ln2 ln2Var, boolean z) {
        xpd xpdVar;
        int i2;
        int M;
        sh7 sh7Var;
        int i3;
        int i4;
        int M2;
        th7 captionLayout;
        int i5;
        int M3;
        sh7 sh7Var2;
        int i6;
        int i7;
        int M4;
        m2a m2aVar;
        aqd aqdVar;
        if (z) {
            xpdVar = this.X;
        } else {
            xpdVar = this.W;
        }
        wf2 wf2Var = (wf2) xpdVar;
        if (wf2Var == null) {
            ln2Var.d = null;
            return;
        }
        vh7 messageObject = wf2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            ln2Var.d = wf2Var.getDescriptionlayout();
            ln2Var.b = 0.0f;
            ln2Var.c = 0.0f;
            ln2Var.a = 0;
        } else if (this.s0) {
            ln2Var.d = wf2Var.getFactCheckLayout();
            ln2Var.b = 0.0f;
            ln2Var.c = 0.0f;
            ln2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                m2aVar = messageObject.z2;
            } else {
                m2aVar = null;
            }
            if (m2aVar != null) {
                ArrayList arrayList = m2aVar.o;
                ArrayList arrayList2 = m2aVar.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((aqd) arrayList2.get(i8)).a().getText().length();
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
                    ln2Var.d = ((aqd) arrayList2.get(i8)).a();
                    ln2Var.b = aqdVar.getY();
                    ln2Var.c = aqdVar.getX();
                    ln2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            ln2Var.d = null;
        } else if (wf2Var.m2()) {
            ArrayList arrayList3 = wf2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                ln2Var.d = ((sh7) arrayList3.get(0)).e;
                ln2Var.b = sh7Var2.f;
                sh7 sh7Var3 = (sh7) arrayList3.get(0);
                if (sh7Var3.M) {
                    i6 = an.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (sh7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                ln2Var.c = f;
                if (sh7Var3.L && !sh7Var3.M) {
                    if (sh7Var3.Y) {
                        M4 = an.M(14.0f);
                    } else {
                        M4 = an.M(8.0f);
                    }
                    ln2Var.c = f + M4;
                }
                ln2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                sh7 sh7Var4 = (sh7) arrayList3.get(i9);
                int i10 = i - sh7Var4.n;
                if (i10 >= 0 && i10 <= sh7Var4.e.getText().length()) {
                    ln2Var.d = sh7Var4.e;
                    ln2Var.b = sh7Var4.q(arrayList3) + sh7Var4.f;
                    if (sh7Var4.M) {
                        i5 = an.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (sh7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    ln2Var.c = f2;
                    if (sh7Var4.L && !sh7Var4.M) {
                        if (sh7Var4.Y) {
                            M3 = an.M(14.0f);
                        } else {
                            M3 = an.M(8.0f);
                        }
                        ln2Var.c = f2 + M3;
                    }
                    ln2Var.a = sh7Var4.n;
                    return;
                }
            }
            ln2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                ln2Var.d = null;
            } else if (arrayList4.size() == 1) {
                ln2Var.d = ((sh7) messageObject.C2.get(0)).e;
                ln2Var.b = sh7Var.f;
                sh7 sh7Var5 = (sh7) messageObject.C2.get(0);
                if (sh7Var5.M) {
                    i3 = an.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (sh7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                ln2Var.c = f3;
                if (sh7Var5.L && !sh7Var5.M) {
                    if (sh7Var5.Y) {
                        M2 = an.M(14.0f);
                    } else {
                        M2 = an.M(8.0f);
                    }
                    ln2Var.c = f3 + M2;
                }
                ln2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    sh7 sh7Var6 = (sh7) messageObject.C2.get(i11);
                    int i12 = i - sh7Var6.n;
                    if (i12 >= 0 && i12 <= sh7Var6.e.getText().length()) {
                        ln2Var.d = sh7Var6.e;
                        ln2Var.b = sh7Var6.q(messageObject.C2) + sh7Var6.f;
                        if (sh7Var6.M) {
                            i2 = an.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (sh7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        ln2Var.c = f4;
                        if (sh7Var6.L && !sh7Var6.M) {
                            if (sh7Var6.Y) {
                                M = an.M(14.0f);
                            } else {
                                M = an.M(8.0f);
                            }
                            ln2Var.c = f4 + M;
                        }
                        ln2Var.a = sh7Var6.n;
                        return;
                    }
                }
                ln2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.xpd r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpd.j(int, int, int, int, xpd, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        m2a m2aVar;
        xpd xpdVar = this.W;
        if (xpdVar != null && ((wf2) xpdVar).getMessageObject() != null) {
            vh7 messageObject = ((wf2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((wf2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((wf2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    m2aVar = messageObject.z2;
                } else {
                    m2aVar = null;
                }
                if (m2aVar != null) {
                    ArrayList arrayList = m2aVar.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((aqd) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((wf2) this.W).m2()) {
                layout = ((sh7) ((wf2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((sh7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.xpd r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpd.r(xpd, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        xpd xpdVar = this.W;
        if (xpdVar != null && ((wf2) xpdVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        xpd xpdVar2 = this.W;
        if (xpdVar2 != null) {
            if (this.s0 || this.t0) {
                ((wf2) xpdVar2).z2();
            }
        }
    }
}
