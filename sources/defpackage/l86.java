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
public class l86 extends LinearLayout {
    public boolean E;
    public i86 F;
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
    public k86 r;
    public m8 s;
    public final o81 w;
    public int x;
    public boolean y;

    public l86(Context context, final e eVar, yx0 yx0Var, boolean z, boolean z2) {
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
        textView.setPadding(gl.M(18.0f), gl.M(13.0f), gl.M(40.0f), gl.M(13.0f));
        textView.setTextSize(1, 16.0f);
        textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        textView.setSingleLine(true);
        frameLayout.addView(textView);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231250));
        imageView.setContentDescription(ue6.M0(2131754834, null));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        frameLayout.addView(imageView, vxe.e(40, 48, 21));
        addView(frameLayout, vxe.t(-1, -2, 0, 4, 0, 4, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        g4f.b(textView2, 0.025f, 1.2f);
        textView2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "..").setSpan(new zn2(0, context.getDrawable(2131232112)), 0, 1, 0);
        spannableStringBuilder.setSpan(new rg3(gl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder.append((CharSequence) ue6.M0(2131748672, null));
        textView2.setText(spannableStringBuilder);
        textView2.setContentDescription(ue6.M0(2131748672, null));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setSingleLine(true);
        TextView m = zo8.m(linearLayout, textView2, vxe.q(0, 42, 1.0f, 0, 4, 0, 4, 0), context);
        this.f = m;
        g4f.b(m, 0.025f, 1.2f);
        m.setGravity(17);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        spannableStringBuilder2.append((CharSequence) "..").setSpan(new zn2(0, context.getDrawable(2131232372)), 0, 1, 0);
        spannableStringBuilder2.setSpan(new rg3(gl.M(6.0f)), 1, 2, 0);
        spannableStringBuilder2.append((CharSequence) ue6.M0(2131748671, null));
        m.setText(spannableStringBuilder2);
        m.setContentDescription(ue6.M0(2131748671, null));
        m.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        m.setTextSize(1, 14.0f);
        m.setTypeface(gl.o());
        m.setSingleLine(true);
        TextView m2 = zo8.m(linearLayout, m, vxe.m(1.0f, 0, 42, 4, 4, 0), context);
        this.h = m2;
        g4f.b(m2, 0.025f, 1.2f);
        m2.setGravity(17);
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        spannableStringBuilder3.append((CharSequence) "..").setSpan(new zn2(0, context.getDrawable(2131232118)), 0, 1, 0);
        spannableStringBuilder3.setSpan(new rg3(gl.M(8.0f)), 1, 2, 0);
        spannableStringBuilder3.append((CharSequence) ue6.M0(2131751491, null));
        spannableStringBuilder3.append((CharSequence) ".").setSpan(new rg3(gl.M(5.0f)), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 0);
        m2.setText(spannableStringBuilder3);
        m2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(gl.o());
        m2.setSingleLine(true);
        linearLayout.addView(m2, vxe.m(1.0f, 0, 42, 4, 4, 0));
        linearLayout.setClickable(true);
        m2.setVisibility(8);
        addView(linearLayout, vxe.k(0.0f, 12.0f, 0.0f, 0.0f, -1, -2));
        o81 o81Var = new o81(this, context);
        this.w = o81Var;
        ((j86) o81Var.c).setAvatarsTextSize(gl.M(18.0f));
        addView(o81Var, vxe.k(0.0f, 12.0f, 0.0f, 0.0f, -1, 44));
        textView2.setOnClickListener(new zy4(this, yx0Var, eVar, (byte) 6));
        if (z) {
            o81Var.setOnClickListener(new f86(this, (byte) 0));
        }
        m.setOnClickListener(new View.OnClickListener(this) {
            public final l86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        l86 l86Var = this.b;
                        try {
                            if (l86Var.b != null) {
                                Context context2 = l86Var.getContext();
                                String str = l86Var.b;
                                eVar2.showDialog(new h86(l86Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ue6.M0(2131751491, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131751490, null);
                        alertDialog$Builder.j(ue6.M0(2131751555, null), new e86(this.b, (byte) 0));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        eVar2.showDialog(hdVar);
                        return;
                }
            }
        });
        m2.setOnClickListener(new View.OnClickListener(this) {
            public final l86 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                e eVar2 = eVar;
                switch (b) {
                    case 0:
                        l86 l86Var = this.b;
                        try {
                            if (l86Var.b != null) {
                                Context context2 = l86Var.getContext();
                                String str = l86Var.b;
                                eVar2.showDialog(new h86(l86Var, context2, str, str, eVar2.getResourceProvider()));
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    default:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar2.getParentActivity());
                        String M0 = ue6.M0(2131751491, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131751490, null);
                        alertDialog$Builder.j(ue6.M0(2131751555, null), new e86(this.b, (byte) 0));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                        eVar2.showDialog(hdVar);
                        return;
                }
            }
        });
        imageView.setOnClickListener(new bg(this, context, yx0Var, eVar, (byte) 11));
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
                tL_messages_getChatInviteImporters.peer = fg7.s1(dgc.t0).j1(-j);
                tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                tL_messages_getChatInviteImporters.limit = Math.min(tL_chatInviteExported.usage, 3);
                this.E = true;
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_messages_getChatInviteImporters, new vx3(this, tL_chatInviteExported, (byte) 15));
            }
        }
    }

    public final void d(int i, ArrayList arrayList, boolean z) {
        this.x = i;
        o81 o81Var = this.w;
        if (i == 0) {
            o81Var.setVisibility(8);
            setPadding(gl.M(19.0f), gl.M(18.0f), gl.M(19.0f), gl.M(18.0f));
        } else {
            o81Var.setVisibility(0);
            setPadding(gl.M(19.0f), gl.M(18.0f), gl.M(19.0f), gl.M(10.0f));
            ((TextView) o81Var.b).setText(ue6.G(i, "PeopleJoined", new Object[0]));
            o81Var.requestLayout();
        }
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fg7.s1(dgc.t0).i4((TLRPC.User) arrayList.get(i2), false, false);
            }
            int min = Math.min(3, Math.min(i, arrayList.size()));
            ((j86) o81Var.c).setCount(min);
            for (int i3 = 0; i3 < min; i3++) {
                ((j86) o81Var.c).b(i3, dgc.t0, (TLObject) arrayList.get(i3));
            }
        } else {
            ((j86) o81Var.c).setCount(0);
        }
        ((j86) o81Var.c).a(z);
    }

    public void e(SpannableStringBuilder spannableStringBuilder) {
        h31 Q = p31.b0(this.c).Q(2131624029, 36, spannableStringBuilder);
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
        o81 o81Var = this.w;
        if (z) {
            cub.a0(textView4);
            cub.a0(textView3);
            cub.a0(textView2);
            cub.a0(frameLayout);
            cub.a0(textView);
            cub.a0(imageView);
            cub.a0((TextView) o81Var.b);
            cub.a0(o81Var);
            i86 i86Var = this.F;
            if (i86Var != null) {
                i86Var.updateColors();
                return;
            }
            return;
        }
        this.L = true;
        int i = etb.Ji;
        cub.X(textView4, i, null);
        cub.X(textView3, i, null);
        cub.X(textView2, i, null);
        int M = gl.M(21.0f);
        int i2 = etb.Fi;
        int w0 = etb.w0(null, i2, false);
        int i3 = etb.Hi;
        int w02 = etb.w0(null, i3, false);
        cub.R(textView4, etb.i0(M, M, M, M, w0, w02, w02), cub.M(i2), cub.M(i3), null);
        int M2 = gl.M(21.0f);
        int w03 = etb.w0(null, i2, false);
        int w04 = etb.w0(null, i3, false);
        cub.R(textView3, etb.i0(M2, M2, M2, M2, w03, w04, w04), cub.M(i2), cub.M(i3), null);
        int M3 = gl.M(21.0f);
        int i4 = etb.ka;
        int w05 = etb.w0(null, i4, false);
        int i5 = etb.d6;
        int o = yn2.o(etb.w0(null, i5, false), 120);
        cub.R(textView2, etb.i0(M3, M3, M3, M3, w05, o, o), cub.M(i4), cub.g(i5, 120), null);
        int M4 = gl.M(21.0f);
        int i6 = etb.e7;
        int w06 = etb.w0(null, i6, false);
        int i7 = etb.i6;
        int o2 = yn2.o(etb.w0(null, i7, false), 76);
        cub.R(frameLayout, etb.i0(M4, M4, M4, M4, w06, o2, o2), cub.M(i6), cub.g(i7, 76), null);
        cub.X(textView, etb.G6, null);
        cub.s(imageView, etb.r5, null, PorterDuff.Mode.SRC_ATOP);
        int i8 = etb.n6;
        cub.X((TextView) o81Var.b, i8, null);
        int M5 = gl.M(6.0f);
        int o3 = yn2.o(etb.w0(null, i8, false), 76);
        rf0 i0 = etb.i0(M5, M5, M5, M5, 0, o3, o3);
        ytb g = cub.g(i8, 76);
        o81Var.setBackground(i0);
        cub.j(o81Var, i0, null, g, null);
        i86 i86Var2 = this.F;
        if (i86Var2 != null) {
            i86Var2.updateColors();
        }
    }

    public void setCanEdit(boolean z) {
        this.H = z;
    }

    public void setDelegate(k86 k86Var) {
        this.r = k86Var;
    }

    public void setLink(String str) {
        this.b = str;
        TextView textView = this.a;
        if (str == null) {
            textView.setText(ue6.M0(2131748525, null));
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
