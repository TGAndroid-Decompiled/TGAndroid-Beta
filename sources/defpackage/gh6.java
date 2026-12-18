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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class gh6 extends LinearLayout {
    public boolean H;
    public dh6 I;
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
    public fh6 r;
    public o8 s;
    public final ga1 w;
    public int x;
    public boolean y;

    public gh6(Context context, final e eVar, jz0 jz0Var, boolean z, boolean z2) {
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
        textView.setPadding(cm.M(18.0f), cm.M(13.0f), cm.M(52.0f), cm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231252));
        imageView.setContentDescription(on6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(cm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, zdf.e(56, -1, 21));
        addView(frameLayout, zdf.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        nkf.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new mq2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder.setSpan(new wk3(cm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) on6.M0(2131748608, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(on6.M0(2131748608, null));
        textView2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setSingleLine(true);
        TextView m = wz8.m(linearLayout, textView2, zdf.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        nkf.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new mq2(0, context.getDrawable(2131232378)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new wk3(cm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) on6.M0(2131748607, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(on6.M0(2131748607, null));
        m.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(cm.o());
        m.setSingleLine(true);
        TextView m2 = wz8.m(linearLayout, m, zdf.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        nkf.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new mq2(0, context.getDrawable(2131232124)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new wk3(cm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) on6.M0(2131751493, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new wk3(cm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(cm.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, zdf.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, zdf.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        ga1 ga1Var = new ga1(this, context);
        this.w = ga1Var;
        ((eh6) ga1Var.c).setAvatarsTextSize(cm.M(18.0f));
        addView(ga1Var, zdf.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new i65(this, jz0Var, eVar, (byte) 6));
        if (z) {
            ga1Var.setOnClickListener(new yg6(this, (byte) 3));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final gh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gh6 gh6Var = this.b;
                        try {
                            if (gh6Var.b != null) {
                                Context context2 = gh6Var.getContext();
                                String str = gh6Var.b;
                                eVar2.showDialog(new ch6(gh6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = on6.M0(2131751493, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131751492, null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new zg6(this.b, (byte) 2));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        eVar2.showDialog(eeVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final gh6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        gh6 gh6Var = this.b;
                        try {
                            if (gh6Var.b != null) {
                                Context context2 = gh6Var.getContext();
                                String str = gh6Var.b;
                                eVar2.showDialog(new ch6(gh6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = on6.M0(2131751493, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131751492, null);
                        alertDialog$Builder.j(on6.M0(2131751557, null), new zg6(this.b, (byte) 2));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        eVar2.showDialog(eeVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new xg(this, jz0Var, eVar, context, (byte) 11));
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
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231252));
        }
    }

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            e(0, null, false);
        } else if (!TextUtils.equals(this.P, tL_chatInviteExported.link)) {
            e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.H) {
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tL_messages_getChatInviteImporters.flags |= 2;
                    tL_messages_getChatInviteImporters.link = str;
                }
                tL_messages_getChatInviteImporters.peer = ep7.s1(ztc.w0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.H = true;
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_messages_getChatInviteImporters, new i24(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = on6.M0(2131745626, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131745629, null);
        alertDialog$Builder.j(on6.M0(2131745627, null), new zg6(this, (byte) 1));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        ga1 ga1Var = this.w;
        if (i == 0) {
            ga1Var.setVisibility(8);
            setPadding(cm.M(19.0f), cm.M(18.0f), cm.M(19.0f), cm.M(18.0f));
        } else {
            ga1Var.setVisibility(0);
            setPadding(cm.M(19.0f), cm.M(18.0f), cm.M(19.0f), cm.M(10.0f));
            ((TextView) ga1Var.b).setText(on6.G(i, "PeopleJoined", new Object[0]));
            ga1Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ep7.s1(ztc.w0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((eh6) ga1Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((eh6) ga1Var.c).b(i3, ztc.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((eh6) ga1Var.c).setCount(0);
        }
        ((eh6) ga1Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        w41 Q = d51.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        String M0 = on6.M0(2131748855, null);
        String str2 = this.b;
        String str3 = this.N;
        if (str3 == null) {
            if (this.L) {
                if (z) {
                    i = 2131746113;
                } else {
                    i = 2131746114;
                }
            } else {
                i = 2131746111;
            }
            str3 = on6.M0(i, null);
        }
        dh6 dh6Var = new dh6(this, context, M0, str2, str3);
        this.I = dh6Var;
        dh6Var.x0();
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
        ga1 ga1Var = this.w;
        if (z) {
            m7c.a0(textView4);
            m7c.a0(textView3);
            m7c.a0(textView2);
            m7c.a0(frameLayout);
            m7c.a0(textView);
            m7c.a0(imageView);
            m7c.a0((TextView) ga1Var.b);
            m7c.a0(ga1Var);
            dh6 dh6Var = this.I;
            if (dh6Var != null) {
                dh6Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = j6c.Bi;
        m7c.X(textView4, i, null);
        m7c.X(textView3, i, null);
        m7c.X(textView2, i, null);
        int M = cm.M(21.0f);
        int i2 = j6c.xi;
        int v0 = j6c.v0(null, i2, false);
        int i3 = j6c.zi;
        int v02 = j6c.v0(null, i3, false);
        m7c.R(textView4, j6c.g0(M, M, M, M, v0, v02, v02), m7c.M(i2), m7c.M(i3), null);
        int M2 = cm.M(21.0f);
        int v03 = j6c.v0(null, i2, false);
        int v04 = j6c.v0(null, i3, false);
        m7c.R(textView3, j6c.g0(M2, M2, M2, M2, v03, v04, v04), m7c.M(i2), m7c.M(i3), null);
        int M3 = cm.M(21.0f);
        int i4 = j6c.ea;
        int v05 = j6c.v0(null, i4, false);
        int i5 = j6c.X5;
        int o = lq2.o(j6c.v0(null, i5, false), 120);
        m7c.R(textView2, j6c.g0(M3, M3, M3, M3, v05, o, o), m7c.M(i4), m7c.g(i5, 120), null);
        int M4 = cm.M(21.0f);
        int i6 = j6c.Y6;
        int v06 = j6c.v0(null, i6, false);
        int i7 = j6c.c6;
        int o2 = lq2.o(j6c.v0(null, i7, false), 76);
        m7c.R(frameLayout, j6c.g0(M4, M4, M4, M4, v06, o2, o2), m7c.M(i6), m7c.g(i7, 76), null);
        m7c.X(textView, j6c.A6, null);
        m7c.s(imageView, j6c.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = j6c.h6;
        m7c.X((TextView) ga1Var.b, i8, null);
        int M5 = cm.M(6.0f);
        int o3 = lq2.o(j6c.v0(null, i8, false), 76);
        w2a g0 = j6c.g0(M5, M5, M5, M5, 0, o3, o3);
        i7c g = m7c.g(i8, 76);
        ga1Var.setBackground(g0);
        m7c.j(ga1Var, g0, null, g, null);
        dh6 dh6Var2 = this.I;
        if (dh6Var2 != null) {
            dh6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(fh6 fh6Var) {
        this.r = fh6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(on6.M0(2131748461, null));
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
