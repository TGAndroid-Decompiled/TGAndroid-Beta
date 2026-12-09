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
public final class esb extends LinearLayout {
    public final int a;
    public final long b;
    public final sqa c;
    public final zc0 d;
    public final lf0 e;
    public final aq8 f;
    public final io h;
    public pa7 n;
    public boolean r;
    public boolean s;
    public glc w;
    public boolean x;
    public float y;

    public esb(int i, long j, iwb iwbVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        ha1 ha1Var = new ha1((byte) 9, context, this);
        ha1Var.P(pu8.d(null, i, j, nwb.I.o()));
        sqa sqaVar = new sqa(context, i);
        this.c = sqaVar;
        ha1Var.addView(sqaVar, k1f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(bm.M(21.0f));
        ha1Var.addView(lf0Var, k1f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(ha1Var, k1f.r(-1, -2, 7));
        aq8 aq8Var = new aq8(context, 0, null, iwbVar);
        this.f = aq8Var;
        EditTextBoldCursor textView = aq8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        aq8Var.setTextRight(114);
        ImageView k = bh4.k(context, 2131231793);
        lxb.s(k, nwb.y6, iwbVar, PorterDuff.Mode.SRC_IN);
        aq8Var.addView(k, k1f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        w7f.a(k);
        k.setOnClickListener(new k(textView, (byte) 3));
        io ioVar = new io(context, false, true, false);
        this.h = ioVar;
        ioVar.n = false;
        ioVar.setTypeface(bm.o());
        lxb.U(ioVar, nwb.q7, iwbVar);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setGravity(17);
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        aq8Var.addView(ioVar, k1f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new sl6(this, (byte) 19));
        addView(aq8Var, k1f.r(-1, -2, 7));
        sqaVar.setDelegate(new yxa(this, textView, false, (byte) 3));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.iwb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.esb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, iwb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, iwb iwbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        xi7 s1 = xi7.s1(i);
        s1.M0(Long.valueOf(-j));
        vy0 h = op9.h(1, iwbVar, context, true);
        LinearLayout j2 = op9.j(context, 1);
        h.N = j2;
        LinearLayout linearLayout = new LinearLayout(context);
        int i3 = nwb.G6;
        TextView b = n9f.b(context, 20.0f, i3, true, null);
        b.setText(kh6.M0(2131748362, null));
        linearLayout.addView(b, k1f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        lxb.s(imageView, i3, iwbVar, PorterDuff.Mode.SRC_IN);
        int i4 = nwb.i6;
        pg0 f0 = nwb.f0(nwb.w0(i4, iwbVar), 1, bm.M(18.0f));
        hxb M = lxb.M(i4);
        imageView.setBackground(f0);
        lxb.j(imageView, f0, null, M, iwbVar);
        linearLayout.addView(imageView, k1f.t(32, 32, 21, 0, 0, 10, 0));
        j2.addView(linearLayout, k1f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final l61 i5 = kwb.i(24, iwbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748367;
        } else if (z3) {
            i2 = 2131748368;
        } else {
            i2 = 2131748369;
        }
        i5.setText(kh6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        esb esbVar = new esb(i, j, iwbVar, context);
        esbVar.setClipToOutline(true);
        esbVar.setOutlineProvider(new ViewOutlineProvider());
        lxb.h(nwb.d6, iwbVar, esbVar);
        esbVar.a(user, str, z, z2, new glc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748367;
                } else if (z6) {
                    i6 = 2131748368;
                } else {
                    i6 = 2131748369;
                }
                i5.i(kh6.M0(i6, null), true, true);
            }
        });
        j2.addView(esbVar, k1f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        wtb wtbVar = new wtb(22, iwbVar, context);
        if (bkc.D(user)) {
            a0 = kh6.M0(2131748364, null);
        } else {
            a0 = kh6.a0(null, null, 2131748363, bkc.r(user));
        }
        wtbVar.setText(a0);
        j2.addView(wtbVar, k1f.t(-1, -2, 7, 0, 0, 0, 0));
        j2.addView(i5, k1f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(nwb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i5.setOnClickListener(new kh1(i5, esbVar, s1, j, user, strArr, i, h, z4, iwbVar));
        imageView.setOnClickListener(new lh(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = esbVar.f.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, glc glcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = xi7.s1(i2).y1(user.id);
        xi7 s1 = xi7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        pa7 pa7Var = new pa7(i2, tL_message, true, false);
        this.n = pa7Var;
        pa7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = bm.q;
        spannableStringBuilder.setSpan(new yb8((int) Math.min(point.x * 0.5f, bm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new yb8((int) Math.min(point.x * 0.44f, bm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sqa sqaVar = this.c;
        sqaVar.h6 = z3;
        if (we2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        sqaVar.m6 = z4;
        this.n.n0(null);
        sqaVar.w3(this.n, null, false, false, false, false);
        zc0 zc0Var = this.d;
        zc0Var.q(user);
        this.e.g(user, zc0Var);
        this.w = glcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748366;
        } else {
            i = 2131748365;
        }
        this.f.o(str, kh6.M0(i, null), false);
        this.x = false;
    }
}
