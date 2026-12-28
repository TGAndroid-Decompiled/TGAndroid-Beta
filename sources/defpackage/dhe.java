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
public abstract class dhe extends ohe {
    public final SparseArray p0 = new SparseArray();
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public boolean v0;

    @Override
    public final boolean B() {
        jhe jheVar;
        ft9 ft9Var;
        CharSequence q;
        String str;
        if (this.u0 && (jheVar = this.W) != null && ((od2) jheVar).getMessageObject() != null && (ft9Var = ((od2) this.W).getMessageObject().z2) != null && !ft9Var.n.isEmpty() && (q = q()) != null && q.length() != 0) {
            try {
                str = ft9Var.v(this.u, this.v);
            } catch (Exception e) {
                tg4.g(e, true);
                str = null;
            }
            if (str != null && str.length() != 0) {
                nm.f(q, str);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void D(boolean z) {
        jhe jheVar = this.W;
        if (jheVar != null && ((od2) jheVar).L2() && !z) {
            od2 od2Var = (od2) this.W;
            int j1 = od2Var.getMessageObject().j1();
            SparseArray sparseArray = this.p0;
            Animator animator = (Animator) sparseArray.get(j1);
            if (animator != null) {
                animator.removeAllListeners();
                animator.cancel();
            }
            od2Var.setSelectedBackgroundProgress(0.01f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.01f, 1.0f);
            ofFloat.addUpdateListener(new ty0(od2Var, j1, (byte) 4));
            ofFloat.addListener(new ad2(od2Var, (byte) 1));
            ofFloat.setDuration(300L);
            ofFloat.start();
            sparseArray.put(j1, ofFloat);
        }
    }

    @Override
    public final void K(jhe jheVar, jhe jheVar2) {
        boolean z;
        od2 od2Var = (od2) jheVar;
        od2 od2Var2 = (od2) jheVar2;
        if (od2Var2 != null && (od2Var2.getMessageObject() == null || od2Var2.getMessageObject().j1() == od2Var.getMessageObject().j1())) {
            z = false;
        } else {
            z = true;
        }
        this.w = od2Var.getMessageObject().j1();
        try {
            int i = od2Var.getMessageObject().k.edit_date;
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
        ofFloat.addUpdateListener(new e40(this, z, (byte) 10));
        ofFloat.setDuration(250L);
        ofFloat.start();
        sparseArray.put(this.w, ofFloat);
        if (!z) {
            od2Var.setSelectedBackgroundProgress(0.0f);
        }
        boolean z2 = fna.a;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putInt("textSelectionHintShows", 3);
        edit.apply();
    }

    public final void V(xa7 xa7Var) {
        try {
            int i = xa7Var.k.edit_date;
        } catch (Exception unused) {
        }
        if (this.w == xa7Var.j1()) {
            e(true);
        }
    }

    public final void W(xa7 xa7Var, ta7 ta7Var, Canvas canvas) {
        xa7 messageObject;
        jhe jheVar = this.W;
        if (jheVar != null && ((od2) jheVar).getMessageObject() != null && !this.q0 && !this.s0 && !this.u0 && (messageObject = ((od2) this.W).getMessageObject()) != null && messageObject.C2 != null && xa7Var.j1() == this.w) {
            int i = this.u;
            int i2 = ta7Var.n;
            int i3 = this.v - i2;
            int i4 = 0;
            int j = Utilities.j(i - i2, ta7Var.e.getText().length(), 0);
            int j2 = Utilities.j(i3, ta7Var.e.getText().length(), 0);
            if (j != j2) {
                boolean b4 = messageObject.b4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (b4) {
                    int i5 = aje.Gc;
                    paint2.setColor(s(i5));
                    paint.setColor(s(i5));
                } else {
                    int i6 = aje.fg;
                    paint2.setColor(s(i6));
                    paint.setColor(s(i6));
                }
                if (ta7Var.M) {
                    i4 = nm.M(10.0f);
                } else if (ta7Var.L) {
                    i4 = nm.M(0.0f);
                }
                g(canvas, ta7Var.e, j, j2, true, true, i4);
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
            int i = aje.Gc;
            paint2.setColor(s(i));
            paint.setColor(s(i));
        } else {
            int i2 = aje.fg;
            paint2.setColor(s(i2));
            paint.setColor(s(i2));
        }
        g(canvas, staticLayout, this.u, this.v, true, true, 0.0f);
    }

    public final void Y(xa7 xa7Var, ft9 ft9Var, Canvas canvas) {
        mhe mheVar;
        dhe dheVar;
        Canvas canvas2;
        boolean z;
        if (this.u0 && ft9Var != null) {
            ArrayList arrayList = ft9Var.n;
            jhe jheVar = this.W;
            if (jheVar != null && ((od2) jheVar).getMessageObject() != null && ((od2) this.W).getMessageObject().j1() == xa7Var.j1()) {
                boolean b4 = xa7Var.b4();
                Paint paint = this.p;
                Paint paint2 = this.o;
                if (b4) {
                    int i = aje.Gc;
                    paint2.setColor(s(i));
                    paint.setColor(s(i));
                } else {
                    int i2 = aje.fg;
                    paint2.setColor(s(i2));
                    paint.setColor(s(i2));
                }
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    Layout a = ((mhe) arrayList.get(i3)).a();
                    if (a != null && a.getText() != null) {
                        int intValue = ((Integer) ft9Var.o.get(i3)).intValue();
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
                            canvas.translate(mheVar.getX(), mheVar.getY());
                            dheVar = this;
                            canvas2 = canvas;
                            dheVar.g(canvas2, a, j, j2, z, z2, 0.0f);
                            canvas2.restore();
                            i3++;
                            this = dheVar;
                            canvas = canvas2;
                        }
                    }
                    dheVar = this;
                    canvas2 = canvas;
                    i3++;
                    this = dheVar;
                    canvas = canvas2;
                }
            }
        }
    }

    public final void Z(od2 od2Var, int i, int i2) {
        boolean z;
        if (od2Var == null) {
            return;
        }
        this.W = od2Var;
        this.w = od2Var.getMessageObject().j1();
        if (((od2) this.W).getMessageObject().D == 36 && ((od2) this.W).getMessageObject().z2 != null) {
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
        d0i d0iVar = this.D;
        if (d0iVar != null) {
            d0iVar.a(true);
        }
        this.g = 0.0f;
        this.f = 0.0f;
        this.e = false;
        nhe nheVar = this.C;
        if (nheVar != null) {
            nheVar.setVisibility(0);
        }
        S();
    }

    public final void a0(od2 od2Var) {
        ArrayList arrayList;
        ft9 ft9Var;
        this.X = od2Var;
        xa7 messageObject = od2Var.getMessageObject();
        vd2 vd2Var = od2Var.Hb;
        boolean z = this.r0;
        Rect rect = this.B;
        if (z && od2Var.getDescriptionlayout() != null) {
            int i = this.c;
            rect.set(i, this.d, od2Var.getDescriptionlayout().getWidth() + i, od2Var.getDescriptionlayout().getHeight() + this.d);
        } else if (this.t0 && od2Var.getFactCheckLayout() != null) {
            int i2 = this.c;
            rect.set(i2, this.d, od2Var.getFactCheckLayout().getWidth() + i2, od2Var.getFactCheckLayout().getHeight() + this.d);
        } else if (this.v0 && messageObject != null && (ft9Var = messageObject.z2) != null && !ft9Var.n.isEmpty()) {
            ft9 ft9Var2 = messageObject.z2;
            int i3 = this.c;
            int i4 = this.d;
            rect.set(i3, i4, ft9Var2.C + i3, ft9Var2.t() + i4);
        } else if (od2Var.m2() && od2Var.getCaptionLayout().f.size() > 0) {
            ta7 ta7Var = (ta7) h50.g(1, od2Var.getCaptionLayout().f);
            int i5 = this.c;
            rect.set(i5, this.d, ta7Var.e.getWidth() + i5, (int) (ta7Var.r(od2Var.getCaptionLayout().f, vd2Var) + this.d + ta7Var.f + ta7Var.e.getHeight()));
        } else if (messageObject != null && (arrayList = messageObject.C2) != null && arrayList.size() > 0) {
            ta7 ta7Var2 = (ta7) h50.g(1, messageObject.C2);
            int i6 = this.c;
            rect.set(i6, this.d, ta7Var2.e.getWidth() + i6, (int) (ta7Var2.r(messageObject.C2, vd2Var) + this.d + ta7Var2.f + ta7Var2.e.getHeight()));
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
    public final void h(int i, vk2 vk2Var, boolean z) {
        jhe jheVar;
        int i2;
        int M;
        ta7 ta7Var;
        int i3;
        int i4;
        int M2;
        ua7 captionLayout;
        int i5;
        int M3;
        ta7 ta7Var2;
        int i6;
        int i7;
        int M4;
        ft9 ft9Var;
        mhe mheVar;
        if (z) {
            jheVar = this.X;
        } else {
            jheVar = this.W;
        }
        od2 od2Var = (od2) jheVar;
        if (od2Var == null) {
            vk2Var.d = null;
            return;
        }
        xa7 messageObject = od2Var.getMessageObject();
        int i8 = 0;
        if (this.q0) {
            vk2Var.d = od2Var.getDescriptionlayout();
            vk2Var.b = 0.0f;
            vk2Var.c = 0.0f;
            vk2Var.a = 0;
        } else if (this.s0) {
            vk2Var.d = od2Var.getFactCheckLayout();
            vk2Var.b = 0.0f;
            vk2Var.c = 0.0f;
            vk2Var.a = 0;
        } else if (this.u0) {
            if (messageObject != null) {
                ft9Var = messageObject.z2;
            } else {
                ft9Var = null;
            }
            if (ft9Var != null) {
                ArrayList arrayList = ft9Var.o;
                ArrayList arrayList2 = ft9Var.n;
                if (!arrayList2.isEmpty()) {
                    while (true) {
                        if (i8 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList.get(i8)).intValue();
                            int length = ((mhe) arrayList2.get(i8)).a().getText().length();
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
                    vk2Var.d = ((mhe) arrayList2.get(i8)).a();
                    vk2Var.b = mheVar.getY();
                    vk2Var.c = mheVar.getX();
                    vk2Var.a = ((Integer) arrayList.get(i8)).intValue();
                    return;
                }
            }
            vk2Var.d = null;
        } else if (od2Var.m2()) {
            ArrayList arrayList3 = od2Var.getCaptionLayout().f;
            if (arrayList3.size() == 1) {
                vk2Var.d = ((ta7) arrayList3.get(0)).e;
                vk2Var.b = ta7Var2.f;
                ta7 ta7Var3 = (ta7) arrayList3.get(0);
                if (ta7Var3.M) {
                    i6 = nm.M(10.0f);
                } else {
                    i6 = 0;
                }
                if (ta7Var3.n()) {
                    i7 = ((int) Math.ceil(captionLayout.e)) - i6;
                } else {
                    i7 = 0;
                }
                float f = -i7;
                vk2Var.c = f;
                if (ta7Var3.L && !ta7Var3.M) {
                    if (ta7Var3.Y) {
                        M4 = nm.M(14.0f);
                    } else {
                        M4 = nm.M(8.0f);
                    }
                    vk2Var.c = f + M4;
                }
                vk2Var.a = 0;
                return;
            }
            for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                ta7 ta7Var4 = (ta7) arrayList3.get(i9);
                int i10 = i - ta7Var4.n;
                if (i10 >= 0 && i10 <= ta7Var4.e.getText().length()) {
                    vk2Var.d = ta7Var4.e;
                    vk2Var.b = ta7Var4.q(arrayList3) + ta7Var4.f;
                    if (ta7Var4.M) {
                        i5 = nm.M(10.0f);
                    } else {
                        i5 = 0;
                    }
                    if (ta7Var4.n()) {
                        i8 = ((int) Math.ceil(captionLayout.e)) - i5;
                    }
                    float f2 = -i8;
                    vk2Var.c = f2;
                    if (ta7Var4.L && !ta7Var4.M) {
                        if (ta7Var4.Y) {
                            M3 = nm.M(14.0f);
                        } else {
                            M3 = nm.M(8.0f);
                        }
                        vk2Var.c = f2 + M3;
                    }
                    vk2Var.a = ta7Var4.n;
                    return;
                }
            }
            vk2Var.d = null;
        } else {
            ArrayList arrayList4 = messageObject.C2;
            if (arrayList4 == null) {
                vk2Var.d = null;
            } else if (arrayList4.size() == 1) {
                vk2Var.d = ((ta7) messageObject.C2.get(0)).e;
                vk2Var.b = ta7Var.f;
                ta7 ta7Var5 = (ta7) messageObject.C2.get(0);
                if (ta7Var5.M) {
                    i3 = nm.M(10.0f);
                } else {
                    i3 = 0;
                }
                if (ta7Var5.n()) {
                    i4 = ((int) Math.ceil(messageObject.y2)) - i3;
                } else {
                    i4 = 0;
                }
                float f3 = -i4;
                vk2Var.c = f3;
                if (ta7Var5.L && !ta7Var5.M) {
                    if (ta7Var5.Y) {
                        M2 = nm.M(14.0f);
                    } else {
                        M2 = nm.M(8.0f);
                    }
                    vk2Var.c = f3 + M2;
                }
                vk2Var.a = 0;
            } else {
                for (int i11 = 0; i11 < messageObject.C2.size(); i11++) {
                    ta7 ta7Var6 = (ta7) messageObject.C2.get(i11);
                    int i12 = i - ta7Var6.n;
                    if (i12 >= 0 && i12 <= ta7Var6.e.getText().length()) {
                        vk2Var.d = ta7Var6.e;
                        vk2Var.b = ta7Var6.q(messageObject.C2) + ta7Var6.f;
                        if (ta7Var6.M) {
                            i2 = nm.M(10.0f);
                        } else {
                            i2 = 0;
                        }
                        if (ta7Var6.n()) {
                            i8 = ((int) Math.ceil(messageObject.y2)) - i2;
                        }
                        float f4 = -i8;
                        vk2Var.c = f4;
                        if (ta7Var6.L && !ta7Var6.M) {
                            if (ta7Var6.Y) {
                                M = nm.M(14.0f);
                            } else {
                                M = nm.M(8.0f);
                            }
                            vk2Var.c = f4 + M;
                        }
                        vk2Var.a = ta7Var6.n;
                        return;
                    }
                }
                vk2Var.d = null;
            }
        }
    }

    @Override
    public final int j(int r19, int r20, int r21, int r22, defpackage.jhe r23, boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhe.j(int, int, int, int, jhe, boolean):int");
    }

    @Override
    public final int l() {
        Layout layout;
        ft9 ft9Var;
        jhe jheVar = this.W;
        if (jheVar != null && ((od2) jheVar).getMessageObject() != null) {
            xa7 messageObject = ((od2) this.W).getMessageObject();
            if (this.q0) {
                layout = ((od2) this.W).getDescriptionlayout();
            } else if (this.s0) {
                layout = ((od2) this.W).getFactCheckLayout();
            } else if (this.u0) {
                if (messageObject != null) {
                    ft9Var = messageObject.z2;
                } else {
                    ft9Var = null;
                }
                if (ft9Var != null) {
                    ArrayList arrayList = ft9Var.n;
                    if (!arrayList.isEmpty()) {
                        layout = ((mhe) arrayList.get(0)).a();
                    }
                }
                layout = null;
            } else if (((od2) this.W).m2()) {
                layout = ((ta7) ((od2) this.W).getCaptionLayout().f.get(0)).e;
            } else {
                ArrayList arrayList2 = messageObject.C2;
                if (arrayList2 != null) {
                    layout = ((ta7) arrayList2.get(0)).e;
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
    public final java.lang.CharSequence r(defpackage.jhe r2, boolean r3) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhe.r(jhe, boolean):java.lang.CharSequence");
    }

    @Override
    public void v() {
        super.v();
        jhe jheVar = this.W;
        if (jheVar != null && ((od2) jheVar).getCurrentMessagesGroup() != null) {
            this.F.invalidate();
        }
        jhe jheVar2 = this.W;
        if (jheVar2 != null) {
            if (this.s0 || this.t0) {
                ((od2) jheVar2).z2();
            }
        }
    }
}
