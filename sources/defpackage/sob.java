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
public final class sob extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final vsb c;
    public final jna d;
    public final bc0 e;
    public final ne0 f;
    public final lm8 h;
    public final hn n;
    public z77 r;
    public boolean s;
    public boolean w;
    public phc x;
    public boolean y;

    public sob(int i, long j, vsb vsbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = vsbVar;
        setOrientation(1);
        k91 k91Var = new k91((byte) 9, context, this);
        k91Var.U(ar8.d(null, i, j, zsb.I.o()));
        jna jnaVar = new jna(context, i);
        this.d = jnaVar;
        k91Var.addView(jnaVar, rxe.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new bc0((vsb) null);
        ne0 ne0Var = new ne0(context);
        this.f = ne0Var;
        ne0Var.setRoundRadius(gl.M(21.0f));
        k91Var.addView(ne0Var, rxe.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(k91Var, rxe.r(-1, -2, 7));
        lm8 lm8Var = new lm8(context, 0, null, vsbVar);
        this.h = lm8Var;
        EditTextBoldCursor textView = lm8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        lm8Var.setTextRight(114);
        ImageView k = nf4.k(context, 2131231792);
        xtb.s(k, zsb.y6, vsbVar, PorterDuff.Mode.SRC_IN);
        lm8Var.addView(k, rxe.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        c4f.a(k);
        k.setOnClickListener(new k(textView, (byte) 1));
        hn hnVar = new hn(context, false, true, false);
        this.n = hnVar;
        hnVar.n = false;
        hnVar.setTypeface(gl.o());
        xtb.U(hnVar, zsb.q7, vsbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(17);
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        lm8Var.addView(hnVar, rxe.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new uk6(this, (byte) 17));
        addView(lm8Var, rxe.r(-1, -2, 7));
        jnaVar.setDelegate(new mob(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.vsb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sob.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, vsb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, vsb vsbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        fg7 s1 = fg7.s1(i);
        s1.M0(Long.valueOf(-j));
        yx0 h = jm9.h(1, vsbVar, context, true);
        LinearLayout i3 = jm9.i(context, 1);
        h.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = zsb.G6;
        TextView b = r5f.b(context, 20.0f, i4, true, null);
        b.setText(ue6.M0(2131748373, null));
        linearLayout.addView(b, rxe.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        xtb.s(imageView, i4, vsbVar, PorterDuff.Mode.SRC_IN);
        int i5 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i5, vsbVar), 1, gl.M(18.0f));
        ttb M = xtb.M(i5);
        imageView.setBackground(f0);
        xtb.j(imageView, f0, null, M, vsbVar);
        linearLayout.addView(imageView, rxe.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, rxe.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final o51 i6 = ksb.i(24, vsbVar, context, true);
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
        i6.setText(ue6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        sob sobVar = new sob(i, j, vsbVar, context);
        sobVar.setClipToOutline(true);
        sobVar.setOutlineProvider(new ViewOutlineProvider());
        xtb.h(zsb.d6, vsbVar, sobVar);
        sobVar.a(user, str, z, z2, new phc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748378;
                } else if (z6) {
                    i7 = 2131748379;
                } else {
                    i7 = 2131748380;
                }
                i6.i(ue6.M0(i7, null), true, true);
            }
        });
        i3.addView(sobVar, rxe.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        iqb iqbVar = new iqb(22, vsbVar, context);
        if (lgc.D(user)) {
            a0 = ue6.M0(2131748375, null);
        } else {
            a0 = ue6.a0(null, null, 2131748374, lgc.r(user));
        }
        iqbVar.setText(a0);
        i3.addView(iqbVar, rxe.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, rxe.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(zsb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new ng1(i6, sobVar, s1, j, user, strArr, i, h, z4, vsbVar));
        imageView.setOnClickListener(new qg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = sobVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, phc phcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = fg7.s1(i2).y1(user.id);
        fg7 s1 = fg7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        z77 z77Var = new z77(i2, tL_message, true, false);
        this.r = z77Var;
        z77Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = gl.q;
        spannableStringBuilder.setSpan(new k88((int) Math.min(point.x * 0.5f, gl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new k88((int) Math.min(point.x * 0.44f, gl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        jna jnaVar = this.d;
        jnaVar.f6 = z3;
        if (ae2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        jnaVar.k6 = z4;
        this.r.n0(null);
        jnaVar.z3(this.r, null, false, false, false, false);
        bc0 bc0Var = this.e;
        bc0Var.q(user);
        this.f.g(user, bc0Var);
        this.x = phcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748377;
        } else {
            i = 2131748376;
        }
        this.h.o(str, ue6.M0(i, null), false);
        this.y = false;
    }
}
