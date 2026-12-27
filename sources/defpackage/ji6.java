package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class ji6 extends LinearLayout {
    public boolean H;
    public gi6 I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public final float[] M;
    public String N;
    public boolean O;
    public String P;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public ii6 r;
    public o8 s;
    public final za1 w;
    public int x;
    public boolean y;

    public ji6(Context context, final e eVar, d01 d01Var, boolean z, boolean z2) {
        super(context);
        this.K = true;
        this.M = new float[2];
        this.c = eVar;
        this.y = z;
        this.L = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(an.M(18.0f), an.M(13.0f), an.M(52.0f), an.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setContentDescription(qo6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(an.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, tzg.e(56, -1, 21));
        addView(frameLayout, tzg.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        m6h.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new hr2(0, context.getDrawable(2131232119)), 0, 1, 0);
        spannableStringBuilder.setSpan(new tl3(an.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) qo6.M0(2131748565, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(qo6.M0(2131748565, null));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setSingleLine(true);
        TextView l = de9.l(linearLayout, textView2, tzg.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = l;
        m6h.b(l, 0.025f, 1.2f);
        l.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new hr2(0, context.getDrawable(2131232379)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new tl3(an.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) qo6.M0(2131748564, null));
        l.setText(spannableStringBuilder2);
        l.setContentDescription(qo6.M0(2131748564, null));
        l.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        l.setTextSize(1, 14.0f);
        l.setTypeface(an.o());
        l.setSingleLine(true);
        TextView l2 = de9.l(linearLayout, l, tzg.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = l2;
        m6h.b(l2, 0.025f, 1.2f);
        l2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new hr2(0, context.getDrawable(2131232125)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new tl3(an.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) qo6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new tl3(an.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        l2.setText(spannableStringBuilder3);
        l2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(an.o());
        l2.setSingleLine(true);
        linearLayout.addView(l2, tzg.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        l2.setVisibility(8);
        addView(linearLayout, tzg.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        za1 za1Var = new za1(this, context);
        this.w = za1Var;
        ((hi6) za1Var.c).setAvatarsTextSize(an.M(18.0f));
        addView(za1Var, tzg.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new l75(this, d01Var, eVar, (byte) 6));
        if (z) {
            za1Var.setOnClickListener(new bi6(this, (byte) 3));
        }
        l.setOnClickListener(new View.OnClickListener(this) {
            public final ji6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ji6 ji6Var = this.b;
                        try {
                            if (ji6Var.b != null) {
                                Context context2 = ji6Var.getContext();
                                String str = ji6Var.b;
                                eVar2.showDialog(new fi6(ji6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = qo6.M0(2131751457, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131751456, null);
                        alertDialog$Builder.j(qo6.M0(2131751521, null), new ci6(this.b, (byte) 2));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        eVar2.showDialog(dfVar);
                        return;
                }
            }
        });
        l2.setOnClickListener(new View.OnClickListener(this) {
            public final ji6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ji6 ji6Var = this.b;
                        try {
                            if (ji6Var.b != null) {
                                Context context2 = ji6Var.getContext();
                                String str = ji6Var.b;
                                eVar2.showDialog(new fi6(ji6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = qo6.M0(2131751457, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = qo6.M0(2131751456, null);
                        alertDialog$Builder.j(qo6.M0(2131751521, null), new ci6(this.b, (byte) 2));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                        eVar2.showDialog(dfVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new wh(this, d01Var, eVar, context, (byte) 11));
        frameLayout.setOnClickListener(new h6(this, (byte) 8));
        h();
    }

    public static void a(FrameLayout frameLayout, FrameLayout frameLayout2, float[] fArr) {
        float f = 0.0f;
        float f2 = 0.0f;
        FrameLayout frameLayout3 = frameLayout;
        while (frameLayout3 != frameLayout2) {
            float y = frameLayout3.getY() + f;
            f2 += frameLayout3.getX();
            if (frameLayout3 instanceof ScrollView) {
                y -= frameLayout3.getScrollY();
            }
            f = y;
            if (!(frameLayout3.getParent() instanceof View)) {
                break;
            }
            ?? r3 = (View) frameLayout3.getParent();
            boolean z = r3 instanceof ViewGroup;
            frameLayout3 = r3;
            if (!z) {
                return;
            }
        }
        fArr[0] = f2 - frameLayout2.getPaddingLeft();
        fArr[1] = f - frameLayout2.getPaddingTop();
    }

    public final void b(boolean z) {
        if (this.J != z) {
            this.J = z;
            ImageView imageView = this.d;
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231253));
        }
    }

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            e(0, null, false);
        } else if (!TextUtils.equals(this.P, tL_chatInviteExported.link)) {
            e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.H) {
                ?? tLMethod = new TLMethod();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tLMethod.link = str;
                }
                tLMethod.peer = kq7.w1(mfe.w0).n1(-j);
                tLMethod.offset_user = new TLRPC.TL_inputUserEmpty();
                tLMethod.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.H = true;
                ConnectionsManager.getInstance(mfe.w0).sendRequest(tLMethod, new l34(this, tL_chatInviteExported, (byte) 16));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = qo6.M0(2131745584, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131745587, null);
        alertDialog$Builder.j(qo6.M0(2131745585, null), new ci6(this, (byte) 1));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        za1 za1Var = this.w;
        if (i == 0) {
            za1Var.setVisibility(8);
            setPadding(an.M(19.0f), an.M(18.0f), an.M(19.0f), an.M(18.0f));
        } else {
            za1Var.setVisibility(0);
            setPadding(an.M(19.0f), an.M(18.0f), an.M(19.0f), an.M(10.0f));
            ((TextView) za1Var.b).setText(qo6.G(i, "PeopleJoined", new Object[0]));
            za1Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kq7.w1(mfe.w0).p4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((hi6) za1Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((hi6) za1Var.c).b(i3, mfe.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((hi6) za1Var.c).setCount(0);
        }
        ((hi6) za1Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        q51 Q = x51.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void g() {
        boolean z;
        int i;
        String str = this.b;
        if (str != null && str.endsWith("?direct")) {
            z = true;
        } else {
            z = false;
        }
        Context context = getContext();
        String M0 = qo6.M0(2131748812, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            if (this.L) {
                if (z) {
                    i = 2131746071;
                } else {
                    i = 2131746072;
                }
            } else {
                i = 2131746069;
            }
            str3 = qo6.M0(i, null);
        }
        gi6 gi6Var = new gi6(this, context, M0, str2, str3);
        this.I = gi6Var;
        gi6Var.z0();
        this.I.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.O;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        za1 za1Var = this.w;
        if (z) {
            qsd.a0(textView4);
            qsd.a0(textView3);
            qsd.a0(textView2);
            qsd.a0(frameLayout);
            qsd.a0(textView);
            qsd.a0(imageView);
            qsd.a0((TextView) za1Var.b);
            qsd.a0(za1Var);
            gi6 gi6Var = this.I;
            if (gi6Var != null) {
                gi6Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = ord.Bi;
        qsd.X(textView4, i, null);
        qsd.X(textView3, i, null);
        qsd.X(textView2, i, null);
        int M = an.M(21.0f);
        int i2 = ord.xi;
        int v0 = ord.v0(null, i2, false);
        int i3 = ord.zi;
        int v02 = ord.v0(null, i3, false);
        qsd.R(textView4, ord.h0(M, M, M, M, v0, v02, v02), qsd.M(i2), qsd.M(i3), null);
        int M2 = an.M(21.0f);
        int v03 = ord.v0(null, i2, false);
        int v04 = ord.v0(null, i3, false);
        qsd.R(textView3, ord.h0(M2, M2, M2, M2, v03, v04, v04), qsd.M(i2), qsd.M(i3), null);
        int M3 = an.M(21.0f);
        int i4 = ord.ea;
        int v05 = ord.v0(null, i4, false);
        int i5 = ord.X5;
        int p = gr2.p(ord.v0(null, i5, false), 120);
        qsd.R(textView2, ord.h0(M3, M3, M3, M3, v05, p, p), qsd.M(i4), qsd.g(i5, 120), null);
        int M4 = an.M(21.0f);
        int i6 = ord.Y6;
        int v06 = ord.v0(null, i6, false);
        int i7 = ord.c6;
        int p2 = gr2.p(ord.v0(null, i7, false), 76);
        qsd.R(frameLayout, ord.h0(M4, M4, M4, M4, v06, p2, p2), qsd.M(i6), qsd.g(i7, 76), null);
        qsd.X(textView, ord.A6, null);
        qsd.s(imageView, ord.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = ord.h6;
        qsd.X((TextView) za1Var.b, i8, null);
        int M5 = an.M(6.0f);
        int p3 = gr2.p(ord.v0(null, i8, false), 76);
        e4a h0 = ord.h0(M5, M5, M5, M5, 0, p3, p3);
        msd g = qsd.g(i8, 76);
        za1Var.setBackground(h0);
        qsd.j(za1Var, h0, null, g, null);
        gi6 gi6Var2 = this.I;
        if (gi6Var2 != null) {
            gi6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(ii6 ii6Var) {
        this.r = ii6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(qo6.M0(2131748418, null));
        } else if (str.startsWith("https://")) {
            textView.setText(str.substring(8));
        } else {
            textView.setText(str);
        }
    }

    public void setPermanent(boolean z) {
        this.y = z;
    }

    public void setQrText(String str) {
        this.N = str;
    }

    public void setRevoke(boolean z) {
        TextView textView = this.h;
        TextView textView2 = this.e;
        TextView textView3 = this.f;
        ImageView imageView = this.d;
        if (z) {
            imageView.setVisibility(8);
            textView3.setVisibility(8);
            textView2.setVisibility(8);
            textView.setVisibility(0);
            return;
        }
        imageView.setVisibility(0);
        textView3.setVisibility(0);
        textView2.setVisibility(0);
        textView.setVisibility(8);
    }
}
