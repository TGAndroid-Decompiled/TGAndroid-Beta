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
public final class a2c extends LinearLayout {
    public final int a;
    public final long b;
    public final uza c;
    public final ld0 d;
    public final xf0 e;
    public final nx8 f;
    public final ko h;
    public ug7 n;
    public boolean r;
    public boolean s;
    public yvc w;
    public boolean x;
    public float y;

    public a2c(int i, long j, f6c f6cVar, Context context) {
        super(context);
        this.y = -6.0f;
        this.a = i;
        this.b = j;
        setOrientation(1);
        bb1 bb1Var = new bb1((byte) 9, context, this);
        bb1Var.O(f29.d(null, i, j, j6c.I.o()));
        uza uzaVar = new uza(context, i);
        this.c = uzaVar;
        bb1Var.addView(uzaVar, zdf.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.d = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(21.0f));
        bb1Var.addView(xf0Var, zdf.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(bb1Var, zdf.r(-1, -2, 7));
        nx8 nx8Var = new nx8(context, 0, null, f6cVar);
        this.f = nx8Var;
        EditTextBoldCursor textView = nx8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        nx8Var.setTextRight(114);
        ImageView l = nk4.l(context, 2131231797);
        m7c.s(l, j6c.s6, f6cVar, PorterDuff.Mode.SRC_IN);
        nx8Var.addView(l, zdf.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        nkf.a(l);
        l.setOnClickListener(new j(textView, (byte) 3));
        ko koVar = new ko(context, false, true, false);
        this.h = koVar;
        koVar.n = false;
        koVar.setTypeface(cm.o());
        m7c.U(koVar, j6c.k7, f6cVar);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(17);
        koVar.setAllowCancel(true);
        koVar.setScaleProperty(0.6f);
        nx8Var.addView(koVar, zdf.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new xr6(this, (byte) 19));
        addView(nx8Var, zdf.r(-1, -2, 7));
        uzaVar.setDelegate(new hsa(this, textView, false, (byte) 5));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.f6c r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a2c.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, f6c):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, f6c f6cVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        ep7 s1 = ep7.s1(i);
        s1.M0(Long.valueOf(-j));
        jz0 i3 = le9.i(1, f6cVar, context, true);
        LinearLayout k = le9.k(context, 1);
        i3.Q = k;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = j6c.A6;
        TextView b = ymf.b(context, 20.0f, i4, true, null);
        b.setText(on6.M0(2131748309, null));
        linearLayout.addView(b, zdf.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        m7c.s(imageView, i4, f6cVar, PorterDuff.Mode.SRC_IN);
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, cm.M(18.0f));
        i7c M = m7c.M(i5);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        linearLayout.addView(imageView, zdf.t(32, 32, 21, 0, 0, 10, 0));
        k.addView(linearLayout, zdf.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final f71 f = cyb.f(24, f6cVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748314;
        } else if (z3) {
            i2 = 2131748315;
        } else {
            i2 = 2131748316;
        }
        f.setText(on6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        a2c a2cVar = new a2c(i, j, f6cVar, context);
        a2cVar.setClipToOutline(true);
        a2cVar.setOutlineProvider(new ViewOutlineProvider());
        m7c.h(j6c.X5, f6cVar, a2cVar);
        a2cVar.a(user, str, z, z2, new yvc() {
            @Override
            public final void a(Object obj) {
                int i6;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i6 = 2131748314;
                } else if (z6) {
                    i6 = 2131748315;
                } else {
                    i6 = 2131748316;
                }
                f.i(on6.M0(i6, null), true, true);
            }
        });
        k.addView(a2cVar, zdf.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        r3c r3cVar = new r3c(22, f6cVar, context);
        if (muc.D(user)) {
            a0 = on6.M0(2131748311, null);
        } else {
            a0 = on6.a0(null, null, 2131748310, muc.r(user));
        }
        r3cVar.setText(a0);
        k.addView(r3cVar, zdf.t(-1, -2, 7, 0, 0, 0, 0));
        k.addView(f, zdf.t(-1, 48, 7, 14, 19, 14, 12));
        i3.R0 = true;
        i3.o0(j6c.U6);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        f.setOnClickListener(new fi1(f, a2cVar, s1, j, user, strArr, i, i3, z4, f6cVar));
        imageView.setOnClickListener(new mh(i3, (byte) 6));
        i3.show();
        EditTextBoldCursor textView = a2cVar.f.getTextView();
        textView.post(new k(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, yvc yvcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = ep7.s1(i2).y1(user.id);
        ep7 s1 = ep7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.r = z;
        this.s = z2;
        ug7 ug7Var = new ug7(i2, tL_message, true, false);
        this.n = ug7Var;
        ug7Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = cm.q;
        spannableStringBuilder.setSpan(new nj8((int) Math.min(point.x * 0.5f, cm.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new nj8((int) Math.min(point.x * 0.44f, cm.M(160.0f))), 2, 3, 33);
        this.n.v = spannableStringBuilder;
        TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        uza uzaVar = this.c;
        uzaVar.l6 = z3;
        if (dg2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        uzaVar.q6 = z4;
        this.n.n0(null);
        uzaVar.D3(this.n, null, false, false, false, false);
        ld0 ld0Var = this.d;
        ld0Var.q(user);
        this.e.g(user, ld0Var);
        this.w = yvcVar;
        this.x = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748313;
        } else {
            i = 2131748312;
        }
        this.f.o(str, on6.M0(i, null), false);
        this.x = false;
    }
}
