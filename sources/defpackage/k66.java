package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class k66 extends qa9 {
    public final s66 c;

    public k66(s66 s66Var) {
        this.c = s66Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        s66 s66Var = this.c;
        int i = s66Var.c2;
        if ((i != 11 && i != 34) || s66Var.T1) {
            int i2 = ub9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.f2;
    }

    @Override
    public final int d(int i) {
        int i2;
        s66 s66Var = this.c;
        if (s66Var.g2 == i) {
            return 0;
        }
        if (s66Var.h2 == i) {
            return 2;
        }
        if (s66Var.i2 == i) {
            return 3;
        }
        if (s66Var.l2 == i) {
            return 5;
        }
        if (s66Var.m2 == i) {
            return 6;
        }
        if (s66Var.U1 == i) {
            return 7;
        }
        if (s66Var.n2 == i) {
            return 8;
        }
        ArrayList arrayList = s66Var.p2;
        if (arrayList != null && i >= (i2 = s66Var.o2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = s66Var.c2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        s66 s66Var = this.c;
        int i2 = s66Var.c2;
        HashSet hashSet = s66Var.t2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        df5 df5Var = (df5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) s66Var.u2.get(i - s66Var.j2);
                            String str2 = (String) s66Var.v2.get(i - s66Var.j2);
                            String str3 = chat.title;
                            if (i == s66Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            df5Var.e(chat, str3, str2, z3);
                            df5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) s66Var.w2.get(i - s66Var.j2);
                            ArrayList arrayList = s66Var.x2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            df5Var.S = true;
                            df5Var.R = requirementtocontactpremium;
                            df5Var.g();
                            if (z) {
                                d0 = xd6.M0(2131748872, null);
                            } else {
                                d0 = xd6.d0(s66Var.a, user, null, null);
                            }
                            String m = wv2.m(0, user.first_name, user.last_name);
                            if (i == s66Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            df5Var.e(user, m, d0, z3);
                            df5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                oh5 oh5Var = (oh5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        oh5Var.setText(xd6.M0(2131742341, null));
                        return;
                    } else {
                        oh5Var.setText(xd6.M0(2131748779, null));
                        return;
                    }
                } else if (s66Var.T1) {
                    oh5Var.setText(xd6.M0(2131752366, null));
                    return;
                } else if (s66Var.w2.size() == 1) {
                    oh5Var.setText(xd6.M0(2131752363, null));
                    return;
                } else {
                    oh5Var.setText(xd6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - s66Var.o2;
            ArrayList arrayList2 = s66Var.p2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                n66 n66Var = (n66) view;
                m66 m66Var = (m66) s66Var.p2.get(i4);
                jo0 jo0Var = n66Var.c;
                ImageView imageView = n66Var.a;
                xpa xpaVar = n66Var.b;
                if (m66Var instanceof l66) {
                    n66Var.f = (l66) m66Var;
                    n66Var.e = null;
                    imageView.setVisibility(8);
                    xpaVar.setVisibility(8);
                    jo0Var.setVisibility(0);
                    xpa xpaVar2 = n66Var.d;
                    l66 l66Var = n66Var.f;
                    if (l66Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    xpaVar2.l(xd6.G(l66Var.g, str, new Object[0]), false);
                    return;
                } else if (m66Var != null) {
                    n66Var.f = null;
                    n66Var.e = m66Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(n66Var.e.a);
                    xpaVar.setVisibility(0);
                    m66 m66Var2 = n66Var.e;
                    if (m66Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(n66Var.e.d);
                        sb.append("_");
                        int i5 = n66Var.e.e;
                        xd6.D0();
                        sb.append(xd6.f1(xd6.D0().A.a(i5)));
                        String N0 = xd6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = xd6.N0(n66Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(jl9.k(new StringBuilder(), n66Var.e.e, ""));
                            spannableString.setSpan(new xbc(hl.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        xpaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = xd6.M0(m66Var2.b, null);
                        if (n66Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(n66Var.e.c);
                                spannableString2.setSpan(new xbc(hl.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            xpaVar.l(spannableStringBuilder2, false);
                        } else {
                            xpaVar.l(M0, false);
                        }
                    }
                    jo0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) s66Var.d2.get(i - s66Var.j2);
        kb kbVar = (kb) view;
        TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
        kbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        kbVar.r.a(contains, z2);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        int i2;
        q66 q66Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        s66 s66Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new j66(this), true, 9);
                q66Var = kbVar;
                break;
            case 2:
                int i4 = xrb.a7;
                View kgaVar = new kga(context, xrb.v0(i4, s66Var.J0), 0);
                vsb.h(i4, s66Var.J0, kgaVar);
                q66Var = kgaVar;
                break;
            case 3:
                View oh5Var = new oh5(context);
                oh5Var.setPadding(0, 0, 0, hl.M(8.0f));
                q66Var = oh5Var;
                break;
            case 4:
                View df5Var = new df5(1, 0, s66Var.J0, context, false, false);
                int i5 = s66Var.u0;
                df5Var.setPadding(i5, 0, i5, 0);
                q66Var = df5Var;
                break;
            case 5:
                ul4 ul4Var = new ul4(context, null);
                if (s66Var.c2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                ul4Var.setViewType(i2);
                ul4Var.setIsSingleCell(true);
                ul4Var.setIgnoreHeightCheck(true);
                ul4Var.setItemsCount(10);
                q66Var = ul4Var;
                break;
            case 6:
                q66Var = new a72(s66Var.getContext(), (byte) 11);
                break;
            case 7:
                kbVar = new FrameLayout(s66Var.getContext());
                kbVar.setPadding(hl.M(6.0f) + s66Var.u0, 0, hl.M(6.0f) + s66Var.u0, 0);
                TextView textView = new TextView(context);
                if (s66Var.L2 == null && gd2.N(s66Var.f1())) {
                    s66Var.L2 = new ub5(this, (byte) 26);
                }
                int M = hl.M(18.0f);
                int M2 = hl.M(13.0f);
                if (s66Var.L2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, hl.M(f), hl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, rwe.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = hl.M(8.0f);
                int i6 = xrb.e7;
                int v0 = xrb.v0(i6, s66Var.J0);
                int i7 = xrb.i6;
                int o = fn2.o(xrb.v0(i7, s66Var.J0), 76);
                hf0 i0 = xrb.i0(M3, M3, M3, M3, v0, o, o);
                rsb M4 = vsb.M(i6);
                rsb g = vsb.g(i7, 76);
                trb trbVar = s66Var.J0;
                textView.setBackground(i0);
                vsb.j(textView, i0, M4, g, trbVar);
                vsb.X(textView, xrb.G6, s66Var.J0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final k66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        k66 k66Var = this.b;
                        switch (b) {
                            case 0:
                                s66 s66Var2 = k66Var.c;
                                dn0.E0(s66Var2.r1, s66Var2.J0, s66Var2.V1, null);
                                return;
                            case 1:
                                s66 s66Var3 = k66Var.c;
                                hl.g(s66Var3.c1());
                                s66Var3.dismiss();
                                return;
                            case 2:
                                hl.g(k66Var.c.c1());
                                return;
                            default:
                                s66 s66Var4 = k66Var.c;
                                s66Var4.L2.run();
                                s66Var4.dismiss();
                                return;
                        }
                    }
                });
                if (s66Var.L2 != null) {
                    ImageView imageView = new ImageView(s66Var.getContext());
                    imageView.setImageResource(2131232386);
                    vsb.s(imageView, xrb.j5, s66Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
                    int M5 = hl.M(20.0f);
                    int o2 = fn2.o(xrb.v0(i7, s66Var.J0), 76);
                    hf0 i02 = xrb.i0(M5, M5, M5, M5, 0, o2, o2);
                    rsb g2 = vsb.g(i7, 76);
                    trb trbVar2 = s66Var.J0;
                    imageView.setBackground(i02);
                    vsb.j(imageView, i02, null, g2, trbVar2);
                    kbVar.addView(imageView, rwe.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final k66 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            k66 k66Var = this.b;
                            switch (b) {
                                case 0:
                                    s66 s66Var2 = k66Var.c;
                                    dn0.E0(s66Var2.r1, s66Var2.J0, s66Var2.V1, null);
                                    return;
                                case 1:
                                    s66 s66Var3 = k66Var.c;
                                    hl.g(s66Var3.c1());
                                    s66Var3.dismiss();
                                    return;
                                case 2:
                                    hl.g(k66Var.c.c1());
                                    return;
                                default:
                                    s66 s66Var4 = k66Var.c;
                                    s66Var4.L2.run();
                                    s66Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(s66Var.c1());
                textView.setGravity(17);
                q66Var = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(hl.M(6.0f) + s66Var.u0, 0, hl.M(6.0f) + s66Var.u0, 0);
                linearLayout.setOrientation(1);
                bk6 bk6Var = new bk6(context);
                v86 v86Var = new v86(context, null);
                if (s66Var.j1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder T2 = hl.T2(xd6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new b31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = s66Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = xrb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                gn2 gn2Var = new gn2(0, mutate);
                gn2Var.a(i8);
                gn2Var.c(hl.M(18.0f));
                gn2Var.F = hl.M(11.0f);
                gn2Var.r = -hl.M(5.0f);
                spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
                v86Var.setText(TextUtils.concat(T2, " ", hl.H2(spannableStringBuilder, spannableString, ">")));
                v86Var.setTextSize(1, 14.0f);
                v86Var.setLineSpacing(hl.M(3.0f), 1.0f);
                trb trbVar3 = s66Var.J0;
                if (trbVar3 instanceof j63) {
                    vsb.X(v86Var, xrb.y6, trbVar3);
                } else {
                    vsb.X(v86Var, xrb.G6, trbVar3);
                }
                v86Var.setGravity(1);
                v86Var.setOnClickListener(new View.OnClickListener(this) {
                    public final k66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        k66 k66Var = this.b;
                        switch (b) {
                            case 0:
                                s66 s66Var2 = k66Var.c;
                                dn0.E0(s66Var2.r1, s66Var2.J0, s66Var2.V1, null);
                                return;
                            case 1:
                                s66 s66Var3 = k66Var.c;
                                hl.g(s66Var3.c1());
                                s66Var3.dismiss();
                                return;
                            case 2:
                                hl.g(k66Var.c.c1());
                                return;
                            default:
                                s66 s66Var4 = k66Var.c;
                                s66Var4.L2.run();
                                s66Var4.dismiss();
                                return;
                        }
                    }
                });
                bk6Var.setOnClickListener(new uc5(v86Var, (byte) 17));
                if (s66Var.k1()) {
                    d51 d51Var = new d51(s66Var.J0, context, true);
                    d51Var.i(xd6.M0(2131751724, null), false, true);
                    d51Var.setOnClickListener(new View.OnClickListener(this) {
                        public final k66 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            k66 k66Var = this.b;
                            switch (b) {
                                case 0:
                                    s66 s66Var2 = k66Var.c;
                                    dn0.E0(s66Var2.r1, s66Var2.J0, s66Var2.V1, null);
                                    return;
                                case 1:
                                    s66 s66Var3 = k66Var.c;
                                    hl.g(s66Var3.c1());
                                    s66Var3.dismiss();
                                    return;
                                case 2:
                                    hl.g(k66Var.c.c1());
                                    return;
                                default:
                                    s66 s66Var4 = k66Var.c;
                                    s66Var4.L2.run();
                                    s66Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(s66Var.B2, rwe.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(d51Var, rwe.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, rwe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(s66Var.A2, rwe.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(bk6Var, rwe.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(v86Var, rwe.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                q66Var = linearLayout;
                break;
            case 9:
                q66Var = new n66(s66Var, context, s66Var.J0);
                break;
            default:
                q66 q66Var2 = new q66(s66Var, context);
                s66Var.Y1 = q66Var2;
                q66Var = q66Var2;
                break;
        }
        return uv6.h(q66Var, q66Var, -1, -2);
    }
}
