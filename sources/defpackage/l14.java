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
public final class l14 extends to9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final o14 f;

    public l14(o14 o14Var, Context context) {
        this.f = o14Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        o14 o14Var = this.f;
        if (i == o14Var.h) {
            return 1;
        }
        if (i == o14Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        o14 o14Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    mp5 mp5Var = (mp5) view;
                    Long l = (Long) o14Var.e.get(i - o14Var.n);
                    long longValue = l.longValue();
                    if (km3.D(longValue)) {
                        TLRPC.User a2 = o14Var.getMessagesController().a2(l);
                        if (i == o14Var.r - 1) {
                            z = false;
                        }
                        mp5Var.e(a2, null, null, z);
                        return;
                    }
                    TLRPC.Chat N0 = o14Var.getMessagesController().N0(Long.valueOf(-longValue));
                    if (i == o14Var.r - 1) {
                        z = false;
                    }
                    mp5Var.e(N0, null, null, z);
                    return;
                }
                return;
            }
            c5c c5cVar = (c5c) view;
            c5cVar.g(-1, l8c.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232590);
                this.e = context.getResources().getDrawable(2131232591);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = l8c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            n9c.x(c5cVar, drawable, i3, null, mode);
            n9c.x(c5cVar, drawable2, l8c.e7, null, mode);
            sr2 sr2Var = new sr2(drawable, drawable2);
            String M0 = xo6.M0(2131745221, null);
            if (o14Var.n == -1) {
                z = false;
            }
            c5cVar.p(M0, sr2Var, z);
            c5cVar.getImageView().setPadding(0, cn.M(7.0f), 0, 0);
            return;
        }
        s5c s5cVar = (s5c) view;
        if (i == o14Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = o14Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131751135, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131751134, null));
            }
            if (yxa.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cn.W2(xo6.M0(2131742214, null)));
            }
            s5cVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        n14 n14Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout mp5Var = new mp5(context, 0, 0, false);
                    ImageView l = rl4.l(context, 2131231637);
                    l.setScaleType(ImageView.ScaleType.CENTER);
                    mp5Var.setTag(2131296587, l);
                    if (xo6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    mp5Var.addView(l, mgf.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    l.setOnTouchListener(new h8(this, mp5Var, (byte) 2));
                    n9c.s(l, l8c.V8, null, PorterDuff.Mode.MULTIPLY);
                    n14Var = mp5Var;
                } else {
                    o14 o14Var = this.f;
                    n14 n14Var2 = new n14(o14Var, context);
                    o14Var.f = n14Var2;
                    n14Var = n14Var2;
                }
            } else {
                FrameLayout c5cVar = new c5c(context);
                n9c.h(l8c.X5, null, c5cVar);
                n14Var = c5cVar;
            }
        } else {
            FrameLayout s5cVar = new s5c(context);
            n9c.Z(s5cVar, context, 2131231239, l8c.V6);
            n14Var = s5cVar;
        }
        return new vp9(n14Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        int i = vp9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        n9c.h(l8c.X5, null, vp9Var.a);
    }
}
