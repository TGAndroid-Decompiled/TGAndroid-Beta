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
public class r96 extends LinearLayout {
    public boolean E;
    public o96 F;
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
    public q96 r;
    public n8 s;
    public final b91 w;
    public int x;
    public boolean y;

    public r96(Context context, final e eVar, ly0 ly0Var, boolean z, boolean z2) {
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
        textView.setPadding(pl.M(18.0f), pl.M(13.0f), pl.M(40.0f), pl.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(ag6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, j0f.e(40, 48, 21));
        addView(frameLayout, j0f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        x6f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(2131232112)), 0, 1, 0);
        spannableStringBuilder.setSpan(new kh3(pl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) ag6.M0(2131748669, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(ag6.M0(2131748669, null));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(pl.o());
        textView2.setSingleLine(true);
        TextView m = xq8.m(linearLayout, textView2, j0f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        x6f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(2131232372)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new kh3(pl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) ag6.M0(2131748668, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(ag6.M0(2131748668, null));
        m.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(pl.o());
        m.setSingleLine(true);
        TextView m2 = xq8.m(linearLayout, m, j0f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        x6f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new no2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new kh3(pl.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) ag6.M0(2131751491, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new kh3(pl.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(pl.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, j0f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, j0f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        b91 b91Var = new b91(this, context);
        this.w = b91Var;
        ((p96) b91Var.c).setAvatarsTextSize(pl.M(18.0f));
        addView(b91Var, j0f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new d05(this, ly0Var, eVar, (byte) 6));
        if (z) {
            b91Var.setOnClickListener(new l96(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final r96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        r96 r96Var = this.b;
                        try {
                            if (r96Var.b != null) {
                                Context context2 = r96Var.getContext();
                                String str = r96Var.b;
                                eVar2.showDialog(new n96(r96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ag6.M0(2131751491, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131751490, null);
                        alertDialog$Builder.j(ag6.M0(2131751555, null), new k96(this.b, (byte) 0));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        eVar2.showDialog(qdVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final r96 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        r96 r96Var = this.b;
                        try {
                            if (r96Var.b != null) {
                                Context context2 = r96Var.getContext();
                                String str = r96Var.b;
                                eVar2.showDialog(new n96(r96Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ag6.M0(2131751491, null);
                        qd qdVar = alertDialog$Builder.a;
                        qdVar.S = M0;
                        qdVar.U = ag6.M0(2131751490, null);
                        alertDialog$Builder.j(ag6.M0(2131751555, null), new k96(this.b, (byte) 0));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                        eVar2.showDialog(qdVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new kg(this, context, ly0Var, eVar, (byte) 11));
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
                tL_messages_getChatInviteImporters.peer = kh7.s1(nic.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(nic.t0).sendRequest(tL_messages_getChatInviteImporters, new ry3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        b91 b91Var = this.w;
        if (i == 0) {
            b91Var.setVisibility(8);
            setPadding(pl.M(19.0f), pl.M(18.0f), pl.M(19.0f), pl.M(18.0f));
        } else {
            b91Var.setVisibility(0);
            setPadding(pl.M(19.0f), pl.M(18.0f), pl.M(19.0f), pl.M(10.0f));
            ((TextView) b91Var.b).setText(ag6.G(i, "PeopleJoined", new Object[0]));
            b91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                kh7.s1(nic.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((p96) b91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((p96) b91Var.c).b(i3, nic.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((p96) b91Var.c).setCount(0);
        }
        ((p96) b91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        u31 Q = c41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        b91 b91Var = this.w;
        if (z) {
            jwb.a0(textView4);
            jwb.a0(textView3);
            jwb.a0(textView2);
            jwb.a0(frameLayout);
            jwb.a0(textView);
            jwb.a0(imageView);
            jwb.a0((TextView) b91Var.b);
            jwb.a0(b91Var);
            o96 o96Var = this.F;
            if (o96Var != null) {
                o96Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = lvb.Ji;
        jwb.X(textView4, i, null);
        jwb.X(textView3, i, null);
        jwb.X(textView2, i, null);
        int M = pl.M(21.0f);
        int i2 = lvb.Fi;
        int w0 = lvb.w0(null, i2, false);
        int i3 = lvb.Hi;
        int w02 = lvb.w0(null, i3, false);
        jwb.R(textView4, lvb.i0(M, M, M, M, w0, w02, w02), jwb.M(i2), jwb.M(i3), null);
        int M2 = pl.M(21.0f);
        int w03 = lvb.w0(null, i2, false);
        int w04 = lvb.w0(null, i3, false);
        jwb.R(textView3, lvb.i0(M2, M2, M2, M2, w03, w04, w04), jwb.M(i2), jwb.M(i3), null);
        int M3 = pl.M(21.0f);
        int i4 = lvb.ka;
        int w05 = lvb.w0(null, i4, false);
        int i5 = lvb.d6;
        int o = mo2.o(lvb.w0(null, i5, false), 120);
        jwb.R(textView2, lvb.i0(M3, M3, M3, M3, w05, o, o), jwb.M(i4), jwb.g(i5, 120), null);
        int M4 = pl.M(21.0f);
        int i6 = lvb.e7;
        int w06 = lvb.w0(null, i6, false);
        int i7 = lvb.i6;
        int o2 = mo2.o(lvb.w0(null, i7, false), 76);
        jwb.R(frameLayout, lvb.i0(M4, M4, M4, M4, w06, o2, o2), jwb.M(i6), jwb.g(i7, 76), null);
        jwb.X(textView, lvb.G6, null);
        jwb.s(imageView, lvb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = lvb.n6;
        jwb.X((TextView) b91Var.b, i8, null);
        int M5 = pl.M(6.0f);
        int o3 = mo2.o(lvb.w0(null, i8, false), 76);
        fg0 i0 = lvb.i0(M5, M5, M5, M5, 0, o3, o3);
        fwb g = jwb.g(i8, 76);
        b91Var.setBackground(i0);
        jwb.j(b91Var, i0, null, g, null);
        o96 o96Var2 = this.F;
        if (o96Var2 != null) {
            o96Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(q96 q96Var) {
        this.r = q96Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(ag6.M0(2131748522, null));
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
