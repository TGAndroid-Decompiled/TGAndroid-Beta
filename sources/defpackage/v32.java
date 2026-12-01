package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class v32 extends FrameLayout {
    public final ne0 a;
    public final pf0 b;
    public final dra c;
    public final qh2 d;
    public final bc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public v32(Context context, ysb ysbVar) {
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
        this.e = new bc0(ysbVar);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(23.0f));
        boolean z = ve6.a0;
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
        addView(ne0Var, uxe.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        pf0 pf0Var = new pf0(context, (byte) 1);
        this.b = pf0Var;
        nr7.i(pf0Var);
        aub.W(pf0Var, ctb.j5, ysbVar);
        pf0Var.setTypeface(gl.o());
        pf0Var.setTextSize(16);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        pf0Var.setGravity(i2 | 48);
        boolean z2 = ve6.a0;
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
        addView(pf0Var, uxe.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        dra draVar = new dra(context);
        this.c = draVar;
        draVar.setTextSize(13);
        aub.W(draVar, ctb.q5, ysbVar);
        if (ve6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        draVar.setGravity(i4 | 48);
        boolean z3 = ve6.a0;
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
        addView(draVar, uxe.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.d = qh2Var;
        qh2Var.b(-1, ctb.d6, ctb.k7);
        qh2Var.setDrawUnchecked(false);
        qh2Var.setDrawBackgroundAsArc(3);
        boolean z4 = ve6.a0;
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
        addView(qh2Var, uxe.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, u32 u32Var, boolean z) {
        ne0 ne0Var = this.a;
        pf0 pf0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            pf0Var.l("", false);
            this.c.l("", false);
            ne0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            bc0 bc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                bc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    bc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    bc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                pf0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = ogc.r(user3);
                }
                pf0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                ne0Var.g(user4, bc0Var);
            } else {
                ne0Var.setImageDrawable(bc0Var);
            }
        }
        Utilities.e.c(new sy1(this, u32Var, (byte) 12));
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
            if (ve6.a0) {
                M = 0.0f;
            } else {
                M = gl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ve6.a0) {
                i = gl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ctb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(ve6.M0(2131747551, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new t32(this, (byte) 0));
            }
        }
    }
}
