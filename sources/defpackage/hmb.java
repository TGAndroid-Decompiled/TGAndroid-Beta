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
public final class hmb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final kqb c;
    public final ala d;
    public final rb0 e;
    public final de0 f;
    public final bk8 h;
    public final hn n;
    public y57 r;
    public boolean s;
    public boolean w;
    public gfc x;
    public boolean y;

    public hmb(int i, long j, kqb kqbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = kqbVar;
        setOrientation(1);
        y81 y81Var = new y81((byte) 9, context, this);
        y81Var.U(ro8.d(null, i, j, pqb.I.o()));
        ala alaVar = new ala(context, i);
        this.d = alaVar;
        y81Var.addView(alaVar, que.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.f = de0Var;
        de0Var.setRoundRadius(gl.M(21.0f));
        y81Var.addView(de0Var, que.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(y81Var, que.r(-1, -2, 7));
        bk8 bk8Var = new bk8(context, 0, null, kqbVar);
        this.h = bk8Var;
        EditTextBoldCursor textView = bk8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        bk8Var.setTextRight(114);
        ImageView k = me4.k(context, 2131231792);
        nrb.s(k, pqb.y6, kqbVar, PorterDuff.Mode.SRC_IN);
        bk8Var.addView(k, que.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        g1f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, pqb.q7, kqbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        bk8Var.addView(hnVar, que.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new si6(this, (byte) 17));
        addView(bk8Var, que.r(-1, -2, 7));
        alaVar.setDelegate(new vn4(this, textView, false, (byte) 28));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.kqb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hmb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, kqb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, kqb kqbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        ce7 s1 = ce7.s1(i);
        s1.M0(Long.valueOf(-j));
        nx0 h = ck9.h(1, kqbVar, context, true);
        LinearLayout j2 = ck9.j(context, 1);
        h.O = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = pqb.G6;
        TextView b = y2f.b(context, 20.0f, i3, true, null);
        b.setText(sc6.M0(2131748373, null));
        linearLayout.addView(b, que.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        nrb.s(imageView, i3, kqbVar, PorterDuff.Mode.SRC_IN);
        int i4 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i4, kqbVar), 1, gl.M(18.0f));
        jrb M = nrb.M(i4);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar);
        linearLayout.addView(imageView, que.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, que.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final d51 i5 = mqb.i(24, kqbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748378;
        } else if (z3) {
            i2 = 2131748379;
        } else {
            i2 = 2131748380;
        }
        i5.setText(sc6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        hmb hmbVar = new hmb(i, j, kqbVar, context);
        hmbVar.setClipToOutline(true);
        hmbVar.setOutlineProvider(new ViewOutlineProvider());
        nrb.h(pqb.d6, kqbVar, hmbVar);
        hmbVar.a(user, str, z, z2, new gfc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748378;
                } else if (z6) {
                    i6 = 2131748379;
                } else {
                    i6 = 2131748380;
                }
                i5.i(sc6.M0(i6, null), true, true);
            }
        });
        j2.addView(hmbVar, que.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        xnb xnbVar = new xnb(22, kqbVar, context);
        if (cec.D(user)) {
            a0 = sc6.M0(2131748375, null);
        } else {
            a0 = sc6.a0(null, null, 2131748374, cec.r(user));
        }
        xnbVar.setText(a0);
        j2.addView(xnbVar, que.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, que.t(-1, 48, 7, 14, 19, 14, 12));
        h.Q0 = true;
        h.t0(pqb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new bg1(i5, hmbVar, s1, j, user, strArr, i, h, z4, kqbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = hmbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, gfc gfcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = ce7.s1(i2).y1(user.id);
        ce7 s1 = ce7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        y57 y57Var = new y57(i2, tL_message, true, false);
        this.r = y57Var;
        y57Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new d68((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new d68((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        ala alaVar = this.d;
        alaVar.f6 = z3;
        if (fd2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        alaVar.k6 = z4;
        this.r.n0(null);
        alaVar.z3(this.r, null, false, false, false, false);
        rb0 rb0Var = this.e;
        rb0Var.q(user);
        this.f.g(user, rb0Var);
        this.x = gfcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748377;
        } else {
            i = 2131748376;
        }
        this.h.o(str, sc6.M0(i, null), false);
        this.y = false;
    }
}
