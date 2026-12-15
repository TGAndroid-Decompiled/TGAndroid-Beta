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
public abstract class kwb extends vwb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        qwb qwbVar;
        gu9 gu9Var;
        CharSequence q;
        String str;
        if (this.u0 && (qwbVar = this.W) != null && ((yd2) qwbVar).getMessageObject() != null && (gu9Var = ((yd2) this.W).getMessageObject().y2) != null && !gu9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = gu9Var.v(this.u, this.v);
            } catch (Exception e) {
                cg4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                bm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        qwb qwbVar = this.W;
        if (qwbVar != null && ((yd2) qwbVar).B2() && !z) {
            yd2 yd2Var = (yd2) this.W;
            int f1 = yd2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            yd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ly0(yd2Var, f1, (byte) 5));
            ofFloat.addListener(new rd2(yd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(qwb qwbVar, qwb qwbVar2) {
        boolean z;
        yd2 yd2Var = (yd2) qwbVar;
        yd2 yd2Var2 = (yd2) qwbVar2;
        if (yd2Var2 != null && (yd2Var2.getMessageObject() == null || yd2Var2.getMessageObject().f1() == yd2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = yd2Var.getMessageObject().f1();
        try {
            int i = yd2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new k30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            yd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = joa.a;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(db7 db7Var) {
        try {
            int i = db7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == db7Var.f1()) {
            e(true);
        }
    }

    public final void W(db7 db7Var, ab7 ab7Var, Canvas canvas) {
        db7 messageObject;
        qwb qwbVar = this.W;
        if (qwbVar != null && ((yd2) qwbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((yd2) this.W).getMessageObject()) != null && messageObject.B2 != null && db7Var.f1() == this.w) {
            int i = this.u;
            int i2 = ab7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, ab7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, ab7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean Q3 = messageObject.Q3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Q3) {
                    int i5 = gyb.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = gyb.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (ab7Var.J) {
                    i4 = bm.M(10.0f);
                } else if (ab7Var.I) {
                    i4 = bm.M(0.0f);
                }
                g(canvas, ab7Var.e, j, j2, true, true, i4);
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
            int i = gyb.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = gyb.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(db7 db7Var, gu9 gu9Var, Canvas canvas) {
        twb twbVar;
        kwb kwbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && gu9Var != null) {
            ArrayList arrayList = gu9Var.n;
            qwb qwbVar = this.W;
            if (qwbVar != null && ((yd2) qwbVar).getMessageObject() != null && ((yd2) this.W).getMessageObject().f1() == db7Var.f1()) {
                boolean Q3 = db7Var.Q3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Q3) {
                    int i = gyb.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = gyb.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((twb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) gu9Var.o.get(i3)).intValue();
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
                            canvas.translate(twbVar.getX(), twbVar.getY());
                            kwbVar = this;
                            canvas2 = canvas;
                            kwbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = kwbVar;
                            canvas = canvas2;
                        }
                    }
                    kwbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = kwbVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(yd2 yd2Var, int i, int i2) {
        boolean z;
        if (yd2Var == null) {
            return;
        }
        this.W = yd2Var;
        this.w = yd2Var.getMessageObject().f1();
        if (((yd2) this.W).getMessageObject().D == 36 && ((yd2) this.W).getMessageObject().y2 != null) {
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
        pbf pbfVar = this.D;
        if (pbfVar != null) {
            pbfVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        uwb uwbVar = this.C;
        if (uwbVar != null) {
            uwbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(yd2 yd2Var) {
        ArrayList arrayList;
        gu9 gu9Var;
        this.X = yd2Var;
        db7 messageObject = yd2Var.getMessageObject();
        fe2 fe2Var = yd2Var.Ab;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && yd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, yd2Var.getDescriptionlayout().getWidth() + i, yd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && yd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, yd2Var.getFactCheckLayout().getWidth() + i2, yd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (gu9Var = messageObject.y2) != null && !gu9Var.n.isEmpty()) {
            gu9 gu9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, gu9Var2.C + i3, gu9Var2.t() + i4);
        } else if (yd2Var.g2() && yd2Var.getCaptionLayout().f.size() > 0) {
            ab7 ab7Var = (ab7) o40.h(1, yd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, ab7Var.e.getWidth() + i5, (int) (ab7Var.r(yd2Var.getCaptionLayout().f, fe2Var) + this.d + ab7Var.f + ab7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            ab7 ab7Var2 = (ab7) o40.h(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, ab7Var2.e.getWidth() + i6, (int) (ab7Var2.r(messageObject.B2, fe2Var) + this.d + ab7Var2.f + ab7Var2.e.getHeight()));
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
    public final void h(int i, nl2 nl2Var, boolean z) {
        qwb qwbVar;
        int i2;
        int M;
        ab7 ab7Var;
        int i3;
        int i4;
        int M2;
        bb7 captionLayout;
        int i5;
        int M3;
        ab7 ab7Var2;
        int i6;
        int i7;
        int M4;
        gu9 gu9Var;
        twb twbVar;
        if (z) {
            qwbVar = this.X;
        } else {
            qwbVar = this.W;
        }
        yd2 yd2Var = (yd2) qwbVar;
        if (yd2Var == null) {
            nl2Var.d = null;
            return;
        }
        db7 messageObject = yd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            nl2Var.d = yd2Var.getDescriptionlayout();
            nl2Var.b = 0.0f;
            nl2Var.c = 0.0f;
            nl2Var.a = 0;
        } else if (this.s0) {
            nl2Var.d = yd2Var.getFactCheckLayout();
            nl2Var.b = 0.0f;
            nl2Var.c = 0.0f;
            nl2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                gu9Var = messageObject.y2;
            } else {
                gu9Var = null;
            }
            if (gu9Var != null) {
                ArrayList arrayList = gu9Var.o;
                ArrayList arrayList2 = gu9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((twb) arrayList2.get(i8)).a().getText().length();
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
                    nl2Var.d = ((twb) arrayList2.get(i8)).a();
                    nl2Var.b = twbVar.getY();
                    nl2Var.c = twbVar.getX();
                    nl2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            nl2Var.d = null;
        } else if (yd2Var.g2()) {
            ArrayList arrayList3 = yd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                nl2Var.d = ((ab7) arrayList3.get(0)).e;
                nl2Var.b = ab7Var2.f;
                ab7 ab7Var3 = (ab7) arrayList3.get(0);
                if (ab7Var3.J) {
                    i6 = bm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (ab7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                nl2Var.c = f;
                if (ab7Var3.I && !ab7Var3.J) {
                    if (ab7Var3.V) {
                        M4 = bm.M(14.0f);
                    } else {
                        M4 = bm.M(8.0f);
                    }
                    nl2Var.c = f + M4;
                }
                nl2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                ab7 ab7Var4 = (ab7) arrayList3.get(i9);
                int i10 = i - ab7Var4.n;
                if (i10 >= 0 && i10 <= ab7Var4.e.getText().length()) {
                    nl2Var.d = ab7Var4.e;
                    nl2Var.b = ab7Var4.q(arrayList3) + ab7Var4.f;
                    if (ab7Var4.J) {
                        i5 = bm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (ab7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    nl2Var.c = f2;
                    if (ab7Var4.I && !ab7Var4.J) {
                        if (ab7Var4.V) {
                            M3 = bm.M(14.0f);
                        } else {
                            M3 = bm.M(8.0f);
                        }
                        nl2Var.c = f2 + M3;
                    }
                    nl2Var.a = ab7Var4.n;
                    return;
                }
            }
            nl2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                nl2Var.d = null;
            } else if (arrayList4.size() == 1) {
                nl2Var.d = ((ab7) messageObject.B2.get(0)).e;
                nl2Var.b = ab7Var.f;
                ab7 ab7Var5 = (ab7) messageObject.B2.get(0);
                if (ab7Var5.J) {
                    i3 = bm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (ab7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                nl2Var.c = f3;
                if (ab7Var5.I && !ab7Var5.J) {
                    if (ab7Var5.V) {
                        M2 = bm.M(14.0f);
                    } else {
                        M2 = bm.M(8.0f);
                    }
                    nl2Var.c = f3 + M2;
                }
                nl2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    ab7 ab7Var6 = (ab7) messageObject.B2.get(i11);
                    int i12 = i - ab7Var6.n;
                    if (i12 >= 0 && i12 <= ab7Var6.e.getText().length()) {
                        nl2Var.d = ab7Var6.e;
                        nl2Var.b = ab7Var6.q(messageObject.B2) + ab7Var6.f;
                        if (ab7Var6.J) {
                            i2 = bm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (ab7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        nl2Var.c = f4;
                        if (ab7Var6.I && !ab7Var6.J) {
                            if (ab7Var6.V) {
                                M = bm.M(14.0f);
                            } else {
                                M = bm.M(8.0f);
                            }
                            nl2Var.c = f4 + M;
                        }
                        nl2Var.a = ab7Var6.n;
                        return;
                    }
                }
                nl2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.qwb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kwb.j(int, int, int, int, qwb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        gu9 gu9Var;
        qwb qwbVar = this.W;
        if (qwbVar != null && ((yd2) qwbVar).getMessageObject() != null) {
            db7 messageObject = ((yd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((yd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((yd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    gu9Var = messageObject.y2;
                } else {
                    gu9Var = null;
                }
                if (gu9Var != null) {
                    ArrayList arrayList = gu9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((twb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((yd2) this.W).g2()) {
                layout = ((ab7) ((yd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((ab7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.qwb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kwb.r(qwb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        qwb qwbVar = this.W;
        if (qwbVar != null && ((yd2) qwbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        qwb qwbVar2 = this.W;
        if (qwbVar2 != null) {
            if (this.s0 || this.t0) {
                ((yd2) qwbVar2).s2();
            }
        }
    }
}
