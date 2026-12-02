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
public final class b86 extends lc9 {
    public final j86 c;

    public b86(j86 j86Var) {
        this.c = j86Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        j86 j86Var = this.c;
        int i = j86Var.Y1;
        if ((i != 11 && i != 34) || j86Var.P1) {
            int i2 = pd9Var.f;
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
        j86 j86Var = this.c;
        if (j86Var.c2 == i) {
            return 0;
        }
        if (j86Var.d2 == i) {
            return 2;
        }
        if (j86Var.e2 == i) {
            return 3;
        }
        if (j86Var.h2 == i) {
            return 5;
        }
        if (j86Var.i2 == i) {
            return 6;
        }
        if (j86Var.Q1 == i) {
            return 7;
        }
        if (j86Var.j2 == i) {
            return 8;
        }
        ArrayList arrayList = j86Var.l2;
        if (arrayList != null && i >= (i2 = j86Var.k2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = j86Var.Y1;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        j86 j86Var = this.c;
        int i2 = j86Var.Y1;
        HashSet hashSet = j86Var.p2;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        vg5 vg5Var = (vg5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) j86Var.q2.get(i - j86Var.f2);
                            String str2 = (String) j86Var.r2.get(i - j86Var.f2);
                            String str3 = chat.title;
                            if (i == j86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            vg5Var.e(chat, str3, str2, z3);
                            vg5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) j86Var.s2.get(i - j86Var.f2);
                            ArrayList arrayList = j86Var.t2;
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
                            vg5Var.S = true;
                            vg5Var.R = requirementtocontactpremium;
                            vg5Var.g();
                            if (z) {
                                d0 = pf6.M0(2131748872, null);
                            } else {
                                d0 = pf6.d0(j86Var.a, user, null, null);
                            }
                            String m = ix2.m(0, user.first_name, user.last_name);
                            if (i == j86Var.g2 - 1.0f) {
                                z3 = false;
                            }
                            vg5Var.e(user, m, d0, z3);
                            vg5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                gj5 gj5Var = (gj5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        gj5Var.setText(pf6.M0(2131742335, null));
                        return;
                    } else {
                        gj5Var.setText(pf6.M0(2131748776, null));
                        return;
                    }
                } else if (j86Var.P1) {
                    gj5Var.setText(pf6.M0(2131752366, null));
                    return;
                } else if (j86Var.s2.size() == 1) {
                    gj5Var.setText(pf6.M0(2131752363, null));
                    return;
                } else {
                    gj5Var.setText(pf6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - j86Var.k2;
            ArrayList arrayList2 = j86Var.l2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                e86 e86Var = (e86) view;
                d86 d86Var = (d86) j86Var.l2.get(i4);
                gp0 gp0Var = e86Var.c;
                ImageView imageView = e86Var.a;
                ura uraVar = e86Var.b;
                if (d86Var instanceof c86) {
                    e86Var.f = (c86) d86Var;
                    e86Var.e = null;
                    imageView.setVisibility(8);
                    uraVar.setVisibility(8);
                    gp0Var.setVisibility(0);
                    ura uraVar2 = e86Var.d;
                    c86 c86Var = e86Var.f;
                    if (c86Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    uraVar2.l(pf6.G(c86Var.g, str, new Object[0]), false);
                    return;
                } else if (d86Var != null) {
                    e86Var.f = null;
                    e86Var.e = d86Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(e86Var.e.a);
                    uraVar.setVisibility(0);
                    d86 d86Var2 = e86Var.e;
                    if (d86Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(e86Var.e.d);
                        sb.append("_");
                        int i5 = e86Var.e.e;
                        pf6.D0();
                        sb.append(pf6.f1(pf6.D0().A.a(i5)));
                        String N0 = pf6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = pf6.N0(e86Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(dn9.l(new StringBuilder(), e86Var.e.e, ""));
                            spannableString.setSpan(new zdc(ol.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        uraVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = pf6.M0(d86Var2.b, null);
                        if (e86Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(e86Var.e.c);
                                spannableString2.setSpan(new zdc(ol.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            uraVar.l(spannableStringBuilder2, false);
                        } else {
                            uraVar.l(M0, false);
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
        TLRPC.Chat chat2 = (TLRPC.Chat) j86Var.Z1.get(i - j86Var.f2);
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
    public final pd9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        int i2;
        h86 h86Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        j86 j86Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new a86(this), true, 9);
                h86Var = kbVar;
                break;
            case 2:
                int i4 = xtb.a7;
                View fiaVar = new fia(context, xtb.v0(i4, j86Var.H0), 0);
                vub.h(i4, j86Var.H0, fiaVar);
                h86Var = fiaVar;
                break;
            case 3:
                View gj5Var = new gj5(context);
                gj5Var.setPadding(0, 0, 0, ol.M(8.0f));
                h86Var = gj5Var;
                break;
            case 4:
                View vg5Var = new vg5(1, 0, j86Var.H0, context, false, false);
                int i5 = j86Var.s0;
                vg5Var.setPadding(i5, 0, i5, 0);
                h86Var = vg5Var;
                break;
            case 5:
                ln4 ln4Var = new ln4(context, null);
                if (j86Var.Y1 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                ln4Var.setViewType(i2);
                ln4Var.setIsSingleCell(true);
                ln4Var.setIgnoreHeightCheck(true);
                ln4Var.setItemsCount(10);
                h86Var = ln4Var;
                break;
            case 6:
                h86Var = new h82(j86Var.getContext(), (byte) 11);
                break;
            case 7:
                kbVar = new FrameLayout(j86Var.getContext());
                kbVar.setPadding(ol.M(6.0f) + j86Var.s0, 0, ol.M(6.0f) + j86Var.s0, 0);
                TextView textView = new TextView(context);
                if (j86Var.H2 == null && ne2.N(j86Var.Z0())) {
                    j86Var.H2 = new rc5(this, (byte) 28);
                }
                int M = ol.M(18.0f);
                int M2 = ol.M(13.0f);
                if (j86Var.H2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, ol.M(f), ol.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, tye.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = ol.M(8.0f);
                int i6 = xtb.e7;
                int v0 = xtb.v0(i6, j86Var.H0);
                int i7 = xtb.i6;
                int o = lo2.o(xtb.v0(i7, j86Var.H0), 76);
                eg0 i0 = xtb.i0(M3, M3, M3, M3, v0, o, o);
                rub M4 = vub.M(i6);
                rub g = vub.g(i7, 76);
                stb stbVar = j86Var.H0;
                textView.setBackground(i0);
                vub.j(textView, i0, M4, g, stbVar);
                vub.X(textView, xtb.G6, j86Var.H0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final b86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b86 b86Var = this.b;
                        switch (b) {
                            case 0:
                                j86 j86Var2 = b86Var.c;
                                ao0.y0(j86Var2.n1, j86Var2.H0, j86Var2.R1, null);
                                return;
                            case 1:
                                j86 j86Var3 = b86Var.c;
                                ol.g(j86Var3.W0());
                                j86Var3.dismiss();
                                return;
                            case 2:
                                ol.g(b86Var.c.W0());
                                return;
                            default:
                                j86 j86Var4 = b86Var.c;
                                j86Var4.H2.run();
                                j86Var4.dismiss();
                                return;
                        }
                    }
                });
                if (j86Var.H2 != null) {
                    ImageView imageView = new ImageView(j86Var.getContext());
                    imageView.setImageResource(2131232386);
                    vub.s(imageView, xtb.j5, j86Var.H0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                    int M5 = ol.M(20.0f);
                    int o2 = lo2.o(xtb.v0(i7, j86Var.H0), 76);
                    eg0 i02 = xtb.i0(M5, M5, M5, M5, 0, o2, o2);
                    rub g2 = vub.g(i7, 76);
                    stb stbVar2 = j86Var.H0;
                    imageView.setBackground(i02);
                    vub.j(imageView, i02, null, g2, stbVar2);
                    kbVar.addView(imageView, tye.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final b86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b86 b86Var = this.b;
                            switch (b) {
                                case 0:
                                    j86 j86Var2 = b86Var.c;
                                    ao0.y0(j86Var2.n1, j86Var2.H0, j86Var2.R1, null);
                                    return;
                                case 1:
                                    j86 j86Var3 = b86Var.c;
                                    ol.g(j86Var3.W0());
                                    j86Var3.dismiss();
                                    return;
                                case 2:
                                    ol.g(b86Var.c.W0());
                                    return;
                                default:
                                    j86 j86Var4 = b86Var.c;
                                    j86Var4.H2.run();
                                    j86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(j86Var.W0());
                textView.setGravity(17);
                h86Var = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(ol.M(6.0f) + j86Var.s0, 0, ol.M(6.0f) + j86Var.s0, 0);
                linearLayout.setOrientation(1);
                tl6 tl6Var = new tl6(context);
                na6 na6Var = new na6(context, null);
                if (j86Var.d1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder T2 = ol.T2(pf6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pf6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new y31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = j86Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = xtb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                mo2 mo2Var = new mo2(0, mutate);
                mo2Var.a(i8);
                mo2Var.c(ol.M(18.0f));
                mo2Var.F = ol.M(11.0f);
                mo2Var.r = -ol.M(5.0f);
                spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
                na6Var.setText(TextUtils.concat(T2, " ", ol.H2(spannableStringBuilder, spannableString, ">")));
                na6Var.setTextSize(1, 14.0f);
                na6Var.setLineSpacing(ol.M(3.0f), 1.0f);
                stb stbVar3 = j86Var.H0;
                if (stbVar3 instanceof w73) {
                    vub.X(na6Var, xtb.y6, stbVar3);
                } else {
                    vub.X(na6Var, xtb.G6, stbVar3);
                }
                na6Var.setGravity(1);
                na6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final b86 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b86 b86Var = this.b;
                        switch (b) {
                            case 0:
                                j86 j86Var2 = b86Var.c;
                                ao0.y0(j86Var2.n1, j86Var2.H0, j86Var2.R1, null);
                                return;
                            case 1:
                                j86 j86Var3 = b86Var.c;
                                ol.g(j86Var3.W0());
                                j86Var3.dismiss();
                                return;
                            case 2:
                                ol.g(b86Var.c.W0());
                                return;
                            default:
                                j86 j86Var4 = b86Var.c;
                                j86Var4.H2.run();
                                j86Var4.dismiss();
                                return;
                        }
                    }
                });
                tl6Var.setOnClickListener(new ne5(na6Var, (byte) 17));
                if (j86Var.e1()) {
                    a61 a61Var = new a61(j86Var.H0, context, true);
                    a61Var.i(pf6.M0(2131751724, null), false, true);
                    a61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final b86 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b86 b86Var = this.b;
                            switch (b) {
                                case 0:
                                    j86 j86Var2 = b86Var.c;
                                    ao0.y0(j86Var2.n1, j86Var2.H0, j86Var2.R1, null);
                                    return;
                                case 1:
                                    j86 j86Var3 = b86Var.c;
                                    ol.g(j86Var3.W0());
                                    j86Var3.dismiss();
                                    return;
                                case 2:
                                    ol.g(b86Var.c.W0());
                                    return;
                                default:
                                    j86 j86Var4 = b86Var.c;
                                    j86Var4.H2.run();
                                    j86Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(j86Var.x2, tye.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(a61Var, tye.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, tye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(j86Var.w2, tye.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(tl6Var, tye.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(na6Var, tye.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                h86Var = linearLayout;
                break;
            case 9:
                h86Var = new e86(j86Var, context, j86Var.H0);
                break;
            default:
                h86 h86Var2 = new h86(j86Var, context);
                j86Var.U1 = h86Var2;
                h86Var = h86Var2;
                break;
        }
        return ny6.h(h86Var, h86Var, -1, -2);
    }
}
