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
public final class e04 extends an9 {
    public final Context c;
    public Drawable d;
    public Drawable e;
    public final h04 f;

    public e04(h04 h04Var, Context context) {
        this.f = h04Var;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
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
        h04 h04Var = this.f;
        if (i == h04Var.h) {
            return 1;
        }
        if (i == h04Var.s) {
            return 0;
        }
        return 3;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        int i2 = co9Var.f;
        View view = co9Var.a;
        h04 h04Var = this.f;
        boolean z = true;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 3) {
                    fo5 fo5Var = (fo5) view;
                    Long l = (Long) h04Var.e.get(i - h04Var.n);
                    long longValue = l.longValue();
                    if (gl3.D(longValue)) {
                        TLRPC.User X1 = h04Var.getMessagesController().X1(l);
                        if (i == h04Var.r - 1) {
                            z = false;
                        }
                        fo5Var.e(X1, null, null, z);
                        return;
                    }
                    TLRPC.Chat M0 = h04Var.getMessagesController().M0(Long.valueOf(-longValue));
                    if (i == h04Var.r - 1) {
                        z = false;
                    }
                    fo5Var.e(M0, null, null, z);
                    return;
                }
                return;
            }
            b3c b3cVar = (b3c) view;
            b3cVar.g(-1, j6c.k6);
            if (this.d == null) {
                Context context = this.c;
                this.d = context.getResources().getDrawable(2131232589);
                this.e = context.getResources().getDrawable(2131232590);
            }
            Drawable drawable = this.d;
            Drawable drawable2 = this.e;
            int i3 = j6c.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            m7c.x(b3cVar, drawable, i3, null, mode);
            m7c.x(b3cVar, drawable2, j6c.e7, null, mode);
            pq2 pq2Var = new pq2(drawable, drawable2);
            String M02 = on6.M0(2131745266, null);
            if (h04Var.n == -1) {
                z = false;
            }
            b3cVar.p(M02, pq2Var, z);
            b3cVar.getImageView().setPadding(0, cm.M(7.0f), 0, 0);
            return;
        }
        r3c r3cVar = (r3c) view;
        if (i == h04Var.s) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i4 = h04Var.x;
            if (i4 == 0) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131751171, null));
            } else if (i4 == 1) {
                spannableStringBuilder.append((CharSequence) on6.M0(2131751170, null));
            }
            if (hwa.r.length() > 0) {
                spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) cm.V2(on6.M0(2131742290, null)));
            }
            r3cVar.setText(spannableStringBuilder);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        g04 g04Var;
        int i2;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    FrameLayout fo5Var = new fo5(context, 0, 0, false);
                    ImageView l = nk4.l(context, 2131231636);
                    l.setScaleType(ImageView.ScaleType.CENTER);
                    fo5Var.setTag(2131296587, l);
                    if (on6.a0) {
                        i2 = 3;
                    } else {
                        i2 = 5;
                    }
                    fo5Var.addView(l, zdf.d(40, -1.0f, i2 | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                    l.setOnTouchListener(new h8(this, fo5Var, (byte) 2));
                    m7c.s(l, j6c.V8, null, PorterDuff.Mode.MULTIPLY);
                    g04Var = fo5Var;
                } else {
                    h04 h04Var = this.f;
                    g04 g04Var2 = new g04(h04Var, context);
                    h04Var.f = g04Var2;
                    g04Var = g04Var2;
                }
            } else {
                FrameLayout b3cVar = new b3c(context);
                m7c.h(j6c.X5, null, b3cVar);
                g04Var = b3cVar;
            }
        } else {
            FrameLayout r3cVar = new r3c(context);
            m7c.Z(r3cVar, context, 2131231238, j6c.V6);
            g04Var = r3cVar;
        }
        return new co9(g04Var);
    }

    @Override
    public final void y(co9 co9Var) {
        int i = co9Var.f;
        if (i != 3 && i != 1) {
            return;
        }
        m7c.h(j6c.X5, null, co9Var.a);
    }
}
