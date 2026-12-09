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
public class cb6 extends LinearLayout {
    public boolean E;
    public za6 F;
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
    public bb6 r;
    public o8 s;
    public final m91 w;
    public int x;
    public boolean y;

    public cb6(Context context, final e eVar, vy0 vy0Var, boolean z, boolean z2) {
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
        textView.setPadding(bm.M(18.0f), bm.M(13.0f), bm.M(40.0f), bm.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(kh6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, k1f.e(40, 48, 21));
        addView(frameLayout, k1f.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        w7f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232114)), 0, 1, 0);
        spannableStringBuilder.setSpan(new wh3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) kh6.M0(2131748661, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(kh6.M0(2131748661, null));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setSingleLine(true);
        TextView m = js8.m(linearLayout, textView2, k1f.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        w7f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232374)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new wh3(bm.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) kh6.M0(2131748660, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(kh6.M0(2131748660, null));
        m.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(bm.o());
        m.setSingleLine(true);
        TextView m2 = js8.m(linearLayout, m, k1f.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        w7f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new wo2(0, context.getDrawable(2131232120)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new wh3(bm.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) kh6.M0(2131751492, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new wh3(bm.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(bm.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, k1f.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, k1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        m91 m91Var = new m91(this, context);
        this.w = m91Var;
        ((ab6) m91Var.c).setAvatarsTextSize(bm.M(18.0f));
        addView(m91Var, k1f.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new n15(this, vy0Var, eVar, (byte) 6));
        if (z) {
            m91Var.setOnClickListener(new wa6(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final cb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        cb6 cb6Var = this.b;
                        try {
                            if (cb6Var.b != null) {
                                Context context2 = cb6Var.getContext();
                                String str = cb6Var.b;
                                eVar2.showDialog(new ya6(cb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = kh6.M0(2131751492, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131751491, null);
                        alertDialog$Builder.j(kh6.M0(2131751556, null), new va6(this.b, (byte) 0));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final cb6 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        cb6 cb6Var = this.b;
                        try {
                            if (cb6Var.b != null) {
                                Context context2 = cb6Var.getContext();
                                String str = cb6Var.b;
                                eVar2.showDialog(new ya6(cb6Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = kh6.M0(2131751492, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = kh6.M0(2131751491, null);
                        alertDialog$Builder.j(kh6.M0(2131751556, null), new va6(this.b, (byte) 0));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                        eVar2.showDialog(deVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new wg(this, context, vy0Var, eVar, (byte) 11));
        frameLayout.setOnClickListener(new h6(this, (byte) 8));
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
                tL_messages_getChatInviteImporters.peer = xi7.s1(njc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(njc.t0).sendRequest(tL_messages_getChatInviteImporters, new zy3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        m91 m91Var = this.w;
        if (i == 0) {
            m91Var.setVisibility(8);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(18.0f));
        } else {
            m91Var.setVisibility(0);
            setPadding(bm.M(19.0f), bm.M(18.0f), bm.M(19.0f), bm.M(10.0f));
            ((TextView) m91Var.b).setText(kh6.G(i, "PeopleJoined", new Object[0]));
            m91Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xi7.s1(njc.t0).j4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((ab6) m91Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((ab6) m91Var.c).b(i3, njc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((ab6) m91Var.c).setCount(0);
        }
        ((ab6) m91Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        e41 Q = m41.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        m91 m91Var = this.w;
        if (z) {
            lxb.a0(textView4);
            lxb.a0(textView3);
            lxb.a0(textView2);
            lxb.a0(frameLayout);
            lxb.a0(textView);
            lxb.a0(imageView);
            lxb.a0((TextView) m91Var.b);
            lxb.a0(m91Var);
            za6 za6Var = this.F;
            if (za6Var != null) {
                za6Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = nwb.Hi;
        lxb.X(textView4, i, null);
        lxb.X(textView3, i, null);
        lxb.X(textView2, i, null);
        int M = bm.M(21.0f);
        int i2 = nwb.Di;
        int x0 = nwb.x0(null, i2, false);
        int i3 = nwb.Fi;
        int x02 = nwb.x0(null, i3, false);
        lxb.R(textView4, nwb.i0(M, M, M, M, x0, x02, x02), lxb.M(i2), lxb.M(i3), null);
        int M2 = bm.M(21.0f);
        int x03 = nwb.x0(null, i2, false);
        int x04 = nwb.x0(null, i3, false);
        lxb.R(textView3, nwb.i0(M2, M2, M2, M2, x03, x04, x04), lxb.M(i2), lxb.M(i3), null);
        int M3 = bm.M(21.0f);
        int i4 = nwb.ka;
        int x05 = nwb.x0(null, i4, false);
        int i5 = nwb.d6;
        int o = vo2.o(nwb.x0(null, i5, false), 120);
        lxb.R(textView2, nwb.i0(M3, M3, M3, M3, x05, o, o), lxb.M(i4), lxb.g(i5, 120), null);
        int M4 = bm.M(21.0f);
        int i6 = nwb.e7;
        int x06 = nwb.x0(null, i6, false);
        int i7 = nwb.i6;
        int o2 = vo2.o(nwb.x0(null, i7, false), 76);
        lxb.R(frameLayout, nwb.i0(M4, M4, M4, M4, x06, o2, o2), lxb.M(i6), lxb.g(i7, 76), null);
        lxb.X(textView, nwb.G6, null);
        lxb.s(imageView, nwb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = nwb.n6;
        lxb.X((TextView) m91Var.b, i8, null);
        int M5 = bm.M(6.0f);
        int o3 = vo2.o(nwb.x0(null, i8, false), 76);
        pg0 i0 = nwb.i0(M5, M5, M5, M5, 0, o3, o3);
        hxb g = lxb.g(i8, 76);
        m91Var.setBackground(i0);
        lxb.j(m91Var, i0, null, g, null);
        za6 za6Var2 = this.F;
        if (za6Var2 != null) {
            za6Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(bb6 bb6Var) {
        this.r = bb6Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(kh6.M0(2131748514, null));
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
