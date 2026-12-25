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
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class ni6 extends LinearLayout {
    public boolean H;
    public ki6 I;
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
    public mi6 r;
    public o8 s;
    public final db1 w;
    public int x;
    public boolean y;

    public ni6(Context context, final e eVar, h01 h01Var, boolean z, boolean z2) {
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
        textView.setPadding(cn.M(18.0f), cn.M(13.0f), cn.M(52.0f), cn.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setContentDescription(uo6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(cn.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, eff.e(56, -1, 21));
        addView(frameLayout, eff.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        slf.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new nr2(0, context.getDrawable(2131232119)), 0, 1, 0);
        spannableStringBuilder.setSpan(new yl3(cn.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131748565, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(uo6.M0(2131748565, null));
        textView2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setSingleLine(true);
        TextView l = hd9.l(linearLayout, textView2, eff.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = l;
        slf.b(l, 0.025f, 1.2f);
        l.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new nr2(0, context.getDrawable(2131232379)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new yl3(cn.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) uo6.M0(2131748564, null));
        l.setText(spannableStringBuilder2);
        l.setContentDescription(uo6.M0(2131748564, null));
        l.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        l.setTextSize(1, 14.0f);
        l.setTypeface(cn.o());
        l.setSingleLine(true);
        TextView l2 = hd9.l(linearLayout, l, eff.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = l2;
        slf.b(l2, 0.025f, 1.2f);
        l2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new nr2(0, context.getDrawable(2131232125)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new yl3(cn.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) uo6.M0(2131751457, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new yl3(cn.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        l2.setText(spannableStringBuilder3);
        l2.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(cn.o());
        l2.setSingleLine(true);
        linearLayout.addView(l2, eff.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        l2.setVisibility(8);
        addView(linearLayout, eff.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        db1 db1Var = new db1(this, context);
        this.w = db1Var;
        ((li6) db1Var.c).setAvatarsTextSize(cn.M(18.0f));
        addView(db1Var, eff.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new o75(this, h01Var, eVar, (byte) 6));
        if (z) {
            db1Var.setOnClickListener(new fi6(this, (byte) 3));
        }
        l.setOnClickListener(new View.OnClickListener(this) {
            public final ni6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ni6 ni6Var = this.b;
                        try {
                            if (ni6Var.b != null) {
                                Context context2 = ni6Var.getContext();
                                String str = ni6Var.b;
                                eVar2.showDialog(new ji6(ni6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = uo6.M0(2131751457, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131751456, null);
                        alertDialog$Builder.j(uo6.M0(2131751521, null), new gi6(this.b, (byte) 2));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        eVar2.showDialog(efVar);
                        return;
                }
            }
        });
        l2.setOnClickListener(new View.OnClickListener(this) {
            public final ni6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        ni6 ni6Var = this.b;
                        try {
                            if (ni6Var.b != null) {
                                Context context2 = ni6Var.getContext();
                                String str = ni6Var.b;
                                eVar2.showDialog(new ji6(ni6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = uo6.M0(2131751457, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131751456, null);
                        alertDialog$Builder.j(uo6.M0(2131751521, null), new gi6(this.b, (byte) 2));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        eVar2.showDialog(efVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new xh(this, h01Var, eVar, context, (byte) 11));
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
                TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tLMethod_messages_getChatInviteImporters.link = str;
                }
                tLMethod_messages_getChatInviteImporters.peer = cq7.w1(yuc.w0).n1(-j);
                tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tLMethod_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.H = true;
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_messages_getChatInviteImporters, new o34(this, tL_chatInviteExported, (byte) 16));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = uo6.M0(2131745584, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131745587, null);
        alertDialog$Builder.j(uo6.M0(2131745585, null), new gi6(this, (byte) 1));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            f8c.X(textView, d7c.k7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        db1 db1Var = this.w;
        if (i == 0) {
            db1Var.setVisibility(8);
            setPadding(cn.M(19.0f), cn.M(18.0f), cn.M(19.0f), cn.M(18.0f));
        } else {
            db1Var.setVisibility(0);
            setPadding(cn.M(19.0f), cn.M(18.0f), cn.M(19.0f), cn.M(10.0f));
            ((TextView) db1Var.b).setText(uo6.G(i, "PeopleJoined", new Object[0]));
            db1Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                cq7.w1(yuc.w0).o4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((li6) db1Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((li6) db1Var.c).b(i3, yuc.w0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((li6) db1Var.c).setCount(0);
        }
        ((li6) db1Var.c).a(z);
    }

    public void f(SpannableStringBuilder spannableStringBuilder) {
        u51 Q = b61.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        String M0 = uo6.M0(2131748812, null);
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
            str3 = uo6.M0(i, null);
        }
        ki6 ki6Var = new ki6(this, context, M0, str2, str3);
        this.I = ki6Var;
        ki6Var.z0();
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
        db1 db1Var = this.w;
        if (z) {
            f8c.a0(textView4);
            f8c.a0(textView3);
            f8c.a0(textView2);
            f8c.a0(frameLayout);
            f8c.a0(textView);
            f8c.a0(imageView);
            f8c.a0((TextView) db1Var.b);
            f8c.a0(db1Var);
            ki6 ki6Var = this.I;
            if (ki6Var != null) {
                ki6Var.updateColors();
                return;
            }
            return;
        }
        this.O = true;
        int i = d7c.Bi;
        f8c.X(textView4, i, null);
        f8c.X(textView3, i, null);
        f8c.X(textView2, i, null);
        int M = cn.M(21.0f);
        int i2 = d7c.xi;
        int v0 = d7c.v0(null, i2, false);
        int i3 = d7c.zi;
        int v02 = d7c.v0(null, i3, false);
        f8c.R(textView4, d7c.h0(M, M, M, M, v0, v02, v02), f8c.M(i2), f8c.M(i3), null);
        int M2 = cn.M(21.0f);
        int v03 = d7c.v0(null, i2, false);
        int v04 = d7c.v0(null, i3, false);
        f8c.R(textView3, d7c.h0(M2, M2, M2, M2, v03, v04, v04), f8c.M(i2), f8c.M(i3), null);
        int M3 = cn.M(21.0f);
        int i4 = d7c.ea;
        int v05 = d7c.v0(null, i4, false);
        int i5 = d7c.X5;
        int p = mr2.p(d7c.v0(null, i5, false), 120);
        f8c.R(textView2, d7c.h0(M3, M3, M3, M3, v05, p, p), f8c.M(i4), f8c.g(i5, 120), null);
        int M4 = cn.M(21.0f);
        int i6 = d7c.Y6;
        int v06 = d7c.v0(null, i6, false);
        int i7 = d7c.c6;
        int p2 = mr2.p(d7c.v0(null, i7, false), 76);
        f8c.R(frameLayout, d7c.h0(M4, M4, M4, M4, v06, p2, p2), f8c.M(i6), f8c.g(i7, 76), null);
        f8c.X(textView, d7c.A6, null);
        f8c.s(imageView, d7c.l5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = d7c.h6;
        f8c.X((TextView) db1Var.b, i8, null);
        int M5 = cn.M(6.0f);
        int p3 = mr2.p(d7c.v0(null, i8, false), 76);
        k3a h0 = d7c.h0(M5, M5, M5, M5, 0, p3, p3);
        b8c g = f8c.g(i8, 76);
        db1Var.setBackground(h0);
        f8c.j(db1Var, h0, null, g, null);
        ki6 ki6Var2 = this.I;
        if (ki6Var2 != null) {
            ki6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.K = z;
    }

    public void setDelegate(mi6 mi6Var) {
        this.r = mi6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(uo6.M0(2131748418, null));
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
