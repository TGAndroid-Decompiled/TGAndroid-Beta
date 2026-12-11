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
public final class asb extends LinearLayout {
    public final int a;
    public final long b;
    public final mqa c;
    public final zc0 d;
    public final lf0 e;
    public final qp8 f;
    public final io h;
    public ca7 n;
    public boolean r;
    public boolean s;
    public xkc w;
    public boolean x;
    public float y;

    public asb(int i, long j, ewb ewbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(gu8.d(null, i, j, jwb.I.o()));
        mqa mqaVar = new mqa(context, i);
        this.c = mqaVar;
        ha1Var.addView(mqaVar, b1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(am.M(21.0f));
        ha1Var.addView(lf0Var, b1f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, b1f.r(-1, -2, 7));
        qp8 qp8Var = new qp8(context, 0, null, ewbVar);
        this.f = qp8Var;
        EditTextBoldCursor textView = qp8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        qp8Var.setTextRight(114);
        ImageView k = ah4.k(context, 2131231793);
        hxb.s(k, jwb.y6, ewbVar, PorterDuff.Mode.SRC_IN);
        qp8Var.addView(k, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        n7f.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        io ioVar = new io(context, false, true, false);
        this.h = ioVar;
        ioVar.n = false;
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, jwb.q7, ewbVar);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setGravity(17);
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        qp8Var.addView(ioVar, b1f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new rl6(this, (byte) 19));
        addView(qp8Var, b1f.r(-1, -2, 7));
        mqaVar.setDelegate(new sxa(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.ewb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.asb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, ewb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, ewb ewbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        li7 s1 = li7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 h = gp9.h(1, ewbVar, context, true);
        LinearLayout j2 = gp9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = jwb.G6;
        TextView b = e9f.b(context, 20.0f, i3, true, null);
        b.setText(jh6.M0(2131748354, null));
        linearLayout.addView(b, b1f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        hxb.s(imageView, i3, ewbVar, PorterDuff.Mode.SRC_IN);
        int i4 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i4, ewbVar), 1, am.M(18.0f));
        dxb M = hxb.M(i4);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        linearLayout.addView(imageView, b1f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, b1f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i5 = gwb.i(24, ewbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748359;
        } else if (z3) {
            i2 = 2131748360;
        } else {
            i2 = 2131748361;
        }
        i5.setText(jh6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        asb asbVar = new asb(i, j, ewbVar, context);
        asbVar.setClipToOutline(true);
        asbVar.setOutlineProvider(new ViewOutlineProvider());
        hxb.h(jwb.d6, ewbVar, asbVar);
        asbVar.a(user, str, z, z2, new xkc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748359;
                } else if (z6) {
                    i6 = 2131748360;
                } else {
                    i6 = 2131748361;
                }
                i5.i(jh6.M0(i6, null), true, true);
            }
        });
        j2.addView(asbVar, b1f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        rtb rtbVar = new rtb(22, ewbVar, context);
        if (rjc.D(user)) {
            a0 = jh6.M0(2131748356, null);
        } else {
            a0 = jh6.a0(null, null, 2131748355, rjc.r(user));
        }
        rtbVar.setText(a0);
        j2.addView(rtbVar, b1f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, b1f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(jwb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new ih1(i5, asbVar, s1, j, user, strArr, i, h, z4, ewbVar));
        imageView.setOnClickListener(new kh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = asbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, xkc xkcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = li7.s1(i2).y1(user.id);
        li7 s1 = li7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ca7 ca7Var = new ca7(i2, tL_message, true, false);
        this.n = ca7Var;
        ca7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = am.q;
        spannableStringBuilder.setSpan(new pb8((int) Math.min(point.x * 0.5f, am.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new pb8((int) Math.min(point.x * 0.44f, am.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        mqa mqaVar = this.c;
        mqaVar.h6 = z3;
        if (ve2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        mqaVar.m6 = z4;
        this.n.n0(null);
        mqaVar.A3(this.n, null, false, false, false, false);
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        this.e.g(user, zc0Var);
        this.w = xkcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748358;
        } else {
            i = 2131748357;
        }
        this.f.o(str, jh6.M0(i, null), false);
        this.x = false;
    }
}
