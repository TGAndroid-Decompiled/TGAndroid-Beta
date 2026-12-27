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
public final class g14 extends no9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final j14 f;

    public g14(j14 j14Var, Context context) {
        this.f = j14Var;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        j14 j14Var = this.f;
        if (i == j14Var.h) {
            return 1;
        }
        if (i == j14Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        j14 j14Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    dp5 dp5Var = (dp5) view;
                    Long l = (Long) j14Var.e.get(i - j14Var.n);
                    long longValue = l.longValue();
                    if (dm3.D(longValue)) {
                        TLRPC.User b2 = j14Var.getMessagesController().b2(l);
                        if (i == j14Var.r - 1) {
                            z = false;
                        }
                        dp5Var.e(b2, null, null, z);
                        return;
                    }
                    TLRPC.Chat O0 = j14Var.getMessagesController().O0(Long.valueOf(-longValue));
                    if (i == j14Var.r - 1) {
                        z = false;
                    }
                    dp5Var.e(O0, null, null, z);
                    return;
                }
                return;
            }
            hod hodVar = (hod) view;
            hodVar.g(-1, ord.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232590);
                this.e = context.getResources().getDrawable(2131232591);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = ord.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            qsd.x(hodVar, drawable, i3, null, mode);
            qsd.x(hodVar, drawable2, ord.e7, null, mode);
            kr2 kr2Var = new kr2(drawable, drawable2);
            String M0 = qo6.M0(2131745224, null);
            if (j14Var.n == -1) {
                z = false;
            }
            hodVar.p(M0, kr2Var, z);
            hodVar.getImageView().setPadding(0, an.M(7.0f), 0, 0);
            return;
        }
        xod xodVar = (xod) view;
        if (i == j14Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = j14Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131751135, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131751134, null));
            }
            if (pxa.q.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) an.X2(qo6.M0(2131742217, null)));
            }
            xodVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        i14 i14Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout dp5Var = new dp5(context, 0, 0, false);
                    ImageView l = kl4.l(context, 2131231637);
                    l.setScaleType(ImageView.ScaleType.CENTER);
                    dp5Var.setTag(2131296587, l);
                    if (qo6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    dp5Var.addView(l, tzg.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    l.setOnTouchListener(new h8(this, dp5Var, (byte) 2));
                    qsd.s(l, ord.V8, null, PorterDuff.Mode.MULTIPLY);
                    i14Var = dp5Var;
                } else {
                    j14 j14Var = this.f;
                    i14 i14Var2 = new i14(j14Var, context);
                    j14Var.f = i14Var2;
                    i14Var = i14Var2;
                }
            } else {
                FrameLayout hodVar = new hod(context);
                qsd.h(ord.X5, null, hodVar);
                i14Var = hodVar;
            }
        } else {
            FrameLayout xodVar = new xod(context);
            qsd.Z(xodVar, context, 2131231239, ord.V6);
            i14Var = xodVar;
        }
        return new pp9(i14Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        qsd.h(ord.X5, null, pp9Var.a);
    }
}
