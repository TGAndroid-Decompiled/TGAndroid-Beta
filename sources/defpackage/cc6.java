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
public class cc6 extends LinearLayout {
    public boolean E;
    public zb6 F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public final float[] J;
    public String K;
    public boolean L;
    public String M;
    public final TextView a;
    public String b;
    public final e c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final FrameLayout n;
    public bc6 r;
    public o8 s;
    public final p91 w;
    public int x;
    public boolean y;

    public cc6(Context context, final e eVar, vy0 vy0Var, boolean z, boolean z2) {
        super(context);
        this.H = true;
        this.J = new float[2];
        this.c = eVar;
        this.y = z;
        this.I = z2;
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(52.0f), bm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(ki6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(bm.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, l3f.e(56, -1, 21));
        addView(frameLayout, l3f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        v9f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232114)), 0, 1, 0);
        spannableStringBuilder.setSpan(new ii3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) ki6.M0(2131748644, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(ki6.M0(2131748644, null));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setSingleLine(true);
        TextView m = ft8.m(linearLayout, textView2, l3f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        v9f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232374)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new ii3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131748643, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(ki6.M0(2131748643, null));
        m.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(bm.o());
        m.setSingleLine(true);
        TextView m2 = ft8.m(linearLayout, m, l3f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        v9f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new ip2(0, context.getDrawable(2131232120)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new ii3(bm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) ki6.M0(2131751493, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new ii3(bm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(bm.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, l3f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, l3f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        p91 p91Var = new p91(this, context);
        this.w = p91Var;
        ((ac6) p91Var.c).setAvatarsTextSize(bm.M(18.0f));
        addView(p91Var, l3f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new wx4(this, vy0Var, eVar, (byte) 7));
        if (z) {
            p91Var.setOnClickListener(new ub6(this, (byte) 3));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final cc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        cc6 cc6Var = this.b;
                        try {
                            if (cc6Var.b != null) {
                                Context context2 = cc6Var.getContext();
                                String str = cc6Var.b;
                                eVar2.showDialog(new yb6(cc6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ki6.M0(2131751493, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ki6.M0(2131751492, null);
                        alertDialog$Builder.j(ki6.M0(2131751557, null), new vb6(this.b, (byte) 2));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final cc6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        cc6 cc6Var = this.b;
                        try {
                            if (cc6Var.b != null) {
                                Context context2 = cc6Var.getContext();
                                String str = cc6Var.b;
                                eVar2.showDialog(new yb6(cc6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ki6.M0(2131751493, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = ki6.M0(2131751492, null);
                        alertDialog$Builder.j(ki6.M0(2131751557, null), new vb6(this.b, (byte) 2));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new wg(this, vy0Var, eVar, context, (byte) 11));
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
        if (this.G != z) {
            this.G = z;
            ImageView imageView = this.d;
            imageView.setVisibility(0);
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231250));
        }
    }

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            e(0, null, false);
        } else if (!TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.E) {
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tL_messages_getChatInviteImporters.flags |= 2;
                    tL_messages_getChatInviteImporters.link = str;
                }
                tL_messages_getChatInviteImporters.peer = oj7.s1(ilc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(ilc.t0).sendRequest(tL_messages_getChatInviteImporters, new oz3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = ki6.M0(2131745662, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131745665, null);
        alertDialog$Builder.j(ki6.M0(2131745663, null), new vb6(this, (byte) 1));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        p91 p91Var = this.w;
        if (i == 0) {
            p91Var.setVisibility(8);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(18.0f));
        } else {
            p91Var.setVisibility(0);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(10.0f));
            ((TextView) p91Var.b).setText(ki6.G(i, "PeopleJoined", new Object[0]));
            p91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                oj7.s1(ilc.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((ac6) p91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((ac6) p91Var.c).b(i3, ilc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((ac6) p91Var.c).setCount(0);
        }
        ((ac6) p91Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        e41 Q = m41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        String M0 = ki6.M0(2131748891, null);
        String str2 = this.b;
        String str3 = this.K;
        if (str3 == null) {
            if (this.I) {
                if (z) {
                    i = 2131746149;
                } else {
                    i = 2131746150;
                }
            } else {
                i = 2131746147;
            }
            str3 = ki6.M0(i, null);
        }
        zb6 zb6Var = new zb6(this, context, M0, str2, str3);
        this.F = zb6Var;
        zb6Var.y0();
        this.F.show();
        o8 o8Var = this.s;
        if (o8Var != null) {
            o8Var.d(true);
        }
    }

    public final void h() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        p91 p91Var = this.w;
        if (z) {
            izb.a0(textView4);
            izb.a0(textView3);
            izb.a0(textView2);
            izb.a0(frameLayout);
            izb.a0(textView);
            izb.a0(imageView);
            izb.a0((TextView) p91Var.b);
            izb.a0(p91Var);
            zb6 zb6Var = this.F;
            if (zb6Var != null) {
                zb6Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = gyb.Bi;
        izb.X(textView4, i, null);
        izb.X(textView3, i, null);
        izb.X(textView2, i, null);
        int M = bm.M(21.0f);
        int i2 = gyb.xi;
        int v0 = gyb.v0(null, i2, false);
        int i3 = gyb.zi;
        int v02 = gyb.v0(null, i3, false);
        izb.R(textView4, gyb.g0(M, M, M, M, v0, v02, v02), izb.M(i2), izb.M(i3), null);
        int M2 = bm.M(21.0f);
        int v03 = gyb.v0(null, i2, false);
        int v04 = gyb.v0(null, i3, false);
        izb.R(textView3, gyb.g0(M2, M2, M2, M2, v03, v04, v04), izb.M(i2), izb.M(i3), null);
        int M3 = bm.M(21.0f);
        int i4 = gyb.ea;
        int v05 = gyb.v0(null, i4, false);
        int i5 = gyb.X5;
        int o = hp2.o(gyb.v0(null, i5, false), 120);
        izb.R(textView2, gyb.g0(M3, M3, M3, M3, v05, o, o), izb.M(i4), izb.g(i5, 120), null);
        int M4 = bm.M(21.0f);
        int i6 = gyb.Y6;
        int v06 = gyb.v0(null, i6, false);
        int i7 = gyb.c6;
        int o2 = hp2.o(gyb.v0(null, i7, false), 76);
        izb.R(frameLayout, gyb.g0(M4, M4, M4, M4, v06, o2, o2), izb.M(i6), izb.g(i7, 76), null);
        izb.X(textView, gyb.A6, null);
        izb.s(imageView, gyb.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = gyb.h6;
        izb.X((TextView) p91Var.b, i8, null);
        int M5 = bm.M(6.0f);
        int o3 = hp2.o(gyb.v0(null, i8, false), 76);
        zv9 g0 = gyb.g0(M5, M5, M5, M5, 0, o3, o3);
        ezb g = izb.g(i8, 76);
        p91Var.setBackground(g0);
        izb.j(p91Var, g0, null, g, null);
        zb6 zb6Var2 = this.F;
        if (zb6Var2 != null) {
            zb6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(bc6 bc6Var) {
        this.r = bc6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(ki6.M0(2131748497, null));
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
        this.K = str;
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
