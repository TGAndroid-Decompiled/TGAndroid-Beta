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
public final class crb extends LinearLayout {
    public float E;
    public final int a;
    public final long b;
    public final hvb c;
    public final jpa d;
    public final pc0 e;
    public final bf0 f;
    public final mo8 h;
    public final vn n;
    public e97 r;
    public boolean s;
    public boolean w;
    public fkc x;
    public boolean y;

    public crb(int i, long j, hvb hvbVar, Context context) {
        super(context);
        this.E = -6.0f;
        this.a = i;
        this.b = j;
        this.c = hvbVar;
        setOrientation(1);
        x91 x91Var = new x91((byte) 9, context, this);
        x91Var.W(dt8.d(null, i, j, lvb.I.o()));
        jpa jpaVar = new jpa(context, i);
        this.d = jpaVar;
        x91Var.addView(jpaVar, j0f.d(-1, -2.0f, 87, 0.0f, 12.0f, 0.0f, 12.0f));
        this.e = new pc0((hvb) null);
        bf0 bf0Var = new bf0(context);
        this.f = bf0Var;
        bf0Var.setRoundRadius(pl.M(21.0f));
        x91Var.addView(bf0Var, j0f.d(42, 42.0f, 83, 8.0f, 0.0f, 0.0f, 12.0f));
        addView(x91Var, j0f.r(-1, -2, 7));
        mo8 mo8Var = new mo8(context, 0, null, hvbVar);
        this.h = mo8Var;
        EditTextBoldCursor textView = mo8Var.getTextView();
        textView.setEnabled(true);
        textView.setSingleLine(true);
        textView.setImeOptions(6);
        mo8Var.setTextRight(114);
        ImageView k = tg4.k(context, 2131231792);
        jwb.s(k, lvb.y6, hvbVar, PorterDuff.Mode.SRC_IN);
        mo8Var.addView(k, j0f.d(24, 24.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        x6f.a(k);
        k.setOnClickListener(new k(textView, (byte) 2));
        vn vnVar = new vn(context, false, true, false);
        this.n = vnVar;
        vnVar.n = false;
        vnVar.setTypeface(pl.o());
        jwb.U(vnVar, lvb.q7, hvbVar);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(17);
        vnVar.setAllowCancel(true);
        vnVar.setScaleProperty(0.6f);
        mo8Var.addView(vnVar, j0f.d(56, 50.0f, 117, 0.0f, 0.0f, 44.0f, 0.0f));
        textView.addTextChangedListener(new am6(this, (byte) 17));
        addView(mo8Var, j0f.r(-1, -2, 7));
        jpaVar.setDelegate(new wqb(this, textView, (byte) 0));
    }

    public static void b(final android.content.Context r37, final int r38, final long r39, final org.telegram.tgnet.TLRPC.User r41, final java.lang.String r42, final boolean r43, final boolean r44, boolean r45, final defpackage.hvb r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.crb.b(android.content.Context, int, long, org.telegram.tgnet.TLRPC$User, java.lang.String, boolean, boolean, boolean, hvb):void");
    }

    public static void c(Context context, int i, long j, TLRPC.User user, String str, final boolean z, boolean z2, hvb hvbVar) {
        boolean z3;
        int i2;
        String str2;
        String a0;
        boolean z4;
        kh7 s1 = kh7.s1(i);
        s1.M0(Long.valueOf(-j));
        ly0 h = io9.h(1, hvbVar, context, true);
        LinearLayout i3 = io9.i(context, 1);
        h.N = i3;
        LinearLayout linearLayout = new LinearLayout(context);
        int i4 = lvb.G6;
        TextView b = n8f.b(context, 20.0f, i4, true, null);
        b.setText(ag6.M0(2131748370, null));
        linearLayout.addView(b, j0f.q(0, -2, 1.0f, 19, 22, 0, 22, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        jwb.s(imageView, i4, hvbVar, PorterDuff.Mode.SRC_IN);
        int i5 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i5, hvbVar), 1, pl.M(18.0f));
        fwb M = jwb.M(i5);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, hvbVar);
        linearLayout.addView(imageView, j0f.t(32, 32, 21, 0, 0, 10, 0));
        i3.addView(linearLayout, j0f.k(0.0f, 6.0f, 0.0f, 6.0f, -1, -2));
        final b61 i6 = wub.i(24, hvbVar, context, true);
        if (TextUtils.isEmpty(str) && !z) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (TextUtils.isEmpty(str) && !z && z3) {
            i2 = 2131748375;
        } else if (z3) {
            i2 = 2131748376;
        } else {
            i2 = 2131748377;
        }
        i6.setText(ag6.M0(i2, null));
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        final String[] strArr = {str2};
        final boolean z5 = z3;
        crb crbVar = new crb(i, j, hvbVar, context);
        crbVar.setClipToOutline(true);
        crbVar.setOutlineProvider(new ViewOutlineProvider());
        jwb.h(lvb.d6, hvbVar, crbVar);
        crbVar.a(user, str, z, z2, new fkc() {
            @Override
            public final void a(Object obj) {
                int i7;
                String str3 = (String) obj;
                strArr[0] = str3;
                boolean isEmpty = TextUtils.isEmpty(str3);
                boolean z6 = z5;
                if (isEmpty && !z && z6) {
                    i7 = 2131748375;
                } else if (z6) {
                    i7 = 2131748376;
                } else {
                    i7 = 2131748377;
                }
                i6.i(ag6.M0(i7, null), true, true);
            }
        });
        i3.addView(crbVar, j0f.s(-1, -2, 7, 12.0f, 12.0f, 12.0f, 1.66f));
        tsb tsbVar = new tsb(22, hvbVar, context);
        if (bjc.D(user)) {
            a0 = ag6.M0(2131748372, null);
        } else {
            a0 = ag6.a0(null, null, 2131748371, bjc.r(user));
        }
        tsbVar.setText(a0);
        i3.addView(tsbVar, j0f.t(-1, -2, 7, 0, 0, 0, 0));
        i3.addView(i6, j0f.t(-1, 48, 7, 14, 19, 14, 12));
        h.O0 = true;
        h.p0(lvb.a7);
        if (TextUtils.isEmpty(str) && !z && !z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        i6.setOnClickListener(new ah1(i6, crbVar, s1, j, user, strArr, i, h, z4, hvbVar));
        imageView.setOnClickListener(new zg(h, (byte) 6));
        h.show();
        EditTextBoldCursor textView = crbVar.h.getTextView();
        textView.post(new l(textView, (byte) 8));
    }

    public final void a(TLRPC.User user, String str, boolean z, boolean z2, fkc fkcVar) {
        boolean z3;
        boolean z4;
        int i;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        int i2 = this.a;
        tL_message.from_id = kh7.s1(i2).y1(user.id);
        kh7 s1 = kh7.s1(i2);
        long j = this.b;
        tL_message.peer_id = s1.y1(j);
        tL_message.message = "";
        tL_message.date = ConnectionsManager.getInstance(i2).getCurrentTime();
        tL_message.out = false;
        this.s = z;
        this.w = z2;
        e97 e97Var = new e97(i2, tL_message, true, false);
        this.r = e97Var;
        e97Var.l2 = true;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("_\n_  ");
        Point point = pl.q;
        spannableStringBuilder.setSpan(new ma8((int) Math.min(point.x * 0.5f, pl.M(200.0f))), 0, 1, 33);
        spannableStringBuilder.setSpan(new ma8((int) Math.min(point.x * 0.44f, pl.M(160.0f))), 2, 3, 33);
        this.r.v = spannableStringBuilder;
        TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
        if (M0 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        jpa jpaVar = this.d;
        jpaVar.i6 = z3;
        if (ne2.T(M0) && M0.megagroup) {
            z4 = true;
        } else {
            z4 = false;
        }
        jpaVar.n6 = z4;
        this.r.n0(null);
        jpaVar.z3(this.r, null, false, false, false, false);
        pc0 pc0Var = this.e;
        pc0Var.q(user);
        this.f.g(user, pc0Var);
        this.x = fkcVar;
        this.y = true;
        if (TextUtils.isEmpty(str) && !z) {
            i = 2131748374;
        } else {
            i = 2131748373;
        }
        this.h.o(str, ag6.M0(i, null), false);
        this.y = false;
    }
}
