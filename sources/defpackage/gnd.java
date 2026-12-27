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
public final class gnd extends LinearLayout {
    public final int a;
    public final long b;
    public final a1b c;
    public final je0 d;
    public final vg0 e;
    public final vy8 f;
    public final ip h;
    public vh7 n;
    public boolean r;
    public boolean s;
    public qhe w;
    public boolean x;
    public float y;

    public gnd(int i, long j, krd krdVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ub1 ub1Var = new ub1((byte) 9, context, this);
        ub1Var.O(n39.d(null, i, j, ord.I.o()));
        a1b a1bVar = new a1b(context, i);
        this.c = a1bVar;
        ub1Var.addView(a1bVar, tzg.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(21.0f));
        ub1Var.addView(vg0Var, tzg.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ub1Var, tzg.r(-1, -2, 7));
        vy8 vy8Var = new vy8(context, 0, null, krdVar);
        this.f = vy8Var;
        EditTextBoldCursor textView = vy8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        vy8Var.setTextRight(114);
        ImageView l = kl4.l(context, 2131231798);
        qsd.s(l, ord.s6, krdVar, PorterDuff.Mode.SRC_IN);
        vy8Var.addView(l, tzg.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        m6h.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        ip ipVar = new ip(context, false, true, false);
        this.h = ipVar;
        ipVar.n = false;
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, ord.k7, krdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setGravity(17);
        ipVar.setAllowCancel(true);
        ipVar.setScaleProperty(0.6f);
        vy8Var.addView(ipVar, tzg.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new is6(this, (byte) 21));
        addView(vy8Var, tzg.r(-1, -2, 7));
        a1bVar.setDelegate(new x5b(this, textView, false, (byte) 4));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.krd r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gnd.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, krd):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, krd krdVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        kq7 w1 = kq7.w1(i);
        w1.O0(Long.valueOf(-j));
        d01 h = de9.h(1, krdVar, context, true);
        LinearLayout j2 = de9.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = ord.A6;
        TextView b = c9h.b(context, 20.0f, i3, true, null);
        b.setText(qo6.M0(2131748266, null));
        linearLayout.addView(b, tzg.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        qsd.s(imageView, i3, krdVar, PorterDuff.Mode.SRC_IN);
        int i4 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i4, krdVar), 1, an.M(18.0f));
        msd M = qsd.M(i4);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, krdVar);
        linearLayout.addView(imageView, tzg.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, tzg.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final z71 g = ayb.g(24, krdVar, context, true);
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
        g.setText(qo6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        gnd gndVar = new gnd(i, j, krdVar, context);
        gndVar.setClipToOutline(true);
        gndVar.setOutlineProvider(new ViewOutlineProvider());
        qsd.h(ord.X5, krdVar, gndVar);
        gndVar.a(user, str, z, z2, new qhe() {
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
                g.i(qo6.M0(i5, null), true, true);
            }
        });
        j2.addView(gndVar, tzg.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        xod xodVar = new xod(22, krdVar, context);
        if (zfe.D(user)) {
            a0 = qo6.M0(2131748268, null);
        } else {
            a0 = qo6.a0(null, null, 2131748267, zfe.r(user));
        }
        xodVar.setText(a0);
        j2.addView(xodVar, tzg.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(g, tzg.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(ord.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        g.setOnClickListener(new dj1(g, gndVar, w1, j, user, strArr, i, h, z4, krdVar));
        imageView.setOnClickListener(new li(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = gndVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, qhe qheVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = kq7.w1(i2).C1(user.id);
        kq7 w1 = kq7.w1(i2);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        vh7 vh7Var = new vh7(i2, tL_message, true, false);
        this.n = vh7Var;
        vh7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = an.q;
        spannableStringBuilder.setSpan(new vk8((int) Math.min(point.x * 0.5f, an.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new vk8((int) Math.min(point.x * 0.44f, an.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat O0 = kq7.w1(i2).O0(Long.valueOf(-j));
        if (O0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        a1b a1bVar = this.c;
        a1bVar.l6 = z3;
        if (yg2.T(O0) && O0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        a1bVar.q6 = z4;
        pxa.y();
        this.n.o0(null);
        pxa.x();
        a1bVar.M3(this.n, null, false, false, false);
        je0 je0Var = this.d;
        je0Var.q(user);
        this.e.g(user, je0Var);
        this.w = qheVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748270;
        } else {
            i = 2131748269;
        }
        this.f.o(str, qo6.M0(i, null), false);
        this.x = false;
    }
}
