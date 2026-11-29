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
public class g76 extends LinearLayout {
    public boolean E;
    public d76 F;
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
    public f76 r;
    public m8 s;
    public final d91 w;
    public int x;
    public boolean y;

    public g76(Context context, final e eVar, my0 my0Var, boolean z, boolean z2) {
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
        textView.setPadding(hm.L(18.0f), hm.L(13.0f), hm.L(40.0f), hm.L(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231248));
        imageView.setContentDescription(nd6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, dve.e(40, 48, 21));
        addView(frameLayout, dve.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        s1f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new do2(0, context.getDrawable(2131232110)), 0, 1, 0);
        spannableStringBuilder.setSpan(new vg3(hm.L(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) nd6.M0(2131748648, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(nd6.M0(2131748648, null));
        textView2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setSingleLine(true);
        TextView m = um8.m(linearLayout, textView2, dve.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        s1f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new do2(0, context.getDrawable(2131232370)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new vg3(hm.L(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) nd6.M0(2131748647, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(nd6.M0(2131748647, null));
        m.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(hm.o());
        m.setSingleLine(true);
        TextView m2 = um8.m(linearLayout, m, dve.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        s1f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new do2(0, context.getDrawable(2131232116)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new vg3(hm.L(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) nd6.M0(2131751467, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new vg3(hm.L(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(hm.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, dve.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, dve.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        d91 d91Var = new d91(this, context);
        this.w = d91Var;
        ((e76) d91Var.c).setAvatarsTextSize(hm.L(18.0f));
        addView(d91Var, dve.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new ey4(this, my0Var, eVar, (byte) 6));
        if (z) {
            d91Var.setOnClickListener(new a76(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final g76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        g76 g76Var = this.b;
                        try {
                            if (g76Var.b != null) {
                                Context context2 = g76Var.getContext();
                                String str = g76Var.b;
                                eVar2.showDialog(new c76(g76Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = nd6.M0(2131751467, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131751466, null);
                        alertDialog$Builder.j(nd6.M0(2131751531, null), new z66(this.b, (byte) 0));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        eVar2.showDialog(ieVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final g76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        g76 g76Var = this.b;
                        try {
                            if (g76Var.b != null) {
                                Context context2 = g76Var.getContext();
                                String str = g76Var.b;
                                eVar2.showDialog(new c76(g76Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = nd6.M0(2131751467, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131751466, null);
                        alertDialog$Builder.j(nd6.M0(2131751531, null), new z66(this.b, (byte) 0));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        eVar2.showDialog(ieVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new ch(this, context, my0Var, eVar, (byte) 11));
        frameLayout.setOnClickListener(new g6(this, (byte) 8));
        f();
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
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231248));
        }
    }

    public final void c(TLRPC.TL_chatInviteExported tL_chatInviteExported, long j) {
        if (tL_chatInviteExported == null) {
            d(0, null, false);
        } else if (!TextUtils.equals(this.M, tL_chatInviteExported.link)) {
            d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, false);
            if (tL_chatInviteExported.usage > 0 && tL_chatInviteExported.importers == null && !this.E) {
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                String str = tL_chatInviteExported.link;
                if (str != null) {
                    tL_messages_getChatInviteImporters.flags |= 2;
                    tL_messages_getChatInviteImporters.link = str;
                }
                tL_messages_getChatInviteImporters.peer = ye7.t1(aec.t0).k1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_messages_getChatInviteImporters, new sx3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        d91 d91Var = this.w;
        if (i == 0) {
            d91Var.setVisibility(8);
            setPadding(hm.L(19.0f), hm.L(18.0f), hm.L(19.0f), hm.L(18.0f));
        } else {
            d91Var.setVisibility(0);
            setPadding(hm.L(19.0f), hm.L(18.0f), hm.L(19.0f), hm.L(10.0f));
            ((TextView) d91Var.b).setText(nd6.G(i, "PeopleJoined", new Object[0]));
            d91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ye7.t1(aec.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((e76) d91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((e76) d91Var.c).b(i3, aec.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((e76) d91Var.c).setCount(0);
        }
        ((e76) d91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        v31 Q = d41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
        Q.s = false;
        Q.k(true);
    }

    public final void f() {
        boolean z = this.L;
        ImageView imageView = this.d;
        TextView textView = this.a;
        FrameLayout frameLayout = this.n;
        TextView textView2 = this.h;
        TextView textView3 = this.f;
        TextView textView4 = this.e;
        d91 d91Var = this.w;
        if (z) {
            asb.a0(textView4);
            asb.a0(textView3);
            asb.a0(textView2);
            asb.a0(frameLayout);
            asb.a0(textView);
            asb.a0(imageView);
            asb.a0((TextView) d91Var.b);
            asb.a0(d91Var);
            d76 d76Var = this.F;
            if (d76Var != null) {
                d76Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = brb.Ji;
        asb.X(textView4, i, null);
        asb.X(textView3, i, null);
        asb.X(textView2, i, null);
        int L = hm.L(21.0f);
        int i2 = brb.Fi;
        int w0 = brb.w0(null, i2, false);
        int i3 = brb.Hi;
        int w02 = brb.w0(null, i3, false);
        asb.R(textView4, brb.i0(L, L, L, L, w0, w02, w02), asb.M(i2), asb.M(i3), null);
        int L2 = hm.L(21.0f);
        int w03 = brb.w0(null, i2, false);
        int w04 = brb.w0(null, i3, false);
        asb.R(textView3, brb.i0(L2, L2, L2, L2, w03, w04, w04), asb.M(i2), asb.M(i3), null);
        int L3 = hm.L(21.0f);
        int i4 = brb.ka;
        int w05 = brb.w0(null, i4, false);
        int i5 = brb.d6;
        int p = co2.p(brb.w0(null, i5, false), 120);
        asb.R(textView2, brb.i0(L3, L3, L3, L3, w05, p, p), asb.M(i4), asb.g(i5, 120), null);
        int L4 = hm.L(21.0f);
        int i6 = brb.e7;
        int w06 = brb.w0(null, i6, false);
        int i7 = brb.i6;
        int p2 = co2.p(brb.w0(null, i7, false), 76);
        asb.R(frameLayout, brb.i0(L4, L4, L4, L4, w06, p2, p2), asb.M(i6), asb.g(i7, 76), null);
        asb.X(textView, brb.G6, null);
        asb.s(imageView, brb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = brb.n6;
        asb.X((TextView) d91Var.b, i8, null);
        int L5 = hm.L(6.0f);
        int p3 = co2.p(brb.w0(null, i8, false), 76);
        hg0 i0 = brb.i0(L5, L5, L5, L5, 0, p3, p3);
        wrb g = asb.g(i8, 76);
        d91Var.setBackground(i0);
        asb.j(d91Var, i0, null, g, null);
        d76 d76Var2 = this.F;
        if (d76Var2 != null) {
            d76Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(f76 f76Var) {
        this.r = f76Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(nd6.M0(2131748501, null));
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
