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
public final class uv3 extends t99 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final xv3 f;

    public uv3(xv3 xv3Var, Context context) {
        this.f = xv3Var;
        this.c = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        xv3 xv3Var = this.f;
        if (i == xv3Var.h) {
            return 1;
        }
        if (i == xv3Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        xv3 xv3Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    ue5 ue5Var = (ue5) view;
                    Long l = (Long) xv3Var.e.get(i - xv3Var.n);
                    long longValue = l.longValue();
                    if (fh3.D(longValue)) {
                        TLRPC.User Y1 = xv3Var.getMessagesController().Y1(l);
                        if (i == xv3Var.r - 1) {
                            z = false;
                        }
                        ue5Var.e(Y1, null, null, z);
                        return;
                    }
                    TLRPC.Chat N0 = xv3Var.getMessagesController().N0(Long.valueOf(-longValue));
                    if (i == xv3Var.r - 1) {
                        z = false;
                    }
                    ue5Var.e(N0, null, null, z);
                    return;
                }
                return;
            }
            tnb tnbVar = (tnb) view;
            tnbVar.g(-1, brb.q6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232576);
                this.e = context.getResources().getDrawable(2131232577);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = brb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            asb.x(tnbVar, drawable, i3, null, mode);
            asb.x(tnbVar, drawable2, brb.k7, null, mode);
            go2 go2Var = new go2(drawable, drawable2);
            String M0 = nd6.M0(2131745364, null);
            if (xv3Var.n == -1) {
                z = false;
            }
            tnbVar.p(M0, go2Var, z);
            tnbVar.getImageView().setPadding(0, hm.L(7.0f), 0, 0);
            return;
        }
        job jobVar = (job) view;
        if (i == xv3Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = xv3Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131751145, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131751144, null));
            }
            if (rha.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) hm.S2(nd6.M0(2131742470, null)));
            }
            jobVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        wv3 wv3Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout ue5Var = new ue5(context, 0, 0, false);
                    ImageView k = te4.k(context, 2131231632);
                    k.setScaleType(ImageView.ScaleType.CENTER);
                    ue5Var.setTag(2131296587, k);
                    if (nd6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    ue5Var.addView(k, dve.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    k.setOnTouchListener(new f8(this, ue5Var, (byte) 2));
                    asb.s(k, brb.b9, null, PorterDuff.Mode.MULTIPLY);
                    wv3Var = ue5Var;
                } else {
                    xv3 xv3Var = this.f;
                    wv3 wv3Var2 = new wv3(xv3Var, context);
                    xv3Var.f = wv3Var2;
                    wv3Var = wv3Var2;
                }
            } else {
                FrameLayout tnbVar = new tnb(context);
                asb.h(brb.d6, null, tnbVar);
                wv3Var = tnbVar;
            }
        } else {
            FrameLayout jobVar = new job(context);
            asb.Z(jobVar, context, 2131231234, brb.b7);
            wv3Var = jobVar;
        }
        return new xa9(wv3Var);
    }

    @Override
    public final void y(xa9 xa9Var) {
        int i = xa9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        asb.h(brb.d6, null, xa9Var.a);
    }
}
