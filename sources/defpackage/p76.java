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
public class p76 extends LinearLayout {
    public boolean E;
    public m76 F;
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
    public o76 r;
    public m8 s;
    public final c81 w;
    public int x;
    public boolean y;

    public p76(Context context, final e eVar, nx0 nx0Var, boolean z, boolean z2) {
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
        textView.setPadding(hl.M(18.0f), hl.M(13.0f), hl.M(40.0f), hl.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(xd6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, rwe.e(40, 48, 21));
        addView(frameLayout, rwe.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        c3f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new gn2(0, context.getDrawable(2131232112)), 0, 1, 0);
        spannableStringBuilder.setSpan(new yf3(hl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) xd6.M0(2131748672, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(xd6.M0(2131748672, null));
        textView2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setSingleLine(true);
        TextView m = tn8.m(linearLayout, textView2, rwe.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        c3f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new gn2(0, context.getDrawable(2131232372)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new yf3(hl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) xd6.M0(2131748671, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(xd6.M0(2131748671, null));
        m.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(hl.o());
        m.setSingleLine(true);
        TextView m2 = tn8.m(linearLayout, m, rwe.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        c3f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new gn2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new yf3(hl.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) xd6.M0(2131751491, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new yf3(hl.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(hl.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, rwe.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, rwe.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        c81 c81Var = new c81(this, context);
        this.w = c81Var;
        ((n76) c81Var.c).setAvatarsTextSize(hl.M(18.0f));
        addView(c81Var, rwe.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new dy4(this, nx0Var, eVar, (byte) 6));
        if (z) {
            c81Var.setOnClickListener(new j76(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final p76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        p76 p76Var = this.b;
                        try {
                            if (p76Var.b != null) {
                                Context context2 = p76Var.getContext();
                                String str = p76Var.b;
                                eVar2.showDialog(new l76(p76Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = xd6.M0(2131751491, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131751490, null);
                        alertDialog$Builder.j(xd6.M0(2131751555, null), new i76(this.b, (byte) 0));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        eVar2.showDialog(idVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final p76 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        p76 p76Var = this.b;
                        try {
                            if (p76Var.b != null) {
                                Context context2 = p76Var.getContext();
                                String str = p76Var.b;
                                eVar2.showDialog(new l76(p76Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = xd6.M0(2131751491, null);
                        id idVar = alertDialog$Builder.a;
                        idVar.S = M0;
                        idVar.U = xd6.M0(2131751490, null);
                        alertDialog$Builder.j(xd6.M0(2131751555, null), new i76(this.b, (byte) 0));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                        eVar2.showDialog(idVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new cg(this, context, nx0Var, eVar, (byte) 11));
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
                tL_messages_getChatInviteImporters.peer = ef7.s1(wec.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(wec.t0).sendRequest(tL_messages_getChatInviteImporters, new yw3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        c81 c81Var = this.w;
        if (i == 0) {
            c81Var.setVisibility(8);
            setPadding(hl.M(19.0f), hl.M(18.0f), hl.M(19.0f), hl.M(18.0f));
        } else {
            c81Var.setVisibility(0);
            setPadding(hl.M(19.0f), hl.M(18.0f), hl.M(19.0f), hl.M(10.0f));
            ((TextView) c81Var.b).setText(xd6.G(i, "PeopleJoined", new Object[0]));
            c81Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ef7.s1(wec.t0).i4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((n76) c81Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((n76) c81Var.c).b(i3, wec.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((n76) c81Var.c).setCount(0);
        }
        ((n76) c81Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        w21 Q = e31.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        c81 c81Var = this.w;
        if (z) {
            vsb.a0(textView4);
            vsb.a0(textView3);
            vsb.a0(textView2);
            vsb.a0(frameLayout);
            vsb.a0(textView);
            vsb.a0(imageView);
            vsb.a0((TextView) c81Var.b);
            vsb.a0(c81Var);
            m76 m76Var = this.F;
            if (m76Var != null) {
                m76Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = xrb.Ji;
        vsb.X(textView4, i, null);
        vsb.X(textView3, i, null);
        vsb.X(textView2, i, null);
        int M = hl.M(21.0f);
        int i2 = xrb.Fi;
        int w0 = xrb.w0(null, i2, false);
        int i3 = xrb.Hi;
        int w02 = xrb.w0(null, i3, false);
        vsb.R(textView4, xrb.i0(M, M, M, M, w0, w02, w02), vsb.M(i2), vsb.M(i3), null);
        int M2 = hl.M(21.0f);
        int w03 = xrb.w0(null, i2, false);
        int w04 = xrb.w0(null, i3, false);
        vsb.R(textView3, xrb.i0(M2, M2, M2, M2, w03, w04, w04), vsb.M(i2), vsb.M(i3), null);
        int M3 = hl.M(21.0f);
        int i4 = xrb.ka;
        int w05 = xrb.w0(null, i4, false);
        int i5 = xrb.d6;
        int o = fn2.o(xrb.w0(null, i5, false), 120);
        vsb.R(textView2, xrb.i0(M3, M3, M3, M3, w05, o, o), vsb.M(i4), vsb.g(i5, 120), null);
        int M4 = hl.M(21.0f);
        int i6 = xrb.e7;
        int w06 = xrb.w0(null, i6, false);
        int i7 = xrb.i6;
        int o2 = fn2.o(xrb.w0(null, i7, false), 76);
        vsb.R(frameLayout, xrb.i0(M4, M4, M4, M4, w06, o2, o2), vsb.M(i6), vsb.g(i7, 76), null);
        vsb.X(textView, xrb.G6, null);
        vsb.s(imageView, xrb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = xrb.n6;
        vsb.X((TextView) c81Var.b, i8, null);
        int M5 = hl.M(6.0f);
        int o3 = fn2.o(xrb.w0(null, i8, false), 76);
        hf0 i0 = xrb.i0(M5, M5, M5, M5, 0, o3, o3);
        rsb g = vsb.g(i8, 76);
        c81Var.setBackground(i0);
        vsb.j(c81Var, i0, null, g, null);
        m76 m76Var2 = this.F;
        if (m76Var2 != null) {
            m76Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(o76 o76Var) {
        this.r = o76Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(xd6.M0(2131748525, null));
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
