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
import org.telegram.tlgen.TLMethod_messages_getOutboxReadDate;
public final class ij7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final h8c c;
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

    public ij7(Context context, int i, fi7 fi7Var, Runnable runnable, h8c h8cVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i6 = fi7Var.K1;
        this.a = i6;
        this.c = h8cVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = fi7Var.k;
        this.H = currentTime - message.date;
        this.n = fi7.E0(message);
        this.r = fi7Var.i1();
        TLRPC.Message message2 = fi7Var.k;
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
        addView(imageView, mgf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (pq7.v1(i6).r4.m0.f) {
                i5 = 2131232518;
            } else {
                i5 = 2131231805;
            }
        } else if (i == 2) {
            i5 = 2131231839;
        } else if (fi7.d5(fi7Var.k)) {
            i5 = 2131232313;
        } else {
            i5 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        n9c.x(this, mutate, l8c.z8, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new go6(textView, cn.M(96.0f), cn.M(2.0f), h8cVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = l8c.d5;
        n9c.Y(textView, n9c.K(0.7f, i7), h8cVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, mgf.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, mgf.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        n9c.X(textView2, i7, h8cVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = dg9.l(linearLayout, textView2, mgf.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = cn.M(20.0f);
        int i8 = l8c.X6;
        ShapeDrawable Z = l8c.Z(M, l8c.q1(0.75f, l8c.u0(i8, h8cVar)));
        j9c K = n9c.K(0.75f, i8);
        l.setBackground(Z);
        n9c.j(l, Z, K, null, h8cVar);
        n9c.X(l, i7, h8cVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(cn.M(5.33f), cn.M(2.0f), cn.M(5.33f), cn.M(2.33f));
        linearLayout.addView(l, mgf.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, h8c h8cVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        t91 t91Var = new t91(1, h8cVar, context, false);
        t91Var.F(l8c.u0(l8c.b5, h8cVar));
        boolean R3 = pq7.v1(i).R3();
        LinearLayout j2 = dg9.j(context, 1);
        j2.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624095;
        } else {
            i2 = 2131624097;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = cn.M(80.0f);
        int i9 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.u0(i9, h8cVar));
        j9c M2 = n9c.M(i9);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, h8cVar);
        j2.addView((View) imageView, mgf.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        int i10 = l8c.d5;
        n9c.X(textView, i10, h8cVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746608;
        } else {
            i3 = 2131746518;
        }
        textView.setText(xo6.M0(i3, null));
        j2.addView(textView, mgf.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        n9c.X(textView2, i10, h8cVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = uwc.k(pq7.v1(i).a2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (R3) {
                i4 = 2131746604;
            } else {
                i4 = 2131746605;
            }
        } else if (R3) {
            i4 = 2131746514;
        } else {
            i4 = 2131746515;
        }
        dg9.r(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, mgf.t(-1, -2, 1, 32, 9, 32, 19));
        f81 g = xyb.g(24, h8cVar, context, true);
        if (z) {
            i5 = 2131746610;
        } else {
            i5 = 2131746520;
        }
        g.i(xo6.M0(i5, null), false, true);
        j2.addView(g, mgf.r(-1, 48, 1));
        g.setOnClickListener(new qt3(g, z, i, t91Var, runnable2, context, h8cVar));
        if (!R3) {
            hj7 hj7Var = new hj7(context, h8cVar);
            hj7Var.setGravity(17);
            hj7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            n9c.W(hj7Var, l8c.t6, h8cVar);
            hj7Var.l(" " + xo6.M0(2131746592, null) + " ", false);
            hj7Var.setTextSize(14);
            j2.addView(hj7Var, mgf.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(cn.o());
            textView3.setGravity(17);
            n9c.X(textView3, i10, h8cVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746607;
            } else {
                i6 = 2131746517;
            }
            textView3.setText(xo6.M0(i6, null));
            j2.addView(textView3, mgf.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            n9c.X(textView4, i10, h8cVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746603;
            } else {
                i7 = 2131746513;
            }
            dg9.r(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, mgf.t(-1, -2, 1, 32, 9, 32, 19));
            q19 q19Var = new q19(h8cVar, context, true);
            q19Var.setOnClickListener(new f13(z, t91Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746609;
            } else {
                i8 = 2131746519;
            }
            q19Var.c(xo6.M0(i8, null), false, false);
            j2.addView(q19Var, mgf.t(-1, 48, 1, 0, 0, 0, 4));
        }
        t91Var.Q = j2;
        t91Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (pq7.v1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = xo6.a0(null, null, 2131746751, xo6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = xo6.a0(null, null, 2131746750, xo6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = xo6.a0(null, null, 2131746752, xo6.D0().p0().format(new Date(j)), xo6.D0().o0().format(new Date(j)));
                    } else {
                        str = xo6.a0(null, null, 2131746752, xo6.D0().B0().format(new Date(j)), xo6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            } else {
                str = xo6.L(this.w);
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
                    str = xo6.a0(null, null, 2131746760, xo6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = xo6.a0(null, null, 2131746759, xo6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = xo6.a0(null, null, 2131746761, xo6.D0().p0().format(new Date(j2)), xo6.D0().o0().format(new Date(j2)));
                } else {
                    str = xo6.a0(null, null, 2131746761, xo6.D0().B0().format(new Date(j2)), xo6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLMethod_messages_getOutboxReadDate tLMethod_messages_getOutboxReadDate = new TLMethod_messages_getOutboxReadDate();
            tLMethod_messages_getOutboxReadDate.peer = pq7.v1(this.a).m1(this.n);
            tLMethod_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getOutboxReadDate, new uk5(this, (byte) 8));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        a51 a51Var;
        super.onDetachedFromWindow();
        w51 w51Var = w51.x;
        if (w51Var != null && (a51Var = w51Var.e) != null && a51Var.getParent() != null && (w51Var.e.getParent().getParent() instanceof o41)) {
            w51Var.b();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        View view = (View) getParent();
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        if (this.J < 0.0f) {
            this.J = 0.0f;
            boolean z = this.b;
            TextView textView = this.e;
            if (!z) {
                long currentTimeMillis = System.currentTimeMillis();
                float max = Math.max(this.J, cn.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(xo6.M0(2131746754, null)) + cn.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(xo6.M0(2131746758, null) + this.f.getPaint().measureText(xo6.M0(2131746756, null))) + cn.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(xo6.a0(null, null, 2131746755, xo6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) cn.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(xo6.a0(null, null, 2131746753, xo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(xo6.a0(null, null, 2131746757, xo6.D0().p0().format(new Date(currentTimeMillis)), xo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(xo6.a0(null, null, 2131746757, xo6.D0().B0().format(new Date(currentTimeMillis)), xo6.D0().o0().format(new Date(currentTimeMillis)))) + cn.M(f));
                }
            } else {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + cn.M(48.0f);
            }
        }
        int i4 = 1073741824;
        if (view != null && view.getWidth() > 0) {
            size = view.getWidth();
            mode = 1073741824;
        }
        float f2 = this.J;
        if (size >= f2 && mode != Integer.MIN_VALUE) {
            i4 = mode;
        } else {
            size = (int) f2;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, i4), i2);
    }
}
