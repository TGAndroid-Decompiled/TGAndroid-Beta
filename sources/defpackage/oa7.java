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
public final class oa7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final nvb c;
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

    public oa7(Context context, int i, k97 k97Var, Runnable runnable, nvb nvbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = k97Var.K1;
        this.a = i6;
        this.c = nvbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = k97Var.k;
        this.E = currentTime - message.date;
        this.n = k97.B0(message);
        this.r = k97Var.f1();
        TLRPC.Message message2 = k97Var.k;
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
        addView(imageView, n0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (qh7.s1(i6).n4.h0.f) {
                i5 = 2131232511;
            } else {
                i5 = 2131231799;
            }
        } else if (i == 2) {
            i5 = 2131231833;
        } else if (k97.R4(k97Var.k)) {
            i5 = 2131232306;
        } else {
            i5 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        qwb.x(this, mutate, svb.F8, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new of6(textView, ul.M(96.0f), ul.M(2.0f), nvbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = svb.j5;
        qwb.Y(textView, qwb.K(0.7f, i7), nvbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, n0f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, n0f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        qwb.X(textView2, i7, nvbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = er8.m(linearLayout, textView2, n0f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = ul.M(20.0f);
        int i8 = svb.d7;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.75f, svb.w0(i8, nvbVar)));
        mwb K = qwb.K(0.75f, i8);
        m.setBackground(b0);
        qwb.j(m, b0, K, null, nvbVar);
        qwb.X(m, i7, nvbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(ul.M(5.33f), ul.M(2.0f), ul.M(5.33f), ul.M(2.33f));
        linearLayout.addView(m, n0f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, nvb nvbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        u71 u71Var = new u71(1, nvbVar, context, false);
        u71Var.G(svb.w0(svb.h5, nvbVar));
        boolean N3 = qh7.s1(i).N3();
        LinearLayout j2 = to9.j(context, 1);
        j2.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624078;
        } else {
            i2 = 2131624080;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = ul.M(80.0f);
        int i9 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i9, nvbVar));
        mwb M2 = qwb.M(i9);
        imageView.setBackground(K);
        qwb.j(imageView, K, M2, null, nvbVar);
        j2.addView((View) imageView, n0f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        int i10 = svb.j5;
        qwb.X(textView, i10, nvbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746722;
        } else {
            i3 = 2131746632;
        }
        textView.setText(fg6.M0(i3, null));
        j2.addView(textView, n0f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        qwb.X(textView2, i10, nvbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = ijc.k(qh7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746718;
            } else {
                i4 = 2131746719;
            }
        } else if (N3) {
            i4 = 2131746628;
        } else {
            i4 = 2131746629;
        }
        to9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, n0f.t(-1, -2, 1, 32, 9, 32, 19));
        g61 i11 = pvb.i(24, nvbVar, context, true);
        if (z) {
            i5 = 2131746724;
        } else {
            i5 = 2131746634;
        }
        i11.i(fg6.M0(i5, null), false, true);
        j2.addView(i11, n0f.r(-1, 48, 1));
        i11.setOnClickListener(new ep3(i11, z, i, u71Var, runnable2, context, nvbVar));
        if (!N3) {
            na7 na7Var = new na7(context, nvbVar);
            na7Var.setGravity(17);
            na7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            qwb.W(na7Var, svb.z6, nvbVar);
            na7Var.l(" " + fg6.M0(2131746706, null) + " ", false);
            na7Var.setTextSize(14);
            j2.addView(na7Var, n0f.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(ul.o());
            textView3.setGravity(17);
            qwb.X(textView3, i10, nvbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746721;
            } else {
                i6 = 2131746631;
            }
            textView3.setText(fg6.M0(i6, null));
            j2.addView(textView3, n0f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            qwb.X(textView4, i10, nvbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746717;
            } else {
                i7 = 2131746627;
            }
            to9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, n0f.t(-1, -2, 1, 32, 9, 32, 19));
            kr8 kr8Var = new kr8(nvbVar, context, true);
            kr8Var.setOnClickListener(new jy2(z, u71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746723;
            } else {
                i8 = 2131746633;
            }
            kr8Var.c(fg6.M0(i8, null), false, false);
            j2.addView(kr8Var, n0f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        u71Var.N = j2;
        u71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (qh7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = fg6.a0(null, null, 2131746865, fg6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = fg6.a0(null, null, 2131746864, fg6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = fg6.a0(null, null, 2131746866, fg6.D0().p0().format(new Date(j)), fg6.D0().o0().format(new Date(j)));
                    } else {
                        str = fg6.a0(null, null, 2131746866, fg6.D0().B0().format(new Date(j)), fg6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            } else {
                str = fg6.L(this.w);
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
                    str = fg6.a0(null, null, 2131746874, fg6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = fg6.a0(null, null, 2131746873, fg6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = fg6.a0(null, null, 2131746875, fg6.D0().p0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2)));
                } else {
                    str = fg6.a0(null, null, 2131746875, fg6.D0().B0().format(new Date(j2)), fg6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                if4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = qh7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new v55(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        d31 d31Var;
        super.onDetachedFromWindow();
        z31 z31Var = z31.x;
        if (z31Var != null && (d31Var = z31Var.e) != null && d31Var.getParent() != null && (z31Var.e.getParent().getParent() instanceof r21)) {
            z31Var.b();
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
                float max = Math.max(this.G, ul.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(fg6.M0(2131746868, null)) + ul.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(fg6.M0(2131746872, null) + this.f.getPaint().measureText(fg6.M0(2131746870, null))) + ul.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(fg6.a0(null, null, 2131746869, fg6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) ul.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(fg6.a0(null, null, 2131746867, fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(fg6.a0(null, null, 2131746871, fg6.D0().p0().format(new Date(currentTimeMillis)), fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(fg6.a0(null, null, 2131746871, fg6.D0().B0().format(new Date(currentTimeMillis)), fg6.D0().o0().format(new Date(currentTimeMillis)))) + ul.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + ul.M(48.0f);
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
