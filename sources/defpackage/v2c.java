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
public final class v2c extends LinearLayout {
    public final int a;
    public final long b;
    public final i0b c;
    public final le0 d;
    public final yg0 e;
    public final ay8 f;
    public final kp h;
    public qh7 n;
    public boolean r;
    public boolean s;
    public cxc w;
    public boolean x;
    public float y;

    public v2c(int i, long j, z6c z6cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        yb1 yb1Var = new yb1((byte) 9, context, this);
        yb1Var.O(s29.d(null, i, j, d7c.I.o()));
        i0b i0bVar = new i0b(context, i);
        this.c = i0bVar;
        yb1Var.addView(i0bVar, eff.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(21.0f));
        yb1Var.addView(yg0Var, eff.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(yb1Var, eff.r(-1, -2, 7));
        ay8 ay8Var = new ay8(context, 0, null, z6cVar);
        this.f = ay8Var;
        EditTextBoldCursor textView = ay8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        ay8Var.setTextRight(114);
        ImageView l = pl4.l(context, 2131231798);
        f8c.s(l, d7c.s6, z6cVar, PorterDuff.Mode.SRC_IN);
        ay8Var.addView(l, eff.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        slf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        kp kpVar = new kp(context, false, true, false);
        this.h = kpVar;
        kpVar.n = false;
        kpVar.setTypeface(cn.o());
        f8c.U(kpVar, d7c.k7, z6cVar);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(17);
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        ay8Var.addView(kpVar, eff.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new ms6(this, (byte) 20));
        addView(ay8Var, eff.r(-1, -2, 7));
        i0bVar.setDelegate(new f5b(this, textView, false, (byte) 4));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.z6c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2c.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, z6c):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, z6c z6cVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        cq7 w1 = cq7.w1(i);
        w1.O0(Long.valueOf(-j));
        h01 h = hd9.h(1, z6cVar, context, true);
        LinearLayout j2 = hd9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = d7c.A6;
        TextView b = eof.b(context, 20.0f, i3, true, null);
        b.setText(uo6.M0(2131748266, null));
        linearLayout.addView(b, eff.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        f8c.s(imageView, i3, z6cVar, PorterDuff.Mode.SRC_IN);
        int i4 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i4, z6cVar), 1, cn.M(18.0f));
        b8c M = f8c.M(i4);
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar);
        linearLayout.addView(imageView, eff.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, eff.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d81 g = bxb.g(24, z6cVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748271;
        } else if (z3) {
            i2 = 2131748272;
        } else {
            i2 = 2131748273;
        }
        g.setText(uo6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        v2c v2cVar = new v2c(i, j, z6cVar, context);
        v2cVar.setClipToOutline(true);
        v2cVar.setOutlineProvider(new ViewOutlineProvider());
        f8c.h(d7c.X5, z6cVar, v2cVar);
        v2cVar.a(user, str, z, z2, new cxc() {
            @Override
            public final void a(Object obj) {
                int i5;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i5 = 2131748271;
                } else if (z6) {
                    i5 = 2131748272;
                } else {
                    i5 = 2131748273;
                }
                g.i(uo6.M0(i5, null), true, true);
            }
        });
        j2.addView(v2cVar, eff.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        m4c m4cVar = new m4c(22, z6cVar, context);
        if (lvc.D(user)) {
            a0 = uo6.M0(2131748268, null);
        } else {
            a0 = uo6.a0(null, null, 2131748267, lvc.r(user));
        }
        m4cVar.setText(a0);
        j2.addView(m4cVar, eff.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, eff.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.p0(d7c.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        g.setOnClickListener(new bj1(g, v2cVar, w1, j, user, strArr, i, h, z4, z6cVar));
        imageView.setOnClickListener(new mi(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = v2cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, cxc cxcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = cq7.w1(i2).C1(user.id);
        cq7 w1 = cq7.w1(i2);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        qh7 qh7Var = new qh7(i2, tL_message, true, false);
        this.n = qh7Var;
        qh7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cn.q;
        spannableStringBuilder.setSpan(new zj8((int) Math.min(point.x * 0.5f, cn.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new zj8((int) Math.min(point.x * 0.44f, cn.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
        if (O0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        i0b i0bVar = this.c;
        i0bVar.l6 = z3;
        if (fh2.T(O0) && O0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        i0bVar.q6 = z4;
        xwa.y();
        this.n.o0(null);
        xwa.x();
        i0bVar.L3(this.n, null, false, false, false);
        le0 le0Var = this.d;
        le0Var.q(user);
        this.e.g(user, le0Var);
        this.w = cxcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748270;
        } else {
            i = 2131748269;
        }
        this.f.o(str, uo6.M0(i, null), false);
        this.x = false;
    }
}
