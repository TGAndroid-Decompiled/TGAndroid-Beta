package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class r00 extends rz0 implements lz4 {
    public final long O1;
    public final l00 P1;
    public final LinearLayout Q1;
    public final m00 R1;
    public final TextView S1;
    public final o00 T1;
    public iz4 U1;
    public hhc V1;
    public int W1;

    public r00(Context context, nvb nvbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, c15 c15Var, boolean z) {
        super(context, null, false, false, 1, nvbVar);
        uc0 uc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        nvb nvbVar2;
        db6 db6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = ul.M(6.0f);
        this.q1 = 0.2f;
        o0(qo2.f(0.1f, svb.w0(svb.i5, this.H0), svb.w0(svb.h5, this.H0)));
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        l00 l00Var = new l00(this, context);
        this.P1 = l00Var;
        linearLayout.addView(l00Var);
        g61 g61Var = new g61(nvbVar, context, true);
        g61Var.f();
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(g61Var, d);
        ce9 ce9Var = this.j1;
        int i3 = this.s0;
        ce9Var.setPadding(i3, 0, i3, ul.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = mz4.c(this.a).l(j2, this);
        m00 m00Var = new m00(this, context, nvbVar, new k00(this, (byte) 0), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), i4);
        this.R1 = m00Var;
        m00Var.d(new o1b(1, 1));
        m00Var.setPreviewingAttributes(arrayList);
        m00Var.removeView(m00Var.Q);
        l00Var.addView(m00Var, 0, n0f.e(-1, i4, 48));
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(45.0f));
        l00Var.addView(gf0Var, n0f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = qh7.s1(i6).X1(Long.valueOf(uic.h(this.a).e()));
            uc0Var = new uc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = qh7.s1(i6).X1(Long.valueOf(j));
            uc0Var = new uc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = qh7.s1(i6).M0(Long.valueOf(-j));
            uc0Var = new uc0(M0);
            user = M0;
        }
        gf0Var.g(user, uc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        er8.v(textView, 1, 21.0f);
        textView.setText(ai3.s(i5 != 0 ? j : uic.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, ul.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        l00Var.addView(textView, n0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(fg6.M0(2131749747, null));
            context2 = context;
            r12 = 0;
            nvbVar2 = nvbVar;
        } else {
            textView2.setText(ul.G2(fg6.M0(2131750303, null), false, ul.M(2.6666667f), ul.M(1.0f)));
            r12 = 0;
            context2 = context;
            nvbVar2 = nvbVar;
            textView2.setOnClickListener(new e00(context, nvbVar, j, starGift, arrayList));
            b7f.b(textView2, 0.02f, 1.5f);
        }
        l00Var.addView(textView2, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        q15 q15Var = new q15(this.a, nvbVar2, context2);
        q15Var.e0 = true;
        nvb nvbVar3 = nvbVar2;
        q15Var.h(starGift, true, false, false, false, false);
        q15Var.setImageSize(ul.M(84.0f));
        q15Var.setImageLayer(7);
        q15Var.K.setVisibility(8);
        q15Var.e.h(r12);
        q15Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(q15Var, n0f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        qwb.s(imageView, svb.m6, nvbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, n0f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        o00 o00Var = new o00(this, context, this.a, nvbVar3);
        this.T1 = o00Var;
        o00Var.d.removeView(o00Var.E);
        o00Var.e0 = true;
        o00Var.h(starGift, true, false, false, false, false);
        o00Var.setImageSize(ul.M(100.0f));
        o00Var.setImageLayer(7);
        o00Var.K.setVisibility(8);
        o00Var.e.h(r12);
        o00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        o00Var.setRibbonText(fg6.M0(2131750273, r12));
        linearLayout2.addView(o00Var, n0f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(fg6.M0(2131749770, r12));
        int i7 = svb.y6;
        qwb.X(textView3, i7, nvbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(14.0f);
        int i9 = svb.d6;
        int w0 = svb.w0(i9, nvbVar3);
        int i10 = svb.G6;
        Drawable b0 = svb.b0(M, qo2.f(0.2f, w0, svb.w0(i10, nvbVar3)));
        frameLayout.setBackground(b0);
        lwb o = qwb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        kwb kwbVar = new kwb();
        o.e = kwbVar;
        kwbVar.c(i9, i10, 3, 0.2f, nvbVar3);
        kwbVar.g = qwb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(ul.o());
        qwb.X(textView4, i10, nvbVar3);
        textView4.setText(fg6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = er8.l(frameLayout, textView4, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(ul.o());
        qwb.X(l, i10, nvbVar3);
        l.setText(fg6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View p00Var = new p00(context, i8);
        int M2 = ul.M(14.0f);
        int i11 = svb.Di;
        Drawable b02 = svb.b0(M2, svb.w0(i11, nvbVar3));
        mwb M3 = qwb.M(i11);
        p00Var.setBackground(b02);
        qwb.j(p00Var, b02, M3, null, nvbVar3);
        frameLayout.addView(p00Var, n0f.e(-1, -1, 119));
        q00 q00Var = new q00(context, i8);
        q00Var.setWillNotDraw(false);
        frameLayout.addView(q00Var, n0f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(ul.o());
        textView5.setTextColor(-1);
        textView5.setText(fg6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        q00Var.addView(textView5, n0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(ul.o());
        textView6.setTextColor(-1);
        textView6.setText(fg6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        q00Var.addView(textView6, n0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        iz4 iz4Var = this.U1;
        if (iz4Var == null || iz4Var.f == null) {
            db6Var = null;
        } else {
            db6Var = new db6(context, null);
            db6Var.setTextSize(1, 13.0f);
            db6Var.setGravity(17);
            qwb.X(db6Var, i7, nvbVar3);
            db6Var.setText(ul.T2(fg6.V(null, null, 2131750312, fg6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), ul.G2(ul.P2(fg6.M0(2131750311, null), -1, 0, new c00(context, nvbVar3, starGift, (byte) 1), null), true, ul.M(2.6666667f), ul.M(1.0f)))));
            qwb.G(db6Var, svb.J6, nvbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(ul.o());
                textView7.setGravity(17);
                textView7.setText(fg6.a0(null, null, 2131749748, starGift.title));
                textView7.setTextSize(1, 20.0f);
                qwb.X(textView7, i10, nvbVar3);
                linearLayout.addView(textView7, n0f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                xg4.u(14.0f, 2131749746, 1, textView8, null);
                qwb.X(textView8, i10, nvbVar3);
                linearLayout.addView(textView8, n0f.t(-1, -2, 17, 20, 0, 20, 16));
                ur8 ur8Var = new ur8(context, nvbVar3);
                ur8Var.a.l(fg6.M0(2131749754, null), false);
                ur8Var.b.setText(fg6.M0(2131749753, null));
                ur8Var.d.setVisibility(8);
                ImageView imageView2 = ur8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                qwb.s(imageView2, i10, nvbVar3, mode);
                linearLayout.addView(ur8Var, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ur8 ur8Var2 = new ur8(context, nvbVar3);
                ur8Var2.a.l(fg6.M0(2131749752, null), false);
                ur8Var2.b.setText(fg6.M0(2131749751, null));
                ur8Var2.d.setVisibility(8);
                ImageView imageView3 = ur8Var2.c;
                imageView3.setImageResource(2131231807);
                qwb.s(imageView3, i10, nvbVar3, mode);
                linearLayout.addView(ur8Var2, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ur8 ur8Var3 = new ur8(context, nvbVar3);
                ur8Var3.a.l(fg6.M0(2131749750, null), false);
                ur8Var3.b.setText(fg6.M0(2131749749, null));
                ur8Var3.d.setVisibility(8);
                ImageView imageView4 = ur8Var3.c;
                imageView4.setImageResource(2131231918);
                qwb.s(imageView4, i10, nvbVar3, mode);
                linearLayout.addView(ur8Var3, n0f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            g61Var.i(m2b.f2(fg6.M0(2131743485, null)), false, true);
            g61Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, n0f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, n0f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, n0f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (db6Var != null) {
            linearLayout.addView(db6Var, n0f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        iz4 iz4Var2 = this.U1;
        if (iz4Var2 != null && iz4Var2.g(currentTime)) {
            g61Var.i(fg6.M0(2131750294, null), false, true);
        } else {
            g61Var.i(fg6.M0(2131750299, null), false, true);
        }
        iz4 iz4Var3 = this.U1;
        if (iz4Var3 != null && iz4Var3.f != null) {
            boolean g = iz4Var3.g(currentTime);
            iz4 iz4Var4 = this.U1;
            if (g) {
                g61Var.g(fg6.a0(null, null, 2131750289, fg6.c0(iz4Var4.f.start_date - currentTime)), false);
            } else {
                g61Var.g(fg6.a0(null, null, 2131750275, fg6.c0(iz4Var4.f.end_date - currentTime)), false);
            }
        }
        g61Var.setOnClickListener(new e00(this, j, context, nvbVar3, c15Var, (byte) 1));
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        mz4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = qo2.f(0.1f, svb.w0(svb.i5, this.H0), svb.w0(svb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void r(iz4 iz4Var) {
        this.U1 = iz4Var;
    }
}
