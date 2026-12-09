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
public abstract class qub extends bvb {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        wub wubVar;
        bt9 bt9Var;
        CharSequence q;
        String str;
        if (this.u0 && (wubVar = this.W) != null && ((vd2) wubVar).getMessageObject() != null && (bt9Var = ((vd2) this.W).getMessageObject().y2) != null && !bt9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = bt9Var.v(this.u, this.v);
            } catch (Exception e) {
                mf4.g(e, true);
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
        wub wubVar = this.W;
        if (wubVar != null && ((vd2) wubVar).z2() && !z) {
            vd2 vd2Var = (vd2) this.W;
            int f1 = vd2Var.getMessageObject().f1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(f1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            vd2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ly0(vd2Var, f1, (byte) 5));
            ofFloat.addListener(new od2(vd2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(f1, ofFloat);
        }
    }

    @Override
    public final void K(wub wubVar, wub wubVar2) {
        boolean z;
        vd2 vd2Var = (vd2) wubVar;
        vd2 vd2Var2 = (vd2) wubVar2;
        if (vd2Var2 != null && (vd2Var2.getMessageObject() == null || vd2Var2.getMessageObject().f1() == vd2Var.getMessageObject().f1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = vd2Var.getMessageObject().f1();
        try {
            int i = vd2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new l30((byte) 10, this, z));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            vd2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = bna.a;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(pa7 pa7Var) {
        try {
            int i = pa7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == pa7Var.f1()) {
            e(true);
        }
    }

    public final void W(pa7 pa7Var, ma7 ma7Var, Canvas canvas) {
        pa7 messageObject;
        wub wubVar = this.W;
        if (wubVar != null && ((vd2) wubVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((vd2) this.W).getMessageObject()) != null && messageObject.B2 != null && pa7Var.f1() == this.w) {
            int i = this.u;
            int i2 = ma7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, ma7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, ma7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean P3 = messageObject.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i5 = nwb.Mc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = nwb.lg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (ma7Var.J) {
                    i4 = bm.M(10.0f);
                } else if (ma7Var.I) {
                    i4 = bm.M(0.0f);
                }
                g(canvas, ma7Var.e, j, j2, true, true, i4);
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
            int i = nwb.Mc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = nwb.lg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(pa7 pa7Var, bt9 bt9Var, Canvas canvas) {
        zub zubVar;
        qub qubVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && bt9Var != null) {
            ArrayList arrayList = bt9Var.n;
            wub wubVar = this.W;
            if (wubVar != null && ((vd2) wubVar).getMessageObject() != null && ((vd2) this.W).getMessageObject().f1() == pa7Var.f1()) {
                boolean P3 = pa7Var.P3();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (P3) {
                    int i = nwb.Mc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = nwb.lg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((zub) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) bt9Var.o.get(i3)).intValue();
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
                            canvas.translate(zubVar.getX(), zubVar.getY());
                            qubVar = this;
                            canvas2 = canvas;
                            qubVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = qubVar;
                            canvas = canvas2;
                        }
                    }
                    qubVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = qubVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(vd2 vd2Var, int i, int i2) {
        boolean z;
        if (vd2Var == null) {
            return;
        }
        this.W = vd2Var;
        this.w = vd2Var.getMessageObject().f1();
        if (((vd2) this.W).getMessageObject().D == 36 && ((vd2) this.W).getMessageObject().y2 != null) {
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
        q9f q9fVar = this.D;
        if (q9fVar != null) {
            q9fVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        avb avbVar = this.C;
        if (avbVar != null) {
            avbVar.setVisibility(0);
        }
        S();
    }

    public final void a0(vd2 vd2Var) {
        ArrayList arrayList;
        bt9 bt9Var;
        this.X = vd2Var;
        pa7 messageObject = vd2Var.getMessageObject();
        ce2 ce2Var = vd2Var.xb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && vd2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, vd2Var.getDescriptionlayout().getWidth() + i, vd2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && vd2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, vd2Var.getFactCheckLayout().getWidth() + i2, vd2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (bt9Var = messageObject.y2) != null && !bt9Var.n.isEmpty()) {
            bt9 bt9Var2 = messageObject.y2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, bt9Var2.C + i3, bt9Var2.t() + i4);
        } else if (vd2Var.e2() && vd2Var.getCaptionLayout().f.size() > 0) {
            ma7 ma7Var = (ma7) k10.g(1, vd2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, ma7Var.e.getWidth() + i5, (int) (ma7Var.r(vd2Var.getCaptionLayout().f, ce2Var) + this.d + ma7Var.f + ma7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.B2) != null && arrayList.size() > 0) {
            ma7 ma7Var2 = (ma7) k10.g(1, messageObject.B2);
            int i6 = this.c;
            rect.set(i6, this.d, ma7Var2.e.getWidth() + i6, (int) (ma7Var2.r(messageObject.B2, ce2Var) + this.d + ma7Var2.f + ma7Var2.e.getHeight()));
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
        wub wubVar;
        int i2;
        int M;
        ma7 ma7Var;
        int i3;
        int i4;
        int M2;
        na7 captionLayout;
        int i5;
        int M3;
        ma7 ma7Var2;
        int i6;
        int i7;
        int M4;
        bt9 bt9Var;
        zub zubVar;
        if (z) {
            wubVar = this.X;
        } else {
            wubVar = this.W;
        }
        vd2 vd2Var = (vd2) wubVar;
        if (vd2Var == null) {
            bl2Var.d = null;
            return;
        }
        pa7 messageObject = vd2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            bl2Var.d = vd2Var.getDescriptionlayout();
            bl2Var.b = 0.0f;
            bl2Var.c = 0.0f;
            bl2Var.a = 0;
        } else if (this.s0) {
            bl2Var.d = vd2Var.getFactCheckLayout();
            bl2Var.b = 0.0f;
            bl2Var.c = 0.0f;
            bl2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                bt9Var = messageObject.y2;
            } else {
                bt9Var = null;
            }
            if (bt9Var != null) {
                ArrayList arrayList = bt9Var.o;
                ArrayList arrayList2 = bt9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((zub) arrayList2.get(i8)).a().getText().length();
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
                    bl2Var.d = ((zub) arrayList2.get(i8)).a();
                    bl2Var.b = zubVar.getY();
                    bl2Var.c = zubVar.getX();
                    bl2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            bl2Var.d = null;
        } else if (vd2Var.e2()) {
            ArrayList arrayList3 = vd2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                bl2Var.d = ((ma7) arrayList3.get(0)).e;
                bl2Var.b = ma7Var2.f;
                ma7 ma7Var3 = (ma7) arrayList3.get(0);
                if (ma7Var3.J) {
                    i6 = bm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (ma7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                bl2Var.c = f;
                if (ma7Var3.I && !ma7Var3.J) {
                    if (ma7Var3.V) {
                        M4 = bm.M(14.0f);
                    } else {
                        M4 = bm.M(8.0f);
                    }
                    bl2Var.c = f + M4;
                }
                bl2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                ma7 ma7Var4 = (ma7) arrayList3.get(i9);
                int i10 = i - ma7Var4.n;
                if (i10 >= 0 && i10 <= ma7Var4.e.getText().length()) {
                    bl2Var.d = ma7Var4.e;
                    bl2Var.b = ma7Var4.q(arrayList3) + ma7Var4.f;
                    if (ma7Var4.J) {
                        i5 = bm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (ma7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    bl2Var.c = f2;
                    if (ma7Var4.I && !ma7Var4.J) {
                        if (ma7Var4.V) {
                            M3 = bm.M(14.0f);
                        } else {
                            M3 = bm.M(8.0f);
                        }
                        bl2Var.c = f2 + M3;
                    }
                    bl2Var.a = ma7Var4.n;
                    return;
                }
            }
            bl2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.B2;
            if (arrayList4 == null) {
                bl2Var.d = null;
            } else if (arrayList4.size() == 1) {
                bl2Var.d = ((ma7) messageObject.B2.get(0)).e;
                bl2Var.b = ma7Var.f;
                ma7 ma7Var5 = (ma7) messageObject.B2.get(0);
                if (ma7Var5.J) {
                    i3 = bm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (ma7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.x2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                bl2Var.c = f3;
                if (ma7Var5.I && !ma7Var5.J) {
                    if (ma7Var5.V) {
                        M2 = bm.M(14.0f);
                    } else {
                        M2 = bm.M(8.0f);
                    }
                    bl2Var.c = f3 + M2;
                }
                bl2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.B2.size(); i11++) {
                    ma7 ma7Var6 = (ma7) messageObject.B2.get(i11);
                    int i12 = i - ma7Var6.n;
                    if (i12 >= 0 && i12 <= ma7Var6.e.getText().length()) {
                        bl2Var.d = ma7Var6.e;
                        bl2Var.b = ma7Var6.q(messageObject.B2) + ma7Var6.f;
                        if (ma7Var6.J) {
                            i2 = bm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (ma7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.x2)) - i2;
                        }
                        float f4 = -i8;
                        bl2Var.c = f4;
                        if (ma7Var6.I && !ma7Var6.J) {
                            if (ma7Var6.V) {
                                M = bm.M(14.0f);
                            } else {
                                M = bm.M(8.0f);
                            }
                            bl2Var.c = f4 + M;
                        }
                        bl2Var.a = ma7Var6.n;
                        return;
                    }
                }
                bl2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.wub r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qub.j(int, int, int, int, wub, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        bt9 bt9Var;
        wub wubVar = this.W;
        if (wubVar != null && ((vd2) wubVar).getMessageObject() != null) {
            pa7 messageObject = ((vd2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((vd2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((vd2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    bt9Var = messageObject.y2;
                } else {
                    bt9Var = null;
                }
                if (bt9Var != null) {
                    ArrayList arrayList = bt9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((zub) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((vd2) this.W).e2()) {
                layout = ((ma7) ((vd2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.B2;
                if (arrayList2 != null) {
                    layout = ((ma7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.wub r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qub.r(wub, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        wub wubVar = this.W;
        if (wubVar != null && ((vd2) wubVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        wub wubVar2 = this.W;
        if (wubVar2 != null) {
            if (this.s0 || this.t0) {
                ((vd2) wubVar2).q2();
            }
        }
    }
}
