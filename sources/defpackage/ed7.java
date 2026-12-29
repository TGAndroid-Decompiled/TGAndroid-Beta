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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class ed7 extends FrameLayout {
    public final int H;
    public boolean I;
    public float J;
    public final int a;
    public final boolean b;
    public final ule c;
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

    public ed7(Context context, int i, dc7 dc7Var, Runnable runnable, ule uleVar) {
        super(context);
        int i2;
        int i3;
        int i4;
        int i5;
        zhc zhcVar;
        this.I = false;
        this.J = -1.0f;
        this.b = i;
        int i6 = dc7Var.K1;
        this.a = i6;
        this.c = uleVar;
        this.y = runnable;
        int currentTime = ConnectionsManager.getInstance(i6).getCurrentTime();
        TLRPC.Message message = dc7Var.k;
        this.H = currentTime - message.date;
        this.n = dc7.E0(message);
        this.r = dc7Var.j1();
        TLRPC.Message message2 = dc7Var.k;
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
        if (message2 != null && (zhcVar = message2.fwd_from) != null) {
            i4 = zhcVar.date;
        } else {
            i4 = 0;
        }
        this.x = i4;
        ImageView imageView = new ImageView(context);
        addView(imageView, euh.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            if (mk7.w1(i6).r4.m0.f) {
                i5 = 2131232518;
            } else {
                i5 = 2131231805;
            }
        } else if (i == 2) {
            i5 = 2131231839;
        } else if (dc7.f5(dc7Var.k)) {
            i5 = 2131232313;
        } else {
            i5 = 2131232371;
        }
        Drawable mutate = context.getDrawable(i5).mutate();
        ane.x(this, mutate, yle.z8, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        TextView textView = new TextView(context);
        this.h = textView;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("loading text ");
        spannableStringBuilder.setSpan(new xh6(textView, nm.M(96.0f), nm.M(2.0f), uleVar), 0, spannableStringBuilder.length() - 1, 17);
        int i7 = yle.d5;
        ane.Y(textView, ane.K(0.7f, i7), uleVar);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 13.0f);
        addView(textView, euh.d(96, -2.0f, 19, 40.0f, -1.0f, 8.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setAlpha(0.0f);
        addView(linearLayout, euh.d(-1, -2.0f, 19, 38.0f, 0.0f, 8.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        ane.X(textView2, i7, uleVar);
        textView2.setTextSize(1, 14.0f);
        TextView l = y69.l(linearLayout, textView2, euh.t(-2, -2, 19, 0, -1, 0, 0), context);
        this.f = l;
        int M = nm.M(20.0f);
        int i8 = yle.X6;
        ShapeDrawable Z = yle.Z(M, yle.q1(0.75f, yle.u0(i8, uleVar)));
        wme K = ane.K(0.75f, i8);
        l.setBackground(Z);
        ane.j(l, Z, K, null, uleVar);
        ane.X(l, i7, uleVar);
        l.setTextSize(1, 11.0f);
        l.setPadding(nm.M(5.33f), nm.M(2.0f), nm.M(5.33f), nm.M(2.33f));
        linearLayout.addView(l, euh.t(-2, -2, 19, 4, 0, 0, 0));
        a();
    }

    public static void b(Context context, int i, long j, boolean z, Runnable runnable, Runnable runnable2, ule uleVar) {
        int i2;
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        j81 j81Var = new j81(1, uleVar, context, false);
        j81Var.E(yle.u0(yle.b5, uleVar));
        boolean R3 = mk7.w1(i).R3();
        LinearLayout j2 = y69.j(context, 1);
        j2.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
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
        int M = nm.M(80.0f);
        int i9 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i9, uleVar));
        wme M2 = ane.M(i9);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, uleVar);
        j2.addView((View) imageView, euh.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        int i10 = yle.d5;
        ane.X(textView, i10, uleVar);
        textView.setTextSize(1, 20.0f);
        if (z) {
            i3 = 2131746578;
        } else {
            i3 = 2131746488;
        }
        textView.setText(fj6.M0(i3, null));
        j2.addView(textView, euh.t(-1, -2, 1, 12, 0, 12, 0));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        ane.X(textView2, i10, uleVar);
        textView2.setTextSize(1, 14.0f);
        if (j > 0) {
            str = faf.k(mk7.w1(i).b2(Long.valueOf(j)), true);
        } else {
            str = "";
        }
        String str2 = str;
        if (z) {
            if (R3) {
                i4 = 2131746574;
            } else {
                i4 = 2131746575;
            }
        } else if (R3) {
            i4 = 2131746484;
        } else {
            i4 = 2131746485;
        }
        y69.q(null, null, i4, new Object[]{str2}, textView2);
        j2.addView(textView2, euh.t(-1, -2, 1, 32, 9, 32, 19));
        w61 h = mob.h(24, uleVar, context, true);
        if (z) {
            i5 = 2131746580;
        } else {
            i5 = 2131746490;
        }
        h.i(fj6.M0(i5, null), false, true);
        j2.addView(h, euh.r(-1, 48, 1));
        h.setOnClickListener(new jq3(h, z, i, j81Var, runnable2, context, uleVar));
        if (!R3) {
            dd7 dd7Var = new dd7(context, uleVar);
            dd7Var.setGravity(17);
            dd7Var.setAlignment(Layout.Alignment.ALIGN_CENTER);
            ane.W(dd7Var, yle.t6, uleVar);
            dd7Var.l(" " + fj6.M0(2131746562, null) + " ", false);
            dd7Var.setTextSize(14);
            j2.addView(dd7Var, euh.t(270, -2, 1, 12, 17, 12, 17));
            TextView textView3 = new TextView(context);
            textView3.setTypeface(nm.o());
            textView3.setGravity(17);
            ane.X(textView3, i10, uleVar);
            textView3.setTextSize(1, 20.0f);
            if (z) {
                i6 = 2131746577;
            } else {
                i6 = 2131746487;
            }
            textView3.setText(fj6.M0(i6, null));
            j2.addView(textView3, euh.t(-1, -2, 1, 12, 0, 12, 0));
            TextView textView4 = new TextView(context);
            textView4.setGravity(17);
            ane.X(textView4, i10, uleVar);
            textView4.setTextSize(1, 14.0f);
            if (z) {
                i7 = 2131746573;
            } else {
                i7 = 2131746483;
            }
            y69.q(null, null, i7, new Object[]{str2}, textView4);
            j2.addView(textView4, euh.t(-1, -2, 1, 32, 9, 32, 19));
            uu8 uu8Var = new uu8(uleVar, context, true);
            uu8Var.setOnClickListener(new fy2(z, j81Var, runnable, (byte) 1));
            if (z) {
                i8 = 2131746579;
            } else {
                i8 = 2131746489;
            }
            uu8Var.c(fj6.M0(i8, null), false, false);
            j2.addView(uu8Var, euh.t(-1, 48, 1, 0, 0, 0, 4));
        }
        j81Var.Q = j2;
        j81Var.show();
    }

    public final void a() {
        boolean z = this.b;
        String str = "LOC_ERR";
        if (z) {
            this.d.setAlpha(1.0f);
            this.h.setAlpha(0.0f);
            this.f.setVisibility(8);
            TextView textView = this.e;
            if (mk7.w1(this.a).r4.m0.f) {
                long j = this.s * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i = calendar.get(6);
                    int i2 = calendar.get(1);
                    calendar.setTimeInMillis(j);
                    int i3 = calendar.get(6);
                    int i4 = calendar.get(1);
                    if (i3 == i && i2 == i4) {
                        str = fj6.a0(null, null, 2131746721, fj6.D0().o0().format(new Date(j)));
                    } else if (i3 + 1 == i && i2 == i4) {
                        str = fj6.a0(null, null, 2131746720, fj6.D0().o0().format(new Date(j)));
                    } else if (Math.abs(System.currentTimeMillis() - j) < 31536000000L) {
                        str = fj6.a0(null, null, 2131746722, fj6.D0().p0().format(new Date(j)), fj6.D0().o0().format(new Date(j)));
                    } else {
                        str = fj6.a0(null, null, 2131746722, fj6.D0().B0().format(new Date(j)), fj6.D0().o0().format(new Date(j)));
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            } else {
                str = fj6.L(this.w);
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
                    str = fj6.a0(null, null, 2131746730, fj6.D0().o0().format(new Date(j2)));
                } else if (i7 + 1 == i5 && i6 == i8) {
                    str = fj6.a0(null, null, 2131746729, fj6.D0().o0().format(new Date(j2)));
                } else if (Math.abs(System.currentTimeMillis() - j2) < 31536000000L) {
                    str = fj6.a0(null, null, 2131746731, fj6.D0().p0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2)));
                } else {
                    str = fj6.a0(null, null, 2131746731, fj6.D0().B0().format(new Date(j2)), fj6.D0().o0().format(new Date(j2)));
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
            textView2.setText(str);
        } else {
            setOnClickListener(null);
            this.d.setAlpha(0.0f);
            this.h.setAlpha(1.0f);
            this.f.setVisibility(0);
            ?? tLMethod = new TLMethod();
            tLMethod.peer = mk7.w1(this.a).n1(this.n);
            tLMethod.msg_id = this.r;
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new yj5(this, (byte) 7));
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        t31 t31Var;
        super.onDetachedFromWindow();
        o41 o41Var = o41.x;
        if (o41Var != null && (t31Var = o41Var.e) != null && t31Var.getParent() != null && (o41Var.e.getParent().getParent() instanceof h31)) {
            o41Var.b();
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
                float max = Math.max(this.J, nm.M(144.0f));
                this.J = max;
                float max2 = Math.max(max, textView.getPaint().measureText(fj6.M0(2131746724, null)) + nm.M(48.0f));
                this.J = max2;
                float max3 = Math.max(max2, textView.getPaint().measureText(fj6.M0(2131746728, null) + this.f.getPaint().measureText(fj6.M0(2131746726, null))) + nm.M(64.0f));
                this.J = max3;
                float max4 = Math.max(max3, textView.getPaint().measureText(fj6.a0(null, null, 2131746725, fj6.D0().o0().format(new Date(currentTimeMillis)))) + ((float) nm.M(48.0f)));
                this.J = max4;
                int i3 = this.H;
                if (i3 > 86400) {
                    f = 48.0f;
                    max4 = Math.max(max4, textView.getPaint().measureText(fj6.a0(null, null, 2131746723, fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(48.0f));
                    this.J = max4;
                } else {
                    f = 48.0f;
                }
                if (i3 > 172800) {
                    float max5 = Math.max(max4, textView.getPaint().measureText(fj6.a0(null, null, 2131746727, fj6.D0().p0().format(new Date(currentTimeMillis)), fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
                    this.J = max5;
                    this.J = Math.max(max5, textView.getPaint().measureText(fj6.a0(null, null, 2131746727, fj6.D0().B0().format(new Date(currentTimeMillis)), fj6.D0().o0().format(new Date(currentTimeMillis)))) + nm.M(f));
                }
            } else {
                this.J = textView.getPaint().measureText(textView.getText().toString()) + nm.M(48.0f);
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
