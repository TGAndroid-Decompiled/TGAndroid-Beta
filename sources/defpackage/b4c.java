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
public final class b4c extends LinearLayout {
    public final int a;
    public final long b;
    public final i1b c;
    public final le0 d;
    public final yg0 e;
    public final az8 f;
    public final kp h;
    public fi7 n;
    public boolean r;
    public boolean s;
    public kyc w;
    public boolean x;
    public float y;

    public b4c(int i, long j, h8c h8cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ac1 ac1Var = new ac1((byte) 9, context, this);
        ac1Var.O(s39.d(null, i, j, l8c.I.o()));
        i1b i1bVar = new i1b(context, i);
        this.c = i1bVar;
        ac1Var.addView(i1bVar, mgf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        ac1Var.addView(yg0Var, mgf.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ac1Var, mgf.r(-1, -2, 7));
        az8 az8Var = new az8(context, 0, null, h8cVar);
        this.f = az8Var;
        EditTextBoldCursor textView = az8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        az8Var.setTextRight(114);
        ImageView l = rl4.l(context, 2131231798);
        n9c.s(l, l8c.s6, h8cVar, PorterDuff.Mode.SRC_IN);
        az8Var.addView(l, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        anf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        kp kpVar = new kp(context, false, true, false);
        this.h = kpVar;
        kpVar.n = false;
        kpVar.setTypeface(cn.o());
        n9c.U(kpVar, l8c.k7, h8cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(17);
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        az8Var.addView(kpVar, mgf.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new os6(this, (byte) 20));
        addView(az8Var, mgf.r(-1, -2, 7));
        i1bVar.setDelegate(new e6b(this, textView, false, (byte) 4));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.h8c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b4c.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, h8c):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, h8c h8cVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        pq7 v1 = pq7.v1(i);
        v1.N0(Long.valueOf(-j));
        i01 h = dg9.h(1, h8cVar, context, true);
        LinearLayout j2 = dg9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = l8c.A6;
        TextView b = lpf.b(context, 20.0f, i3, true, null);
        b.setText(xo6.M0(2131748263, null));
        linearLayout.addView(b, mgf.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        n9c.s(imageView, i3, h8cVar, PorterDuff.Mode.SRC_IN);
        int i4 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i4, h8cVar), 1, cn.M(18.0f));
        j9c M = n9c.M(i4);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar);
        linearLayout.addView(imageView, mgf.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, mgf.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final f81 g = xyb.g(24, h8cVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748268;
        } else if (z3) {
            i2 = 2131748269;
        } else {
            i2 = 2131748270;
        }
        g.setText(xo6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        b4c b4cVar = new b4c(i, j, h8cVar, context);
        b4cVar.setClipToOutline(true);
        b4cVar.setOutlineProvider(new ViewOutlineProvider());
        n9c.h(l8c.X5, h8cVar, b4cVar);
        b4cVar.a(user, str, z, z2, new kyc() {
            @Override
            public final void a(Object obj) {
                int i5;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i5 = 2131748268;
                } else if (z6) {
                    i5 = 2131748269;
                } else {
                    i5 = 2131748270;
                }
                g.i(xo6.M0(i5, null), true, true);
            }
        });
        j2.addView(b4cVar, mgf.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        s5c s5cVar = new s5c(22, h8cVar, context);
        if (uwc.D(user)) {
            a0 = xo6.M0(2131748265, null);
        } else {
            a0 = xo6.a0(null, null, 2131748264, uwc.r(user));
        }
        s5cVar.setText(a0);
        j2.addView(s5cVar, mgf.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, mgf.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.p0(l8c.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        g.setOnClickListener(new dj1(g, b4cVar, v1, j, user, strArr, i, h, z4, h8cVar));
        imageView.setOnClickListener(new mi(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = b4cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, kyc kycVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = pq7.v1(i2).B1(user.id);
        pq7 v1 = pq7.v1(i2);
        long j = this.b;
        tL_message.peer_id = v1.B1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        fi7 fi7Var = new fi7(i2, tL_message, true, false);
        this.n = fi7Var;
        fi7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cn.q;
        spannableStringBuilder.setSpan(new al8((int) Math.min(point.x * 0.5f, cn.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new al8((int) Math.min(point.x * 0.44f, cn.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
        if (N0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        i1b i1bVar = this.c;
        i1bVar.l6 = z3;
        if (hh2.T(N0) && N0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        i1bVar.q6 = z4;
        yxa.y();
        this.n.o0(null);
        yxa.x();
        i1bVar.L3(this.n, null, false, false, false);
        le0 le0Var = this.d;
        le0Var.q(user);
        this.e.g(user, le0Var);
        this.w = kycVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748267;
        } else {
            i = 2131748266;
        }
        this.f.o(str, xo6.M0(i, null), false);
        this.x = false;
    }
}
