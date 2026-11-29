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
public final class v77 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final wqb c;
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

    public v77(Context context, int i, s67 s67Var, Runnable runnable, wqb wqbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = s67Var.K1;
        this.a = i6;
        this.c = wqbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = s67Var.k;
        this.E = currentTime - message.date;
        this.n = s67.B0(message);
        this.r = s67Var.e1();
        TLRPC.Message message2 = s67Var.k;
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
        addView(imageView, dve.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (ye7.t1(i6).m4.f0.f) {
                i5 = 2131232504;
            } else {
                i5 = 2131231797;
            }
        } else if (i == 2) {
            i5 = 2131231831;
        } else if (s67.Q4(s67Var.k)) {
            i5 = 2131232304;
        } else {
            i5 = 2131232362;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        asb.x(this, mutate, brb.F8, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xc6(textView, hm.L(96.0f), hm.L(2.0f), wqbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = brb.j5;
        asb.Y(textView, asb.K(0.7f, i7), wqbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, dve.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, dve.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        asb.X(textView2, i7, wqbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = um8.m(linearLayout, textView2, dve.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int L = hm.L(20.0f);
        int i8 = brb.d7;
        ShapeDrawable b0 = brb.b0(L, brb.p1(0.75f, brb.v0(i8, wqbVar)));
        wrb K = asb.K(0.75f, i8);
        m.setBackground(b0);
        asb.j(m, b0, K, null, wqbVar);
        asb.X(m, i7, wqbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(hm.L(5.33f), hm.L(2.0f), hm.L(5.33f), hm.L(2.33f));
        linearLayout.addView(m, dve.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, wqb wqbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        q71 q71Var = new q71(1, wqbVar, context, false);
        q71Var.K(brb.v0(brb.h5, wqbVar));
        boolean N3 = ye7.t1(i).N3();
        LinearLayout j2 = mk9.j(context, 1);
        j2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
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
        int L = hm.L(80.0f);
        int i9 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i9, wqbVar));
        wrb M = asb.M(i9);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, wqbVar);
        j2.addView((View) imageView, dve.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        int i10 = brb.j5;
        asb.X(textView, i10, wqbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746742;
        } else {
            i3 = 2131746652;
        }
        textView.setText(nd6.M0(i3, null));
        j2.addView(textView, dve.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        asb.X(textView2, i10, wqbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = nec.k(ye7.t1(i).Y1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746738;
            } else {
                i4 = 2131746739;
            }
        } else if (N3) {
            i4 = 2131746648;
        } else {
            i4 = 2131746649;
        }
        mk9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, dve.t(-1, -2, 1, 32, 9, 32, 19));
        c61 i11 = yqb.i(24, wqbVar, context, true);
        if (z) {
            i5 = 2131746744;
        } else {
            i5 = 2131746654;
        }
        i11.i(nd6.M0(i5, null), false, true);
        j2.addView(i11, dve.r(-1, 48, 1));
        i11.setOnClickListener(new eo3(i11, z, i, q71Var, runnable2, context, wqbVar));
        if (!N3) {
            u77 u77Var = new u77(context, wqbVar);
            u77Var.setGravity(17);
            u77Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            asb.W(u77Var, brb.z6, wqbVar);
            u77Var.l(" " + nd6.M0(2131746726, null) + " ", false);
            u77Var.setTextSize(14);
            j2.addView(u77Var, dve.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(hm.o());
            textView3.setGravity(17);
            asb.X(textView3, i10, wqbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746741;
            } else {
                i6 = 2131746651;
            }
            textView3.setText(nd6.M0(i6, null));
            j2.addView(textView3, dve.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            asb.X(textView4, i10, wqbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746737;
            } else {
                i7 = 2131746647;
            }
            mk9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, dve.t(-1, -2, 1, 32, 9, 32, 19));
            an8 an8Var = new an8(wqbVar, context, true);
            an8Var.setOnClickListener(new nx2(z, q71Var, runnable));
            if (z) {
                i8 = 2131746743;
            } else {
                i8 = 2131746653;
            }
            an8Var.c(nd6.M0(i8, null), false, false);
            j2.addView(an8Var, dve.t(-1, 48, 1, 0, 0, 0, 4));
        }
        q71Var.O = j2;
        q71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (ye7.t1(this.a).m4.f0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = nd6.a0(null, null, 2131746885, nd6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = nd6.a0(null, null, 2131746884, nd6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = nd6.a0(null, null, 2131746886, nd6.D0().p0().format(new Date(j)), nd6.D0().o0().format(new Date(j)));
                    } else {
                        str = nd6.a0(null, null, 2131746886, nd6.D0().B0().format(new Date(j)), nd6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            } else {
                str = nd6.L(this.w);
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
                    str = nd6.a0(null, null, 2131746894, nd6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = nd6.a0(null, null, 2131746893, nd6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = nd6.a0(null, null, 2131746895, nd6.D0().p0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2)));
                } else {
                    str = nd6.a0(null, null, 2131746895, nd6.D0().B0().format(new Date(j2)), nd6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                fd4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = ye7.t1(this.a).k1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new o35(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        z21 z21Var;
        super.onDetachedFromWindow();
        v31 v31Var = v31.x;
        if (v31Var != null && (z21Var = v31Var.e) != null && z21Var.getParent() != null && (v31Var.e.getParent().getParent() instanceof n21)) {
            v31Var.b();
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
                float max = Math.max(this.G, hm.L(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(nd6.M0(2131746888, null)) + hm.L(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(nd6.M0(2131746892, null) + this.f.getPaint().measureText(nd6.M0(2131746890, null))) + hm.L(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(nd6.a0(null, null, 2131746889, nd6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) hm.L(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(nd6.a0(null, null, 2131746887, nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(nd6.a0(null, null, 2131746891, nd6.D0().p0().format(new Date(currentTimeMillis)), nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(nd6.a0(null, null, 2131746891, nd6.D0().B0().format(new Date(currentTimeMillis)), nd6.D0().o0().format(new Date(currentTimeMillis)))) + hm.L(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + hm.L(48.0f);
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
