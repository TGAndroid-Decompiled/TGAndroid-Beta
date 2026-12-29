package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class i42 extends FrameLayout {
    public final cg0 a;
    public final eh0 b;
    public final bwa c;
    public final ki2 d;
    public final sd0 e;
    public k2d f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public k2d s;
    public String w;
    public boolean x;

    public i42(Context context, ule uleVar) {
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
        this.e = new sd0(uleVar);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        cg0Var.setRoundRadius(nm.M(23.0f));
        boolean z = fj6.a0;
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
        addView(cg0Var, euh.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        eh0 eh0Var = new eh0(context, (byte) 1);
        this.b = eh0Var;
        ex7.i(eh0Var);
        ane.W(eh0Var, yle.d5, uleVar);
        eh0Var.setTypeface(nm.o());
        eh0Var.setTextSize(16);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        eh0Var.setGravity(i2 | 48);
        boolean z2 = fj6.a0;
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
        addView(eh0Var, euh.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        bwa bwaVar = new bwa(context);
        this.c = bwaVar;
        bwaVar.setTextSize(13);
        ane.W(bwaVar, yle.k5, uleVar);
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        bwaVar.setGravity(i4 | 48);
        boolean z3 = fj6.a0;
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
        addView(bwaVar, euh.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.d = ki2Var;
        ki2Var.b(-1, yle.X5, yle.e7);
        ki2Var.setDrawUnchecked(false);
        ki2Var.setDrawBackgroundAsArc(3);
        boolean z4 = fj6.a0;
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
        addView(ki2Var, euh.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(k2d k2dVar, CharSequence charSequence, h42 h42Var, boolean z) {
        cg0 cg0Var = this.a;
        eh0 eh0Var = this.b;
        String str = "";
        if (k2dVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            eh0Var.l("", false);
            this.c.l("", false);
            cg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = k2dVar;
            this.x = z;
            setWillNotDraw(!z);
            sd0 sd0Var = this.e;
            k2d k2dVar2 = this.f;
            if (k2dVar2 != null) {
                sd0Var.p(k2dVar2);
                h3d h3dVar = this.f.status;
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
                k2d k2dVar3 = this.f;
                if (k2dVar3 != null) {
                    str = faf.r(k2dVar3);
                }
                eh0Var.l(str, false);
            }
            setStatus(this.r);
            k2d k2dVar4 = this.f;
            if (k2dVar4 != null) {
                cg0Var.g(k2dVar4, sd0Var);
            } else {
                cg0Var.setImageDrawable(sd0Var);
            }
        }
        Utilities.e.b(new bz1(this, h42Var, (byte) 13));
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
            if (fj6.a0) {
                M = 0.0f;
            } else {
                M = nm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fj6.a0) {
                i = nm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, yle.h0);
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
        k2d k2dVar = this.f;
        if (k2dVar != null) {
            if (TextUtils.isEmpty(k2dVar.phone)) {
                this.c.l(fj6.M0(2131747364, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new g42(this, (byte) 0));
            }
        }
    }
}
