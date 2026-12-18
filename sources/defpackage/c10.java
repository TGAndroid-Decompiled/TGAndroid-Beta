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
public final class c10 extends k01 implements h45 {
    public final long R1;
    public final w00 S1;
    public final LinearLayout T1;
    public final x00 U1;
    public final TextView V1;
    public final z00 W1;
    public e45 X1;
    public ksc Y1;
    public int Z1;

    public c10(Context context, f6c f6cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, a75 a75Var, boolean z) {
        super(context, null, false, false, 1, f6cVar);
        ld0 ld0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        f6c f6cVar2;
        mi6 mi6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = cm.M(6.0f);
        this.t1 = 0.2f;
        n0(lq2.f(0.1f, j6c.u0(j6c.c5, this.K0), j6c.u0(j6c.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        w00 w00Var = new w00(this, context);
        this.S1 = w00Var;
        linearLayout.addView(w00Var);
        f71 f71Var = new f71(f6cVar, context, true);
        f71Var.f();
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(f71Var, d);
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? 220 : 208;
        this.X1 = i45.c(this.a).l(j2, this);
        x00 x00Var = new x00(this, context, f6cVar, new a00(this, (byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), i4);
        this.U1 = x00Var;
        x00Var.d(new rbb(1, 1));
        x00Var.setPreviewingAttributes(arrayList);
        x00Var.removeView(x00Var.U);
        w00Var.addView(x00Var, 0, zdf.e(-1, i4, 48));
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(45.0f));
        w00Var.addView(xf0Var, zdf.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = ep7.s1(i6).X1(Long.valueOf(ztc.h(this.a).e()));
            ld0Var = new ld0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = ep7.s1(i6).X1(Long.valueOf(j));
            ld0Var = new ld0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = ep7.s1(i6).M0(Long.valueOf(-j));
            ld0Var = new ld0(M0);
            user = M0;
        }
        xf0Var.g(user, ld0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        wz8.w(textView, 1, 21.0f);
        textView.setText(gl3.s(i5 != 0 ? j : ztc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, cm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        w00Var.addView(textView, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(on6.M0(2131749721, null));
            context2 = context;
            r12 = 0;
            f6cVar2 = f6cVar;
        } else {
            textView2.setText(cm.H2(on6.M0(2131750276, null), false, cm.M(2.6666667f), cm.M(1.0f)));
            r12 = 0;
            context2 = context;
            f6cVar2 = f6cVar;
            textView2.setOnClickListener(new q00(context, f6cVar, j, starGift, arrayList));
            nkf.b(textView2, 0.02f, 1.5f);
        }
        w00Var.addView(textView2, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        o75 o75Var = new o75(this.a, f6cVar2, context2);
        o75Var.h0 = true;
        f6c f6cVar3 = f6cVar2;
        o75Var.h(starGift, true, false, false, false, false);
        o75Var.setImageSize(cm.M(84.0f));
        o75Var.setImageLayer(7);
        o75Var.N.setVisibility(8);
        o75Var.e.h(r12);
        o75Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(o75Var, zdf.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231248);
        imageView.setScaleX(-1.0f);
        m7c.s(imageView, j6c.g6, f6cVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, zdf.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        z00 z00Var = new z00(this, context, this.a, f6cVar3);
        this.W1 = z00Var;
        z00Var.d.removeView(z00Var.H);
        z00Var.h0 = true;
        z00Var.h(starGift, true, false, false, false, false);
        z00Var.setImageSize(cm.M(100.0f));
        z00Var.setImageLayer(7);
        z00Var.N.setVisibility(8);
        z00Var.e.h(r12);
        z00Var.setRibbonTextOneOf(this.X1.d.availability_total);
        z00Var.setRibbonText(on6.M0(2131750246, r12));
        linearLayout2.addView(z00Var, zdf.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(on6.M0(2131749744, r12));
        int i7 = j6c.s6;
        m7c.X(textView3, i7, f6cVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(14.0f);
        int i9 = j6c.X5;
        int u0 = j6c.u0(i9, f6cVar3);
        int i10 = j6c.A6;
        Drawable Y = j6c.Y(M, lq2.f(0.2f, u0, j6c.u0(i10, f6cVar3)));
        frameLayout.setBackground(Y);
        h7c o = m7c.o(frameLayout, true);
        o.d = Y;
        o.e = r12;
        o.f = r12;
        g7c g7cVar = new g7c();
        o.e = g7cVar;
        g7cVar.c(i9, i10, 3, 0.2f, f6cVar3);
        g7cVar.g = m7c.t(Y);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(cm.o());
        m7c.X(textView4, i10, f6cVar3);
        textView4.setText(on6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = wz8.l(frameLayout, textView4, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(cm.o());
        m7c.X(l, i10, f6cVar3);
        l.setText(on6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View a10Var = new a10(context, i8);
        int M2 = cm.M(14.0f);
        int i11 = j6c.xi;
        Drawable Y2 = j6c.Y(M2, j6c.u0(i11, f6cVar3));
        i7c M3 = m7c.M(i11);
        a10Var.setBackground(Y2);
        m7c.j(a10Var, Y2, M3, null, f6cVar3);
        frameLayout.addView(a10Var, zdf.e(-1, -1, 119));
        b10 b10Var = new b10(context, i8);
        b10Var.setWillNotDraw(false);
        frameLayout.addView(b10Var, zdf.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(cm.o());
        textView5.setTextColor(-1);
        textView5.setText(on6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        b10Var.addView(textView5, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(cm.o());
        textView6.setTextColor(-1);
        textView6.setText(on6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        b10Var.addView(textView6, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        e45 e45Var = this.X1;
        if (e45Var == null || e45Var.f == null) {
            mi6Var = null;
        } else {
            mi6Var = new mi6(context, null);
            mi6Var.setTextSize(1, 13.0f);
            mi6Var.setGravity(17);
            m7c.X(mi6Var, i7, f6cVar3);
            mi6Var.setText(cm.U2(on6.V(null, null, 2131750285, on6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), cm.H2(cm.Q2(on6.M0(2131750284, null), -1, 0, new o00(context, f6cVar3, starGift, (byte) 1), null), true, cm.M(2.6666667f), cm.M(1.0f)))));
            m7c.G(mi6Var, j6c.D6, f6cVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(cm.o());
                textView7.setGravity(17);
                textView7.setText(on6.a0(null, null, 2131749722, starGift.title));
                textView7.setTextSize(1, 20.0f);
                m7c.X(textView7, i10, f6cVar3);
                linearLayout.addView(textView7, zdf.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                nk4.u(14.0f, 2131749720, 1, textView8, null);
                m7c.X(textView8, i10, f6cVar3);
                linearLayout.addView(textView8, zdf.t(-1, -2, 17, 20, 0, 20, 16));
                n09 n09Var = new n09(context, f6cVar3);
                n09Var.a.l(on6.M0(2131749728, null), false);
                n09Var.b.setText(on6.M0(2131749727, null));
                n09Var.d.setVisibility(8);
                ImageView imageView2 = n09Var.c;
                imageView2.setImageResource(2131232135);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                m7c.s(imageView2, i10, f6cVar3, mode);
                linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                n09 n09Var2 = new n09(context, f6cVar3);
                n09Var2.a.l(on6.M0(2131749726, null), false);
                n09Var2.b.setText(on6.M0(2131749725, null));
                n09Var2.d.setVisibility(8);
                ImageView imageView3 = n09Var2.c;
                imageView3.setImageResource(2131231812);
                m7c.s(imageView3, i10, f6cVar3, mode);
                linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                n09 n09Var3 = new n09(context, f6cVar3);
                n09Var3.a.l(on6.M0(2131749724, null), false);
                n09Var3.b.setText(on6.M0(2131749723, null));
                n09Var3.d.setVisibility(8);
                ImageView imageView4 = n09Var3.c;
                imageView4.setImageResource(2131231923);
                m7c.s(imageView4, i10, f6cVar3, mode);
                linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            f71Var.i(pcb.h2(on6.M0(2131743410, null)), false, true);
            f71Var.setOnClickListener(new j1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, zdf.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, zdf.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, zdf.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (mi6Var != null) {
            linearLayout.addView(mi6Var, zdf.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        e45 e45Var2 = this.X1;
        if (e45Var2 != null && e45Var2.g(currentTime)) {
            f71Var.i(on6.M0(2131750267, null), false, true);
        } else {
            f71Var.i(on6.M0(2131750272, null), false, true);
        }
        e45 e45Var3 = this.X1;
        if (e45Var3 != null && e45Var3.f != null) {
            boolean g = e45Var3.g(currentTime);
            e45 e45Var4 = this.X1;
            if (g) {
                f71Var.g(on6.a0(null, null, 2131750262, on6.c0(e45Var4.f.start_date - currentTime)), false);
            } else {
                f71Var.g(on6.a0(null, null, 2131750248, on6.c0(e45Var4.f.end_date - currentTime)), false);
            }
        }
        f71Var.setOnClickListener(new q00(this, j, context, f6cVar3, a75Var, (byte) 1));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.K0);
        this.Y1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        i45.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            int f = lq2.f(0.1f, j6c.u0(j6c.c5, this.K0), j6c.u0(j6c.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                n0(f);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void q(e45 e45Var) {
        this.X1 = e45Var;
    }
}
