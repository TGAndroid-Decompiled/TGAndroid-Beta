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
public final class jrb extends LinearLayout {
    public final int a;
    public final long b;
    public final wpa c;
    public final uc0 d;
    public final gf0 e;
    public final to8 f;
    public final ao h;
    public k97 n;
    public boolean r;
    public boolean s;
    public mkc w;
    public boolean x;
    public float y;

    public jrb(int i, long j, nvb nvbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ca1 ca1Var = new ca1((byte) 9, context, this);
        ca1Var.P(jt8.d(null, i, j, svb.I.o()));
        wpa wpaVar = new wpa(context, i);
        this.c = wpaVar;
        ca1Var.addView(wpaVar, n0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new uc0((nvb) null);
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(21.0f));
        ca1Var.addView(gf0Var, n0f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ca1Var, n0f.r(-1, -2, 7));
        to8 to8Var = new to8(context, 0, null, nvbVar);
        this.f = to8Var;
        EditTextBoldCursor textView = to8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        to8Var.setTextRight(114);
        ImageView k = xg4.k(context, 2131231792);
        qwb.s(k, svb.y6, nvbVar, PorterDuff.Mode.SRC_IN);
        to8Var.addView(k, n0f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        b7f.a(k);
        k.setOnClickListener(new k(textView, (byte) 2));
        ao aoVar = new ao(context, false, true, false);
        this.h = aoVar;
        aoVar.n = false;
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, svb.q7, nvbVar);
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setGravity(17);
        aoVar.setAllowCancel(true);
        aoVar.setScaleProperty(0.6f);
        to8Var.addView(aoVar, n0f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new fm6(this, (byte) 17));
        addView(to8Var, n0f.r(-1, -2, 7));
        wpaVar.setDelegate(new cxa(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.nvb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jrb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, nvb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, nvb nvbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        qh7 s1 = qh7.s1(i);
        s1.M0(Long.valueOf(-j));
        qy0 h = to9.h(1, nvbVar, context, true);
        LinearLayout j2 = to9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = svb.G6;
        TextView b = s8f.b(context, 20.0f, i3, true, null);
        b.setText(fg6.M0(2131748371, null));
        linearLayout.addView(b, n0f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        qwb.s(imageView, i3, nvbVar, PorterDuff.Mode.SRC_IN);
        int i4 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i4, nvbVar), 1, ul.M(18.0f));
        mwb M = qwb.M(i4);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar);
        linearLayout.addView(imageView, n0f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, n0f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final g61 i5 = pvb.i(24, nvbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748376;
        } else if (z3) {
            i2 = 2131748377;
        } else {
            i2 = 2131748378;
        }
        i5.setText(fg6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        jrb jrbVar = new jrb(i, j, nvbVar, context);
        jrbVar.setClipToOutline(true);
        jrbVar.setOutlineProvider(new ViewOutlineProvider());
        qwb.h(svb.d6, nvbVar, jrbVar);
        jrbVar.a(user, str, z, z2, new mkc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748376;
                } else if (z6) {
                    i6 = 2131748377;
                } else {
                    i6 = 2131748378;
                }
                i5.i(fg6.M0(i6, null), true, true);
            }
        });
        j2.addView(jrbVar, n0f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        atb atbVar = new atb(22, nvbVar, context);
        if (ijc.D(user)) {
            a0 = fg6.M0(2131748373, null);
        } else {
            a0 = fg6.a0(null, null, 2131748372, ijc.r(user));
        }
        atbVar.setText(a0);
        j2.addView(atbVar, n0f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, n0f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(svb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new gh1(i5, jrbVar, s1, j, user, strArr, i, h, z4, nvbVar));
        imageView.setOnClickListener(new fh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = jrbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, mkc mkcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = qh7.s1(i2).y1(user.id);
        qh7 s1 = qh7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        k97 k97Var = new k97(i2, tL_message, true, false);
        this.n = k97Var;
        k97Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = ul.q;
        spannableStringBuilder.setSpan(new ta8((int) Math.min(point.x * 0.5f, ul.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new ta8((int) Math.min(point.x * 0.44f, ul.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        wpa wpaVar = this.c;
        wpaVar.h6 = z3;
        if (se2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        wpaVar.m6 = z4;
        this.n.n0(null);
        wpaVar.w3(this.n, null, false, false, false, false);
        uc0 uc0Var = this.d;
        uc0Var.q(user);
        this.e.g(user, uc0Var);
        this.w = mkcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748375;
        } else {
            i = 2131748374;
        }
        this.f.o(str, fg6.M0(i, null), false);
        this.x = false;
    }
}
