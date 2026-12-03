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
public final class a86 extends kc9 {
    public final i86 c;

    public a86(i86 i86Var) {
        this.c = i86Var;
    }

    @Override
    public final boolean D(od9 od9Var) {
        i86 i86Var = this.c;
        int i = i86Var.Y1;
        if ((i != 11 && i != 34) || i86Var.P1) {
            int i2 = od9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.b2;
    }

    @Override
    public final int d(int i) {
        int i2;
        i86 i86Var = this.c;
        if (i86Var.c2 == i) {
            return 0;
        }
        if (i86Var.d2 == i) {
            return 2;
        }
        if (i86Var.e2 == i) {
            return 3;
        }
        if (i86Var.h2 == i) {
            return 5;
        }
        if (i86Var.i2 == i) {
            return 6;
        }
        if (i86Var.Q1 == i) {
            return 7;
        }
        if (i86Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = i86Var.l2;
        if (arrayList != null && i >= (i2 = i86Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = i86Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        i86 i86Var = this.c;
        int i2 = i86Var.Y1;
        HashSet hashSet = i86Var.p2;
        int i3 = od9Var.f;
        View view = od9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ug5 ug5Var = (ug5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) i86Var.q2.get(i - i86Var.f2);
                            String str2 = (String) i86Var.r2.get(i - i86Var.f2);
                            String str3 = chat.title;
                            if (i == i86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            ug5Var.e(chat, str3, str2, z3);
                            ug5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) i86Var.s2.get(i - i86Var.f2);
                            ArrayList arrayList = i86Var.t2;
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
                            ug5Var.S = true;
                            ug5Var.R = requirementtocontactpremium;
                            ug5Var.g();
                            if (z) {
                                d0 = of6.M0(2131748872, null);
                            } else {
                                d0 = of6.d0(i86Var.a, user, null, null);
                            }
                            String m = ix2.m(0, user.first_name, user.last_name);
                            if (i == i86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            ug5Var.e(user, m, d0, z3);
                            ug5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                fj5 fj5Var = (fj5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        fj5Var.setText(of6.M0(2131742335, null));
                        return;
                    } else {
                        fj5Var.setText(of6.M0(2131748776, null));
                        return;
                    }
                } else if (i86Var.P1) {
                    fj5Var.setText(of6.M0(2131752366, null));
                    return;
                } else if (i86Var.s2.size() == 1) {
                    fj5Var.setText(of6.M0(2131752363, null));
                    return;
                } else {
                    fj5Var.setText(of6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - i86Var.k2;
            ArrayList arrayList2 = i86Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                d86 d86Var = (d86) view;
                c86 c86Var = (c86) i86Var.l2.get(i4);
                gp0 gp0Var = d86Var.c;
                ImageView imageView = d86Var.a;
                tra traVar = d86Var.b;
                if (c86Var instanceof b86) {
                    d86Var.f = (b86) c86Var;
                    d86Var.e = null;
                    imageView.setVisibility(8);
                    traVar.setVisibility(8);
                    gp0Var.setVisibility(0);
                    tra traVar2 = d86Var.d;
                    b86 b86Var = d86Var.f;
                    if (b86Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    traVar2.l(of6.G(b86Var.g, str, new Object[0]), false);
                    return;
                } else if (c86Var != null) {
                    d86Var.f = null;
                    d86Var.e = c86Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(d86Var.e.a);
                    traVar.setVisibility(0);
                    c86 c86Var2 = d86Var.e;
                    if (c86Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(d86Var.e.d);
                        sb.append("_");
                        int i5 = d86Var.e.e;
                        of6.D0();
                        sb.append(of6.f1(of6.D0().A.a(i5)));
                        String N0 = of6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = of6.N0(d86Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(cn9.l(new StringBuilder(), d86Var.e.e, ""));
                            spannableString.setSpan(new ydc(ol.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        traVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = of6.M0(c86Var2.b, null);
                        if (d86Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(d86Var.e.c);
                                spannableString2.setSpan(new ydc(ol.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            traVar.l(spannableStringBuilder2, false);
                        } else {
                            traVar.l(M0, false);
                        }
                    }
                    gp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) i86Var.Z1.get(i - i86Var.f2);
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
    public final od9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        int i2;
        g86 g86Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        i86 i86Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new z76(this), true, 9);
                g86Var = kbVar;
                break;
            case 2:
                int i4 = wtb.a7;
                View eiaVar = new eia(context, wtb.v0(i4, i86Var.H0), 0);
                uub.h(i4, i86Var.H0, eiaVar);
                g86Var = eiaVar;
                break;
            case 3:
                View fj5Var = new fj5(context);
                fj5Var.setPadding(0, 0, 0, ol.M(8.0f));
                g86Var = fj5Var;
                break;
            case 4:
                View ug5Var = new ug5(1, 0, i86Var.H0, context, false, false);
                int i5 = i86Var.s0;
                ug5Var.setPadding(i5, 0, i5, 0);
                g86Var = ug5Var;
                break;
            case 5:
                kn4 kn4Var = new kn4(context, null);
                if (i86Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                kn4Var.setViewType(i2);
                kn4Var.setIsSingleCell(true);
                kn4Var.setIgnoreHeightCheck(true);
                kn4Var.setItemsCount(10);
                g86Var = kn4Var;
                break;
            case 6:
                g86Var = new h82(i86Var.getContext(), (byte) 11);
                break;
            case 7:
                kbVar = new FrameLayout(i86Var.getContext());
                kbVar.setPadding(ol.M(6.0f) + i86Var.s0, 0, ol.M(6.0f) + i86Var.s0, 0);
                TextView textView = new TextView(context);
                if (i86Var.H2 == null && ne2.N(i86Var.Z0())) {
                    i86Var.H2 = new qc5(this, (byte) 28);
                }
                int M = ol.M(18.0f);
                int M2 = ol.M(13.0f);
                if (i86Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, ol.M(f), ol.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, sye.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = ol.M(8.0f);
                int i6 = wtb.e7;
                int v0 = wtb.v0(i6, i86Var.H0);
                int i7 = wtb.i6;
                int o = lo2.o(wtb.v0(i7, i86Var.H0), 76);
                eg0 i0 = wtb.i0(M3, M3, M3, M3, v0, o, o);
                qub M4 = uub.M(i6);
                qub g = uub.g(i7, 76);
                rtb rtbVar = i86Var.H0;
                textView.setBackground(i0);
                uub.j(textView, i0, M4, g, rtbVar);
                uub.X(textView, wtb.G6, i86Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final a86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a86 a86Var = this.b;
                        switch (b) {
                            case 0:
                                i86 i86Var2 = a86Var.c;
                                ao0.y0(i86Var2.n1, i86Var2.H0, i86Var2.R1, null);
                                return;
                            case 1:
                                i86 i86Var3 = a86Var.c;
                                ol.g(i86Var3.W0());
                                i86Var3.dismiss();
                                return;
                            case 2:
                                ol.g(a86Var.c.W0());
                                return;
                            default:
                                i86 i86Var4 = a86Var.c;
                                i86Var4.H2.run();
                                i86Var4.dismiss();
                                return;
                        }
                    }
                });
                if (i86Var.H2 != null) {
                    ImageView imageView = new ImageView(i86Var.getContext());
                    imageView.setImageResource(2131232386);
                    uub.s(imageView, wtb.j5, i86Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                    int M5 = ol.M(20.0f);
                    int o2 = lo2.o(wtb.v0(i7, i86Var.H0), 76);
                    eg0 i02 = wtb.i0(M5, M5, M5, M5, 0, o2, o2);
                    qub g2 = uub.g(i7, 76);
                    rtb rtbVar2 = i86Var.H0;
                    imageView.setBackground(i02);
                    uub.j(imageView, i02, null, g2, rtbVar2);
                    kbVar.addView(imageView, sye.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final a86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            a86 a86Var = this.b;
                            switch (b) {
                                case 0:
                                    i86 i86Var2 = a86Var.c;
                                    ao0.y0(i86Var2.n1, i86Var2.H0, i86Var2.R1, null);
                                    return;
                                case 1:
                                    i86 i86Var3 = a86Var.c;
                                    ol.g(i86Var3.W0());
                                    i86Var3.dismiss();
                                    return;
                                case 2:
                                    ol.g(a86Var.c.W0());
                                    return;
                                default:
                                    i86 i86Var4 = a86Var.c;
                                    i86Var4.H2.run();
                                    i86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(i86Var.W0());
                textView.setGravity(17);
                g86Var = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(ol.M(6.0f) + i86Var.s0, 0, ol.M(6.0f) + i86Var.s0, 0);
                linearLayout.setOrientation(1);
                sl6 sl6Var = new sl6(context);
                ma6 ma6Var = new ma6(context, null);
                if (i86Var.d1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder T2 = ol.T2(of6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new y31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = i86Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = wtb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                mo2 mo2Var = new mo2(0, mutate);
                mo2Var.a(i8);
                mo2Var.c(ol.M(18.0f));
                mo2Var.F = ol.M(11.0f);
                mo2Var.r = -ol.M(5.0f);
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
                ma6Var.setText(TextUtils.concat(T2, " ", ol.H2(spannableStringBuilder, spannableString, ">")));
                ma6Var.setTextSize(1, 14.0f);
                ma6Var.setLineSpacing(ol.M(3.0f), 1.0f);
                rtb rtbVar3 = i86Var.H0;
                if (rtbVar3 instanceof w73) {
                    uub.X(ma6Var, wtb.y6, rtbVar3);
                } else {
                    uub.X(ma6Var, wtb.G6, rtbVar3);
                }
                ma6Var.setGravity(1);
                ma6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final a86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        a86 a86Var = this.b;
                        switch (b) {
                            case 0:
                                i86 i86Var2 = a86Var.c;
                                ao0.y0(i86Var2.n1, i86Var2.H0, i86Var2.R1, null);
                                return;
                            case 1:
                                i86 i86Var3 = a86Var.c;
                                ol.g(i86Var3.W0());
                                i86Var3.dismiss();
                                return;
                            case 2:
                                ol.g(a86Var.c.W0());
                                return;
                            default:
                                i86 i86Var4 = a86Var.c;
                                i86Var4.H2.run();
                                i86Var4.dismiss();
                                return;
                        }
                    }
                });
                sl6Var.setOnClickListener(new me5(ma6Var, (byte) 17));
                if (i86Var.e1()) {
                    a61 a61Var = new a61(i86Var.H0, context, true);
                    a61Var.i(of6.M0(2131751724, null), false, true);
                    a61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final a86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            a86 a86Var = this.b;
                            switch (b) {
                                case 0:
                                    i86 i86Var2 = a86Var.c;
                                    ao0.y0(i86Var2.n1, i86Var2.H0, i86Var2.R1, null);
                                    return;
                                case 1:
                                    i86 i86Var3 = a86Var.c;
                                    ol.g(i86Var3.W0());
                                    i86Var3.dismiss();
                                    return;
                                case 2:
                                    ol.g(a86Var.c.W0());
                                    return;
                                default:
                                    i86 i86Var4 = a86Var.c;
                                    i86Var4.H2.run();
                                    i86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(i86Var.x2, sye.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(a61Var, sye.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, sye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(i86Var.w2, sye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(sl6Var, sye.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(ma6Var, sye.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                g86Var = linearLayout;
                break;
            case 9:
                g86Var = new d86(i86Var, context, i86Var.H0);
                break;
            default:
                g86 g86Var2 = new g86(i86Var, context);
                i86Var.U1 = g86Var2;
                g86Var = g86Var2;
                break;
        }
        return my6.h(g86Var, g86Var, -1, -2);
    }
}
