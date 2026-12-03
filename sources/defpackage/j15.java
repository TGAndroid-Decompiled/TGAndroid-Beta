package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.tgnet.tl.TL_stories;
public final class j15 extends vgc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final a03 h0;

    public j15(Context context) {
        super(context, 0, 0, false);
        int i;
        int i2;
        this.h0 = new a03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(wtb.v0(wtb.G6, this.E));
        this.c0.setTypeface(pl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, sye.c(22.0f, -2));
        this.d0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = qf6.a0;
        if (z) {
            i = 3;
        } else {
            i = 5;
        }
        int i3 = i | 48;
        if (z) {
            i2 = 9;
        } else {
            i2 = 0;
        }
        addView(frameLayout, sye.d(-2, -2.0f, i3, i2, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        pc0 pc0Var = this.F;
        if (i == 12) {
            pc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            pc0Var.h(-10703110, -12481584);
        } else {
            pc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.T) {
            if (qf6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        int i;
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        int i2 = 0;
        ura uraVar = this.b;
        if (!z && !boost.giveaway) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            int i3 = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            kc0 kc0Var = this.a;
            pc0 pc0Var = this.F;
            if (i4 > 0) {
                uraVar.l(qf6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                pc0Var.f(26);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            } else if (boost.unclaimed) {
                uraVar.l(qf6.M0(2131753162, null), false);
                pc0Var.f(18);
                setAvatarColorByMonths(i3);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            } else if (boost.user_id == -1) {
                uraVar.l(qf6.M0(2131753163, null), false);
                pc0Var.f(19);
                setAvatarColorByMonths(i3);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            }
            String format = qf6.D0().n0().format(new Date(boost.expires * 1000));
            int i5 = (boost.stars > 0L ? 1 : (boost.stars == 0L ? 0 : -1));
            ura uraVar2 = this.c;
            if (i5 > 0) {
                uraVar2.l(qf6.a0(null, null, 2131753229, format), false);
            } else {
                uraVar2.l(qf6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(2131231954);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setText(qf6.M0(2131753486, null));
                frameLayout.setBackground(wtb.c0(pl.M(12.0f), pl.M(12.0f), wtb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(2131231960);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setText(qf6.M0(2131753477, null));
                frameLayout.setBackground(wtb.c0(pl.M(12.0f), pl.M(12.0f), wtb.p1(0.2f, -13397548)));
            }
        }
        int i6 = boost.multiplier;
        if (i6 > 0) {
            String valueOf = String.valueOf(i6);
            a03 a03Var = this.h0;
            a03Var.c = valueOf;
            a03Var.e = a03Var.b.measureText(valueOf);
            a03Var.invalidateSelf();
            uraVar.i(a03Var);
        } else {
            uraVar.i(null);
        }
        if (frameLayout.getVisibility() == 0) {
            int M = pl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            if (qf6.a0) {
                i = M;
            } else {
                i = 0;
            }
            int paddingTop = uraVar.getPaddingTop();
            if (!qf6.a0) {
                i2 = M;
            }
            uraVar.setPadding(i, paddingTop, i2, uraVar.getPaddingBottom());
            return;
        }
        uraVar.setPadding(0, uraVar.getPaddingTop(), 0, uraVar.getPaddingBottom());
    }
}
