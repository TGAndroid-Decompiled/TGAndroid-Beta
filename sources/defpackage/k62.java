package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class k62 extends FrameLayout {
    public final yg0 a;
    public final ai0 b;
    public final q4b c;
    public final dl2 d;
    public final le0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public k62(Context context, z6c z6cVar) {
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
        this.e = new le0(z6cVar);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(23.0f));
        boolean z = uo6.a0;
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
        addView(yg0Var, eff.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        ai0 ai0Var = new ai0(context, (byte) 1);
        this.b = ai0Var;
        v28.i(ai0Var);
        f8c.W(ai0Var, d7c.d5, z6cVar);
        ai0Var.setTypeface(cn.o());
        ai0Var.setTextSize(16);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ai0Var.setGravity(i2 | 48);
        boolean z2 = uo6.a0;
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
        addView(ai0Var, eff.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        q4b q4bVar = new q4b(context);
        this.c = q4bVar;
        q4bVar.setTextSize(13);
        f8c.W(q4bVar, d7c.k5, z6cVar);
        if (uo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        q4bVar.setGravity(i4 | 48);
        boolean z3 = uo6.a0;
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
        addView(q4bVar, eff.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.d = dl2Var;
        dl2Var.b(-1, d7c.X5, d7c.e7);
        dl2Var.setDrawUnchecked(false);
        dl2Var.setDrawBackgroundAsArc(3);
        boolean z4 = uo6.a0;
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
        addView(dl2Var, eff.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, j62 j62Var, boolean z) {
        yg0 yg0Var = this.a;
        ai0 ai0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ai0Var.l("", false);
            this.c.l("", false);
            yg0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            le0 le0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                le0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    le0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    le0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ai0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = lvc.r(user3);
                }
                ai0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                yg0Var.g(user4, le0Var);
            } else {
                yg0Var.setImageDrawable(le0Var);
            }
        }
        Utilities.e.b(new a12(this, j62Var, (byte) 13));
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
            if (uo6.a0) {
                M = 0.0f;
            } else {
                M = cn.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, d7c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(uo6.M0(2131747397, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new i62(this, (byte) 0));
            }
        }
    }
}
