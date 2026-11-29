package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class b42 extends FrameLayout {
    public final df0 a;
    public final fg0 b;
    public final yoa c;
    public final vh2 d;
    public final rc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public b42(Context context, wqb wqbVar) {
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
        this.e = new rc0(wqbVar);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(23.0f));
        boolean z = nd6.a0;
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
        addView(df0Var, dve.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 1);
        this.b = fg0Var;
        op7.i(fg0Var);
        asb.W(fg0Var, brb.j5, wqbVar);
        fg0Var.setTypeface(hm.o());
        fg0Var.setTextSize(16);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fg0Var.setGravity(i2 | 48);
        boolean z2 = nd6.a0;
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
        addView(fg0Var, dve.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        yoa yoaVar = new yoa(context);
        this.c = yoaVar;
        yoaVar.setTextSize(13);
        asb.W(yoaVar, brb.q5, wqbVar);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        yoaVar.setGravity(i4 | 48);
        boolean z3 = nd6.a0;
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
        addView(yoaVar, dve.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.d = vh2Var;
        vh2Var.b(-1, brb.d6, brb.k7);
        vh2Var.setDrawUnchecked(false);
        vh2Var.setDrawBackgroundAsArc(3);
        boolean z4 = nd6.a0;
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
        addView(vh2Var, dve.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, a42 a42Var, boolean z) {
        df0 df0Var = this.a;
        fg0 fg0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            fg0Var.l("", false);
            this.c.l("", false);
            df0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            rc0 rc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                rc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    rc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    rc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                fg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = nec.r(user3);
                }
                fg0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                df0Var.g(user4, rc0Var);
            } else {
                df0Var.setImageDrawable(rc0Var);
            }
        }
        Utilities.e.c(new zy1(this, a42Var, (byte) 13));
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float L;
        int i;
        if (this.x) {
            if (nd6.a0) {
                L = 0.0f;
            } else {
                L = hm.L(70.0f);
            }
            float f = L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(nd6.M0(2131747527, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.c(new z32(this, (byte) 0));
            }
        }
    }
}
