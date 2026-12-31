package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
public final class e25 extends whf {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public glb j0;
    public final ky2 k0;

    public e25(Context context) {
        super(context, 0, 0, false);
        int i;
        int i2;
        this.k0 = new ky2(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(ave.u0(ave.A6, this.H));
        this.f0.setTypeface(pm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, g2i.c(22.0f, -2));
        this.g0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = rf6.a0;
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
        addView(frameLayout, g2i.d(-2, -2.0f, i3, i2, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        nd0 nd0Var = this.I;
        if (i == 12) {
            nd0Var.h(-31392, -2796986);
        } else if (i == 6) {
            nd0Var.h(-10703110, -12481584);
        } else {
            nd0Var.h(-6631068, -11945404);
        }
    }

    public glb getBoost() {
        return this.j0;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        if (this.W) {
            if (rf6.a0) {
                M = 0.0f;
            } else {
                M = pm.M(70.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (rf6.a0) {
                i = pm.M(70.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ave.h0);
        }
    }

    public void setStatus(glb glbVar) {
        int i;
        this.j0 = glbVar;
        boolean z = glbVar.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        int i2 = 0;
        kpa kpaVar = this.b;
        if (!z && !glbVar.giveaway) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            int i3 = ((glbVar.expires - glbVar.date) / 30) / 86400;
            long j = glbVar.stars;
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            jd0 jd0Var = this.a;
            nd0 nd0Var = this.I;
            if (i4 > 0) {
                kpaVar.l(rf6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                nd0Var.f(26);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            } else if (glbVar.unclaimed) {
                kpaVar.l(rf6.M0(2131753132, null), false);
                nd0Var.f(18);
                setAvatarColorByMonths(i3);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            } else if (glbVar.user_id == -1) {
                kpaVar.l(rf6.M0(2131753133, null), false);
                nd0Var.f(19);
                setAvatarColorByMonths(i3);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            }
            String format = rf6.D0().n0().format(new Date(glbVar.expires * 1000));
            int i5 = (glbVar.stars > 0L ? 1 : (glbVar.stars == 0L ? 0 : -1));
            kpa kpaVar2 = this.c;
            if (i5 > 0) {
                kpaVar2.l(rf6.a0(null, null, 2131753199, format), false);
            } else {
                kpaVar2.l(rf6.a0(null, null, 2131753479, format), false);
            }
            if (glbVar.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(2131231960);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(rf6.M0(2131753456, null));
                frameLayout.setBackground(ave.a0(pm.M(12.0f), pm.M(12.0f), ave.q1(0.2f, -3240417)));
            }
            if (glbVar.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(2131231966);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(rf6.M0(2131753447, null));
                frameLayout.setBackground(ave.a0(pm.M(12.0f), pm.M(12.0f), ave.q1(0.2f, -13397548)));
            }
        }
        int i6 = glbVar.multiplier;
        if (i6 > 0) {
            String valueOf = String.valueOf(i6);
            ky2 ky2Var = this.k0;
            ky2Var.c = valueOf;
            ky2Var.e = ky2Var.b.measureText(valueOf);
            ky2Var.invalidateSelf();
            kpaVar.i(ky2Var);
        } else {
            kpaVar.i(null);
        }
        if (frameLayout.getVisibility() == 0) {
            int M = pm.M(22.0f) + ((int) qp8.e(textView, textView.getPaint()));
            if (rf6.a0) {
                i = M;
            } else {
                i = 0;
            }
            int paddingTop = kpaVar.getPaddingTop();
            if (!rf6.a0) {
                i2 = M;
            }
            kpaVar.setPadding(i, paddingTop, i2, kpaVar.getPaddingBottom());
            return;
        }
        kpaVar.setPadding(0, kpaVar.getPaddingTop(), 0, kpaVar.getPaddingBottom());
    }
}
