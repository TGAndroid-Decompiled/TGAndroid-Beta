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
public class bb6 extends LinearLayout {
    public boolean E;
    public ya6 F;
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
    public ab6 r;
    public o8 s;
    public final m91 w;
    public int x;
    public boolean y;

    public bb6(Context context, final e eVar, vy0 vy0Var, boolean z, boolean z2) {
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
        textView.setPadding(am.M(18.0f), am.M(13.0f), am.M(52.0f), am.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(jh6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setPadding(am.M(16.0f), 0, 0, 0);
        frameLayout.addView(imageView, b1f.e(56, -1, 21));
        addView(frameLayout, b1f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        n7f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232114)), 0, 1, 0);
        spannableStringBuilder.setSpan(new vh3(am.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) jh6.M0(2131748653, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(jh6.M0(2131748653, null));
        textView2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setSingleLine(true);
        TextView m = zr8.m(linearLayout, textView2, b1f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        n7f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232374)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new vh3(am.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) jh6.M0(2131748652, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(jh6.M0(2131748652, null));
        m.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(am.o());
        m.setSingleLine(true);
        TextView m2 = zr8.m(linearLayout, m, b1f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        n7f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232120)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new vh3(am.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) jh6.M0(2131751493, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new vh3(am.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(am.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, b1f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, b1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        m91 m91Var = new m91(this, context);
        this.w = m91Var;
        ((za6) m91Var.c).setAvatarsTextSize(am.M(18.0f));
        addView(m91Var, b1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new n15(this, vy0Var, eVar, (byte) 6));
        if (z) {
            m91Var.setOnClickListener(new ta6(this, (byte) 3));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final bb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bb6 bb6Var = this.b;
                        try {
                            if (bb6Var.b != null) {
                                Context context2 = bb6Var.getContext();
                                String str = bb6Var.b;
                                eVar2.showDialog(new xa6(bb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = jh6.M0(2131751493, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131751492, null);
                        alertDialog$Builder.j(jh6.M0(2131751557, null), new ua6(this.b, (byte) 2));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        eVar2.showDialog(ceVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final bb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        bb6 bb6Var = this.b;
                        try {
                            if (bb6Var.b != null) {
                                Context context2 = bb6Var.getContext();
                                String str = bb6Var.b;
                                eVar2.showDialog(new xa6(bb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = jh6.M0(2131751493, null);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.S = M0;
                        ceVar.U = jh6.M0(2131751492, null);
                        alertDialog$Builder.j(jh6.M0(2131751557, null), new ua6(this.b, (byte) 2));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                        eVar2.showDialog(ceVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new vg(this, vy0Var, eVar, context, (byte) 11));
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
                tL_messages_getChatInviteImporters.peer = li7.s1(djc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(djc.t0).sendRequest(tL_messages_getChatInviteImporters, new xy3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d() {
        e eVar = this.c;
        if (eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        String M0 = jh6.M0(2131745678, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131745681, null);
        alertDialog$Builder.j(jh6.M0(2131745679, null), new ua6(this, (byte) 1));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
        alertDialog$Builder.o();
    }

    public final void e(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        m91 m91Var = this.w;
        if (i == 0) {
            m91Var.setVisibility(8);
            setPadding(am.M(19.0f), am.M(18.0f), am.M(19.0f), am.M(18.0f));
        } else {
            m91Var.setVisibility(0);
            setPadding(am.M(19.0f), am.M(18.0f), am.M(19.0f), am.M(10.0f));
            ((TextView) m91Var.b).setText(jh6.G(i, "PeopleJoined", new Object[0]));
            m91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                li7.s1(djc.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((za6) m91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((za6) m91Var.c).b(i3, djc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((za6) m91Var.c).setCount(0);
        }
        ((za6) m91Var.c).a(z);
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
        String M0 = jh6.M0(2131748900, null);
        String str2 = this.b;
        String str3 = this.K;
        if (str3 == null) {
            if (this.I) {
                if (z) {
                    i = 2131746165;
                } else {
                    i = 2131746166;
                }
            } else {
                i = 2131746163;
            }
            str3 = jh6.M0(i, null);
        }
        ya6 ya6Var = new ya6(this, context, M0, str2, str3);
        this.F = ya6Var;
        ya6Var.y0();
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
        m91 m91Var = this.w;
        if (z) {
            hxb.a0(textView4);
            hxb.a0(textView3);
            hxb.a0(textView2);
            hxb.a0(frameLayout);
            hxb.a0(textView);
            hxb.a0(imageView);
            hxb.a0((TextView) m91Var.b);
            hxb.a0(m91Var);
            ya6 ya6Var = this.F;
            if (ya6Var != null) {
                ya6Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = jwb.Hi;
        hxb.X(textView4, i, null);
        hxb.X(textView3, i, null);
        hxb.X(textView2, i, null);
        int M = am.M(21.0f);
        int i2 = jwb.Di;
        int x0 = jwb.x0(null, i2, false);
        int i3 = jwb.Fi;
        int x02 = jwb.x0(null, i3, false);
        hxb.R(textView4, jwb.i0(M, M, M, M, x0, x02, x02), hxb.M(i2), hxb.M(i3), null);
        int M2 = am.M(21.0f);
        int x03 = jwb.x0(null, i2, false);
        int x04 = jwb.x0(null, i3, false);
        hxb.R(textView3, jwb.i0(M2, M2, M2, M2, x03, x04, x04), hxb.M(i2), hxb.M(i3), null);
        int M3 = am.M(21.0f);
        int i4 = jwb.ka;
        int x05 = jwb.x0(null, i4, false);
        int i5 = jwb.d6;
        int o = vo2.o(jwb.x0(null, i5, false), 120);
        hxb.R(textView2, jwb.i0(M3, M3, M3, M3, x05, o, o), hxb.M(i4), hxb.g(i5, 120), null);
        int M4 = am.M(21.0f);
        int i6 = jwb.e7;
        int x06 = jwb.x0(null, i6, false);
        int i7 = jwb.i6;
        int o2 = vo2.o(jwb.x0(null, i7, false), 76);
        hxb.R(frameLayout, jwb.i0(M4, M4, M4, M4, x06, o2, o2), hxb.M(i6), hxb.g(i7, 76), null);
        hxb.X(textView, jwb.G6, null);
        hxb.s(imageView, jwb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = jwb.n6;
        hxb.X((TextView) m91Var.b, i8, null);
        int M5 = am.M(6.0f);
        int o3 = vo2.o(jwb.x0(null, i8, false), 76);
        pg0 i0 = jwb.i0(M5, M5, M5, M5, 0, o3, o3);
        dxb g = hxb.g(i8, 76);
        m91Var.setBackground(i0);
        hxb.j(m91Var, i0, null, g, null);
        ya6 ya6Var2 = this.F;
        if (ya6Var2 != null) {
            ya6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(ab6 ab6Var) {
        this.r = ab6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(jh6.M0(2131748506, null));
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
