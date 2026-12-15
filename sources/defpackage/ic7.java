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
public final class ic7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final cyb c;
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

    public ic7(Context context, int i, db7 db7Var, Runnable runnable, cyb cybVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = db7Var.K1;
        this.a = i6;
        this.c = cybVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = db7Var.k;
        this.E = currentTime - message.date;
        this.n = db7.B0(message);
        this.r = db7Var.f1();
        TLRPC.Message message2 = db7Var.k;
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
        addView(imageView, l3f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (oj7.s1(i6).n4.h0.f) {
                i5 = 2131232513;
            } else {
                i5 = 2131231800;
            }
        } else if (i == 2) {
            i5 = 2131231834;
        } else if (db7.T4(db7Var.k)) {
            i5 = 2131232308;
        } else {
            i5 = 2131232366;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        izb.x(this, mutate, gyb.z8, cybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new th6(textView, bm.M(96.0f), bm.M(2.0f), cybVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = gyb.d5;
        izb.Y(textView, izb.K(0.7f, i7), cybVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, l3f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, l3f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        izb.X(textView2, i7, cybVar);
        textView2.setTextSize(1, 14.0f);
        TextView m = ft8.m(linearLayout, textView2, l3f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = m;
        int M = bm.M(20.0f);
        int i8 = gyb.X6;
        ShapeDrawable Y = gyb.Y(M, gyb.p1(0.75f, gyb.u0(i8, cybVar)));
        ezb K = izb.K(0.75f, i8);
        m.setBackground(Y);
        izb.j(m, Y, K, null, cybVar);
        izb.X(m, i7, cybVar);
        m.setTextSize(1, 11.0f);
        m.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.33f));
        linearLayout.addView(m, l3f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, cyb cybVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        c81 c81Var = new c81(1, cybVar, context, false);
        c81Var.H(gyb.u0(gyb.b5, cybVar));
        boolean N3 = oj7.s1(i).N3();
        LinearLayout i9 = ss9.i(context, 1);
        i9.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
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
        int M = bm.M(80.0f);
        int i10 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.u0(i10, cybVar));
        ezb M2 = izb.M(i10);
        imageView.setBackground(H);
        izb.j(imageView, H, M2, null, cybVar);
        i9.addView((View) imageView, l3f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i11 = gyb.d5;
        izb.X(textView, i11, cybVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746689;
        } else {
            i3 = 2131746599;
        }
        textView.setText(ki6.M0(i3, null));
        i9.addView(textView, l3f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        izb.X(textView2, i11, cybVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = wlc.k(oj7.s1(i).X1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (N3) {
                i4 = 2131746685;
            } else {
                i4 = 2131746686;
            }
        } else if (N3) {
            i4 = 2131746595;
        } else {
            i4 = 2131746596;
        }
        ss9.q(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, l3f.t(-1, -2, 1, 32, 9, 32, 19));
        o61 i12 = n4c.i(24, cybVar, context, true);
        if (z) {
            i5 = 2131746691;
        } else {
            i5 = 2131746601;
        }
        i12.i(ki6.M0(i5, null), false, true);
        i9.addView(i12, l3f.r(-1, 48, 1));
        i12.setOnClickListener(new vp3(i12, z, i, c81Var, runnable2, context, cybVar));
        if (!N3) {
            hc7 hc7Var = new hc7(context, cybVar);
            hc7Var.setGravity(17);
            hc7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            izb.W(hc7Var, gyb.t6, cybVar);
            hc7Var.l(" " + ki6.M0(2131746673, null) + " ", false);
            hc7Var.setTextSize(14);
            i9.addView(hc7Var, l3f.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(bm.o());
            textView3.setGravity(17);
            izb.X(textView3, i11, cybVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746688;
            } else {
                i6 = 2131746598;
            }
            textView3.setText(ki6.M0(i6, null));
            i9.addView(textView3, l3f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            izb.X(textView4, i11, cybVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746684;
            } else {
                i7 = 2131746594;
            }
            ss9.q(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, l3f.t(-1, -2, 1, 32, 9, 32, 19));
            lt8 lt8Var = new lt8(cybVar, context, true);
            lt8Var.setOnClickListener(new yy2(z, c81Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746690;
            } else {
                i8 = 2131746600;
            }
            lt8Var.c(ki6.M0(i8, null), false, false);
            i9.addView(lt8Var, l3f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        c81Var.N = i9;
        c81Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (oj7.s1(this.a).n4.h0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = ki6.a0(null, null, 2131746832, ki6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = ki6.a0(null, null, 2131746831, ki6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = ki6.a0(null, null, 2131746833, ki6.D0().p0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                    } else {
                        str = ki6.a0(null, null, 2131746833, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
            } else {
                str = ki6.L(this.w);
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
                    str = ki6.a0(null, null, 2131746841, ki6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = ki6.a0(null, null, 2131746840, ki6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = ki6.a0(null, null, 2131746842, ki6.D0().p0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                } else {
                    str = ki6.a0(null, null, 2131746842, ki6.D0().B0().format(new Date(j2)), ki6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                cg4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLRPC.TL_messages_getOutboxReadDate tL_messages_getOutboxReadDate = new TLRPC.TL_messages_getOutboxReadDate();
            tL_messages_getOutboxReadDate.peer = oj7.s1(this.a).j1(this.n);
            tL_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getOutboxReadDate, new u75(this, (byte) 10));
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
                float max = Math.max(this.G, bm.M(144.0f));
                this.G = max;
                float max2 = Math.max(max, textView.getPaint().measureText(ki6.M0(2131746835, null)) + bm.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(ki6.M0(2131746839, null) + this.f.getPaint().measureText(ki6.M0(2131746837, null))) + bm.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(ki6.a0(null, null, 2131746836, ki6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) bm.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746834, ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(ki6.a0(null, null, 2131746838, ki6.D0().p0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(ki6.a0(null, null, 2131746838, ki6.D0().B0().format(new Date(currentTimeMillis)), ki6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                }
            } else {
                this.G = textView.getPaint().measureText(textView.getText().toString()) + bm.M(48.0f);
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
