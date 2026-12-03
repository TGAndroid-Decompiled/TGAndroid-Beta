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
        if (this.u0 && (gsbVar = this.W) != null && ((md2) gsbVar).getMessageObject() != null && (rq9Var = ((md2) this.W).getMessageObject().y2) != null && !rq9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = rq9Var.v(this.u, this.v);
            } catch (Exception e) {
                ve4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                pl.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        gsb gsbVar = this.W;
        if (gsbVar != null && ((md2) gsbVar).B2() && !z) {
            md2 md2Var = (md2) this.W;
            int f1 = md2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            md2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new by0(md2Var, f1, (byte) 5));
            ofFloat.addListener(new fd2(md2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(gsb gsbVar, gsb gsbVar2) {
        boolean z;
        md2 md2Var = (md2) gsbVar;
        md2 md2Var2 = (md2) gsbVar2;
        if (md2Var2 != null && (md2Var2.getMessageObject() == null || md2Var2.getMessageObject().f1() == md2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = md2Var.getMessageObject().f1();
        try {
            int i = md2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new b30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            md2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = mka.a;
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(u87 u87Var) {
        try {
            int i = u87Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == u87Var.f1()) {
            e(true);
        }
    }

    public final void W(u87 u87Var, r87 r87Var, Canvas canvas) {
        u87 messageObject;
        gsb gsbVar = this.W;
        if (gsbVar != null && ((md2) gsbVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((md2) this.W).getMessageObject()) != null && messageObject.B2 != null && u87Var.f1() == this.w) {
            int i = this.u;
            int i2 = r87Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, r87Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, r87Var.e.getText().length(), 0);
            if (j != j2) {
                boolean P3 = messageObject.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i5 = wtb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = wtb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (r87Var.J) {
                    i4 = pl.M(10.0f);
                } else if (r87Var.I) {
                    i4 = pl.M(0.0f);
                }
                g(canvas, r87Var.e, j, j2, true, true, i4);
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
            int i = wtb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = wtb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(u87 u87Var, rq9 rq9Var, Canvas canvas) {
        jsb jsbVar;
        asb asbVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && rq9Var != null) {
            ArrayList arrayList = rq9Var.n;
            gsb gsbVar = this.W;
            if (gsbVar != null && ((md2) gsbVar).getMessageObject() != null && ((md2) this.W).getMessageObject().f1() == u87Var.f1()) {
                boolean P3 = u87Var.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i = wtb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = wtb.lg;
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

    public final void Z(md2 md2Var, int i, int i2) {
        boolean z;
        if (md2Var == null) {
            return;
        }
        this.W = md2Var;
        this.w = md2Var.getMessageObject().f1();
        if (((md2) this.W).getMessageObject().D == 36 && ((md2) this.W).getMessageObject().y2 != null) {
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
        u6f u6fVar = this.D;
        if (u6fVar != null) {
            u6fVar.a(true);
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

    public final void a0(md2 md2Var) {
        ArrayList arrayList;
        rq9 rq9Var;
        this.X = md2Var;
        u87 messageObject = md2Var.getMessageObject();
        td2 td2Var = md2Var.yb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && md2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, md2Var.getDescriptionlayout().getWidth() + i, md2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && md2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, md2Var.getFactCheckLayout().getWidth() + i2, md2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (rq9Var = messageObject.y2) != null && !rq9Var.n.isEmpty()) {
            rq9 rq9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, rq9Var2.C + i3, rq9Var2.t() + i4);
        } else if (md2Var.f2() && md2Var.getCaptionLayout().f.size() > 0) {
            r87 r87Var = (r87) a10.g(1, md2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, r87Var.e.getWidth() + i5, (int) (r87Var.r(md2Var.getCaptionLayout().f, td2Var) + this.d + r87Var.f + r87Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            r87 r87Var2 = (r87) a10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, r87Var2.e.getWidth() + i6, (int) (r87Var2.r(messageObject.B2, td2Var) + this.d + r87Var2.f + r87Var2.e.getHeight()));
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
    public final void h(int i, tk2 tk2Var, boolean z) {
        gsb gsbVar;
        int i2;
        int M;
        r87 r87Var;
        int i3;
        int i4;
        int M2;
        s87 captionLayout;
        int i5;
        int M3;
        r87 r87Var2;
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
        md2 md2Var = (md2) gsbVar;
        if (md2Var == null) {
            tk2Var.d = null;
            return;
        }
        u87 messageObject = md2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            tk2Var.d = md2Var.getDescriptionlayout();
            tk2Var.b = 0.0f;
            tk2Var.c = 0.0f;
            tk2Var.a = 0;
        } else if (this.s0) {
            tk2Var.d = md2Var.getFactCheckLayout();
            tk2Var.b = 0.0f;
            tk2Var.c = 0.0f;
            tk2Var.a = 0;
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
                    tk2Var.d = ((jsb) arrayList2.get(i8)).a();
                    tk2Var.b = jsbVar.getY();
                    tk2Var.c = jsbVar.getX();
                    tk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            tk2Var.d = null;
        } else if (md2Var.f2()) {
            ArrayList arrayList3 = md2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                tk2Var.d = ((r87) arrayList3.get(0)).e;
                tk2Var.b = r87Var2.f;
                r87 r87Var3 = (r87) arrayList3.get(0);
                if (r87Var3.J) {
                    i6 = pl.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (r87Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                tk2Var.c = f;
                if (r87Var3.I && !r87Var3.J) {
                    if (r87Var3.V) {
                        M4 = pl.M(14.0f);
                    } else {
                        M4 = pl.M(8.0f);
                    }
                    tk2Var.c = f + M4;
                }
                tk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                r87 r87Var4 = (r87) arrayList3.get(i9);
                int i10 = i - r87Var4.n;
                if (i10 >= 0 && i10 <= r87Var4.e.getText().length()) {
                    tk2Var.d = r87Var4.e;
                    tk2Var.b = r87Var4.q(arrayList3) + r87Var4.f;
                    if (r87Var4.J) {
                        i5 = pl.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (r87Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    tk2Var.c = f2;
                    if (r87Var4.I && !r87Var4.J) {
                        if (r87Var4.V) {
                            M3 = pl.M(14.0f);
                        } else {
                            M3 = pl.M(8.0f);
                        }
                        tk2Var.c = f2 + M3;
                    }
                    tk2Var.a = r87Var4.n;
                    return;
                }
            }
            tk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                tk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                tk2Var.d = ((r87) messageObject.B2.get(0)).e;
                tk2Var.b = r87Var.f;
                r87 r87Var5 = (r87) messageObject.B2.get(0);
                if (r87Var5.J) {
                    i3 = pl.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (r87Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                tk2Var.c = f3;
                if (r87Var5.I && !r87Var5.J) {
                    if (r87Var5.V) {
                        M2 = pl.M(14.0f);
                    } else {
                        M2 = pl.M(8.0f);
                    }
                    tk2Var.c = f3 + M2;
                }
                tk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    r87 r87Var6 = (r87) messageObject.B2.get(i11);
                    int i12 = i - r87Var6.n;
                    if (i12 >= 0 && i12 <= r87Var6.e.getText().length()) {
                        tk2Var.d = r87Var6.e;
                        tk2Var.b = r87Var6.q(messageObject.B2) + r87Var6.f;
                        if (r87Var6.J) {
                            i2 = pl.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (r87Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        tk2Var.c = f4;
                        if (r87Var6.I && !r87Var6.J) {
                            if (r87Var6.V) {
                                M = pl.M(14.0f);
                            } else {
                                M = pl.M(8.0f);
                            }
                            tk2Var.c = f4 + M;
                        }
                        tk2Var.a = r87Var6.n;
                        return;
                    }
                }
                tk2Var.d = null;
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
        if (gsbVar != null && ((md2) gsbVar).getMessageObject() != null) {
            u87 messageObject = ((md2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((md2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((md2) this.W).getFactCheckLayout();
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
            } else if (((md2) this.W).f2()) {
                layout = ((r87) ((md2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((r87) arrayList2.get(0)).e;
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
        if (gsbVar != null && ((md2) gsbVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        gsb gsbVar2 = this.W;
        if (gsbVar2 != null) {
            if (this.s0 || this.t0) {
                ((md2) gsbVar2).r2();
            }
        }
    }
}
