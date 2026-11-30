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
public final class d87 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final trb c;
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

    public d87(Context context, int i, a77 a77Var, Runnable runnable, trb trbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = a77Var.K1;
        this.a = i6;
        this.c = trbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = a77Var.k;
        this.E = currentTime - message.date;
        this.n = a77.B0(message);
        this.r = a77Var.e1();
        TLRPC.Message message2 = a77Var.k;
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
        addView(imageView, rwe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (ef7.s1(i6).l4.f0.f) {
                i5 = 2131232506;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (a77.Q4(a77Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        vsb.x(this, mutate, xrb.F8, trbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new gd6(textView, hl.M(96.0f), hl.M(2.0f), trbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = xrb.j5;
        vsb.Y(textView, vsb.K(0.7f, i7), trbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, rwe.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, rwe.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        vsb.X(textView2, i7, trbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = tn8.m(linearLayout, textView2, rwe.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = hl.M(20.0f);
        int i8 = xrb.d7;
        ShapeDrawable b0 = xrb.b0(M, xrb.p1(0.75f, xrb.v0(i8, trbVar)));
        rsb K = vsb.K(0.75f, i8);
        m.setBackground(b0);
        vsb.j(m, b0, K, null, trbVar);
        vsb.X(m, i7, trbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(hl.M(5.33f), hl.M(2.0f), hl.M(5.33f), hl.M(2.33f));
        linearLayout.addView(m, rwe.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, trb trbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        r61 r61Var = new r61(1, trbVar, context, false);
        r61Var.K(xrb.v0(xrb.h5, trbVar));
        boolean M3 = ef7.s1(i).M3();
        LinearLayout i9 = jl9.i(context, 1);
        i9.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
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
        int M = hl.M(80.0f);
        int i10 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i10, trbVar));
        rsb M2 = vsb.M(i10);
        imageView.setBackground(K);
        vsb.j(imageView, K, M2, null, trbVar);
        i9.addView((View) imageView, rwe.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        int i11 = xrb.j5;
        vsb.X(textView, i11, trbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746766;
        } else {
            i3 = 2131746676;
        }
        textView.setText(xd6.M0(i3, null));
        i9.addView(textView, rwe.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        vsb.X(textView2, i11, trbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = jfc.k(ef7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (M3) {
                i4 = 2131746762;
            } else {
                i4 = 2131746763;
            }
        } else if (M3) {
            i4 = 2131746672;
        } else {
            i4 = 2131746673;
        }
        jl9.q(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, rwe.t(-1, -2, 1, 32, 9, 32, 19));
        d51 i12 = irb.i(24, trbVar, context, true);
        if (z) {
            i5 = 2131746768;
        } else {
            i5 = 2131746678;
        }
        i12.i(xd6.M0(i5, null), false, true);
        i9.addView(i12, rwe.r(-1, 48, 1));
        i12.setOnClickListener(new kn3(i12, z, i, r61Var, runnable2, context, trbVar));
        if (!M3) {
            c87 c87Var = new c87(context, trbVar);
            c87Var.setGravity(17);
            c87Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            vsb.W(c87Var, xrb.z6, trbVar);
            c87Var.l(" " + xd6.M0(2131746750, null) + " ", false);
            c87Var.setTextSize(14);
            i9.addView(c87Var, rwe.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(hl.o());
            textView3.setGravity(17);
            vsb.X(textView3, i11, trbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746765;
            } else {
                i6 = 2131746675;
            }
            textView3.setText(xd6.M0(i6, null));
            i9.addView(textView3, rwe.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            vsb.X(textView4, i11, trbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746761;
            } else {
                i7 = 2131746671;
            }
            jl9.q(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, rwe.t(-1, -2, 1, 32, 9, 32, 19));
            zn8 zn8Var = new zn8(trbVar, context, true);
            zn8Var.setOnClickListener(new sw2(z, r61Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746767;
            } else {
                i8 = 2131746677;
            }
            zn8Var.c(xd6.M0(i8, null), false, false);
            i9.addView(zn8Var, rwe.t(-1, 48, 1, 0, 0, 0, 4));
        }
        r61Var.O = i9;
        r61Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (ef7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = xd6.a0(null, null, 2131746909, xd6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = xd6.a0(null, null, 2131746908, xd6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = xd6.a0(null, null, 2131746910, xd6.D0().p0().format(new Date(j)), xd6.D0().o0().format(new Date(j)));
                    } else {
                        str = xd6.a0(null, null, 2131746910, xd6.D0().B0().format(new Date(j)), xd6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            } else {
                str = xd6.L(this.w);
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
                    str = xd6.a0(null, null, 2131746918, xd6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = xd6.a0(null, null, 2131746917, xd6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = xd6.a0(null, null, 2131746919, xd6.D0().p0().format(new Date(j2)), xd6.D0().o0().format(new Date(j2)));
                } else {
                    str = xd6.a0(null, null, 2131746919, xd6.D0().B0().format(new Date(j2)), xd6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ed4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = ef7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new o35(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        a21 a21Var;
        super.onDetachedFromWindow();
        w21 w21Var = w21.x;
        if (w21Var != null && (a21Var = w21Var.e) != null && a21Var.getParent() != null && (w21Var.e.getParent().getParent() instanceof o11)) {
            w21Var.b();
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
                float max = Math.max(this.G, hl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(xd6.M0(2131746912, null)) + hl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(xd6.M0(2131746916, null) + this.f.getPaint().measureText(xd6.M0(2131746914, null))) + hl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(xd6.a0(null, null, 2131746913, xd6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) hl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(xd6.a0(null, null, 2131746911, xd6.D0().o0().format(new Date(currentTimeMillis)))) + hl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(xd6.a0(null, null, 2131746915, xd6.D0().p0().format(new Date(currentTimeMillis)), xd6.D0().o0().format(new Date(currentTimeMillis)))) + hl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(xd6.a0(null, null, 2131746915, xd6.D0().B0().format(new Date(currentTimeMillis)), xd6.D0().o0().format(new Date(currentTimeMillis)))) + hl.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + hl.M(48.0f);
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
