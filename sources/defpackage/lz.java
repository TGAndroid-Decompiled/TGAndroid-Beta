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
public final class lz extends oy0 implements kw4 {
    public final long S1;
    public final fz T1;
    public final LinearLayout U1;
    public final gz V1;
    public final TextView W1;
    public final iz X1;
    public hw4 Y1;
    public ccc Z1;
    public int a2;

    public lz(Context context, kqb kqbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, by4 by4Var, boolean z) {
        super(context, null, false, false, 1, kqbVar);
        rb0 rb0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        kqb kqbVar2;
        s76 s76Var;
        long j2 = starGift.id;
        this.S1 = j2;
        this.E1 = gl.M(6.0f);
        this.u1 = 0.2f;
        s0(en2.f(0.1f, pqb.v0(pqb.i5, this.J0), pqb.v0(pqb.h5, this.J0)));
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        fz fzVar = new fz(this, context);
        this.T1 = fzVar;
        linearLayout.addView(fzVar);
        d51 d51Var = new d51(kqbVar, context, true);
        d51Var.f();
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(d51Var, d);
        l99 l99Var = this.n1;
        int i3 = this.u0;
        l99Var.setPadding(i3, 0, i3, gl.M(64.0f));
        this.Z1.O(false);
        int i4 = z ? 220 : 208;
        this.Y1 = lw4.c(this.a).l(j2, this);
        gz gzVar = new gz(this, context, kqbVar, new c1(this, (byte) 28), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), i4);
        this.V1 = gzVar;
        gzVar.d(new mwa(1, 1));
        gzVar.setPreviewingAttributes(arrayList);
        gzVar.removeView(gzVar.Q);
        fzVar.addView(gzVar, 0, que.e(-1, i4, 48));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(gl.M(45.0f));
        fzVar.addView(de0Var, que.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = ce7.s1(i6).X1(Long.valueOf(pdc.h(this.a).e()));
            rb0Var = new rb0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = ce7.s1(i6).X1(Long.valueOf(j));
            rb0Var = new rb0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = ce7.s1(i6).M0(Long.valueOf(-j));
            rb0Var = new rb0(M0);
            user = M0;
        }
        de0Var.g(user, rb0Var);
        TextView textView = new TextView(context);
        this.W1 = textView;
        km8.v(textView, 1, 21.0f);
        textView.setText(fg3.s(i5 != 0 ? j : pdc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, gl.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        fzVar.addView(textView, que.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(sc6.M0(2131749746, null));
            context2 = context;
            r12 = 0;
            kqbVar2 = kqbVar;
        } else {
            textView2.setText(gl.F2(sc6.M0(2131750302, null), false, gl.M(2.6666667f), gl.M(1.0f)));
            r12 = 0;
            context2 = context;
            kqbVar2 = kqbVar;
            textView2.setOnClickListener(new zy(context, kqbVar, j, starGift, arrayList));
            g1f.b(textView2, 0.02f, 1.5f);
        }
        fzVar.addView(textView2, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        py4 py4Var = new py4(this.a, kqbVar2, context2);
        py4Var.d0 = true;
        kqb kqbVar3 = kqbVar2;
        py4Var.h(starGift, true, false, false, false, false);
        py4Var.setImageSize(gl.M(84.0f));
        py4Var.setImageLayer(7);
        py4Var.K.setVisibility(8);
        py4Var.e.g(r12);
        py4Var.setRibbonTextOneOf(this.Y1.d.availability_total);
        linearLayout2.addView(py4Var, que.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        nrb.s(imageView, pqb.m6, kqbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, que.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        iz izVar = new iz(this, context, this.a, kqbVar3);
        this.X1 = izVar;
        izVar.d.removeView(izVar.E);
        izVar.d0 = true;
        izVar.h(starGift, true, false, false, false, false);
        izVar.setImageSize(gl.M(100.0f));
        izVar.setImageLayer(7);
        izVar.K.setVisibility(8);
        izVar.e.g(r12);
        izVar.setRibbonTextOneOf(this.Y1.d.availability_total);
        izVar.setRibbonText(sc6.M0(2131750272, r12));
        linearLayout2.addView(izVar, que.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(sc6.M0(2131749769, r12));
        int i7 = pqb.y6;
        nrb.X(textView3, i7, kqbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(14.0f);
        int i9 = pqb.d6;
        int v0 = pqb.v0(i9, kqbVar3);
        int i10 = pqb.G6;
        Drawable b0 = pqb.b0(M, en2.f(0.2f, v0, pqb.v0(i10, kqbVar3)));
        frameLayout.setBackground(b0);
        irb o = nrb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        hrb hrbVar = new hrb();
        o.e = hrbVar;
        hrbVar.c(i9, i10, 3, 0.2f, kqbVar3);
        hrbVar.g = nrb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(gl.o());
        nrb.X(textView4, i10, kqbVar3);
        textView4.setText(sc6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = km8.l(frameLayout, textView4, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(gl.o());
        nrb.X(l, i10, kqbVar3);
        l.setText(sc6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View jzVar = new jz(context, i8);
        int M2 = gl.M(14.0f);
        int i11 = pqb.Fi;
        Drawable b02 = pqb.b0(M2, pqb.v0(i11, kqbVar3));
        jrb M3 = nrb.M(i11);
        jzVar.setBackground(b02);
        nrb.j(jzVar, b02, M3, null, kqbVar3);
        frameLayout.addView(jzVar, que.e(-1, -1, 119));
        kz kzVar = new kz(context, i8);
        kzVar.setWillNotDraw(false);
        frameLayout.addView(kzVar, que.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(gl.o());
        textView5.setTextColor(-1);
        textView5.setText(sc6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        kzVar.addView(textView5, que.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(gl.o());
        textView6.setTextColor(-1);
        textView6.setText(sc6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        kzVar.addView(textView6, que.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        hw4 hw4Var = this.Y1;
        if (hw4Var == null || hw4Var.f == null) {
            s76Var = null;
        } else {
            s76Var = new s76(context, null);
            s76Var.setTextSize(1, 13.0f);
            s76Var.setGravity(17);
            nrb.X(s76Var, i7, kqbVar3);
            s76Var.setText(gl.S2(sc6.V(null, null, 2131750311, sc6.E(starGift.availability_total, ','), Integer.valueOf(this.Y1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), gl.F2(gl.O2(sc6.M0(2131750310, null), -1, 0, new xy(context, kqbVar3, starGift, (byte) 1), null), true, gl.M(2.6666667f), gl.M(1.0f)))));
            nrb.G(s76Var, pqb.J6, kqbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(gl.o());
                textView7.setGravity(17);
                textView7.setText(sc6.a0(null, null, 2131749747, starGift.title));
                textView7.setTextSize(1, 20.0f);
                nrb.X(textView7, i10, kqbVar3);
                linearLayout.addView(textView7, que.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                me4.u(14.0f, 2131749745, 1, textView8, null);
                nrb.X(textView8, i10, kqbVar3);
                linearLayout.addView(textView8, que.t(-1, -2, 17, 20, 0, 20, 16));
                bn8 bn8Var = new bn8(context, kqbVar3);
                bn8Var.a.l(sc6.M0(2131749753, null), false);
                bn8Var.b.setText(sc6.M0(2131749752, null));
                bn8Var.d.setVisibility(8);
                ImageView imageView2 = bn8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                nrb.s(imageView2, i10, kqbVar3, mode);
                linearLayout.addView(bn8Var, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                bn8 bn8Var2 = new bn8(context, kqbVar3);
                bn8Var2.a.l(sc6.M0(2131749751, null), false);
                bn8Var2.b.setText(sc6.M0(2131749750, null));
                bn8Var2.d.setVisibility(8);
                ImageView imageView3 = bn8Var2.c;
                imageView3.setImageResource(2131231807);
                nrb.s(imageView3, i10, kqbVar3, mode);
                linearLayout.addView(bn8Var2, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                bn8 bn8Var3 = new bn8(context, kqbVar3);
                bn8Var3.a.l(sc6.M0(2131749749, null), false);
                bn8Var3.b.setText(sc6.M0(2131749748, null));
                bn8Var3.d.setVisibility(8);
                ImageView imageView4 = bn8Var3.c;
                imageView4.setImageResource(2131231918);
                nrb.s(imageView4, i10, kqbVar3, mode);
                linearLayout.addView(bn8Var3, que.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            d51Var.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
            d51Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, que.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, que.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, que.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (s76Var != null) {
            linearLayout.addView(s76Var, que.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        hw4 hw4Var2 = this.Y1;
        if (hw4Var2 != null && hw4Var2.g(currentTime)) {
            d51Var.i(sc6.M0(2131750293, null), false, true);
        } else {
            d51Var.i(sc6.M0(2131750298, null), false, true);
        }
        hw4 hw4Var3 = this.Y1;
        if (hw4Var3 != null && hw4Var3.f != null) {
            boolean g = hw4Var3.g(currentTime);
            hw4 hw4Var4 = this.Y1;
            if (g) {
                d51Var.g(sc6.a0(null, null, 2131750288, sc6.c0(hw4Var4.f.start_date - currentTime)), false);
            } else {
                d51Var.g(sc6.a0(null, null, 2131750274, sc6.c0(hw4Var4.f.end_date - currentTime)), false);
            }
        }
        d51Var.setOnClickListener(new zy(this, j, context, kqbVar3, by4Var, (byte) 1));
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.J0);
        this.Z1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return "";
    }

    @Override
    public final void dismiss() {
        lw4.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            int f = en2.f(0.1f, pqb.v0(pqb.i5, this.J0), pqb.v0(pqb.h5, this.J0));
            if (f != this.a2) {
                this.a2 = f;
                s0(f);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void q(hw4 hw4Var) {
        this.Y1 = hw4Var;
    }
}
