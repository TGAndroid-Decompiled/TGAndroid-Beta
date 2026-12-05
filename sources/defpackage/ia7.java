package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Date;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ia7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final hvb c;
    public final LinearLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final long n;
    public final int r;
    public final int s;
    public final int w;
    public final int x;
    public final Runnable y;

    public ia7(Context context, int i, e97 e97Var, Runnable runnable, hvb hvbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = e97Var.K1;
        this.a = i6;
        this.c = hvbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = e97Var.k;
        this.E = currentTime - message.date;
        this.n = e97.B0(message);
        this.r = e97Var.f1();
        TLRPC.Message message2 = e97Var.k;
        if (message2 == null) {
            i2 = 0;
        } else {
            i2 = message2.date;
        }
        this.s = i2;
        if (message2 == null) {
            i3 = 0;
        } else {
            i3 = message2.edit_date;
        }
        this.w = i3;
        if (message2 != null && (messageFwdHeader = message2.fwd_from) != null) {
            i4 = messageFwdHeader.date;
        } else {
            i4 = 0;
        }
        this.x = i4;
        ImageView imageView = new ImageView(context);
        addView(imageView, j0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (kh7.s1(i6).n4.h0.f) {
                i5 = 2131232511;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (e97.R4(e97Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        jwb.x(this, mutate, lvb.F8, hvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new jf6(textView, pl.M(96.0f), pl.M(2.0f), hvbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = lvb.j5;
        jwb.Y(textView, jwb.K(0.7f, i7), hvbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, j0f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, j0f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        jwb.X(textView2, i7, hvbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = xq8.m(linearLayout, textView2, j0f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = pl.M(20.0f);
        int i8 = lvb.d7;
        ShapeDrawable b0 = lvb.b0(M, lvb.p1(0.75f, lvb.v0(i8, hvbVar)));
        fwb K = jwb.K(0.75f, i8);
        m.setBackground(b0);
        jwb.j(m, b0, K, null, hvbVar);
        jwb.X(m, i7, hvbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(pl.M(5.33f), pl.M(2.0f), pl.M(5.33f), pl.M(2.33f));
        linearLayout.addView(m, j0f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, hvb hvbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        p71 p71Var = new p71(1, hvbVar, context, false);
        p71Var.G(lvb.v0(lvb.h5, hvbVar));
        boolean N3 = kh7.s1(i).N3();
        LinearLayout i9 = io9.i(context, 1);
        i9.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624077;
        } else {
            i2 = 2131624079;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pl.M(80.0f);
        int i10 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.v0(i10, hvbVar));
        fwb M2 = jwb.M(i10);
        imageView.setBackground(K);
        jwb.j(imageView, K, M2, null, hvbVar);
        i9.addView((View) imageView, j0f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        int i11 = lvb.j5;
        jwb.X(textView, i11, hvbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746721;
        } else {
            i3 = 2131746631;
        }
        textView.setText(ag6.M0(i3, null));
        i9.addView(textView, j0f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        jwb.X(textView2, i11, hvbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = bjc.k(kh7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746717;
            } else {
                i4 = 2131746718;
            }
        } else if (N3) {
            i4 = 2131746627;
        } else {
            i4 = 2131746628;
        }
        io9.q(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, j0f.t(-1, -2, 1, 32, 9, 32, 19));
        b61 i12 = wub.i(24, hvbVar, context, true);
        if (z) {
            i5 = 2131746723;
        } else {
            i5 = 2131746633;
        }
        i12.i(ag6.M0(i5, null), false, true);
        i9.addView(i12, j0f.r(-1, 48, 1));
        i12.setOnClickListener(new yo3(i12, z, i, p71Var, runnable2, context, hvbVar));
        if (!N3) {
            ha7 ha7Var = new ha7(context, hvbVar);
            ha7Var.setGravity(17);
            ha7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            jwb.W(ha7Var, lvb.z6, hvbVar);
            ha7Var.l(" " + ag6.M0(2131746705, null) + " ", false);
            ha7Var.setTextSize(14);
            i9.addView(ha7Var, j0f.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(pl.o());
            textView3.setGravity(17);
            jwb.X(textView3, i11, hvbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746720;
            } else {
                i6 = 2131746630;
            }
            textView3.setText(ag6.M0(i6, null));
            i9.addView(textView3, j0f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            jwb.X(textView4, i11, hvbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746716;
            } else {
                i7 = 2131746626;
            }
            io9.q(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, j0f.t(-1, -2, 1, 32, 9, 32, 19));
            dr8 dr8Var = new dr8(hvbVar, context, true);
            dr8Var.setOnClickListener(new ey2(z, p71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746722;
            } else {
                i8 = 2131746632;
            }
            dr8Var.c(ag6.M0(i8, null), false, false);
            i9.addView(dr8Var, j0f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        p71Var.N = i9;
        p71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (kh7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = ag6.a0(null, null, 2131746864, ag6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = ag6.a0(null, null, 2131746863, ag6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = ag6.a0(null, null, 2131746865, ag6.D0().p0().format(new Date(j)), ag6.D0().o0().format(new Date(j)));
                    } else {
                        str = ag6.a0(null, null, 2131746865, ag6.D0().B0().format(new Date(j)), ag6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            } else {
                str = ag6.L(this.w);
            }
            textView.setText(str);
        } else if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView2 = this.e;
            long j2 = this.x * 1000;
            try {
                Calendar calendar2 = Calendar.getInstance();
                int i5 = calendar2.get(6);
                int i6 = calendar2.get(1);
                calendar2.setTimeInMillis(j2);
                int i7 = calendar2.get(6);
                int i8 = calendar2.get(1);
                if (i7 == i5 && i6 == i8) {
                    str = ag6.a0(null, null, 2131746873, ag6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = ag6.a0(null, null, 2131746872, ag6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = ag6.a0(null, null, 2131746874, ag6.D0().p0().format(new Date(j2)), ag6.D0().o0().format(new Date(j2)));
                } else {
                    str = ag6.a0(null, null, 2131746874, ag6.D0().B0().format(new Date(j2)), ag6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ef4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = kh7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new p55(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        y21 y21Var;
        super.onDetachedFromWindow();
        u31 u31Var = u31.x;
        if (u31Var != null && (y21Var = u31Var.e) != null && y21Var.getParent() != null && (u31Var.e.getParent().getParent() instanceof m21)) {
            u31Var.b();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.G < 0.0f) {
            this.G = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (!z) {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.G, pl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ag6.M0(2131746867, null)) + pl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ag6.M0(2131746871, null) + this.f.getPaint().measureText(ag6.M0(2131746869, null))) + pl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ag6.a0(null, null, 2131746868, ag6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) pl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ag6.a0(null, null, 2131746866, ag6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ag6.a0(null, null, 2131746870, ag6.D0().p0().format(new Date(currentTimeMillis)), ag6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(ag6.a0(null, null, 2131746870, ag6.D0().B0().format(new Date(currentTimeMillis)), ag6.D0().o0().format(new Date(currentTimeMillis)))) + pl.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + pl.M(48.0f);
            }
        }
        int i4 = 1073741824;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = this.G;
        if (size >= f2 && mode != Integer.MIN_VALUE) {
            i4 = mode;
        } else {
            size = (int) f2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
