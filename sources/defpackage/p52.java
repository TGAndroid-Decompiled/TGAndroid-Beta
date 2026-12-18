package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class p52 extends FrameLayout {
    public final xf0 a;
    public final zg0 b;
    public final t3b c;
    public final ck2 d;
    public final ld0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public p52(Context context, f6c f6cVar) {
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
        this.e = new ld0(f6cVar);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setRoundRadius(cm.M(23.0f));
        boolean z = on6.a0;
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
        addView(xf0Var, zdf.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        zg0 zg0Var = new zg0(context, (byte) 1);
        this.b = zg0Var;
        v18.i(zg0Var);
        m7c.W(zg0Var, j6c.d5, f6cVar);
        zg0Var.setTypeface(cm.o());
        zg0Var.setTextSize(16);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        zg0Var.setGravity(i2 | 48);
        boolean z2 = on6.a0;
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
        addView(zg0Var, zdf.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        t3b t3bVar = new t3b(context);
        this.c = t3bVar;
        t3bVar.setTextSize(13);
        m7c.W(t3bVar, j6c.k5, f6cVar);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        t3bVar.setGravity(i4 | 48);
        boolean z3 = on6.a0;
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
        addView(t3bVar, zdf.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.d = ck2Var;
        ck2Var.b(-1, j6c.X5, j6c.e7);
        ck2Var.setDrawUnchecked(false);
        ck2Var.setDrawBackgroundAsArc(3);
        boolean z4 = on6.a0;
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
        addView(ck2Var, zdf.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, o52 o52Var, boolean z) {
        xf0 xf0Var = this.a;
        zg0 zg0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            zg0Var.l("", false);
            this.c.l("", false);
            xf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            ld0 ld0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                ld0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    ld0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    ld0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                zg0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = muc.r(user3);
                }
                zg0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                xf0Var.g(user4, ld0Var);
            } else {
                xf0Var.setImageDrawable(ld0Var);
            }
        }
        Utilities.e.b(new e02(this, o52Var, (byte) 12));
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
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(on6.M0(2131747438, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new n52(this, (byte) 0));
            }
        }
    }
}
