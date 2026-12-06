package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class n42 extends FrameLayout {
    public final gf0 a;
    public final ig0 b;
    public final tta c;
    public final ii2 d;
    public final uc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public n42(Context context, nvb nvbVar) {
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
        this.e = new uc0(nvbVar);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(23.0f));
        boolean z = fg6.a0;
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
        addView(gf0Var, n0f.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        ig0 ig0Var = new ig0(context, (byte) 1);
        this.b = ig0Var;
        yt7.i(ig0Var);
        qwb.W(ig0Var, svb.j5, nvbVar);
        ig0Var.setTypeface(ul.o());
        ig0Var.setTextSize(16);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ig0Var.setGravity(i2 | 48);
        boolean z2 = fg6.a0;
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
        addView(ig0Var, n0f.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        tta ttaVar = new tta(context);
        this.c = ttaVar;
        ttaVar.setTextSize(13);
        qwb.W(ttaVar, svb.q5, nvbVar);
        if (fg6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        ttaVar.setGravity(i4 | 48);
        boolean z3 = fg6.a0;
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
        addView(ttaVar, n0f.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        ii2 ii2Var = new ii2(21, nvbVar, context);
        this.d = ii2Var;
        ii2Var.b(-1, svb.d6, svb.k7);
        ii2Var.setDrawUnchecked(false);
        ii2Var.setDrawBackgroundAsArc(3);
        boolean z4 = fg6.a0;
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
        addView(ii2Var, n0f.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, m42 m42Var, boolean z) {
        gf0 gf0Var = this.a;
        ig0 ig0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ig0Var.l("", false);
            this.c.l("", false);
            gf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            uc0 uc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                uc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    uc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    uc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ig0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = ijc.r(user3);
                }
                ig0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                gf0Var.g(user4, uc0Var);
            } else {
                gf0Var.setImageDrawable(uc0Var);
            }
        }
        Utilities.e.b(new kz1(this, m42Var, (byte) 12));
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
            if (fg6.a0) {
                M = 0.0f;
            } else {
                M = ul.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (fg6.a0) {
                i = ul.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(fg6.M0(2131747507, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new l42(this, (byte) 0));
            }
        }
    }
}
