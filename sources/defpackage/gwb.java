package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gwb extends LinearLayout {
    public final int a;
    public final long b;
    public final sta c;
    public final ad0 d;
    public final mf0 e;
    public final ms8 f;
    public final jo h;
    public fc7 n;
    public boolean r;
    public boolean s;
    public cqc w;
    public boolean x;
    public float y;

    public gwb(int i, long j, k0c k0cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(cx8.d(null, i, j, p0c.I.o()));
        sta staVar = new sta(context, i);
        this.c = staVar;
        ha1Var.addView(staVar, o6f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ha1Var.addView(mf0Var, o6f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, o6f.r(-1, -2, 7));
        ms8 ms8Var = new ms8(context, 0, null, k0cVar);
        this.f = ms8Var;
        EditTextBoldCursor textView = ms8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ms8Var.setTextRight(114);
        ImageView k = ho4.k(context, 2131231797);
        r1c.s(k, p0c.s6, k0cVar, PorterDuff.Mode.SRC_IN);
        ms8Var.addView(k, o6f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        cdf.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        r1c.U(joVar, p0c.k7, k0cVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        ms8Var.addView(joVar, o6f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new fn6(this, (byte) 19));
        addView(ms8Var, o6f.r(-1, -2, 7));
        staVar.setDelegate(new awb(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.k0c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gwb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, k0c):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, k0c k0cVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        pk7 u1 = pk7.u1(i);
        u1.M0(Long.valueOf(-j));
        ry0 g = nu9.g(1, k0cVar, context, true);
        LinearLayout i3 = nu9.i(context, 1);
        g.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = p0c.A6;
        TextView b = tef.b(context, 20.0f, i4, true, null);
        b.setText(wi6.M0(2131748296, null));
        linearLayout.addView(b, o6f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        r1c.s(imageView, i4, k0cVar, PorterDuff.Mode.SRC_IN);
        int i5 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i5, k0cVar), 1, bm.M(18.0f));
        n1c M = r1c.M(i5);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar);
        linearLayout.addView(imageView, o6f.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, o6f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i6 = m0c.i(24, k0cVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748301;
        } else if (z3) {
            i2 = 2131748302;
        } else {
            i2 = 2131748303;
        }
        i6.setText(wi6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        gwb gwbVar = new gwb(i, j, k0cVar, context);
        gwbVar.setClipToOutline(true);
        gwbVar.setOutlineProvider(new ViewOutlineProvider());
        r1c.h(p0c.X5, k0cVar, gwbVar);
        gwbVar.a(user, str, z, z2, new cqc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748301;
                } else if (z6) {
                    i7 = 2131748302;
                } else {
                    i7 = 2131748303;
                }
                i6.i(wi6.M0(i7, null), true, true);
            }
        });
        i3.addView(gwbVar, o6f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        wxb wxbVar = new wxb(22, k0cVar, context);
        if (moc.D(user)) {
            a0 = wi6.M0(2131748298, null);
        } else {
            a0 = wi6.a0(null, null, 2131748297, moc.r(user));
        }
        wxbVar.setText(a0);
        i3.addView(wxbVar, o6f.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, o6f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.q0(p0c.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new ih1(i6, gwbVar, u1, j, user, strArr, i, g, z4, k0cVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = gwbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cqc cqcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = pk7.u1(i2).A1(user.id);
        pk7 u1 = pk7.u1(i2);
        long j = this.b;
        tL_message.peer_id = u1.A1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        fc7 fc7Var = new fc7(i2, tL_message, true, false);
        this.n = fc7Var;
        fc7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new le8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new le8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sta staVar = this.c;
        staVar.i6 = z3;
        if (bf2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        staVar.n6 = z4;
        hqa.y();
        this.n.o0(null);
        hqa.x();
        staVar.K3(this.n, null, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = cqcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748300;
        } else {
            i = 2131748299;
        }
        this.f.o(str, wi6.M0(i, null), false);
        this.x = false;
    }
}
