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
public final class ttb extends LinearLayout {
    public final int a;
    public final long b;
    public final yra c;
    public final ad0 d;
    public final mf0 e;
    public final tq8 f;
    public final jo h;
    public ab7 n;
    public boolean r;
    public boolean s;
    public xmc w;
    public boolean x;
    public float y;

    public ttb(int i, long j, yxb yxbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ka1 ka1Var = new ka1((byte) 9, context, this);
        ka1Var.P(jv8.d(null, i, j, cyb.I.o()));
        yra yraVar = new yra(context, i);
        this.c = yraVar;
        ka1Var.addView(yraVar, h3f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(21.0f));
        ka1Var.addView(mf0Var, h3f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ka1Var, h3f.r(-1, -2, 7));
        tq8 tq8Var = new tq8(context, 0, null, yxbVar);
        this.f = tq8Var;
        EditTextBoldCursor textView = tq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        tq8Var.setTextRight(114);
        ImageView k = io4.k(context, 2131231793);
        ezb.s(k, cyb.s6, yxbVar, PorterDuff.Mode.SRC_IN);
        tq8Var.addView(k, h3f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        r9f.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        jo joVar = new jo(context, false, true, false);
        this.h = joVar;
        joVar.n = false;
        joVar.setTypeface(bm.o());
        ezb.U(joVar, cyb.k7, yxbVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(17);
        joVar.setAllowCancel(true);
        joVar.setScaleProperty(0.6f);
        tq8Var.addView(joVar, h3f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new pm6(this, (byte) 19));
        addView(tq8Var, h3f.r(-1, -2, 7));
        yraVar.setDelegate(new eza(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.yxb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ttb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, yxb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, yxb yxbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        lj7 s1 = lj7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 g = ps9.g(1, yxbVar, context, true);
        LinearLayout i3 = ps9.i(context, 1);
        g.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = cyb.A6;
        TextView b = kbf.b(context, 20.0f, i4, true, null);
        b.setText(hi6.M0(2131748345, null));
        linearLayout.addView(b, h3f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        ezb.s(imageView, i4, yxbVar, PorterDuff.Mode.SRC_IN);
        int i5 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i5, yxbVar), 1, bm.M(18.0f));
        azb M = ezb.M(i5);
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M, yxbVar);
        linearLayout.addView(imageView, h3f.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, h3f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o61 i6 = j4c.i(24, yxbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748350;
        } else if (z3) {
            i2 = 2131748351;
        } else {
            i2 = 2131748352;
        }
        i6.setText(hi6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        ttb ttbVar = new ttb(i, j, yxbVar, context);
        ttbVar.setClipToOutline(true);
        ttbVar.setOutlineProvider(new ViewOutlineProvider());
        ezb.h(cyb.X5, yxbVar, ttbVar);
        ttbVar.a(user, str, z, z2, new xmc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748350;
                } else if (z6) {
                    i7 = 2131748351;
                } else {
                    i7 = 2131748352;
                }
                i6.i(hi6.M0(i7, null), true, true);
            }
        });
        i3.addView(ttbVar, h3f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        mvb mvbVar = new mvb(22, yxbVar, context);
        if (rlc.D(user)) {
            a0 = hi6.M0(2131748347, null);
        } else {
            a0 = hi6.a0(null, null, 2131748346, rlc.r(user));
        }
        mvbVar.setText(a0);
        i3.addView(mvbVar, h3f.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, h3f.t(-1, 48, 7, 14, 19, 14, 12));
        g.O0 = true;
        g.p0(cyb.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new lh1(i6, ttbVar, s1, j, user, strArr, i, g, z4, yxbVar));
        imageView.setOnClickListener(new lh(g, (byte) 6));
        g.show();
        EditTextBoldCursor textView = ttbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, xmc xmcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = lj7.s1(i2).y1(user.id);
        lj7 s1 = lj7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ab7 ab7Var = new ab7(i2, tL_message, true, false);
        this.n = ab7Var;
        ab7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new uc8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new uc8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        yra yraVar = this.c;
        yraVar.i6 = z3;
        if (bf2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        yraVar.n6 = z4;
        this.n.n0(null);
        yraVar.B3(this.n, null, false, false, false, false);
        ad0 ad0Var = this.d;
        ad0Var.q(user);
        this.e.g(user, ad0Var);
        this.w = xmcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748349;
        } else {
            i = 2131748348;
        }
        this.f.o(str, hi6.M0(i, null), false);
        this.x = false;
    }
}
