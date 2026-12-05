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
public final class r15 extends kic {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final zz2 h0;

    public r15(Context context) {
        super(context, 0, 0, false);
        int i;
        int i2;
        this.h0 = new zz2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(lvb.v0(lvb.G6, this.E));
        this.c0.setTypeface(pl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, j0f.c(22.0f, -2));
        this.d0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = ag6.a0;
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
        addView(frameLayout, j0f.d(-2, -2.0f, i3, i2, 9.0f, z ? 0 : 9, 0.0f));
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
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        int i;
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        int i2 = 0;
        gta gtaVar = this.b;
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
                gtaVar.l(ag6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                pc0Var.f(26);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            } else if (boost.unclaimed) {
                gtaVar.l(ag6.M0(2131753162, null), false);
                pc0Var.f(18);
                setAvatarColorByMonths(i3);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            } else if (boost.user_id == -1) {
                gtaVar.l(ag6.M0(2131753163, null), false);
                pc0Var.f(19);
                setAvatarColorByMonths(i3);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            }
            String format = ag6.D0().n0().format(new Date(boost.expires * 1000));
            int i5 = (boost.stars > 0L ? 1 : (boost.stars == 0L ? 0 : -1));
            gta gtaVar2 = this.c;
            if (i5 > 0) {
                gtaVar2.l(ag6.a0(null, null, 2131753229, format), false);
            } else {
                gtaVar2.l(ag6.a0(null, null, 2131753509, format), false);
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
                textView.setText(ag6.M0(2131753486, null));
                frameLayout.setBackground(lvb.c0(pl.M(12.0f), pl.M(12.0f), lvb.p1(0.2f, -3240417)));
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
                textView.setText(ag6.M0(2131753477, null));
                frameLayout.setBackground(lvb.c0(pl.M(12.0f), pl.M(12.0f), lvb.p1(0.2f, -13397548)));
            }
        }
        int i6 = boost.multiplier;
        if (i6 > 0) {
            String valueOf = String.valueOf(i6);
            zz2 zz2Var = this.h0;
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
            gtaVar.i(zz2Var);
        } else {
            gtaVar.i(null);
        }
        if (frameLayout.getVisibility() == 0) {
            int M = pl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            if (ag6.a0) {
                i = M;
            } else {
                i = 0;
            }
            int paddingTop = gtaVar.getPaddingTop();
            if (!ag6.a0) {
                i2 = M;
            }
            gtaVar.setPadding(i, paddingTop, i2, gtaVar.getPaddingBottom());
            return;
        }
        gtaVar.setPadding(0, gtaVar.getPaddingTop(), 0, gtaVar.getPaddingBottom());
    }
}
