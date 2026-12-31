package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class e32 extends FrameLayout {
    public final wf0 a;
    public final yg0 b;
    public final kpa c;
    public final xg2 d;
    public final nd0 e;
    public s8d f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public s8d s;
    public String w;
    public boolean x;

    public e32(Context context, wue wueVar) {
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
        this.e = new nd0(wueVar);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(23.0f));
        boolean z = rf6.a0;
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
        addView(wf0Var, g2i.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 1);
        this.b = yg0Var;
        ws7.i(yg0Var);
        bwe.W(yg0Var, ave.d5, wueVar);
        yg0Var.setTypeface(pm.o());
        yg0Var.setTextSize(16);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yg0Var.setGravity(i2 | 48);
        boolean z2 = rf6.a0;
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
        addView(yg0Var, g2i.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        kpa kpaVar = new kpa(context);
        this.c = kpaVar;
        kpaVar.setTextSize(13);
        bwe.W(kpaVar, ave.k5, wueVar);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        kpaVar.setGravity(i4 | 48);
        boolean z3 = rf6.a0;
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
        addView(kpaVar, g2i.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        xg2 xg2Var = new xg2(21, wueVar, context);
        this.d = xg2Var;
        xg2Var.b(-1, ave.X5, ave.e7);
        xg2Var.setDrawUnchecked(false);
        xg2Var.setDrawBackgroundAsArc(3);
        boolean z4 = rf6.a0;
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
        addView(xg2Var, g2i.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(s8d s8dVar, CharSequence charSequence, d32 d32Var, boolean z) {
        wf0 wf0Var = this.a;
        yg0 yg0Var = this.b;
        String str = "";
        if (s8dVar == null && charSequence == null) {
            this.r = null;
            this.n = null;
            yg0Var.l("", false);
            this.c.l("", false);
            wf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = s8dVar;
            this.x = z;
            setWillNotDraw(!z);
            nd0 nd0Var = this.e;
            s8d s8dVar2 = this.f;
            if (s8dVar2 != null) {
                nd0Var.p(s8dVar2);
                t9d t9dVar = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    nd0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    nd0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                yg0Var.l(charSequence3, false);
            } else {
                s8d s8dVar3 = this.f;
                if (s8dVar3 != null) {
                    str = iif.r(s8dVar3);
                }
                yg0Var.l(str, false);
            }
            setStatus(this.r);
            s8d s8dVar4 = this.f;
            if (s8dVar4 != null) {
                wf0Var.g(s8dVar4, nd0Var);
            } else {
                wf0Var.setImageDrawable(nd0Var);
            }
        }
        Utilities.e.b(new ay1(this, d32Var, (byte) 13));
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
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
        s8d s8dVar = this.f;
        if (s8dVar != null) {
            if (TextUtils.isEmpty(s8dVar.phone)) {
                this.c.l(rf6.M0(2131747364, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new c32(this, (byte) 0));
            }
        }
    }
}
