package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class i42 extends FrameLayout {
    public final af0 a;
    public final cg0 b;
    public final tra c;
    public final di2 d;
    public final oc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public i42(Context context, rtb rtbVar) {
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
        this.e = new oc0(rtbVar);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(23.0f));
        boolean z = of6.a0;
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
        addView(af0Var, sye.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        cg0 cg0Var = new cg0(context, (byte) 1);
        this.b = cg0Var;
        ds7.i(cg0Var);
        uub.W(cg0Var, wtb.j5, rtbVar);
        cg0Var.setTypeface(ol.o());
        cg0Var.setTextSize(16);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        cg0Var.setGravity(i2 | 48);
        boolean z2 = of6.a0;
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
        addView(cg0Var, sye.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        tra traVar = new tra(context);
        this.c = traVar;
        traVar.setTextSize(13);
        uub.W(traVar, wtb.q5, rtbVar);
        if (of6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        traVar.setGravity(i4 | 48);
        boolean z3 = of6.a0;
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
        addView(traVar, sye.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        di2 di2Var = new di2(21, rtbVar, context);
        this.d = di2Var;
        di2Var.b(-1, wtb.d6, wtb.k7);
        di2Var.setDrawUnchecked(false);
        di2Var.setDrawBackgroundAsArc(3);
        boolean z4 = of6.a0;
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
        addView(di2Var, sye.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, h42 h42Var, boolean z) {
        af0 af0Var = this.a;
        cg0 cg0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            cg0Var.l("", false);
            this.c.l("", false);
            af0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            oc0 oc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                oc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    oc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    oc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                cg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = lhc.r(user3);
                }
                cg0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                af0Var.g(user4, oc0Var);
            } else {
                af0Var.setImageDrawable(oc0Var);
            }
        }
        Utilities.e.c(new fz1(this, h42Var, (byte) 12));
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
            if (of6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                i = ol.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
        TLRPC.User user = this.f;
        if (user != null) {
            if (TextUtils.isEmpty(user.phone)) {
                this.c.l(of6.M0(2131747546, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new g42(this, (byte) 0));
            }
        }
    }
}
