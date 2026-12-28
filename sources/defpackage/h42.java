package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class h42 extends FrameLayout {
    public final cg0 a;
    public final eh0 b;
    public final hua c;
    public final ji2 d;
    public final sd0 e;
    public qzc f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public qzc s;
    public String w;
    public boolean x;

    public h42(Context context, wie wieVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.e = new sd0(wieVar);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        boolean z = ki6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 14.0f;
        }
        if (z) {
            f2 = 14.0f;
        } else {
            f2 = 0.0f;
        }
        addView(cg0Var, nqh.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 1);
        this.b = eh0Var;
        yv7.i(eh0Var);
        cke.W(eh0Var, aje.d5, wieVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eh0Var.setGravity(i2 | 48);
        boolean z2 = ki6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(eh0Var, nqh.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        hua huaVar = new hua(context);
        this.c = huaVar;
        huaVar.setTextSize(13);
        cke.W(huaVar, aje.k5, wieVar);
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        huaVar.setGravity(i4 | 48);
        boolean z3 = ki6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(huaVar, nqh.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.d = ji2Var;
        ji2Var.b(-1, aje.X5, aje.e7);
        ji2Var.setDrawUnchecked(false);
        ji2Var.setDrawBackgroundAsArc(3);
        boolean z4 = ki6.a0;
        int i9 = (z4 ? 5 : 3) | 48;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 44.0f;
        }
        if (z4) {
            f8 = 44.0f;
        } else {
            f8 = 0.0f;
        }
        addView(ji2Var, nqh.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(qzc qzcVar, CharSequence charSequence, g42 g42Var, boolean z) {
        cg0 cg0Var = this.a;
        eh0 eh0Var = this.b;
        String str = "";
        if (qzcVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            eh0Var.l("", false);
            this.c.l("", false);
            cg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = qzcVar;
            this.x = z;
            setWillNotDraw(!z);
            sd0 sd0Var = this.e;
            qzc qzcVar2 = this.f;
            if (qzcVar2 != null) {
                sd0Var.p(qzcVar2);
                n0d n0dVar = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    sd0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    sd0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                eh0Var.l(charSequence3, false);
            } else {
                qzc qzcVar3 = this.f;
                if (qzcVar3 != null) {
                    str = n6f.r(qzcVar3);
                }
                eh0Var.l(str, false);
            }
            setStatus(this.r);
            qzc qzcVar4 = this.f;
            if (qzcVar4 != null) {
                cg0Var.g(qzcVar4, sd0Var);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
        }
        Utilities.e.b(new az1(this, g42Var, (byte) 13));
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.x) {
            if (ki6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
    }

    public void setCurrentId(int i) {
        this.h = i;
    }

    public void setStatus(CharSequence charSequence) {
        String str;
        this.r = charSequence;
        if (charSequence != null) {
            this.c.l(charSequence, false);
            return;
        }
        qzc qzcVar = this.f;
        if (qzcVar != null) {
            if (TextUtils.isEmpty(qzcVar.phone)) {
                this.c.l(ki6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new f42(this, (byte) 0));
            }
        }
    }
}
