package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tee extends LinearLayout {
    public final int a;
    public final long b;
    public final zt0 c;
    public final sd0 d;
    public final cg0 e;
    public final lq8 f;
    public final vo h;
    public xa7 n;
    public boolean r;
    public boolean s;
    public d8f w;
    public boolean x;
    public float y;

    public tee(int i, long j, wie wieVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        pa1 pa1Var = new pa1((byte) 9, context, this);
        pa1Var.O(av8.d(null, i, j, aje.I.o()));
        zt0 zt0Var = new zt0(context, i, (byte) 2);
        this.c = zt0Var;
        pa1Var.addView(zt0Var, nqh.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(21.0f));
        pa1Var.addView(cg0Var, nqh.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(pa1Var, nqh.r(-1, -2, 7));
        lq8 lq8Var = new lq8(context, 0, null, wieVar);
        this.f = lq8Var;
        EditTextBoldCursor textView = lq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        lq8Var.setTextRight(114);
        ImageView l = rh4.l(context, 2131231798);
        cke.s(l, aje.s6, wieVar, PorterDuff.Mode.SRC_IN);
        lq8Var.addView(l, nqh.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        cxh.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        vo voVar = new vo(context, false, true, false);
        this.h = voVar;
        voVar.n = false;
        voVar.setTypeface(nm.o());
        cke.U(voVar, aje.k7, wieVar);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(17);
        voVar.setAllowCancel(true);
        voVar.setScaleProperty(0.6f);
        lq8Var.addView(voVar, nqh.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new h25(this, (byte) 26));
        addView(lq8Var, nqh.r(-1, -2, 7));
        zt0Var.setDelegate(new cj9(this, textView, (byte) 10));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final defpackage.qzc r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.wie r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tee.b(android.content.Context, int, long, qzc, java.lang.String, boolean, boolean, boolean, wie):void");
    }

    public static void c(Context context, int i, long j, qzc qzcVar, String str, final boolean z, boolean z2, wie wieVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        gj7 w1 = gj7.w1(i);
        w1.O0(Long.valueOf(-j));
        dz0 h = g59.h(1, wieVar, context, true);
        LinearLayout j2 = g59.j(context, 1);
        h.Q = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = aje.A6;
        TextView b = c0i.b(context, 20.0f, i3, true, null);
        b.setText(ki6.M0(2131748266, null));
        linearLayout.addView(b, nqh.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        cke.s(imageView, i3, wieVar, PorterDuff.Mode.SRC_IN);
        int i4 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i4, wieVar), 1, nm.M(18.0f));
        yje M = cke.M(i4);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar);
        linearLayout.addView(imageView, nqh.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, nqh.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final v61 h2 = emb.h(24, wieVar, context, true);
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
        h2.setText(ki6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        tee teeVar = new tee(i, j, wieVar, context);
        teeVar.setClipToOutline(true);
        teeVar.setOutlineProvider(new hk((byte) 21));
        cke.h(aje.X5, wieVar, teeVar);
        teeVar.a(qzcVar, str, z, z2, new d8f() {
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
                h2.i(ki6.M0(i5, null), true, true);
            }
        });
        j2.addView(teeVar, nqh.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        jge jgeVar = new jge(22, wieVar, context);
        if (n6f.D(qzcVar)) {
            a0 = ki6.M0(2131748268, null);
        } else {
            a0 = ki6.a0(null, null, 2131748267, n6f.r(qzcVar));
        }
        jgeVar.setText(a0);
        j2.addView(jgeVar, nqh.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(h2, nqh.t(-1, 48, 7, 14, 19, 14, 12));
        h.R0 = true;
        h.q0(aje.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        h2.setOnClickListener(new sh1(h2, teeVar, w1, j, qzcVar, strArr, i, h, z4, wieVar));
        imageView.setOnClickListener(new ki(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = teeVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(qzc qzcVar, String str, boolean z, boolean z2, d8f d8fVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = gj7.w1(i2).C1(qzcVar.id);
        gj7 w1 = gj7.w1(i2);
        long j = this.b;
        tL_message.peer_id = w1.C1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        xa7 xa7Var = new xa7(i2, tL_message, true, false);
        this.n = xa7Var;
        xa7Var.m2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = nm.q;
        spannableStringBuilder.setSpan(new qc8((int) Math.min(point.x * 0.5f, nm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new qc8((int) Math.min(point.x * 0.44f, nm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
        if (O0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        zt0 zt0Var = this.c;
        zt0Var.l6 = z3;
        if (pe2.T(O0) && O0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        zt0Var.q6 = z4;
        fna.y();
        this.n.o0(null);
        fna.x();
        zt0Var.M3(this.n, null, false, false, false);
        sd0 sd0Var = this.d;
        sd0Var.p(qzcVar);
        this.e.g(qzcVar, sd0Var);
        this.w = d8fVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748270;
        } else {
            i = 2131748269;
        }
        this.f.o(str, ki6.M0(i, null), false);
        this.x = false;
    }
}
