package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class f62 extends FrameLayout {
    public final vg0 a;
    public final xh0 b;
    public final i5b c;
    public final wk2 d;
    public final je0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public f62(Context context, krd krdVar) {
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
        this.e = new je0(krdVar);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(23.0f));
        boolean z = qo6.a0;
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
        addView(vg0Var, tzg.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        xh0 xh0Var = new xh0(context, (byte) 1);
        this.b = xh0Var;
        e38.i(xh0Var);
        qsd.W(xh0Var, ord.d5, krdVar);
        xh0Var.setTypeface(an.o());
        xh0Var.setTextSize(16);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        xh0Var.setGravity(i2 | 48);
        boolean z2 = qo6.a0;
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
        addView(xh0Var, tzg.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        i5b i5bVar = new i5b(context);
        this.c = i5bVar;
        i5bVar.setTextSize(13);
        qsd.W(i5bVar, ord.k5, krdVar);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        i5bVar.setGravity(i4 | 48);
        boolean z3 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        wk2 wk2Var = new wk2(21, krdVar, context);
        this.d = wk2Var;
        wk2Var.b(-1, ord.X5, ord.e7);
        wk2Var.setDrawUnchecked(false);
        wk2Var.setDrawBackgroundAsArc(3);
        boolean z4 = qo6.a0;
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
        addView(wk2Var, tzg.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, e62 e62Var, boolean z) {
        vg0 vg0Var = this.a;
        xh0 xh0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            xh0Var.l("", false);
            this.c.l("", false);
            vg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            je0 je0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                je0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    je0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    je0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                xh0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = zfe.r(user3);
                }
                xh0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                vg0Var.g(user4, je0Var);
            } else {
                vg0Var.setImageDrawable(je0Var);
            }
        }
        Utilities.e.b(new v02(this, e62Var, (byte) 13));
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
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(qo6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new d62(this, (byte) 0));
            }
        }
    }
}
