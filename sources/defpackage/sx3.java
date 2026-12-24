package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
public final class sx3 extends ai9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final vx3 f;

    public sx3(vx3 vx3Var, Context context) {
        this.f = vx3Var;
        this.c = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f.w;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        vx3 vx3Var = this.f;
        if (i == vx3Var.h) {
            return 1;
        }
        if (i == vx3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        vx3 vx3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    xj5 xj5Var = (xj5) view;
                    Long l = (Long) vx3Var.e.get(i - vx3Var.n);
                    long longValue = l.longValue();
                    if (qi3.D(longValue)) {
                        TLRPC.User Z1 = vx3Var.getMessagesController().Z1(l);
                        if (i == vx3Var.r - 1) {
                            z = false;
                        }
                        xj5Var.e(Z1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = vx3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == vx3Var.r - 1) {
                        z = false;
                    }
                    xj5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            gxb gxbVar = (gxb) view;
            gxbVar.g(-1, p0c.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232589);
                this.e = context.getResources().getDrawable(2131232590);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = p0c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            r1c.x(gxbVar, drawable, i3, null, mode);
            r1c.x(gxbVar, drawable2, p0c.e7, null, mode);
            jp2 jp2Var = new jp2(drawable, drawable2);
            String M02 = wi6.M0(2131745252, null);
            if (vx3Var.n == -1) {
                z = false;
            }
            gxbVar.p(M02, jp2Var, z);
            gxbVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        wxb wxbVar = (wxb) view;
        if (i == vx3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = vx3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131751168, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131751167, null));
            }
            if (hqa.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.W2(wi6.M0(2131742245, null)));
            }
            wxbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        ux3 ux3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout xj5Var = new xj5(context, 0, 0, false);
                    ImageView k = ho4.k(context, 2131231636);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    xj5Var.setTag(2131296587, k);
                    if (wi6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    xj5Var.addView(k, n6f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, xj5Var, (byte) 2));
                    r1c.s(k, p0c.V8, null, PorterDuff.Mode.MULTIPLY);
                    ux3Var = xj5Var;
                } else {
                    vx3 vx3Var = this.f;
                    ux3 ux3Var2 = new ux3(vx3Var, context);
                    vx3Var.f = ux3Var2;
                    ux3Var = ux3Var2;
                }
            } else {
                FrameLayout gxbVar = new gxb(context);
                r1c.h(p0c.X5, null, gxbVar);
                ux3Var = gxbVar;
            }
        } else {
            FrameLayout wxbVar = new wxb(context);
            r1c.Z(wxbVar, context, 2131231238, p0c.V6);
            ux3Var = wxbVar;
        }
        return new cj9(ux3Var);
    }

    @Override
    public final void y(cj9 cj9Var) {
        int i = cj9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        r1c.h(p0c.X5, null, cj9Var.a);
    }
}
