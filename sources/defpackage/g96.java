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
public class g96 extends LinearLayout {
    public boolean E;
    public d96 F;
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
    public f96 r;
    public m8 s;
    public final a91 w;
    public int x;
    public boolean y;

    public g96(Context context, final e eVar, ky0 ky0Var, boolean z, boolean z2) {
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
        textView.setPadding(ol.M(18.0f), ol.M(13.0f), ol.M(40.0f), ol.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(pf6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, tye.e(40, 48, 21));
        addView(frameLayout, tye.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        e5f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new mo2(0, context.getDrawable(2131232112)), 0, 1, 0);
        spannableStringBuilder.setSpan(new kh3(ol.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) pf6.M0(2131748669, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(pf6.M0(2131748669, null));
        textView2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ol.o());
        textView2.setSingleLine(true);
        TextView m = op8.m(linearLayout, textView2, tye.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        e5f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new mo2(0, context.getDrawable(2131232372)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new kh3(ol.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) pf6.M0(2131748668, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(pf6.M0(2131748668, null));
        m.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(ol.o());
        m.setSingleLine(true);
        TextView m2 = op8.m(linearLayout, m, tye.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        e5f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new mo2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new kh3(ol.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) pf6.M0(2131751491, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new kh3(ol.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(ol.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, tye.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, tye.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        a91 a91Var = new a91(this, context);
        this.w = a91Var;
        ((e96) a91Var.c).setAvatarsTextSize(ol.M(18.0f));
        addView(a91Var, tye.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new uz4(this, ky0Var, eVar, (byte) 6));
        if (z) {
            a91Var.setOnClickListener(new a96(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final g96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        g96 g96Var = this.b;
                        try {
                            if (g96Var.b != null) {
                                Context context2 = g96Var.getContext();
                                String str = g96Var.b;
                                eVar2.showDialog(new c96(g96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = pf6.M0(2131751491, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131751490, null);
                        alertDialog$Builder.j(pf6.M0(2131751555, null), new z86(this.b, (byte) 0));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        eVar2.showDialog(pdVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final g96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        g96 g96Var = this.b;
                        try {
                            if (g96Var.b != null) {
                                Context context2 = g96Var.getContext();
                                String str = g96Var.b;
                                eVar2.showDialog(new c96(g96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = pf6.M0(2131751491, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        pdVar.U = pf6.M0(2131751490, null);
                        alertDialog$Builder.j(pf6.M0(2131751555, null), new z86(this.b, (byte) 0));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                        eVar2.showDialog(pdVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new jg(this, context, ky0Var, eVar, (byte) 11));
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
            imageView.setImageDrawable(imageView.getContext().getDrawable(2131231250));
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
                tL_messages_getChatInviteImporters.peer = zg7.s1(ygc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_messages_getChatInviteImporters, new py3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        a91 a91Var = this.w;
        if (i == 0) {
            a91Var.setVisibility(8);
            setPadding(ol.M(19.0f), ol.M(18.0f), ol.M(19.0f), ol.M(18.0f));
        } else {
            a91Var.setVisibility(0);
            setPadding(ol.M(19.0f), ol.M(18.0f), ol.M(19.0f), ol.M(10.0f));
            ((TextView) a91Var.b).setText(pf6.G(i, "PeopleJoined", new Object[0]));
            a91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zg7.s1(ygc.t0).h4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((e96) a91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((e96) a91Var.c).b(i3, ygc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((e96) a91Var.c).setCount(0);
        }
        ((e96) a91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        t31 Q = b41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        a91 a91Var = this.w;
        if (z) {
            vub.a0(textView4);
            vub.a0(textView3);
            vub.a0(textView2);
            vub.a0(frameLayout);
            vub.a0(textView);
            vub.a0(imageView);
            vub.a0((TextView) a91Var.b);
            vub.a0(a91Var);
            d96 d96Var = this.F;
            if (d96Var != null) {
                d96Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = xtb.Ji;
        vub.X(textView4, i, null);
        vub.X(textView3, i, null);
        vub.X(textView2, i, null);
        int M = ol.M(21.0f);
        int i2 = xtb.Fi;
        int w0 = xtb.w0(null, i2, false);
        int i3 = xtb.Hi;
        int w02 = xtb.w0(null, i3, false);
        vub.R(textView4, xtb.i0(M, M, M, M, w0, w02, w02), vub.M(i2), vub.M(i3), null);
        int M2 = ol.M(21.0f);
        int w03 = xtb.w0(null, i2, false);
        int w04 = xtb.w0(null, i3, false);
        vub.R(textView3, xtb.i0(M2, M2, M2, M2, w03, w04, w04), vub.M(i2), vub.M(i3), null);
        int M3 = ol.M(21.0f);
        int i4 = xtb.ka;
        int w05 = xtb.w0(null, i4, false);
        int i5 = xtb.d6;
        int o = lo2.o(xtb.w0(null, i5, false), 120);
        vub.R(textView2, xtb.i0(M3, M3, M3, M3, w05, o, o), vub.M(i4), vub.g(i5, 120), null);
        int M4 = ol.M(21.0f);
        int i6 = xtb.e7;
        int w06 = xtb.w0(null, i6, false);
        int i7 = xtb.i6;
        int o2 = lo2.o(xtb.w0(null, i7, false), 76);
        vub.R(frameLayout, xtb.i0(M4, M4, M4, M4, w06, o2, o2), vub.M(i6), vub.g(i7, 76), null);
        vub.X(textView, xtb.G6, null);
        vub.s(imageView, xtb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = xtb.n6;
        vub.X((TextView) a91Var.b, i8, null);
        int M5 = ol.M(6.0f);
        int o3 = lo2.o(xtb.w0(null, i8, false), 76);
        eg0 i0 = xtb.i0(M5, M5, M5, M5, 0, o3, o3);
        rub g = vub.g(i8, 76);
        a91Var.setBackground(i0);
        vub.j(a91Var, i0, null, g, null);
        d96 d96Var2 = this.F;
        if (d96Var2 != null) {
            d96Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(f96 f96Var) {
        this.r = f96Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(pf6.M0(2131748522, null));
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
