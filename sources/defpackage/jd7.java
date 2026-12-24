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
public final class jd7 extends FrameLayout {
    public final int E;
    public boolean F;
    public float G;
    public final int a;
    public final boolean b;
    public final k0c c;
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

    public jd7(Context context, int i, fc7 fc7Var, Runnable runnable, k0c k0cVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.F = false;
        this.G = -1.0f;
        this.b = i;
        int i6 = fc7Var.K1;
        this.a = i6;
        this.c = k0cVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = fc7Var.k;
        this.E = currentTime - message.date;
        this.n = fc7.E0(message);
        this.r = fc7Var.i1();
        TLRPC.Message message2 = fc7Var.k;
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
        addView(imageView, n6f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (pk7.u1(i6).n4.m0.f) {
                i5 = 2131232517;
            } else {
                i5 = 2131231804;
            }
        } else if (i == 2) {
            i5 = 2131231838;
        } else if (fc7.b5(fc7Var.k)) {
            i5 = 2131232312;
        } else {
            i5 = 2131232370;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        r1c.x(this, mutate, p0c.z8, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new fi6(textView, bm.M(96.0f), bm.M(2.0f), k0cVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = p0c.d5;
        r1c.Y(textView, r1c.K(0.7f, i7), k0cVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, n6f.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, n6f.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        r1c.X(textView2, i7, k0cVar);
        textView2.setTextSize(1, 14.0f);
        TextView j = nu9.j(linearLayout, textView2, n6f.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = j;
        int M = bm.M(20.0f);
        int i8 = p0c.X6;
        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.75f, p0c.u0(i8, k0cVar)));
        n1c K = r1c.K(0.75f, i8);
        j.setBackground(Z);
        r1c.j(j, Z, K, null, k0cVar);
        r1c.X(j, i7, k0cVar);
        j.setTextSize(1, 11.0f);
        j.setPadding(bm.M(5.33f), bm.M(2.0f), bm.M(5.33f), bm.M(2.33f));
        linearLayout.addView(j, n6f.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, k0c k0cVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        z71 z71Var = new z71(1, k0cVar, context, false);
        z71Var.G(p0c.u0(p0c.b5, k0cVar));
        boolean P3 = pk7.u1(i).P3();
        LinearLayout i9 = nu9.i(context, 1);
        i9.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        ?? imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (z) {
            i2 = 2131624079;
        } else {
            i2 = 2131624081;
        }
        imageView.f(i2, 70, 70, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i10 = p0c.xi;
        ShapeDrawable I = p0c.I(M, p0c.u0(i10, k0cVar));
        n1c M2 = r1c.M(i10);
        imageView.setBackground(I);
        r1c.j(imageView, I, M2, null, k0cVar);
        i9.addView((View) imageView, n6f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        int i11 = p0c.d5;
        r1c.X(textView, i11, k0cVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746639;
        } else {
            i3 = 2131746549;
        }
        textView.setText(wi6.M0(i3, null));
        i9.addView(textView, n6f.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        r1c.X(textView2, i11, k0cVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = moc.k(pk7.u1(i).Z1(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (P3) {
                i4 = 2131746635;
            } else {
                i4 = 2131746636;
            }
        } else if (P3) {
            i4 = 2131746545;
        } else {
            i4 = 2131746546;
        }
        nu9.r(null, null, i4, new Object[]{str2}, textView2);
        i9.addView(textView2, n6f.t(-1, -2, 1, 32, 9, 32, 19));
        l61 i12 = m0c.i(24, k0cVar, context, true);
        if (z) {
            i5 = 2131746641;
        } else {
            i5 = 2131746551;
        }
        i12.i(wi6.M0(i5, null), false, true);
        i9.addView(i12, n6f.r(-1, 48, 1));
        i12.setOnClickListener(new yp3(i12, z, i, z71Var, runnable2, context, k0cVar));
        if (!P3) {
            id7 id7Var = new id7(context, k0cVar);
            id7Var.setGravity(17);
            id7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            r1c.W(id7Var, p0c.t6, k0cVar);
            id7Var.l(" " + wi6.M0(2131746623, null) + " ", false);
            id7Var.setTextSize(14);
            i9.addView(id7Var, n6f.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(bm.o());
            textView3.setGravity(17);
            r1c.X(textView3, i11, k0cVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746638;
            } else {
                i6 = 2131746548;
            }
            textView3.setText(wi6.M0(i6, null));
            i9.addView(textView3, n6f.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            r1c.X(textView4, i11, k0cVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746634;
            } else {
                i7 = 2131746544;
            }
            nu9.r(null, null, i7, new Object[]{str2}, textView4);
            i9.addView(textView4, n6f.t(-1, -2, 1, 32, 9, 32, 19));
            cv8 cv8Var = new cv8(k0cVar, context, true);
            cv8Var.setOnClickListener(new vy2(z, z71Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746640;
            } else {
                i8 = 2131746550;
            }
            cv8Var.c(wi6.M0(i8, null), false, false);
            i9.addView(cv8Var, n6f.t(-1, 48, 1, 0, 0, 0, 4));
        }
        z71Var.N = i9;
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
            if (pk7.u1(this.a).n4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = wi6.a0(null, null, 2131746782, wi6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = wi6.a0(null, null, 2131746781, wi6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = wi6.a0(null, null, 2131746783, wi6.D0().p0().format(new Date(j)), wi6.D0().o0().format(new Date(j)));
                    } else {
                        str = wi6.a0(null, null, 2131746783, wi6.D0().B0().format(new Date(j)), wi6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            } else {
                str = wi6.L(this.w);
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
                    str = wi6.a0(null, null, 2131746791, wi6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = wi6.a0(null, null, 2131746790, wi6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = wi6.a0(null, null, 2131746792, wi6.D0().p0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2)));
                } else {
                    str = wi6.a0(null, null, 2131746792, wi6.D0().B0().format(new Date(j2)), wi6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                zf4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            TLMethod_messages_getOutboxReadDate tLMethod_messages_getOutboxReadDate = new TLMethod_messages_getOutboxReadDate();
            tLMethod_messages_getOutboxReadDate.peer = pk7.u1(this.a).l1(this.n);
            tLMethod_messages_getOutboxReadDate.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getOutboxReadDate, new ef5(this, (byte) 8));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        f31 f31Var;
        super.onDetachedFromWindow();
        b41 b41Var = b41.x;
        if (b41Var != null && (f31Var = b41Var.e) != null && f31Var.getParent() != null && (b41Var.e.getParent().getParent() instanceof t21)) {
            b41Var.b();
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
                float max2 = Math.max(max, textView.getPaint().measureText(wi6.M0(2131746785, null)) + bm.M(48.0f));
                this.G = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(wi6.M0(2131746789, null) + this.f.getPaint().measureText(wi6.M0(2131746787, null))) + bm.M(64.0f));
                this.G = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(wi6.a0(null, null, 2131746786, wi6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) bm.M(48.0f)));
                this.G = max4;
                int i3 = this.E;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(wi6.a0(null, null, 2131746784, wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(48.0f));
                    this.G = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(wi6.a0(null, null, 2131746788, wi6.D0().p0().format(new Date(currentTimeMillis)), wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
                    this.G = max5;
                    this.G = Math.max(max5, textView.getPaint().measureText(wi6.a0(null, null, 2131746788, wi6.D0().B0().format(new Date(currentTimeMillis)), wi6.D0().o0().format(new Date(currentTimeMillis)))) + bm.M(f));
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
