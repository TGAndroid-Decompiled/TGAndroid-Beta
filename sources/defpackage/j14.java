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
public final class j14 extends tn9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final m14 f;

    public j14(m14 m14Var, Context context) {
        this.f = m14Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        m14 m14Var = this.f;
        if (i == m14Var.h) {
            return 1;
        }
        if (i == m14Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        m14 m14Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    ip5 ip5Var = (ip5) view;
                    Long l = (Long) m14Var.e.get(i - m14Var.n);
                    long longValue = l.longValue();
                    if (im3.D(longValue)) {
                        TLRPC.User b2 = m14Var.getMessagesController().b2(l);
                        if (i == m14Var.r - 1) {
                            z = false;
                        }
                        ip5Var.e(b2, null, null, z);
                        return;
                    }
                    TLRPC.Chat O0 = m14Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (i == m14Var.r - 1) {
                        z = false;
                    }
                    ip5Var.e(O0, null, null, z);
                    return;
                }
                return;
            }
            w3c w3cVar = (w3c) view;
            w3cVar.g(-1, d7c.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232590);
                this.e = context.getResources().getDrawable(2131232591);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = d7c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            f8c.x(w3cVar, drawable, i3, null, mode);
            f8c.x(w3cVar, drawable2, d7c.e7, null, mode);
            qr2 qr2Var = new qr2(drawable, drawable2);
            String M0 = uo6.M0(2131745224, null);
            if (m14Var.n == -1) {
                z = false;
            }
            w3cVar.p(M0, qr2Var, z);
            w3cVar.getImageView().setPadding(0, cn.M(7.0f), 0, 0);
            return;
        }
        m4c m4cVar = (m4c) view;
        if (i == m14Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = m14Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131751135, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131751134, null));
            }
            if (xwa.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cn.W2(uo6.M0(2131742217, null)));
            }
            m4cVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        l14 l14Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout ip5Var = new ip5(context, 0, 0, false);
                    ImageView l = pl4.l(context, 2131231637);
                    l.setScaleType(ImageView.ScaleType.CENTER);
                    ip5Var.setTag(2131296587, l);
                    if (uo6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    ip5Var.addView(l, eff.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    l.setOnTouchListener(new h8(this, ip5Var, (byte) 2));
                    f8c.s(l, d7c.V8, null, PorterDuff.Mode.MULTIPLY);
                    l14Var = ip5Var;
                } else {
                    m14 m14Var = this.f;
                    l14 l14Var2 = new l14(m14Var, context);
                    m14Var.f = l14Var2;
                    l14Var = l14Var2;
                }
            } else {
                FrameLayout w3cVar = new w3c(context);
                f8c.h(d7c.X5, null, w3cVar);
                l14Var = w3cVar;
            }
        } else {
            FrameLayout m4cVar = new m4c(context);
            f8c.Z(m4cVar, context, 2131231239, d7c.V6);
            l14Var = m4cVar;
        }
        return new vo9(l14Var);
    }

    @Override
    public final void y(vo9 vo9Var) {
        int i = vo9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        f8c.h(d7c.X5, null, vo9Var.a);
    }
}
