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
public abstract class asb extends lsb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        gsb gsbVar;
        rq9 rq9Var;
        CharSequence q;
        String str;
        if (this.u0 && (gsbVar = this.W) != null && ((ld2) gsbVar).getMessageObject() != null && (rq9Var = ((ld2) this.W).getMessageObject().y2) != null && !rq9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = rq9Var.v(this.u, this.v);
            } catch (Exception e) {
                ve4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                ol.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        gsb gsbVar = this.W;
        if (gsbVar != null && ((ld2) gsbVar).B2() && !z) {
            ld2 ld2Var = (ld2) this.W;
            int e1 = ld2Var.getMessageObject().e1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(e1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            ld2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ay0(ld2Var, e1, (byte) 5));
            ofFloat.addListener(new ed2(ld2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(e1, ofFloat);
        }
    }

    @Override
    public final void K(gsb gsbVar, gsb gsbVar2) {
        boolean z;
        ld2 ld2Var = (ld2) gsbVar;
        ld2 ld2Var2 = (ld2) gsbVar2;
        if (ld2Var2 != null && (ld2Var2.getMessageObject() == null || ld2Var2.getMessageObject().e1() == ld2Var.getMessageObject().e1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = ld2Var.getMessageObject().e1();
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
        ofFloat.addUpdateListener(new a30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            ld2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = mka.a;
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(t87 t87Var) {
        try {
            int i = t87Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == t87Var.e1()) {
            e(true);
        }
    }

    public final void W(t87 t87Var, q87 q87Var, Canvas canvas) {
        t87 messageObject;
        gsb gsbVar = this.W;
        if (gsbVar != null && ((ld2) gsbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((ld2) this.W).getMessageObject()) != null && messageObject.B2 != null && t87Var.e1() == this.w) {
            int i = this.u;
            int i2 = q87Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, q87Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, q87Var.e.getText().length(), 0);
            if (j != j2) {
                boolean O3 = messageObject.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i5 = xtb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = xtb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (q87Var.J) {
                    i4 = ol.M(10.0f);
                } else if (q87Var.I) {
                    i4 = ol.M(0.0f);
                }
                g(canvas, q87Var.e, j, j2, true, true, i4);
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
            int i = xtb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = xtb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(t87 t87Var, rq9 rq9Var, Canvas canvas) {
        jsb jsbVar;
        asb asbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && rq9Var != null) {
            ArrayList arrayList = rq9Var.n;
            gsb gsbVar = this.W;
            if (gsbVar != null && ((ld2) gsbVar).getMessageObject() != null && ((ld2) this.W).getMessageObject().e1() == t87Var.e1()) {
                boolean O3 = t87Var.O3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (O3) {
                    int i = xtb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = xtb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((jsb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) rq9Var.o.get(i3)).intValue();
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
                            canvas.translate(jsbVar.getX(), jsbVar.getY());
                            asbVar = this;
                            canvas2 = canvas;
                            asbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = asbVar;
                            canvas = canvas2;
                        }
                    }
                    asbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = asbVar;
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
        this.w = ld2Var.getMessageObject().e1();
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
        v6f v6fVar = this.D;
        if (v6fVar != null) {
            v6fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        ksb ksbVar = this.C;
        if (ksbVar != null) {
            ksbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(ld2 ld2Var) {
        ArrayList arrayList;
        rq9 rq9Var;
        this.X = ld2Var;
        t87 messageObject = ld2Var.getMessageObject();
        sd2 sd2Var = ld2Var.yb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && ld2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, ld2Var.getDescriptionlayout().getWidth() + i, ld2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && ld2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, ld2Var.getFactCheckLayout().getWidth() + i2, ld2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (rq9Var = messageObject.y2) != null && !rq9Var.n.isEmpty()) {
            rq9 rq9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, rq9Var2.C + i3, rq9Var2.t() + i4);
        } else if (ld2Var.f2() && ld2Var.getCaptionLayout().f.size() > 0) {
            q87 q87Var = (q87) z00.g(1, ld2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, q87Var.e.getWidth() + i5, (int) (q87Var.r(ld2Var.getCaptionLayout().f, sd2Var) + this.d + q87Var.f + q87Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            q87 q87Var2 = (q87) z00.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, q87Var2.e.getWidth() + i6, (int) (q87Var2.r(messageObject.B2, sd2Var) + this.d + q87Var2.f + q87Var2.e.getHeight()));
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
        gsb gsbVar;
        int i2;
        int M;
        q87 q87Var;
        int i3;
        int i4;
        int M2;
        r87 captionLayout;
        int i5;
        int M3;
        q87 q87Var2;
        int i6;
        int i7;
        int M4;
        rq9 rq9Var;
        jsb jsbVar;
        if (z) {
            gsbVar = this.X;
        } else {
            gsbVar = this.W;
        }
        ld2 ld2Var = (ld2) gsbVar;
        if (ld2Var == null) {
            sk2Var.d = null;
            return;
        }
        t87 messageObject = ld2Var.getMessageObject();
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
                rq9Var = messageObject.y2;
            } else {
                rq9Var = null;
            }
            if (rq9Var != null) {
                ArrayList arrayList = rq9Var.o;
                ArrayList arrayList2 = rq9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((jsb) arrayList2.get(i8)).a().getText().length();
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
                    sk2Var.d = ((jsb) arrayList2.get(i8)).a();
                    sk2Var.b = jsbVar.getY();
                    sk2Var.c = jsbVar.getX();
                    sk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            sk2Var.d = null;
        } else if (ld2Var.f2()) {
            ArrayList arrayList3 = ld2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                sk2Var.d = ((q87) arrayList3.get(0)).e;
                sk2Var.b = q87Var2.f;
                q87 q87Var3 = (q87) arrayList3.get(0);
                if (q87Var3.J) {
                    i6 = ol.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (q87Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                sk2Var.c = f;
                if (q87Var3.I && !q87Var3.J) {
                    if (q87Var3.V) {
                        M4 = ol.M(14.0f);
                    } else {
                        M4 = ol.M(8.0f);
                    }
                    sk2Var.c = f + M4;
                }
                sk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                q87 q87Var4 = (q87) arrayList3.get(i9);
                int i10 = i - q87Var4.n;
                if (i10 >= 0 && i10 <= q87Var4.e.getText().length()) {
                    sk2Var.d = q87Var4.e;
                    sk2Var.b = q87Var4.q(arrayList3) + q87Var4.f;
                    if (q87Var4.J) {
                        i5 = ol.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (q87Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    sk2Var.c = f2;
                    if (q87Var4.I && !q87Var4.J) {
                        if (q87Var4.V) {
                            M3 = ol.M(14.0f);
                        } else {
                            M3 = ol.M(8.0f);
                        }
                        sk2Var.c = f2 + M3;
                    }
                    sk2Var.a = q87Var4.n;
                    return;
                }
            }
            sk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                sk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                sk2Var.d = ((q87) messageObject.B2.get(0)).e;
                sk2Var.b = q87Var.f;
                q87 q87Var5 = (q87) messageObject.B2.get(0);
                if (q87Var5.J) {
                    i3 = ol.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (q87Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                sk2Var.c = f3;
                if (q87Var5.I && !q87Var5.J) {
                    if (q87Var5.V) {
                        M2 = ol.M(14.0f);
                    } else {
                        M2 = ol.M(8.0f);
                    }
                    sk2Var.c = f3 + M2;
                }
                sk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    q87 q87Var6 = (q87) messageObject.B2.get(i11);
                    int i12 = i - q87Var6.n;
                    if (i12 >= 0 && i12 <= q87Var6.e.getText().length()) {
                        sk2Var.d = q87Var6.e;
                        sk2Var.b = q87Var6.q(messageObject.B2) + q87Var6.f;
                        if (q87Var6.J) {
                            i2 = ol.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (q87Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        sk2Var.c = f4;
                        if (q87Var6.I && !q87Var6.J) {
                            if (q87Var6.V) {
                                M = ol.M(14.0f);
                            } else {
                                M = ol.M(8.0f);
                            }
                            sk2Var.c = f4 + M;
                        }
                        sk2Var.a = q87Var6.n;
                        return;
                    }
                }
                sk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.gsb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asb.j(int, int, int, int, gsb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        rq9 rq9Var;
        gsb gsbVar = this.W;
        if (gsbVar != null && ((ld2) gsbVar).getMessageObject() != null) {
            t87 messageObject = ((ld2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((ld2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((ld2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    rq9Var = messageObject.y2;
                } else {
                    rq9Var = null;
                }
                if (rq9Var != null) {
                    ArrayList arrayList = rq9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((jsb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((ld2) this.W).f2()) {
                layout = ((q87) ((ld2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((q87) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.gsb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asb.r(gsb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        gsb gsbVar = this.W;
        if (gsbVar != null && ((ld2) gsbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        gsb gsbVar2 = this.W;
        if (gsbVar2 != null) {
            if (this.s0 || this.t0) {
                ((ld2) gsbVar2).r2();
            }
        }
    }
}
