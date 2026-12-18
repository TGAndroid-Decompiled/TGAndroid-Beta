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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;
public final class av extends View implements zv3, j4c {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public ug7 Q;
    public final bu5 a;
    public final dy b;
    public ax c;
    public ax d;
    public final RadialProgress2 e;
    public final jfa f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public ax x;
    public StaticLayout y;

    public av(Activity activity, bu5 bu5Var, dy dyVar) {
        super(activity);
        this.r = cm.M(58.0f);
        this.a = bu5Var;
        this.b = dyVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(24.0f));
        this.N = bw3.q(((o) bu5Var).b0).k();
        jfa jfaVar = new jfa(this);
        this.f = jfaVar;
        jfaVar.h = new l0(this, (byte) 19);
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
    public final void F(boolean z) {
        a(true);
    }

    @Override
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).b0;
        String s = kj4.s(null, this.P);
        kj4.H(i);
        boolean exists = kj4.L(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            bw3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (H && (!H || !MediaController.x().G())) {
                this.L = (byte) 1;
            } else {
                this.L = (byte) 0;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            bw3.q(i).a(s, null, this);
            if (!kj4.H(i).U(s)) {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            } else {
                this.L = (byte) 3;
                Float s2 = py5.z().s(s);
                if (s2 != null) {
                    radialProgress2.n(z, s2.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            }
        }
        b();
    }

    public final void b() {
        ug7 ug7Var;
        int i;
        if (this.P != null && (ug7Var = this.Q) != null) {
            jfa jfaVar = this.f;
            if (!jfaVar.e) {
                jfaVar.g(ug7Var.b0);
            }
            if (MediaController.x().H(this.Q)) {
                i = this.Q.i0;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 < this.P.attributes.size()) {
                        TLRPC.DocumentAttribute documentAttribute = this.P.attributes.get(i2);
                        if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                            i = (int) documentAttribute.duration;
                            break;
                        }
                        i2++;
                    } else {
                        i = 0;
                        break;
                    }
                }
            }
            String h0 = cm.h0(i, false, false);
            String str = this.w;
            if (str == null || !str.equals(h0)) {
                this.w = h0;
                TextPaint textPaint = o.j1;
                textPaint.setTextSize(cm.M(16.0f));
                this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            TextPaint textPaint2 = o.j1;
            ((o) this.a).getClass();
            textPaint2.setColor(j6c.v0(null, j6c.A6, false));
            invalidate();
        }
    }

    public ug7 getMessageObject() {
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
    public final void j(ArrayList arrayList) {
        ax axVar = this.x;
        if (axVar != null) {
            arrayList.add(axVar);
        }
        ax axVar2 = this.c;
        if (axVar2 != null) {
            arrayList.add(axVar2);
        }
        ax axVar3 = this.d;
        if (axVar3 != null) {
            arrayList.add(axVar3);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        ax axVar = this.x;
        if (axVar != null) {
            axVar.k(this);
        }
        ax axVar2 = this.c;
        if (axVar2 != null) {
            axVar2.k(this);
        }
        ax axVar3 = this.d;
        if (axVar3 != null) {
            axVar3.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw3.q(((o) this.a).b0).v(this);
        ax axVar = this.x;
        if (axVar != null) {
            axVar.h(this);
        }
        ax axVar2 = this.c;
        if (axVar2 != null) {
            axVar2.h(this);
        }
        ax axVar3 = this.d;
        if (axVar3 != null) {
            axVar3.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = j6c.Te;
        int i2 = j6c.Ue;
        int i3 = j6c.fd;
        int i4 = j6c.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = j6c.me;
        bu5 bu5Var = this.a;
        ((o) bu5Var).getClass();
        radialProgress2.d = j6c.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = j6c.fe;
        ((o) bu5Var).getClass();
        int t0 = j6c.t0(i6);
        int i7 = j6c.ge;
        ((o) bu5Var).getClass();
        int t02 = j6c.t0(i7);
        int i8 = j6c.ie;
        ((o) bu5Var).getClass();
        int t03 = j6c.t0(i8);
        ((o) bu5Var).getClass();
        int t04 = j6c.t0(i8);
        int i9 = j6c.he;
        ((o) bu5Var).getClass();
        int t05 = j6c.t0(i9);
        jfa jfaVar = this.f;
        jfaVar.f(t0, t02, t03, t04, t05);
        jfaVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(cm.M(54.0f) + this.J, cm.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = cm.M(54.0f) + this.J;
            this.x.w = this.I - cm.M(16.0f);
            ax axVar = this.x;
            canvas.translate(axVar.s, axVar.w);
            o.s(bu5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        ax axVar2 = this.c;
        int i11 = this.r;
        if (axVar2 != null) {
            canvas.save();
            ax axVar3 = this.c;
            int i12 = this.n;
            axVar3.s = i12;
            axVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(bu5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            ax axVar4 = this.d;
            int i13 = this.n;
            axVar4.s = i13;
            int i14 = this.s;
            axVar4.w = i11 + i14;
            canvas.translate(i13, i11 + i14);
            o.s(bu5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, bu5Var, this.O, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(on6.M0(2131754869, null));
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
        int M2 = cm.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            int i4 = pageblockaudio.level;
            if (i4 > 0) {
                M = cm.M(18.0f) + cm.M(i4 * 14);
                this.n = M;
            } else {
                M = cm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - cm.M(18.0f);
            int M4 = cm.M(44.0f);
            this.J = cm.M(16.0f);
            int M5 = cm.M(5.0f);
            this.K = M5;
            int i5 = this.J;
            this.e.o(i5, M5, i5 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            ax m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + cm.M(8.0f);
                this.s = height;
                M2 = le9.w(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            TL_iv.RichText richText = pageblockaudio3.caption.credit;
            int i6 = this.r + this.s;
            if (this.b.K) {
                alignment = gib.a();
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            ax n = o.n(this.a, this, null, richText, M3, i6, pageblockaudio3, alignment2, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + cm.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += cm.M(8.0f);
            }
            String x1 = this.Q.x1(false);
            String z1 = this.Q.z1(false);
            int w = le9.w(50.0f, this.J, M4);
            this.H = w;
            int M6 = (size - w) - cm.M(18.0f);
            if (TextUtils.isEmpty(z1) && TextUtils.isEmpty(x1)) {
                this.x = null;
                this.I = ((M4 - cm.M(30.0f)) / 2) + this.K;
            } else {
                if (!TextUtils.isEmpty(z1) && !TextUtils.isEmpty(x1)) {
                    spannableStringBuilder = new SpannableStringBuilder(nk4.r(x1, " - ", z1));
                } else if (!TextUtils.isEmpty(z1)) {
                    spannableStringBuilder = new SpannableStringBuilder(z1);
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(x1);
                }
                if (!TextUtils.isEmpty(x1)) {
                    spannableStringBuilder.setSpan(new wqc(cm.o()), 0, x1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, j6c.I2, M6, TextUtils.TruncateAt.END);
                ax axVar = new ax(this.a);
                this.x = axVar;
                axVar.d = new StaticLayout(ellipsize, o.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = cm.M(11.0f) + ((M4 - cm.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, cm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void n(long j, long j2) {
    }
}
