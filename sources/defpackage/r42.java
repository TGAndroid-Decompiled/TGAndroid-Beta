package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class r42 extends FrameLayout {
    public final lf0 a;
    public final ng0 b;
    public final qua c;
    public final mi2 d;
    public final zc0 e;
    public TLRPC.User f;
    public int h;
    public CharSequence n;
    public CharSequence r;
    public TLRPC.User s;
    public String w;
    public boolean x;

    public r42(Context context, iwb iwbVar) {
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
        this.e = new zc0(iwbVar);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(23.0f));
        boolean z = kh6.a0;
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
        addView(lf0Var, k1f.d(46, 46.0f, i6, f, 9.0f, f2, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 1);
        this.b = ng0Var;
        dv7.i(ng0Var);
        lxb.W(ng0Var, nwb.j5, iwbVar);
        ng0Var.setTypeface(bm.o());
        ng0Var.setTextSize(16);
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ng0Var.setGravity(i2 | 48);
        boolean z2 = kh6.a0;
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
        addView(ng0Var, k1f.d(-1, 20.0f, i7, f3, 12.0f, f4, 0.0f));
        qua quaVar = new qua(context);
        this.c = quaVar;
        quaVar.setTextSize(13);
        lxb.W(quaVar, nwb.q5, iwbVar);
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        quaVar.setGravity(i4 | 48);
        boolean z3 = kh6.a0;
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
        addView(quaVar, k1f.d(-1, 20.0f, i8, f5, 36.0f, f6, 0.0f));
        mi2 mi2Var = new mi2(21, iwbVar, context);
        this.d = mi2Var;
        mi2Var.b(-1, nwb.d6, nwb.k7);
        mi2Var.setDrawUnchecked(false);
        mi2Var.setDrawBackgroundAsArc(3);
        boolean z4 = kh6.a0;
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
        addView(mi2Var, k1f.d(24, 24.0f, i9, f7, 37.0f, f8, 0.0f));
    }

    public final void a(TLRPC.User user, CharSequence charSequence, q42 q42Var, boolean z) {
        lf0 lf0Var = this.a;
        ng0 ng0Var = this.b;
        String str = "";
        if (user == null && charSequence == null) {
            this.r = null;
            this.n = null;
            ng0Var.l("", false);
            this.c.l("", false);
            lf0Var.setImageDrawable(null);
        } else {
            this.r = null;
            this.n = charSequence;
            this.f = user;
            this.x = z;
            setWillNotDraw(!z);
            zc0 zc0Var = this.e;
            TLRPC.User user2 = this.f;
            if (user2 != null) {
                zc0Var.q(user2);
                TLRPC.UserStatus userStatus = this.f.status;
            } else {
                CharSequence charSequence2 = this.n;
                long j = this.h;
                if (charSequence2 != null) {
                    zc0Var.j(j, charSequence2.toString(), null, null);
                } else {
                    zc0Var.j(j, "#", null, null);
                }
            }
            CharSequence charSequence3 = this.n;
            if (charSequence3 != null) {
                ng0Var.l(charSequence3, false);
            } else {
                TLRPC.User user3 = this.f;
                if (user3 != null) {
                    str = bkc.r(user3);
                }
                ng0Var.l(str, false);
            }
            setStatus(this.r);
            TLRPC.User user4 = this.f;
            if (user4 != null) {
                lf0Var.g(user4, zc0Var);
            } else {
                lf0Var.setImageDrawable(zc0Var);
            }
        }
        Utilities.e.b(new kz1(this, q42Var, (byte) 13));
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
            if (kh6.a0) {
                M = 0.0f;
            } else {
                M = bm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
                i = bm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(64.0f) + (this.x ? 1 : 0), 1073741824));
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
                this.c.l(kh6.M0(2131747498, null), false);
            } else if (this.s != this.f && (str = this.w) != null) {
                this.c.l(str, false);
            } else {
                this.c.l("", false);
                Utilities.e.b(new p42(this, (byte) 0));
            }
        }
    }
}
