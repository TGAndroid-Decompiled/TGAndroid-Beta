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
public final class e97 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final ysb c;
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

    public e97(Context context, int i, a87 a87Var, Runnable runnable, ysb ysbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = a87Var.K1;
        this.a = i6;
        this.c = ysbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = a87Var.k;
        this.E = currentTime - message.date;
        this.n = a87.B0(message);
        this.r = a87Var.e1();
        TLRPC.Message message2 = a87Var.k;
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
        addView(imageView, uxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (fg7.s1(i6).l4.f0.f) {
                i5 = 2131232506;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (a87.Q4(a87Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        aub.x(this, mutate, ctb.F8, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new ee6(textView, gl.M(96.0f), gl.M(2.0f), ysbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = ctb.j5;
        aub.Y(textView, aub.K(0.7f, i7), ysbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, uxe.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, uxe.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        aub.X(textView2, i7, ysbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = yo8.m(linearLayout, textView2, uxe.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = gl.M(20.0f);
        int i8 = ctb.d7;
        ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.75f, ctb.v0(i8, ysbVar)));
        wtb K = aub.K(0.75f, i8);
        m.setBackground(b0);
        aub.j(m, b0, K, null, ysbVar);
        aub.X(m, i7, ysbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(gl.M(5.33f), gl.M(2.0f), gl.M(5.33f), gl.M(2.33f));
        linearLayout.addView(m, uxe.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ysb ysbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        c71 c71Var = new c71(1, ysbVar, context, false);
        c71Var.H(ctb.v0(ctb.h5, ysbVar));
        boolean M3 = fg7.s1(i).M3();
        LinearLayout i9 = mm9.i(context, 1);
        i9.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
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
        int M = gl.M(80.0f);
        int i10 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.v0(i10, ysbVar));
        wtb M2 = aub.M(i10);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, ysbVar);
        i9.addView((View) imageView, uxe.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        int i11 = ctb.j5;
        aub.X(textView, i11, ysbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746766;
        } else {
            i3 = 2131746676;
        }
        textView.setText(ve6.M0(i3, null));
        i9.addView(textView, uxe.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        aub.X(textView2, i11, ysbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = ogc.k(fg7.s1(i).X1(Long.valueOf(j)), true);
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
        mm9.q(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, uxe.t(-1, -2, 1, 32, 9, 32, 19));
        o51 i12 = nsb.i(24, ysbVar, context, true);
        if (z) {
            i5 = 2131746768;
        } else {
            i5 = 2131746678;
        }
        i12.i(ve6.M0(i5, null), false, true);
        i9.addView(i12, uxe.r(-1, 48, 1));
        i12.setOnClickListener(new do3(i12, z, i, c71Var, runnable2, context, ysbVar));
        if (!M3) {
            d97 d97Var = new d97(context, ysbVar);
            d97Var.setGravity(17);
            d97Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            aub.W(d97Var, ctb.z6, ysbVar);
            d97Var.l(" " + ve6.M0(2131746750, null) + " ", false);
            d97Var.setTextSize(14);
            i9.addView(d97Var, uxe.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(gl.o());
            textView3.setGravity(17);
            aub.X(textView3, i11, ysbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746765;
            } else {
                i6 = 2131746675;
            }
            textView3.setText(ve6.M0(i6, null));
            i9.addView(textView3, uxe.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            aub.X(textView4, i11, ysbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746761;
            } else {
                i7 = 2131746671;
            }
            mm9.q(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, uxe.t(-1, -2, 1, 32, 9, 32, 19));
            ep8 ep8Var = new ep8(ysbVar, context, true);
            ep8Var.setOnClickListener(new lx2(z, c71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746767;
            } else {
                i8 = 2131746677;
            }
            ep8Var.c(ve6.M0(i8, null), false, false);
            i9.addView(ep8Var, uxe.t(-1, 48, 1, 0, 0, 0, 4));
        }
        c71Var.N = i9;
        c71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (fg7.s1(this.a).l4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = ve6.a0(null, null, 2131746909, ve6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = ve6.a0(null, null, 2131746908, ve6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = ve6.a0(null, null, 2131746910, ve6.D0().p0().format(new Date(j)), ve6.D0().o0().format(new Date(j)));
                    } else {
                        str = ve6.a0(null, null, 2131746910, ve6.D0().B0().format(new Date(j)), ve6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            } else {
                str = ve6.L(this.w);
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
                    str = ve6.a0(null, null, 2131746918, ve6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = ve6.a0(null, null, 2131746917, ve6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = ve6.a0(null, null, 2131746919, ve6.D0().p0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2)));
                } else {
                    str = ve6.a0(null, null, 2131746919, ve6.D0().B0().format(new Date(j2)), ve6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ae4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = fg7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new m45(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        l21 l21Var;
        super.onDetachedFromWindow();
        h31 h31Var = h31.x;
        if (h31Var != null && (l21Var = h31Var.e) != null && l21Var.getParent() != null && (h31Var.e.getParent().getParent() instanceof z11)) {
            h31Var.b();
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
                float max = Math.max(this.G, gl.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ve6.M0(2131746912, null)) + gl.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ve6.M0(2131746916, null) + this.f.getPaint().measureText(ve6.M0(2131746914, null))) + gl.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ve6.a0(null, null, 2131746913, ve6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) gl.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ve6.a0(null, null, 2131746911, ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ve6.a0(null, null, 2131746915, ve6.D0().p0().format(new Date(currentTimeMillis)), ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(ve6.a0(null, null, 2131746915, ve6.D0().B0().format(new Date(currentTimeMillis)), ve6.D0().o0().format(new Date(currentTimeMillis)))) + gl.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + gl.M(48.0f);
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
