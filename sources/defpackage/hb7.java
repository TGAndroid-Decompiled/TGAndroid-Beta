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
public final class hb7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final ewb c;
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

    public hb7(Context context, int i, ca7 ca7Var, Runnable runnable, ewb ewbVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = ca7Var.K1;
        this.a = i6;
        this.c = ewbVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = ca7Var.k;
        this.E = currentTime - message.date;
        this.n = ca7.B0(message);
        this.r = ca7Var.f1();
        TLRPC.Message message2 = ca7Var.k;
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
        addView(imageView, b1f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (li7.s1(i6).n4.h0.f) {
                i5 = 2131232513;
            } else {
                i5 = 2131231800;
            }
        } else if (i == 2) {
            i5 = 2131231834;
        } else if (ca7.R4(ca7Var.k)) {
            i5 = 2131232308;
        } else {
            i5 = 2131232366;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        hxb.x(this, mutate, jwb.F8, ewbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new sg6(textView, am.M(96.0f), am.M(2.0f), ewbVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = jwb.j5;
        hxb.Y(textView, hxb.K(0.7f, i7), ewbVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, b1f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, b1f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        hxb.X(textView2, i7, ewbVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = zr8.m(linearLayout, textView2, b1f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = am.M(20.0f);
        int i8 = jwb.d7;
        ShapeDrawable b0 = jwb.b0(M, jwb.r1(0.75f, jwb.w0(i8, ewbVar)));
        dxb K = hxb.K(0.75f, i8);
        m.setBackground(b0);
        hxb.j(m, b0, K, null, ewbVar);
        hxb.X(m, i7, ewbVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(am.M(5.33f), am.M(2.0f), am.M(5.33f), am.M(2.33f));
        linearLayout.addView(m, b1f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ewb ewbVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        z71 z71Var = new z71(1, ewbVar, context, false);
        z71Var.G(jwb.w0(jwb.h5, ewbVar));
        boolean N3 = li7.s1(i).N3();
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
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
        int M = am.M(80.0f);
        int i9 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i9, ewbVar));
        dxb M2 = hxb.M(i9);
        imageView.setBackground(K);
        hxb.j(imageView, K, M2, null, ewbVar);
        j2.addView((View) imageView, b1f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        int i10 = jwb.j5;
        hxb.X(textView, i10, ewbVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746705;
        } else {
            i3 = 2131746615;
        }
        textView.setText(jh6.M0(i3, null));
        j2.addView(textView, b1f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        hxb.X(textView2, i10, ewbVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = rjc.k(li7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746701;
            } else {
                i4 = 2131746702;
            }
        } else if (N3) {
            i4 = 2131746611;
        } else {
            i4 = 2131746612;
        }
        gp9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, b1f.t(-1, -2, 1, 32, 9, 32, 19));
        l61 i11 = gwb.i(24, ewbVar, context, true);
        if (z) {
            i5 = 2131746707;
        } else {
            i5 = 2131746617;
        }
        i11.i(jh6.M0(i5, null), false, true);
        j2.addView(i11, b1f.r(-1, 48, 1));
        i11.setOnClickListener(new gp3(i11, z, i, z71Var, runnable2, context, ewbVar));
        if (!N3) {
            gb7 gb7Var = new gb7(context, ewbVar);
            gb7Var.setGravity(17);
            gb7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            hxb.W(gb7Var, jwb.z6, ewbVar);
            gb7Var.l(" " + jh6.M0(2131746689, null) + " ", false);
            gb7Var.setTextSize(14);
            j2.addView(gb7Var, b1f.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(am.o());
            textView3.setGravity(17);
            hxb.X(textView3, i10, ewbVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746704;
            } else {
                i6 = 2131746614;
            }
            textView3.setText(jh6.M0(i6, null));
            j2.addView(textView3, b1f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            hxb.X(textView4, i10, ewbVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746700;
            } else {
                i7 = 2131746610;
            }
            gp9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, b1f.t(-1, -2, 1, 32, 9, 32, 19));
            fs8 fs8Var = new fs8(ewbVar, context, true);
            fs8Var.setOnClickListener(new ly2(z, z71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746706;
            } else {
                i8 = 2131746616;
            }
            fs8Var.c(jh6.M0(i8, null), false, false);
            j2.addView(fs8Var, b1f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        z71Var.N = j2;
        z71Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (li7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = jh6.a0(null, null, 2131746848, jh6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = jh6.a0(null, null, 2131746847, jh6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = jh6.a0(null, null, 2131746849, jh6.D0().p0().format(new Date(j)), jh6.D0().o0().format(new Date(j)));
                    } else {
                        str = jh6.a0(null, null, 2131746849, jh6.D0().B0().format(new Date(j)), jh6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            } else {
                str = jh6.L(this.w);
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
                    str = jh6.a0(null, null, 2131746857, jh6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = jh6.a0(null, null, 2131746856, jh6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = jh6.a0(null, null, 2131746858, jh6.D0().p0().format(new Date(j2)), jh6.D0().o0().format(new Date(j2)));
                } else {
                    str = jh6.a0(null, null, 2131746858, jh6.D0().B0().format(new Date(j2)), jh6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = li7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new z65(this, (byte) 10));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        i31 i31Var;
        super.onDetachedFromWindow();
        e41 e41Var = e41.x;
        if (e41Var != null && (i31Var = e41Var.e) != null && i31Var.getParent() != null && (e41Var.e.getParent().getParent() instanceof w21)) {
            e41Var.b();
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
                float max = Math.max(this.G, am.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(jh6.M0(2131746851, null)) + am.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(jh6.M0(2131746855, null) + this.f.getPaint().measureText(jh6.M0(2131746853, null))) + am.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(jh6.a0(null, null, 2131746852, jh6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) am.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(jh6.a0(null, null, 2131746850, jh6.D0().o0().format(new Date(currentTimeMillis)))) + am.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(jh6.a0(null, null, 2131746854, jh6.D0().p0().format(new Date(currentTimeMillis)), jh6.D0().o0().format(new Date(currentTimeMillis)))) + am.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(jh6.a0(null, null, 2131746854, jh6.D0().B0().format(new Date(currentTimeMillis)), jh6.D0().o0().format(new Date(currentTimeMillis)))) + am.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + am.M(48.0f);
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
