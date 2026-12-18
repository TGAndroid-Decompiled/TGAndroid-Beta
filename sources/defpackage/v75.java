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
public final class v75 extends wtc {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final y13 k0;

    public v75(Context context) {
        super(context, 0, 0, false);
        int i;
        int i2;
        this.k0 = new y13(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(j6c.u0(j6c.A6, this.H));
        this.f0.setTypeface(cm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, zdf.c(22.0f, -2));
        this.g0.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = on6.a0;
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
        addView(frameLayout, zdf.d(-2, -2.0f, i3, i2, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        ld0 ld0Var = this.I;
        if (i == 12) {
            ld0Var.h(-31392, -2796986);
        } else if (i == 6) {
            ld0Var.h(-10703110, -12481584);
        } else {
            ld0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.j0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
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

    public void setStatus(TL_stories.Boost boost) {
        int i;
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        int i2 = 0;
        t3b t3bVar = this.b;
        if (!z && !boost.giveaway) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            int i3 = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            gd0 gd0Var = this.a;
            ld0 ld0Var = this.I;
            if (i4 > 0) {
                t3bVar.l(on6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                ld0Var.f(26);
                gd0Var.g(null, ld0Var);
                t3bVar.i(null);
            } else if (boost.unclaimed) {
                t3bVar.l(on6.M0(2131753164, null), false);
                ld0Var.f(18);
                setAvatarColorByMonths(i3);
                gd0Var.g(null, ld0Var);
                t3bVar.i(null);
            } else if (boost.user_id == -1) {
                t3bVar.l(on6.M0(2131753165, null), false);
                ld0Var.f(19);
                setAvatarColorByMonths(i3);
                gd0Var.g(null, ld0Var);
                t3bVar.i(null);
            }
            String format = on6.D0().n0().format(new Date(boost.expires * 1000));
            int i5 = (boost.stars > 0L ? 1 : (boost.stars == 0L ? 0 : -1));
            t3b t3bVar2 = this.c;
            if (i5 > 0) {
                t3bVar2.l(on6.a0(null, null, 2131753231, format), false);
            } else {
                t3bVar2.l(on6.a0(null, null, 2131753511, format), false);
            }
            if (boost.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(2131231959);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(cm.M(4.0f));
                textView.setText(on6.M0(2131753488, null));
                frameLayout.setBackground(j6c.Z(cm.M(12.0f), cm.M(12.0f), j6c.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(2131231965);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(cm.M(4.0f));
                textView.setText(on6.M0(2131753479, null));
                frameLayout.setBackground(j6c.Z(cm.M(12.0f), cm.M(12.0f), j6c.p1(0.2f, -13397548)));
            }
        }
        int i6 = boost.multiplier;
        if (i6 > 0) {
            String valueOf = String.valueOf(i6);
            y13 y13Var = this.k0;
            y13Var.c = valueOf;
            y13Var.e = y13Var.b.measureText(valueOf);
            y13Var.invalidateSelf();
            t3bVar.i(y13Var);
        } else {
            t3bVar.i(null);
        }
        if (frameLayout.getVisibility() == 0) {
            int M = cm.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            if (on6.a0) {
                i = M;
            } else {
                i = 0;
            }
            int paddingTop = t3bVar.getPaddingTop();
            if (!on6.a0) {
                i2 = M;
            }
            t3bVar.setPadding(i, paddingTop, i2, t3bVar.getPaddingBottom());
            return;
        }
        t3bVar.setPadding(0, t3bVar.getPaddingTop(), 0, t3bVar.getPaddingBottom());
    }
}
