package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.l;
public final class lv extends View implements js3, zse {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public zjc O;
    public TLRPC.Document P;
    public z77 Q;
    public final gm5 a;
    public final iy b;
    public gx c;
    public gx d;
    public final RadialProgress2 e;
    public final r2a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public gx x;
    public StaticLayout y;

    public lv(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.r = pm.M(58.0f);
        this.a = gm5Var;
        this.b = iyVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(24.0f));
        this.N = ls3.q(((l) gm5Var).b0).k();
        r2a r2aVar = new r2a(this);
        this.f = r2aVar;
        r2aVar.h = new l0(this, (byte) 21);
    }

    private int getIconForCurrentState() {
        byte b = this.L;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 3) {
            return 3;
        }
        return 0;
    }

    @Override
    public final void G(boolean z) {
        a(true);
    }

    @Override
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((l) this.a).b0;
        String t = le4.t(null, this.P);
        le4.I(i);
        boolean exists = le4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            ls3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (H && (!H || !MediaController.x().G())) {
                this.L = (byte) 1;
            } else {
                this.L = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ls3.q(i).a(t, null, this);
            if (!le4.I(i).V(t)) {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.L = (byte) 3;
                Float s = sq5.z().s(t);
                if (s != null) {
                    radialProgress2.n(z, s.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        z77 z77Var;
        int i;
        if (this.P != null && (z77Var = this.Q) != null) {
            r2a r2aVar = this.f;
            if (!r2aVar.e) {
                r2aVar.g(z77Var.b0);
            }
            if (MediaController.x().H(this.Q)) {
                i = this.Q.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.P.attributes.size()) {
                        jvb jvbVar = this.P.attributes.get(i2);
                        if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) jvbVar.duration;
                            break;
                        }
                        i2++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = pm.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = l.j1;
                textPaint.setTextSize(pm.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = l.j1;
            ((l) this.a).getClass();
            textPaint2.setColor(ave.v0(null, ave.A6, false));
            invalidate();
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.x;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            arrayList.add(gxVar3);
        }
    }

    public z77 getMessageObject() {
        return this.Q;
    }

    @Override
    public int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        gx gxVar = this.x;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            gxVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ls3.q(((l) this.a).b0).v(this);
        gx gxVar = this.x;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.c;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
        gx gxVar3 = this.d;
        if (gxVar3 != null) {
            gxVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = ave.Te;
        int i2 = ave.Ue;
        int i3 = ave.fd;
        int i4 = ave.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = ave.me;
        gm5 gm5Var = this.a;
        ((l) gm5Var).getClass();
        radialProgress2.d = ave.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = ave.fe;
        ((l) gm5Var).getClass();
        int t0 = ave.t0(i6);
        int i7 = ave.ge;
        ((l) gm5Var).getClass();
        int t02 = ave.t0(i7);
        int i8 = ave.ie;
        ((l) gm5Var).getClass();
        int t03 = ave.t0(i8);
        ((l) gm5Var).getClass();
        int t04 = ave.t0(i8);
        int i9 = ave.he;
        ((l) gm5Var).getClass();
        int t05 = ave.t0(i9);
        r2a r2aVar = this.f;
        r2aVar.f(t0, t02, t03, t04, t05);
        r2aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(pm.M(54.0f) + this.J, pm.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = pm.M(54.0f) + this.J;
            this.x.w = this.I - pm.M(16.0f);
            gx gxVar = this.x;
            canvas.translate(gxVar.s, gxVar.w);
            l.s(gm5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        gx gxVar2 = this.c;
        int i11 = this.r;
        if (gxVar2 != null) {
            canvas.save();
            gx gxVar3 = this.c;
            int i12 = this.n;
            gxVar3.s = i12;
            gxVar3.w = i11;
            canvas.translate(i12, i11);
            l.s(gm5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            gx gxVar4 = this.d;
            int i13 = this.n;
            gxVar4.s = i13;
            int i14 = this.s;
            gxVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            l.s(gm5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, gm5Var, this.O, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754869, null));
        if (this.x != null) {
            sb.append(", ");
            sb.append(this.x.d.getText());
        }
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        Layout.Alignment alignment;
        SpannableStringBuilder spannableStringBuilder;
        int size = View.MeasureSpec.getSize(i);
        int M2 = pm.M(54.0f);
        zjc zjcVar = this.O;
        if (zjcVar != null) {
            int i4 = zjcVar.level;
            if (i4 > 0) {
                M = pm.M(18.0f) + pm.M(i4 * 14);
                this.n = M;
            } else {
                M = pm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - pm.M(18.0f);
            int M4 = pm.M(44.0f);
            this.J = pm.M(16.0f);
            int M5 = pm.M(5.0f);
            this.K = M5;
            int i5 = this.J;
            this.e.o(i5, M5, i5 + M4, M5 + M4);
            zjc zjcVar2 = this.O;
            gx m = l.m(this.a, this, null, zjcVar2.caption.text, M3, this.r, zjcVar2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + pm.M(8.0f);
                this.s = height;
                M2 = dd8.v(8.0f, height, M2);
            }
            i3 = M2;
            zjc zjcVar3 = this.O;
            urc urcVar = zjcVar3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.K) {
                alignment = o3b.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            gx n = l.n(this.a, this, null, urcVar, M3, i6, zjcVar3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + pm.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += pm.M(8.0f);
            }
            String B1 = this.Q.B1(false);
            String D1 = this.Q.D1(false);
            int v = dd8.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - pm.M(18.0f);
            if (TextUtils.isEmpty(D1) && TextUtils.isEmpty(B1)) {
                this.x = null;
                this.I = ((M4 - pm.M(30.0f)) / 2) + this.K;
            } else {
                if (!TextUtils.isEmpty(D1) && !TextUtils.isEmpty(B1)) {
                    spannableStringBuilder = new SpannableStringBuilder(of4.s(B1, " - ", D1));
                } else if (!TextUtils.isEmpty(D1)) {
                    spannableStringBuilder = new SpannableStringBuilder(D1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(B1);
                }
                if (!TextUtils.isEmpty(B1)) {
                    spannableStringBuilder.setSpan(new xef(pm.o()), 0, B1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, ave.I2, M6, TextUtils.TruncateAt.END);
                gx gxVar = new gx(this.a);
                this.x = gxVar;
                gxVar.d = new StaticLayout(ellipsize, l.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = pm.M(11.0f) + ((M4 - pm.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, pm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void m(long j, long j2) {
    }
}
