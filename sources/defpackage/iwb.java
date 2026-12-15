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
public abstract class iwb extends twb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        owb owbVar;
        du9 du9Var;
        CharSequence q;
        String str;
        if (this.u0 && (owbVar = this.W) != null && ((yd2) owbVar).getMessageObject() != null && (du9Var = ((yd2) this.W).getMessageObject().y2) != null && !du9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = du9Var.v(this.u, this.v);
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
        owb owbVar = this.W;
        if (owbVar != null && ((yd2) owbVar).B2() && !z) {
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
    public final void K(owb owbVar, owb owbVar2) {
        boolean z;
        yd2 yd2Var = (yd2) owbVar;
        yd2 yd2Var2 = (yd2) owbVar2;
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
        boolean z2 = hoa.a;
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(bb7 bb7Var) {
        try {
            int i = bb7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == bb7Var.f1()) {
            e(true);
        }
    }

    public final void W(bb7 bb7Var, ya7 ya7Var, Canvas canvas) {
        bb7 messageObject;
        owb owbVar = this.W;
        if (owbVar != null && ((yd2) owbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((yd2) this.W).getMessageObject()) != null && messageObject.B2 != null && bb7Var.f1() == this.w) {
            int i = this.u;
            int i2 = ya7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, ya7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, ya7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean Q3 = messageObject.Q3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Q3) {
                    int i5 = eyb.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = eyb.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (ya7Var.J) {
                    i4 = bm.M(10.0f);
                } else if (ya7Var.I) {
                    i4 = bm.M(0.0f);
                }
                g(canvas, ya7Var.e, j, j2, true, true, i4);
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
            int i = eyb.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = eyb.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(bb7 bb7Var, du9 du9Var, Canvas canvas) {
        rwb rwbVar;
        iwb iwbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && du9Var != null) {
            ArrayList arrayList = du9Var.n;
            owb owbVar = this.W;
            if (owbVar != null && ((yd2) owbVar).getMessageObject() != null && ((yd2) this.W).getMessageObject().f1() == bb7Var.f1()) {
                boolean Q3 = bb7Var.Q3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (Q3) {
                    int i = eyb.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = eyb.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((rwb) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) du9Var.o.get(i3)).intValue();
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
                            canvas.translate(rwbVar.getX(), rwbVar.getY());
                            iwbVar = this;
                            canvas2 = canvas;
                            iwbVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = iwbVar;
                            canvas = canvas2;
                        }
                    }
                    iwbVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = iwbVar;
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
        nbf nbfVar = this.D;
        if (nbfVar != null) {
            nbfVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        swb swbVar = this.C;
        if (swbVar != null) {
            swbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(yd2 yd2Var) {
        ArrayList arrayList;
        du9 du9Var;
        this.X = yd2Var;
        bb7 messageObject = yd2Var.getMessageObject();
        fe2 fe2Var = yd2Var.Ab;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && yd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, yd2Var.getDescriptionlayout().getWidth() + i, yd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && yd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, yd2Var.getFactCheckLayout().getWidth() + i2, yd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (du9Var = messageObject.y2) != null && !du9Var.n.isEmpty()) {
            du9 du9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, du9Var2.C + i3, du9Var2.t() + i4);
        } else if (yd2Var.g2() && yd2Var.getCaptionLayout().f.size() > 0) {
            ya7 ya7Var = (ya7) o40.h(1, yd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, ya7Var.e.getWidth() + i5, (int) (ya7Var.r(yd2Var.getCaptionLayout().f, fe2Var) + this.d + ya7Var.f + ya7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            ya7 ya7Var2 = (ya7) o40.h(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, ya7Var2.e.getWidth() + i6, (int) (ya7Var2.r(messageObject.B2, fe2Var) + this.d + ya7Var2.f + ya7Var2.e.getHeight()));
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
        owb owbVar;
        int i2;
        int M;
        ya7 ya7Var;
        int i3;
        int i4;
        int M2;
        za7 captionLayout;
        int i5;
        int M3;
        ya7 ya7Var2;
        int i6;
        int i7;
        int M4;
        du9 du9Var;
        rwb rwbVar;
        if (z) {
            owbVar = this.X;
        } else {
            owbVar = this.W;
        }
        yd2 yd2Var = (yd2) owbVar;
        if (yd2Var == null) {
            nl2Var.d = null;
            return;
        }
        bb7 messageObject = yd2Var.getMessageObject();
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
                du9Var = messageObject.y2;
            } else {
                du9Var = null;
            }
            if (du9Var != null) {
                ArrayList arrayList = du9Var.o;
                ArrayList arrayList2 = du9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((rwb) arrayList2.get(i8)).a().getText().length();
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
                    nl2Var.d = ((rwb) arrayList2.get(i8)).a();
                    nl2Var.b = rwbVar.getY();
                    nl2Var.c = rwbVar.getX();
                    nl2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            nl2Var.d = null;
        } else if (yd2Var.g2()) {
            ArrayList arrayList3 = yd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                nl2Var.d = ((ya7) arrayList3.get(0)).e;
                nl2Var.b = ya7Var2.f;
                ya7 ya7Var3 = (ya7) arrayList3.get(0);
                if (ya7Var3.J) {
                    i6 = bm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (ya7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                nl2Var.c = f;
                if (ya7Var3.I && !ya7Var3.J) {
                    if (ya7Var3.V) {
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
                ya7 ya7Var4 = (ya7) arrayList3.get(i9);
                int i10 = i - ya7Var4.n;
                if (i10 >= 0 && i10 <= ya7Var4.e.getText().length()) {
                    nl2Var.d = ya7Var4.e;
                    nl2Var.b = ya7Var4.q(arrayList3) + ya7Var4.f;
                    if (ya7Var4.J) {
                        i5 = bm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (ya7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    nl2Var.c = f2;
                    if (ya7Var4.I && !ya7Var4.J) {
                        if (ya7Var4.V) {
                            M3 = bm.M(14.0f);
                        } else {
                            M3 = bm.M(8.0f);
                        }
                        nl2Var.c = f2 + M3;
                    }
                    nl2Var.a = ya7Var4.n;
                    return;
                }
            }
            nl2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                nl2Var.d = null;
            } else if (arrayList4.size() == 1) {
                nl2Var.d = ((ya7) messageObject.B2.get(0)).e;
                nl2Var.b = ya7Var.f;
                ya7 ya7Var5 = (ya7) messageObject.B2.get(0);
                if (ya7Var5.J) {
                    i3 = bm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (ya7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                nl2Var.c = f3;
                if (ya7Var5.I && !ya7Var5.J) {
                    if (ya7Var5.V) {
                        M2 = bm.M(14.0f);
                    } else {
                        M2 = bm.M(8.0f);
                    }
                    nl2Var.c = f3 + M2;
                }
                nl2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    ya7 ya7Var6 = (ya7) messageObject.B2.get(i11);
                    int i12 = i - ya7Var6.n;
                    if (i12 >= 0 && i12 <= ya7Var6.e.getText().length()) {
                        nl2Var.d = ya7Var6.e;
                        nl2Var.b = ya7Var6.q(messageObject.B2) + ya7Var6.f;
                        if (ya7Var6.J) {
                            i2 = bm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (ya7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        nl2Var.c = f4;
                        if (ya7Var6.I && !ya7Var6.J) {
                            if (ya7Var6.V) {
                                M = bm.M(14.0f);
                            } else {
                                M = bm.M(8.0f);
                            }
                            nl2Var.c = f4 + M;
                        }
                        nl2Var.a = ya7Var6.n;
                        return;
                    }
                }
                nl2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.owb r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwb.j(int, int, int, int, owb, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        du9 du9Var;
        owb owbVar = this.W;
        if (owbVar != null && ((yd2) owbVar).getMessageObject() != null) {
            bb7 messageObject = ((yd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((yd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((yd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    du9Var = messageObject.y2;
                } else {
                    du9Var = null;
                }
                if (du9Var != null) {
                    ArrayList arrayList = du9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((rwb) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((yd2) this.W).g2()) {
                layout = ((ya7) ((yd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((ya7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.owb r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iwb.r(owb, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        owb owbVar = this.W;
        if (owbVar != null && ((yd2) owbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        owb owbVar2 = this.W;
        if (owbVar2 != null) {
            if (this.s0 || this.t0) {
                ((yd2) owbVar2).s2();
            }
        }
    }
}
