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
public final class rx3 extends dg9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final ux3 f;

    public rx3(ux3 ux3Var, Context context) {
        this.f = ux3Var;
        this.c = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        ux3 ux3Var = this.f;
        if (i == ux3Var.h) {
            return 1;
        }
        if (i == ux3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        ux3 ux3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    kj5 kj5Var = (kj5) view;
                    Long l = (Long) ux3Var.e.get(i - ux3Var.n);
                    long longValue = l.longValue();
                    if (si3.D(longValue)) {
                        TLRPC.User X1 = ux3Var.getMessagesController().X1(l);
                        if (i == ux3Var.r - 1) {
                            z = false;
                        }
                        kj5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = ux3Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == ux3Var.r - 1) {
                        z = false;
                    }
                    kj5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            yub yubVar = (yub) view;
            yubVar.g(-1, eyb.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232585);
                this.e = context.getResources().getDrawable(2131232586);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = eyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            gzb.x(yubVar, drawable, i3, null, mode);
            gzb.x(yubVar, drawable2, eyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M02 = ii6.M0(2131745302, null);
            if (ux3Var.n == -1) {
                z = false;
            }
            yubVar.p(M02, lp2Var, z);
            yubVar.getImageView().setPadding(0, bm.M(7.0f), 0, 0);
            return;
        }
        ovb ovbVar = (ovb) view;
        if (i == ux3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = ux3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) ii6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) ii6.M0(2131751170, null));
            }
            if (hoa.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) bm.V2(ii6.M0(2131742328, null)));
            }
            ovbVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        tx3 tx3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout kj5Var = new kj5(context, 0, 0, false);
                    ImageView k = jo4.k(context, 2131231634);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    kj5Var.setTag(2131296587, k);
                    if (ii6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    kj5Var.addView(k, j3f.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new h8(this, kj5Var, (byte) 2));
                    gzb.s(k, eyb.V8, null, PorterDuff.Mode.MULTIPLY);
                    tx3Var = kj5Var;
                } else {
                    ux3 ux3Var = this.f;
                    tx3 tx3Var2 = new tx3(ux3Var, context);
                    ux3Var.f = tx3Var2;
                    tx3Var = tx3Var2;
                }
            } else {
                FrameLayout yubVar = new yub(context);
                gzb.h(eyb.X5, null, yubVar);
                tx3Var = yubVar;
            }
        } else {
            FrameLayout ovbVar = new ovb(context);
            gzb.Z(ovbVar, context, 2131231236, eyb.V6);
            tx3Var = ovbVar;
        }
        return new fh9(tx3Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        int i = fh9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        gzb.h(eyb.X5, null, fh9Var.a);
    }
}
