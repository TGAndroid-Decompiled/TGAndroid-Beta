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
public abstract class bte extends mte {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        hte hteVar;
        fp9 fp9Var;
        CharSequence q;
        String str;
        if (this.u0 && (hteVar = this.W) != null && ((hc2) hteVar).getMessageObject() != null && (fp9Var = ((hc2) this.W).getMessageObject().z2) != null && !fp9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = fp9Var.v(this.u, this.v);
            } catch (Exception e) {
                qe4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                pm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        hte hteVar = this.W;
        if (hteVar != null && ((hc2) hteVar).N2() && !z) {
            hc2 hc2Var = (hc2) this.W;
            int j1 = hc2Var.getMessageObject().j1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(j1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            hc2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new iy0(hc2Var, j1, (byte) 4));
            ofFloat.addListener(new tb2(hc2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(j1, ofFloat);
        }
    }

    @Override
    public final void K(hte hteVar, hte hteVar2) {
        boolean z;
        hc2 hc2Var = (hc2) hteVar;
        hc2 hc2Var2 = (hc2) hteVar2;
        if (hc2Var2 != null && (hc2Var2.getMessageObject() == null || hc2Var2.getMessageObject().j1() == hc2Var.getMessageObject().j1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = hc2Var.getMessageObject().j1();
        try {
            int i = hc2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new z30(this, z, (byte) 10));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            hc2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = oia.a;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(z77 z77Var) {
        try {
            int i = z77Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == z77Var.j1()) {
            e(true);
        }
    }

    public final void W(z77 z77Var, w77 w77Var, Canvas canvas) {
        z77 messageObject;
        hte hteVar = this.W;
        if (hteVar != null && ((hc2) hteVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((hc2) this.W).getMessageObject()) != null && messageObject.C2 != null && z77Var.j1() == this.w) {
            int i = this.u;
            int i2 = w77Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, w77Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, w77Var.e.getText().length(), 0);
            if (j != j2) {
                boolean c4 = messageObject.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i5 = ave.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = ave.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (w77Var.M) {
                    i4 = pm.M(10.0f);
                } else if (w77Var.L) {
                    i4 = pm.M(0.0f);
                }
                g(canvas, w77Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void X(z77 z77Var, w77 w77Var, Canvas canvas) {
        hte hteVar;
        if (z77Var != null && !this.q0 && !this.s0 && !this.u0 && (hteVar = this.W) != null && ((hc2) hteVar).getMessageObject() != null && ((hc2) this.W).getMessageObject().j1() == z77Var.j1()) {
            int i = this.u;
            int i2 = w77Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, w77Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, w77Var.e.getText().length(), 0);
            if (j != j2) {
                boolean c4 = z77Var.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i5 = ave.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = ave.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (w77Var.M) {
                    i4 = pm.M(10.0f);
                } else if (w77Var.L) {
                    i4 = pm.M(0.0f);
                }
                g(canvas, w77Var.e, j, j2, true, true, i4);
            }
        }
    }

    public final void Y(boolean z, StaticLayout staticLayout, Canvas canvas) {
        if (!this.q0) {
            return;
        }
        Paint paint = this.p;
        Paint paint2 = this.o;
        if (z) {
            int i = ave.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = ave.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Z(z77 z77Var, fp9 fp9Var, Canvas canvas) {
        kte kteVar;
        bte bteVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && fp9Var != null) {
            ArrayList arrayList = fp9Var.n;
            hte hteVar = this.W;
            if (hteVar != null && ((hc2) hteVar).getMessageObject() != null && ((hc2) this.W).getMessageObject().j1() == z77Var.j1()) {
                boolean c4 = z77Var.c4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (c4) {
                    int i = ave.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = ave.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((kte) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) fp9Var.o.get(i3)).intValue();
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
                            canvas.translate(kteVar.getX(), kteVar.getY());
                            bteVar = this;
                            canvas2 = canvas;
                            bteVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = bteVar;
                            canvas = canvas2;
                        }
                    }
                    bteVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = bteVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void a0(hc2 hc2Var, int i, int i2) {
        boolean z;
        if (hc2Var == null) {
            return;
        }
        this.W = hc2Var;
        this.w = hc2Var.getMessageObject().j1();
        if (((hc2) this.W).getMessageObject().D == 36 && ((hc2) this.W).getMessageObject().z2 != null) {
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
        oci ociVar = this.D;
        if (ociVar != null) {
            ociVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        lte lteVar = this.C;
        if (lteVar != null) {
            lteVar.setVisibility(0);
        }
        S();
    }

    public final void b0(hc2 hc2Var) {
        ArrayList arrayList;
        fp9 fp9Var;
        this.X = hc2Var;
        z77 messageObject = hc2Var.getMessageObject();
        nc2 nc2Var = hc2Var.Vb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && hc2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, hc2Var.getDescriptionlayout().getWidth() + i, hc2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && hc2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, hc2Var.getFactCheckLayout().getWidth() + i2, hc2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (fp9Var = messageObject.z2) != null && !fp9Var.n.isEmpty()) {
            fp9 fp9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, fp9Var2.C + i3, fp9Var2.t() + i4);
        } else if (hc2Var.o2() && hc2Var.getCaptionLayout().f.size() > 0) {
            w77 w77Var = (w77) c50.g(1, hc2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, w77Var.e.getWidth() + i5, (int) (w77Var.t(hc2Var.getCaptionLayout().f, nc2Var) + this.d + w77Var.f + w77Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            w77 w77Var2 = (w77) c50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, w77Var2.e.getWidth() + i6, (int) (w77Var2.t(messageObject.C2, nc2Var) + this.d + w77Var2.f + w77Var2.e.getHeight()));
        } else {
            this.X = null;
        }
    }

    public final void c0(int i, int i2) {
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
    public final void h(int i, kj2 kj2Var, boolean z) {
        hte hteVar;
        int i2;
        int M;
        w77 w77Var;
        int i3;
        int i4;
        int M2;
        x77 captionLayout;
        int i5;
        int M3;
        w77 w77Var2;
        int i6;
        int i7;
        int M4;
        fp9 fp9Var;
        kte kteVar;
        if (z) {
            hteVar = this.X;
        } else {
            hteVar = this.W;
        }
        hc2 hc2Var = (hc2) hteVar;
        if (hc2Var == null) {
            kj2Var.d = null;
            return;
        }
        z77 messageObject = hc2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            kj2Var.d = hc2Var.getDescriptionlayout();
            kj2Var.b = 0.0f;
            kj2Var.c = 0.0f;
            kj2Var.a = 0;
        } else if (this.s0) {
            kj2Var.d = hc2Var.getFactCheckLayout();
            kj2Var.b = 0.0f;
            kj2Var.c = 0.0f;
            kj2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                fp9Var = messageObject.z2;
            } else {
                fp9Var = null;
            }
            if (fp9Var != null) {
                ArrayList arrayList = fp9Var.o;
                ArrayList arrayList2 = fp9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((kte) arrayList2.get(i8)).a().getText().length();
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
                    kj2Var.d = ((kte) arrayList2.get(i8)).a();
                    kj2Var.b = kteVar.getY();
                    kj2Var.c = kteVar.getX();
                    kj2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            kj2Var.d = null;
        } else if (hc2Var.o2()) {
            ArrayList arrayList3 = hc2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                kj2Var.d = ((w77) arrayList3.get(0)).e;
                kj2Var.b = w77Var2.f;
                w77 w77Var3 = (w77) arrayList3.get(0);
                if (w77Var3.M) {
                    i6 = pm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (w77Var3.p()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                kj2Var.c = f;
                if (w77Var3.L && !w77Var3.M) {
                    if (w77Var3.Y) {
                        M4 = pm.M(14.0f);
                    } else {
                        M4 = pm.M(8.0f);
                    }
                    kj2Var.c = f + M4;
                }
                kj2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                w77 w77Var4 = (w77) arrayList3.get(i9);
                int i10 = i - w77Var4.n;
                if (i10 >= 0 && i10 <= w77Var4.e.getText().length()) {
                    kj2Var.d = w77Var4.e;
                    kj2Var.b = w77Var4.s(arrayList3) + w77Var4.f;
                    if (w77Var4.M) {
                        i5 = pm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (w77Var4.p()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    kj2Var.c = f2;
                    if (w77Var4.L && !w77Var4.M) {
                        if (w77Var4.Y) {
                            M3 = pm.M(14.0f);
                        } else {
                            M3 = pm.M(8.0f);
                        }
                        kj2Var.c = f2 + M3;
                    }
                    kj2Var.a = w77Var4.n;
                    return;
                }
            }
            kj2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                kj2Var.d = null;
            } else if (arrayList4.size() == 1) {
                kj2Var.d = ((w77) messageObject.C2.get(0)).e;
                kj2Var.b = w77Var.f;
                w77 w77Var5 = (w77) messageObject.C2.get(0);
                if (w77Var5.M) {
                    i3 = pm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (w77Var5.p()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                kj2Var.c = f3;
                if (w77Var5.L && !w77Var5.M) {
                    if (w77Var5.Y) {
                        M2 = pm.M(14.0f);
                    } else {
                        M2 = pm.M(8.0f);
                    }
                    kj2Var.c = f3 + M2;
                }
                kj2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    w77 w77Var6 = (w77) messageObject.C2.get(i11);
                    int i12 = i - w77Var6.n;
                    if (i12 >= 0 && i12 <= w77Var6.e.getText().length()) {
                        kj2Var.d = w77Var6.e;
                        kj2Var.b = w77Var6.s(messageObject.C2) + w77Var6.f;
                        if (w77Var6.M) {
                            i2 = pm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (w77Var6.p()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        kj2Var.c = f4;
                        if (w77Var6.L && !w77Var6.M) {
                            if (w77Var6.Y) {
                                M = pm.M(14.0f);
                            } else {
                                M = pm.M(8.0f);
                            }
                            kj2Var.c = f4 + M;
                        }
                        kj2Var.a = w77Var6.n;
                        return;
                    }
                }
                kj2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.hte r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bte.j(int, int, int, int, hte, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        fp9 fp9Var;
        hte hteVar = this.W;
        if (hteVar != null && ((hc2) hteVar).getMessageObject() != null) {
            z77 messageObject = ((hc2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((hc2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((hc2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    fp9Var = messageObject.z2;
                } else {
                    fp9Var = null;
                }
                if (fp9Var != null) {
                    ArrayList arrayList = fp9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((kte) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((hc2) this.W).o2()) {
                layout = ((w77) ((hc2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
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
    public final java.lang.CharSequence r(defpackage.hte r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bte.r(hte, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        hte hteVar = this.W;
        if (hteVar != null && ((hc2) hteVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        hte hteVar2 = this.W;
        if (hteVar2 != null) {
            if (this.s0 || this.t0) {
                ((hc2) hteVar2).B2();
            }
        }
    }
}
