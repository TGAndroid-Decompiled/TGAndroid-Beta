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
public abstract class mub extends xub {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        sub subVar;
        us9 us9Var;
        CharSequence q;
        String str;
        if (this.u0 && (subVar = this.W) != null && ((td2) subVar).getMessageObject() != null && (us9Var = ((td2) this.W).getMessageObject().y2) != null && !us9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = us9Var.v(this.u, this.v);
            } catch (Exception e) {
                lf4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                am.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        sub subVar = this.W;
        if (subVar != null && ((td2) subVar).C2() && !z) {
            td2 td2Var = (td2) this.W;
            int f1 = td2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            td2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ly0(td2Var, f1, (byte) 5));
            ofFloat.addListener(new md2(td2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(sub subVar, sub subVar2) {
        boolean z;
        td2 td2Var = (td2) subVar;
        td2 td2Var2 = (td2) subVar2;
        if (td2Var2 != null && (td2Var2.getMessageObject() == null || td2Var2.getMessageObject().f1() == td2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = td2Var.getMessageObject().f1();
        try {
            int i = td2Var.getMessageObject().k.edit_date;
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
            td2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = uma.a;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(ca7 ca7Var) {
        try {
            int i = ca7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == ca7Var.f1()) {
            e(true);
        }
    }

    public final void W(ca7 ca7Var, z97 z97Var, Canvas canvas) {
        ca7 messageObject;
        sub subVar = this.W;
        if (subVar != null && ((td2) subVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((td2) this.W).getMessageObject()) != null && messageObject.B2 != null && ca7Var.f1() == this.w) {
            int i = this.u;
            int i2 = z97Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, z97Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, z97Var.e.getText().length(), 0);
            if (j != j2) {
                boolean P3 = messageObject.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i5 = jwb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = jwb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (z97Var.J) {
                    i4 = am.M(10.0f);
                } else if (z97Var.I) {
                    i4 = am.M(0.0f);
                }
                g(canvas, z97Var.e, j, j2, true, true, i4);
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
            int i = jwb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = jwb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(ca7 ca7Var, us9 us9Var, Canvas canvas) {
        vub vubVar;
        mub mubVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && us9Var != null) {
            ArrayList arrayList = us9Var.n;
            sub subVar = this.W;
            if (subVar != null && ((td2) subVar).getMessageObject() != null && ((td2) this.W).getMessageObject().f1() == ca7Var.f1()) {
                boolean P3 = ca7Var.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i = jwb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = jwb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((vub) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) us9Var.o.get(i3)).intValue();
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
                            canvas.translate(vubVar.getX(), vubVar.getY());
                            mubVar = this;
                            canvas2 = canvas;
                            mubVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = mubVar;
                            canvas = canvas2;
                        }
                    }
                    mubVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = mubVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(td2 td2Var, int i, int i2) {
        boolean z;
        if (td2Var == null) {
            return;
        }
        this.W = td2Var;
        this.w = td2Var.getMessageObject().f1();
        if (((td2) this.W).getMessageObject().D == 36 && ((td2) this.W).getMessageObject().y2 != null) {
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
        h9f h9fVar = this.D;
        if (h9fVar != null) {
            h9fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        wub wubVar = this.C;
        if (wubVar != null) {
            wubVar.setVisibility(0);
        }
        S();
    }

    public final void a0(td2 td2Var) {
        ArrayList arrayList;
        us9 us9Var;
        this.X = td2Var;
        ca7 messageObject = td2Var.getMessageObject();
        ae2 ae2Var = td2Var.xb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && td2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, td2Var.getDescriptionlayout().getWidth() + i, td2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && td2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, td2Var.getFactCheckLayout().getWidth() + i2, td2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (us9Var = messageObject.y2) != null && !us9Var.n.isEmpty()) {
            us9 us9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, us9Var2.C + i3, us9Var2.t() + i4);
        } else if (td2Var.h2() && td2Var.getCaptionLayout().f.size() > 0) {
            z97 z97Var = (z97) j10.g(1, td2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, z97Var.e.getWidth() + i5, (int) (z97Var.r(td2Var.getCaptionLayout().f, ae2Var) + this.d + z97Var.f + z97Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            z97 z97Var2 = (z97) j10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, z97Var2.e.getWidth() + i6, (int) (z97Var2.r(messageObject.B2, ae2Var) + this.d + z97Var2.f + z97Var2.e.getHeight()));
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
    public final void h(int i, bl2 bl2Var, boolean z) {
        sub subVar;
        int i2;
        int M;
        z97 z97Var;
        int i3;
        int i4;
        int M2;
        aa7 captionLayout;
        int i5;
        int M3;
        z97 z97Var2;
        int i6;
        int i7;
        int M4;
        us9 us9Var;
        vub vubVar;
        if (z) {
            subVar = this.X;
        } else {
            subVar = this.W;
        }
        td2 td2Var = (td2) subVar;
        if (td2Var == null) {
            bl2Var.d = null;
            return;
        }
        ca7 messageObject = td2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            bl2Var.d = td2Var.getDescriptionlayout();
            bl2Var.b = 0.0f;
            bl2Var.c = 0.0f;
            bl2Var.a = 0;
        } else if (this.s0) {
            bl2Var.d = td2Var.getFactCheckLayout();
            bl2Var.b = 0.0f;
            bl2Var.c = 0.0f;
            bl2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                us9Var = messageObject.y2;
            } else {
                us9Var = null;
            }
            if (us9Var != null) {
                ArrayList arrayList = us9Var.o;
                ArrayList arrayList2 = us9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((vub) arrayList2.get(i8)).a().getText().length();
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
                    bl2Var.d = ((vub) arrayList2.get(i8)).a();
                    bl2Var.b = vubVar.getY();
                    bl2Var.c = vubVar.getX();
                    bl2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            bl2Var.d = null;
        } else if (td2Var.h2()) {
            ArrayList arrayList3 = td2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                bl2Var.d = ((z97) arrayList3.get(0)).e;
                bl2Var.b = z97Var2.f;
                z97 z97Var3 = (z97) arrayList3.get(0);
                if (z97Var3.J) {
                    i6 = am.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (z97Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                bl2Var.c = f;
                if (z97Var3.I && !z97Var3.J) {
                    if (z97Var3.V) {
                        M4 = am.M(14.0f);
                    } else {
                        M4 = am.M(8.0f);
                    }
                    bl2Var.c = f + M4;
                }
                bl2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                z97 z97Var4 = (z97) arrayList3.get(i9);
                int i10 = i - z97Var4.n;
                if (i10 >= 0 && i10 <= z97Var4.e.getText().length()) {
                    bl2Var.d = z97Var4.e;
                    bl2Var.b = z97Var4.q(arrayList3) + z97Var4.f;
                    if (z97Var4.J) {
                        i5 = am.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (z97Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    bl2Var.c = f2;
                    if (z97Var4.I && !z97Var4.J) {
                        if (z97Var4.V) {
                            M3 = am.M(14.0f);
                        } else {
                            M3 = am.M(8.0f);
                        }
                        bl2Var.c = f2 + M3;
                    }
                    bl2Var.a = z97Var4.n;
                    return;
                }
            }
            bl2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                bl2Var.d = null;
            } else if (arrayList4.size() == 1) {
                bl2Var.d = ((z97) messageObject.B2.get(0)).e;
                bl2Var.b = z97Var.f;
                z97 z97Var5 = (z97) messageObject.B2.get(0);
                if (z97Var5.J) {
                    i3 = am.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (z97Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                bl2Var.c = f3;
                if (z97Var5.I && !z97Var5.J) {
                    if (z97Var5.V) {
                        M2 = am.M(14.0f);
                    } else {
                        M2 = am.M(8.0f);
                    }
                    bl2Var.c = f3 + M2;
                }
                bl2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    z97 z97Var6 = (z97) messageObject.B2.get(i11);
                    int i12 = i - z97Var6.n;
                    if (i12 >= 0 && i12 <= z97Var6.e.getText().length()) {
                        bl2Var.d = z97Var6.e;
                        bl2Var.b = z97Var6.q(messageObject.B2) + z97Var6.f;
                        if (z97Var6.J) {
                            i2 = am.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (z97Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        bl2Var.c = f4;
                        if (z97Var6.I && !z97Var6.J) {
                            if (z97Var6.V) {
                                M = am.M(14.0f);
                            } else {
                                M = am.M(8.0f);
                            }
                            bl2Var.c = f4 + M;
                        }
                        bl2Var.a = z97Var6.n;
                        return;
                    }
                }
                bl2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.sub r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mub.j(int, int, int, int, sub, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        us9 us9Var;
        sub subVar = this.W;
        if (subVar != null && ((td2) subVar).getMessageObject() != null) {
            ca7 messageObject = ((td2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((td2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((td2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    us9Var = messageObject.y2;
                } else {
                    us9Var = null;
                }
                if (us9Var != null) {
                    ArrayList arrayList = us9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((vub) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((td2) this.W).h2()) {
                layout = ((z97) ((td2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((z97) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.sub r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mub.r(sub, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        sub subVar = this.W;
        if (subVar != null && ((td2) subVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        sub subVar2 = this.W;
        if (subVar2 != null) {
            if (this.s0 || this.t0) {
                ((td2) subVar2).t2();
            }
        }
    }
}
